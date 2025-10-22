from flask import Flask, request, jsonify
from flask_cors import CORS  # <-- Ajouté ici
import re
import string
from deep_translator import GoogleTranslator
import joblib
import pandas as pd

# Stopwords statiques pour éviter d'utiliser nltk
stop_words = set([
    'i', 'me', 'my', 'myself', 'we', 'our', 'ours', 'ourselves', 'you', 'your',
    'yours', 'yourself', 'yourselves', 'he', 'him', 'his', 'himself', 'she',
    'her', 'hers', 'herself', 'it', 'its', 'itself', 'they', 'them', 'their',
    'theirs', 'themselves', 'what', 'which', 'who', 'whom', 'this', 'that',
    'these', 'those', 'am', 'is', 'are', 'was', 'were', 'be', 'been', 'being',
    'have', 'has', 'had', 'having', 'do', 'does', 'did', 'doing', 'a', 'an',
    'the', 'and', 'but', 'if', 'or', 'because', 'as', 'until', 'while', 'of',
    'at', 'by', 'for', 'with', 'about', 'against', 'between', 'into', 'through',
    'during', 'before', 'after', 'above', 'below', 'to', 'from', 'up', 'down',
    'in', 'out', 'on', 'off', 'over', 'under', 'again', 'further', 'then',
    'once', 'here', 'there', 'when', 'where', 'why', 'how', 'all', 'any', 'both',
    'each', 'few', 'more', 'most', 'other', 'some', 'such', 'no', 'nor', 'not',
    'only', 'own', 'same', 'so', 'than', 'too', 'very', 'can', 'will', 'just',
    'don', 'should', 'now'
])

def clean_text(text):
    text = text.lower()
    text = re.sub(r'\d+', '', text)
    text = text.translate(str.maketrans('', '', string.punctuation))
    text = ' '.join([word for word in text.split() if word not in stop_words])
    return text

def translate_to_english(text_fr):
    return GoogleTranslator(source='fr', target='en').translate(text_fr)

def translate_to_french(text_en):
    return GoogleTranslator(source='en', target='fr').translate(text_en)

# Charger le modèle
best_model = joblib.load('symptom_model.pkl')

# Charger les précautions
precaution_df = pd.read_csv('disease_precaution.csv')

def get_precautions(disease):
    row = precaution_df[precaution_df['Disease'].str.lower() == disease.lower()]
    if row.empty:
        return []
    precautions = row.iloc[0, 1:].dropna().tolist()
    return precautions

app = Flask(__name__)
CORS(app, origins=["http://localhost:4200"])  # <-- Autorise Angular uniquement

@app.route('/predict', methods=['POST'])
def predict():
    data = request.get_json()
    symptom_fr = data.get('symptom', '')

    # Traduction en anglais
    symptom_en = translate_to_english(symptom_fr)

    # Prédiction
    cleaned = clean_text(symptom_en)
    prediction = best_model.predict([cleaned])[0]
    prediction_fr = translate_to_french(prediction)

    # Précautions
    precautions_en = get_precautions(prediction)
    precautions_fr = [translate_to_french(p) for p in precautions_en]

    return jsonify({
        'maladie_predite': prediction_fr,
        'precautions': precautions_fr
    })

if __name__ == '__main__':
    app.run(debug=True, host='0.0.0.0')
