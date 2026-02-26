import pandas as pd
import numpy as np
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import StandardScaler
from sklearn.linear_model import Lasso, Ridge
from sklearn.metrics import mean_squared_error, r2_score

# Step 1: Load UCI dataset (Wine Quality)
url = "https://archive.ics.uci.edu/ml/machine-learning-databases/wine-quality/winequality-red.csv"
data = pd.read_csv(url, sep=';')

# Step 2: Split features and target
X = data.drop('quality', axis=1)
y = data['quality']

# Step 3: Train-test split
X_train, X_test, y_train, y_test = train_test_split(X, y, test_size=0.2, random_state=42)

# Step 4: Standardize features
scaler = StandardScaler()
X_train_scaled = scaler.fit_transform(X_train)
X_test_scaled = scaler.transform(X_test)
X
# Step 5: Lasso Regression
lasso = Lasso(alpha=0.1)
lasso.fit(X_train_scaled, y_train)
y_pred_lasso = lasso.predict(X_test_scaled)

lasso_mse = mean_squared_error(y_test, y_pred_lasso)
lasso_r2 = r2_score(y_test, y_pred_lasso)
lasso_accuracy = lasso_r2 * 100

print("===== LASSO REGRESSION =====")
print("MSE:", round(lasso_mse, 3))
print("R² Score:", round(lasso_r2, 3))
print("Accuracy (%):", round(lasso_accuracy, 2), "%\n")

# Step 6: Ridge Regression
ridge = Ridge(alpha=1.0)
ridge.fit(X_train_scaled, y_train)
y_pred_ridge = ridge.predict(X_test_scaled)

ridge_mse = mean_squared_error(y_test, y_pred_ridge)
ridge_r2 = r2_score(y_test, y_pred_ridge)
ridge_accuracy = ridge_r2 * 100

print("===== RIDGE REGRESSION =====")
print("MSE:", round(ridge_mse, 3))
print("R² Score:", round(ridge_r2, 3))
print("Accuracy (%):", round(ridge_accuracy, 2), "%")
