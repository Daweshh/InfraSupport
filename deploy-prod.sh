#!/bin/bash
set -e

echo "=== Déploiement InfraSupport PROD ==="

cd /home/bilel/InfraSupport

echo "[1/6] Git pull..."
git pull

echo "[2/6] Configuration PROD..."
sed -i 's/port: 8080/port: 8082/g' backend/src/main/resources/application.yml
sed -i 's#/api/auth/login#/auth/login#g' frontend/src/services/authService.ts
sed -i 's#/api/users#/users#g' frontend/src/services/apiService.ts
sed -i 's#/api/tickets#/tickets#g' frontend/src/services/apiService.ts
sed -i 's#/api/dashboard/summary#/dashboard/summary#g' frontend/src/services/apiService.ts

echo "[3/6] Build backend..."
cd backend
mvn clean package -DskipTests

echo "[4/6] Restart backend..."
sudo systemctl restart infrasupport-prod

echo "[5/6] Build frontend..."
cd ../frontend
npm install
VITE_API_BASE_URL=/api npm run build

echo "[6/6] Déploiement Nginx..."
rm -rf /var/www/infrasupport/*
cp -r dist/* /var/www/infrasupport/
sudo systemctl restart nginx

echo "=== InfraSupport PROD déployé ==="
