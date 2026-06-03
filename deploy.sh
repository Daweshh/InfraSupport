#!/bin/bash
set -e

echo "=== Déploiement InfraSupport ==="

cd /home/bilel/InfraSupport

if [ -d ".git" ]; then
  echo "[1/5] Git pull..."
  git pull
else
  echo "[1/5] Pas de dépôt Git local, étape git ignorée."
fi

echo "[2/5] Build backend..."
cd /home/bilel/InfraSupport/backend
mvn clean package -DskipTests

echo "[3/5] Restart backend systemd..."
sudo systemctl restart infrasupport

echo "[4/5] Build frontend..."
cd /home/bilel/InfraSupport/frontend
npm install
chmod +x node_modules/.bin/tsc node_modules/.bin/vite
npm run build

echo "[5/5] Déploiement frontend Nginx..."
sudo rm -rf /var/www/html/*
sudo cp -r dist/* /var/www/html/
sudo chmod -R 755 /var/www/html
sudo systemctl restart nginx

echo "=== InfraSupport déployé avec succès ==="
