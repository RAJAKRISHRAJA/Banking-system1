# Student Management System (Java 21, Spring Boot, Azure)

## 1. How it works
Browser -> REST controller -> JPA repository -> database (H2 file, or Azure PostgreSQL)

| Method | URL | Action |
|---|---|---|
| GET | /api/students | list |
| GET | /api/students/{id} | view one |
| POST | /api/students | add |
| PUT | /api/students/{id} | update |
| DELETE | /api/students/{id} | delete |

## 2. Run locally
Install JDK 21, Maven and Azure CLI. Then:

    mvn spring-boot:run

Open http://localhost:8080 and log in as admin / admin123.

## 3. Deploy to Azure App Service
Get an account (students: try Azure for Students). Use a unique app name.
Commands are for bash (Azure Cloud Shell or Git Bash).

    mvn clean package
    az login
    APP=sms-yourname-123
    az group create -n sms-rg -l centralindia
    az appservice plan create -n sms-plan -g sms-rg --sku F1 --is-linux
    az webapp create -n $APP -g sms-rg -p sms-plan --runtime "JAVA:21-java21"
    az webapp config appsettings set -n $APP -g sms-rg --settings APP_PASSWORD='ChangeMe!2026' DB_URL='jdbc:h2:file:/home/data/sms'
    az webapp deploy -n $APP -g sms-rg --src-path target/sms-1.0.0.jar --type jar
    az webapp show -n $APP -g sms-rg --query defaultHostName -o tsv

Logs: `az webapp log tail -n $APP -g sms-rg`

## 4. Optional: Azure PostgreSQL (may cost money)

    DB=sms-db-yourname-123
    az postgres flexible-server create -g sms-rg -n $DB -l centralindia --admin-user smsadmin --admin-password 'Str0ng!Pass2026' --tier Burstable --sku-name Standard_B1ms --public-access 0.0.0.0
    az webapp config appsettings set -n $APP -g sms-rg --settings DB_URL="jdbc:postgresql://$DB.postgres.database.azure.com:5432/postgres?sslmode=require" DB_USER=smsadmin DB_PASS='Str0ng!Pass2026'

## 5. Delete everything when finished

    az group delete -n sms-rg

## 6. Screenshots for your report
Local app, resource group, App Service overview, live website, log stream.
