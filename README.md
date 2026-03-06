# Satellite Image Classification with Deep Learning

This project provides a GUI-based CNN application to classify satellite images into land-use categories.

## Classes
- Urban Land
- Agricultural Land
- Range Land
- Forest Land

## Project Structure
- `Satteliteimageclassification/Satteliteimageclassification/SatelliteImageClassification/SatelliteImageClassification.py` - main Python GUI application
- `Satteliteimageclassification/Satteliteimageclassification/SatelliteImageClassification/run.bat` - Windows launcher
- `Satteliteimageclassification/Satteliteimageclassification/SatelliteImageClassification/Dataset/train/` - training images and masks
- `Satteliteimageclassification/Satteliteimageclassification/SatelliteImageClassification/model/` - saved model files (`model.json`, `model_weights.h5`, `history.pckl`, cached arrays)
- `Satteliteimageclassification/Satteliteimageclassification/SatelliteImageClassification/sampleImages/` - sample test images

## Requirements
- Windows (recommended, because `run.bat` is included)
- Python 3.7+ (project folder also contains a Python 3.7 installer)
- pip packages:
  - `numpy`
  - `pandas`
  - `matplotlib`
  - `opencv-python`
  - `scikit-learn`
  - `keras`
  - `tensorflow`

Install dependencies:

```bash
pip install numpy pandas matplotlib opencv-python scikit-learn keras tensorflow
```

## How to Run

From:
`Satteliteimageclassification/Satteliteimageclassification/SatelliteImageClassification`

Option 1 (Windows):

```bat
run.bat
```

Option 2:

```bash
python SatelliteImageClassification.py
```

## GUI Workflow
1. Click **Upload Satellite Images Dataset** and select the dataset folder.
2. Click **Extract Features from Images** (loads preprocessed arrays from `model/X.txt.npy` and `model/Y.txt.npy`).
3. Click **Train CNN Algorithm**:
   - If model files already exist, it loads pretrained model.
   - Otherwise, it trains and saves model files to `model/`.
4. Click **Accuracy Graph** to view accuracy/loss plot.
5. Click **Upload Test Image & Clasify** to classify a test image.

## Notes
- A pretrained model is already present in the `model/` folder.
- The script uses older Keras API patterns; if you face compatibility issues, use Python 3.7 and matching TensorFlow/Keras versions.
- `sampleImages/Main.java` is not part of the Python classification pipeline.

## Repository
GitHub: https://github.com/Mvpp321/Satellite-Image-Classification
