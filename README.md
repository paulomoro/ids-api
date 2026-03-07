# 🛡️ AI-Powered Intrusion Detection System API

A production-ready REST API that uses machine learning to classify network traffic as **benign or malicious** in real time. Built with Java Spring Boot, Python Flask, and scikit-learn — fully deployed on Railway.

---

## 🌐 Live Demo

| Service | URL |
|--------|-----|
| Spring Boot API | `https://intrusion-d-s-production.up.railway.app` |
| Flask ML Service | `https://ids-api-production-5b8c.up.railway.app` |

---

## 🏗️ Architecture

```
Client (Postman / Frontend)
        │
        ▼
┌─────────────────────┐
│  Spring Boot API    │  ← JWT Auth, REST endpoints, PostgreSQL logging
│  (Port 8080)        │
└────────┬────────────┘
         │ HTTP
         ▼
┌─────────────────────┐
│  Flask ML Service   │  ← Random Forest classifier (CICIDS 2017)
│  (Port 5001)        │
└─────────────────────┘
         │
         ▼
┌─────────────────────┐
│    PostgreSQL DB    │  ← Stores users + analysis logs
└─────────────────────┘
```

---

## 🤖 Machine Learning Model

- **Dataset:** CICIDS 2017 (Canadian Institute for Cybersecurity)
- **Algorithm:** Random Forest Classifier
- **Features:** 78 network traffic features
- **Accuracy:** >95%
- **Classes:** BENIGN / ATTACK

---

## 🔐 Authentication

All `/api/v1/analyze` endpoints require a **JWT Bearer token**.

### Register
```http
POST /api/v1/auth/register
Content-Type: application/json

{
  "username": "youruser",
  "password": "yourpassword"
}
```

### Login
```http
POST /api/v1/auth/login
Content-Type: application/json

{
  "username": "youruser",
  "password": "yourpassword"
}
```

**Response:**
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9..."
}
```

---

## 🔍 Analyze Network Traffic

```http
POST /api/v1/analyze
Authorization: Bearer YOUR_JWT_TOKEN
Content-Type: application/json

{
  "featureDict": {
    "Destination Port": 80,
    "Flow Duration": 1000,
    "Total Fwd Packets": 5,
    "Total Backward Packets": 3
  }
}
```

**Response:**
```json
{
  "id": 1,
  "timestamp": "2026-03-06T22:11:22.000Z",
  "prediction": 0,
  "label": "BENIGN",
  "confidence": 0.87,
  "message": "✅ Benign traffic — confidence 87%"
}
```

> **Note:** Only include the features you have. Missing features default to `0.0` automatically.

---

## 🧪 How to Test — Understanding the Features

You don't need any special tools to test this API. Just send realistic network traffic values.

### What the features mean

| Feature | Description |
|---------|-------------|
| `Destination Port` | Port the traffic is going to (80=HTTP, 443=HTTPS, 22=SSH, 4444=attack) |
| `Flow Duration` | How long the connection lasted (in microseconds) |
| `Total Fwd Packets` | Packets sent FROM the source |
| `Total Backward Packets` | Packets sent back in response |

### Example — Normal web browsing
```json
{
  "featureDict": {
    "Destination Port": 443,
    "Flow Duration": 2000,
    "Total Fwd Packets": 10,
    "Total Backward Packets": 8
  }
}
```

### Example — Suspicious/Attack traffic
```json
{
  "featureDict": {
    "Destination Port": 4444,
    "Flow Duration": 999999,
    "Total Fwd Packets": 1000,
    "Total Backward Packets": 0
  }
}
```

> **Tip:** Only include features you know. All 78 features are optional — missing ones default to `0.0`. Get the full list of 78 features from the `/features` endpoint.

### Real world usage
In production, these features would come from network capture tools like:
- **CICFlowMeter** — the same tool used to generate the CICIDS 2017 training dataset. It captures live network traffic and automatically outputs all 78 features your model expects.
- **Wireshark** — captures raw packets which you can then extract features from.

---

## 🧪 ML Service Endpoints

### Get all 78 feature names
```http
GET https://ids-api-production-5b8c.up.railway.app/features
```

### Direct prediction (no auth)
```http
POST https://ids-api-production-5b8c.up.railway.app/predict
Content-Type: application/json

{
  "feature_dict": {
    "Destination Port": 443,
    "Flow Duration": 5000
  }
}
```

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| API Framework | Java Spring Boot 3.x |
| ML Service | Python Flask |
| ML Model | scikit-learn Random Forest |
| Database | PostgreSQL |
| Authentication | JWT (JJWT 0.12.3) |
| Deployment | Railway |
| Containerization | Docker / Docker Compose |

---

## 🚀 Run Locally

### Prerequisites
- Java 21
- Python 3.11
- Docker & Docker Compose
- PostgreSQL

### Clone the repo
```bash
git clone https://github.com/paulomoro/ids-api.git
cd ids-api
```

### Start with Docker Compose
```bash
docker-compose up --build
```

This starts:
- PostgreSQL on port `5433`
- Flask ML service on port `5001`
- Spring Boot API on port `8080`

### Environment Variables
Create a `.env` file in the root:
```
SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/idsdb
SPRING_DATASOURCE_USERNAME=postgres
SPRING_DATASOURCE_PASSWORD=yourpassword
JWT_SECRET=your_secret_key
JWT_EXPIRATION=86400000
FLASK_SERVICE_URL=http://localhost:5001
```

---

## 📁 Project Structure

```
JavaClass/
├── docker-compose.yml
├── cicids_project/          # Python Flask ML Service
│   ├── app.py
│   ├── ids_model.pkl        # Trained Random Forest model
│   ├── features.json        # 78 feature names
│   ├── requirements.txt
│   └── Dockerfile
└── ids-api/                 # Java Spring Boot API
    ├── src/
    │   └── main/java/com/ids_api/
    │       ├── controller/  # REST endpoints
    │       ├── service/     # Business logic
    │       ├── model/       # JPA entities
    │       ├── repository/  # Database access
    │       ├── filter/      # JWT filter
    │       ├── util/        # JWT utility
    │       └── config/      # Security config
    ├── pom.xml
    └── Dockerfile
```

---

## 👨‍💻 Author

**Paul Omoro**  
[GitHub](https://github.com/paulomoro)
