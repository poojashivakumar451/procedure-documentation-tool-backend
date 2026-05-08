from flask import Flask, jsonify

app = Flask(__name__)

@app.route('/')
def health():
    return jsonify(status="healthy", service="Tool-32 AI Service"), 200

@app.route('/api/ai/analyze', methods=['POST'])
def analyze():
    return jsonify(
        suggestion="This procedure could benefit from clearer safety guidelines.",
        compliance_score=0.85
    )

if __name__ == '__main__':
    app.run(host='0.0.0.0', port=5000)
