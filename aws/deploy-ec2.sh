#!/bin/bash
# ==============================================================================
# Script: deploy-ec2.sh
# Purpose: Automated Deployment of Two-Tier Java Application on AWS EC2 (Ubuntu)
# Author: Maheshwari Rajput
# ==============================================================================

set -e

echo ">>> [1/6] Updating Ubuntu System Packages..."
sudo apt-get update -y
sudo apt-get upgrade -y

echo ">>> [2/6] Installing OpenJDK 17 and Git..."
sudo apt-get install -y openjdk-17-jdk git curl

echo ">>> [3/6] Installing MySQL Server (or connect to AWS RDS)..."
sudo apt-get install -y mysql-server

# Secure MySQL and setup database & credentials
sudo systemctl start mysql
sudo systemctl enable mysql

sudo mysql -e "CREATE DATABASE IF NOT EXISTS twotierdb;"
sudo mysql -e "CREATE USER IF NOT EXISTS 'springuser'@'localhost' IDENTIFIED BY 'springpassword';"
sudo mysql -e "GRANT ALL PRIVILEGES ON twotierdb.* TO 'springuser'@'localhost';"
sudo mysql -e "FLUSH PRIVILEGES;"

echo ">>> [4/6] Installing Maven..."
sudo apt-get install -y maven

echo ">>> [5/6] Building Spring Boot Application..."
mvn clean package -DskipTests

echo ">>> [6/6] Configuring and Starting Systemd Service..."
sudo cp aws/twotier-app.service /etc/systemd/system/
sudo systemctl daemon-reload
sudo systemctl enable twotier-app.service
sudo systemctl restart twotier-app.service

echo "=================================================================="
echo " Deployment Complete!"
echo " Service Status: sudo systemctl status twotier-app"
echo " Live Health Check: curl http://localhost:8080/api/v1/health"
echo "=================================================================="
