from flask import Flask, request, jsonify
import joblib
import json
import numpy as np
import pandas as pd

app = Flask(__name__)

# Load trained model
model = joblib.load("ids_model.pkl")

# Load feature names in the same order as training
with open("features.json") as f:
    features = json.load(f)
    

@app.route('/features', methods=['GET'])
def get_features():
    return jsonify({'features': features, 'count': len(features)})
    

@app.route('/predict', methods=['POST'])
def predict():
    data = request.json
    
    # Accept either named dict OR raw array
    if 'feature_dict' in data:
        # Build array in correct order from named features
        arr = np.array([[data['feature_dict'].get(f, 0.0) for f in features]])
    else:
        arr = np.array(data['features']).reshape(1, -1)
    
    if arr.shape[1] != len(features):
        return jsonify({'error': f'Expected {len(features)}, got {arr.shape[1]}'}), 400
    
    pred = int(model.predict(arr)[0])
    conf = float(model.predict_proba(arr).max())
    label = 'ATTACK' if pred == 1 else 'BENIGN'
    return jsonify({'prediction': pred, 'label': label, 'confidence': conf})


if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5001, debug=True)