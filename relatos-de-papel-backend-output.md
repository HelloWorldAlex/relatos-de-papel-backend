# 📁 PROJECT EXPORT FOR LLMs

## 📊 Project Information

- **Project Name**: `relatos-de-papel-backend`
- **Generated On**: 2026-06-02 01:46:49 (America/Bogota / GMT-05:00)
- **Total Files Processed**: 10
- **Export Tool**: Easy Whole Project to Single Text File for LLMs v1.1.0
- **Tool Author**: Jota / José Guilherme Pandolfi

### ⚙️ Export Configuration

| Setting | Value |
|---------|-------|
| Language | `en` |
| Max File Size | `1 MB` |
| Include Hidden Files | `false` |
| Output Format | `both` |

## 🌳 Project Structure

```
├── 📁 cloud-gateway/
│   └── 📄 Dockerfile (299 B)
├── 📁 eureka-server/
│   └── 📄 Dockerfile (305 B)
├── 📁 ms-books-catalogue/
│   └── 📄 Dockerfile (310 B)
├── 📁 ms-books-payments/
│   └── 📄 Dockerfile (307 B)
├── 📄 AWS-DEPLOYMENT.md (13.28 KB)
├── 📄 deploy-aws.sh (2.15 KB)
├── 📄 docker-compose.yml (1.96 KB)
├── 📄 Dockerfile (538 B)
├── 📄 Dockerfile.frontend (302 B)
└── 📄 nginx.conf (1.9 KB)
```

## 📑 Table of Contents

**Project Files:**

- [📄 AWS-DEPLOYMENT.md](#📄-aws-deployment-md)
- [📄 deploy-aws.sh](#📄-deploy-aws-sh)
- [📄 docker-compose.yml](#📄-docker-compose-yml)
- [📄 nginx.conf](#📄-nginx-conf)

---

## 📈 Project Statistics

| Metric | Count |
|--------|-------|
| Total Files | 10 |
| Total Directories | 4 |
| Text Files | 4 |
| Binary Files | 6 |
| Total Size | 21.3 KB |

### 📄 File Types Distribution

| Extension | Count |
|-----------|-------|
| `no extension` | 5 |
| `.md` | 1 |
| `.sh` | 1 |
| `.yml` | 1 |
| `.frontend` | 1 |
| `.conf` | 1 |

## 💻 File Code Contents

## 🚫 Binary/Excluded Files

The following files were not included in the text content:

- `cloud-gateway/Dockerfile`

## 🚫 Binary/Excluded Files

The following files were not included in the text content:

- `eureka-server/Dockerfile`

## 🚫 Binary/Excluded Files

The following files were not included in the text content:

- `ms-books-catalogue/Dockerfile`

## 🚫 Binary/Excluded Files

The following files were not included in the text content:

- `ms-books-payments/Dockerfile`

### <a id="📄-aws-deployment-md"></a>📄 `AWS-DEPLOYMENT.md`

**File Info:**
- **Size**: 13.28 KB
- **Extension**: `.md`
- **Language**: `text`
- **Location**: `AWS-DEPLOYMENT.md`
- **Relative Path**: `root`
- **Created**: 2026-06-02 01:46:47 (America/Bogota / GMT-05:00)
- **Modified**: 2026-06-02 01:46:49 (America/Bogota / GMT-05:00)
- **MD5**: `f3262d121c92794411d94daf185c9b6a`
- **SHA256**: `09f41502a31caa181704979711310d4f28969532c5261efa37cea1cf167e666a`
- **Encoding**: UTF-8

**File code content:**

````markdown
# Relatos de Papel - Arquitectura de 3 Capas en AWS

Esta es la documentación para desplegar la aplicación "Relatos de Papel" en AWS Academy con una arquitectura de 3 capas en alta disponibilidad.

## Arquitectura

~~~~
┌─────────────────────────────────────────────────────────────────┐
│                        AWS Cloud                                 │
├─────────────────────────────────────────────────────────────────┤
│                                                                   │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │  CAPA 1 - PÚBLICA (Internet Gateway)                    │   │
│  │  ┌─────────────────────────────────────────────────┐    │   │
│  │  │  Application Load Balancer (ALB)                │    │   │
│  │  │  Puerto 80, 443                                │    │   │
│  │  └─────────────────────────────────────────────────┘    │   │
│  └─────────────────────────────────────────────────────────┘   │
│                           ↓                                       │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │  CAPA 2 - PRIVADA (Auto Scaling Group)                 │   │
│  │  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  │   │
│  │  │   EC2 / App  │  │   EC2 / App  │  │   EC2 / App  │  │   │
│  │  │              │  │              │  │              │  │   │
│  │  │ Frontend +   │  │ Frontend +   │  │ Frontend +   │  │   │
│  │  │ Backend      │  │ Backend      │  │ Backend      │  │   │
│  │  │ (Docker)     │  │ (Docker)     │  │ (Docker)     │  │   │
│  │  └──────────────┘  └──────────────┘  └──────────────┘  │   │
│  └─────────────────────────────────────────────────────────┘   │
│                           ↓                                       │
│  ┌─────────────────────────────────────────────────────────┐   │
│  │  CAPA 3 - PRIVADA (Base de Datos)                      │   │
│  │  ┌──────────────────────────────────────────────────┐   │   │
│  │  │  RDS Aurora MySQL (Multi-AZ)                    │   │   │
│  │  │  - Primary Instance (AZ-1)                      │   │   │
│  │  │  - Replica Instance (AZ-2)                      │   │   │
│  │  └──────────────────────────────────────────────────┘   │   │
│  └─────────────────────────────────────────────────────────┘   │
│                                                                   │
└─────────────────────────────────────────────────────────────────┘
~~~~

## Componentes

### Backend (Java - Microservicios)
- **Eureka Server**: Servicio de descubrimiento (Puerto 8761)
- **Cloud Gateway**: API Gateway para routing (Puerto 8080)
- **MS-Books-Catalogue**: Microservicio de catálogo (Puerto 8081)
- **MS-Books-Payments**: Microservicio de pagos (Puerto 8082)

### Frontend (React)
- Aplicación SPA en Nginx (Puerto 80)
- Proxy de API a través del Gateway

### Base de Datos
- RDS Aurora MySQL en Multi-AZ (Alta Disponibilidad)

## Requisitos Previos

1. **AWS Academy Account** (con créditos disponibles)
2. **Docker** instalado localmente
3. **AWS CLI** configurado
4. **Git**

## Pasos de Despliegue

### 1. Preparación Local

~~~~bash
# Clonar repositorio
git clone https://github.com/HelloWorldAlex/relatos-de-papel-backend.git
cd relatos-de-papel-backend

# Verificar que todos los Dockerfiles están presentes
ls -la */Dockerfile
ls -la Dockerfile.frontend
~~~~

### 2. Pruebas Locales con Docker Compose

~~~~bash
# Construir y ejecutar todos los servicios
docker-compose up -d

# Verificar que los servicios están corriendo
docker-compose ps

# Ver logs
docker-compose logs -f cloud-gateway

# Probar endpoints
curl http://localhost:8080/api/health
curl http://localhost:8761  # Eureka Dashboard
~~~~

### 3. Preparar AWS Academy

1. Accede a **AWS Academy** (awsacademy.instructure.com)
2. Abre tu cuenta de **AWS Learner Lab**
3. Copia el **AWS_ACCOUNT_ID**
4. Configura AWS CLI:

~~~~bash
# Obtener credenciales temporales de AWS Academy
# (Copiar desde el dashboard de AWS Academy)

aws configure
# Región: us-east-1
# Access Key: [De AWS Academy]
# Secret Key: [De AWS Academy]
~~~~

### 4. Crear Infraestructura en AWS

#### 4.1 Crear VPC

~~~~bash
# Crear VPC
aws ec2 create-vpc --cidr-block 10.0.0.0/16 --region us-east-1

# Crear Subredes Públicas
aws ec2 create-subnet \
  --vpc-id vpc-xxxxx \
  --cidr-block 10.0.1.0/24 \
  --availability-zone us-east-1a

aws ec2 create-subnet \
  --vpc-id vpc-xxxxx \
  --cidr-block 10.0.2.0/24 \
  --availability-zone us-east-1b

# Crear Subredes Privadas
aws ec2 create-subnet \
  --vpc-id vpc-xxxxx \
  --cidr-block 10.0.11.0/24 \
  --availability-zone us-east-1a

aws ec2 create-subnet \
  --vpc-id vpc-xxxxx \
  --cidr-block 10.0.12.0/24 \
  --availability-zone us-east-1b
~~~~

#### 4.2 Crear Internet Gateway

~~~~bash
aws ec2 create-internet-gateway
aws ec2 attach-internet-gateway \
  --internet-gateway-id igw-xxxxx \
  --vpc-id vpc-xxxxx
~~~~

#### 4.3 Crear NAT Gateway (para subredes privadas)

~~~~bash
# Asignar Elastic IP
aws ec2 allocate-address --domain vpc

# Crear NAT Gateway
aws ec2 create-nat-gateway \
  --subnet-id subnet-xxxxx-publica \
  --allocation-id eipalloc-xxxxx
~~~~

#### 4.4 Configurar Route Tables

~~~~bash
# Route Table Pública
aws ec2 create-route-table --vpc-id vpc-xxxxx
aws ec2 create-route \
  --route-table-id rtb-xxxxx \
  --destination-cidr-block 0.0.0.0/0 \
  --gateway-id igw-xxxxx

# Route Table Privada
aws ec2 create-route-table --vpc-id vpc-xxxxx
aws ec2 create-route \
  --route-table-id rtb-xxxxx \
  --destination-cidr-block 0.0.0.0/0 \
  --nat-gateway-id natgw-xxxxx
~~~~

#### 4.5 Crear RDS Aurora MySQL

~~~~bash
aws rds create-db-cluster \
  --db-cluster-identifier relatos-db-cluster \
  --engine aurora-mysql \
  --engine-version 8.0.mysql8.0.23 \
  --master-username admin \
  --master-user-password TuContraseñaSegura123! \
  --database-name relatos_db \
  --db-subnet-group-name default \
  --vpc-security-group-ids sg-xxxxx \
  --backup-retention-period 7 \
  --storage-encrypted

# Crear instancias
aws rds create-db-instance \
  --db-instance-identifier relatos-db-1 \
  --db-instance-class db.t3.small \
  --engine aurora-mysql \
  --db-cluster-identifier relatos-db-cluster

aws rds create-db-instance \
  --db-instance-identifier relatos-db-2 \
  --db-instance-class db.t3.small \
  --engine aurora-mysql \
  --db-cluster-identifier relatos-db-cluster
~~~~

#### 4.6 Crear Load Balancer

~~~~bash
# Crear Target Group
aws elbv2 create-target-group \
  --name relatos-tg \
  --protocol HTTP \
  --port 80 \
  --vpc-id vpc-xxxxx \
  --health-check-path /health

# Crear ALB
aws elbv2 create-load-balancer \
  --name relatos-alb \
  --subnets subnet-xxxxx subnet-xxxxx \
  --security-groups sg-xxxxx \
  --scheme internet-facing

# Crear Listener
aws elbv2 create-listener \
  --load-balancer-arn arn:aws:elasticloadbalancing:... \
  --protocol HTTP \
  --port 80 \
  --default-actions Type=forward,TargetGroupArn=arn:aws:elasticloadbalancing:...
~~~~

#### 4.7 Crear Auto Scaling Group

~~~~bash
# Crear Launch Template
aws ec2 create-launch-template \
  --launch-template-name relatos-template \
  --version-description "Relatos de Papel v1" \
  --launch-template-data '{
    "ImageId": "ami-0c55b159cbfafe1f0",
    "InstanceType": "t3.medium",
    "KeyName": "your-key-pair",
    "SecurityGroupIds": ["sg-xxxxx"],
    "UserData": "IyEvYmluL2Jhc2gKY2QgL2hvbWUvZWMyLXVzZXIKZG9ja2VyIHB1bGwgJHtFQ1JfUkVHSVNUUll9L3JlbGF0b3MtZnJvbnRlbmQ6bGF0ZXN0CmRvY2tlciBwdWxsICR7RUNSX1JFR0lTVFJZfS9jbG91ZC1nYXRld2F5OmxhdGVzdAo="
  }'

# Crear Auto Scaling Group
aws autoscaling create-auto-scaling-group \
  --auto-scaling-group-name relatos-asg \
  --launch-template LaunchTemplateName=relatos-template,Version=$Latest \
  --min-size 2 \
  --max-size 6 \
  --desired-capacity 3 \
  --vpc-zone-identifier "subnet-xxxxx,subnet-xxxxx" \
  --target-group-arns arn:aws:elasticloadbalancing:...

# Crear Scaling Policy
aws autoscaling put-scaling-policy \
  --auto-scaling-group-name relatos-asg \
  --policy-name scale-up \
  --policy-type TargetTrackingScaling \
  --target-tracking-configuration '{
    "TargetValue": 70.0,
    "PredefinedMetricSpecification": {
      "PredefinedMetricType": "ASGAverageCPUUtilization"
    }
  }'
~~~~

### 5. Construir y Subir Imágenes a ECR

~~~~bash
# Ejecutar script de despliegue
chmod +x deploy-aws.sh
./deploy-aws.sh
~~~~

O manualmente:

~~~~bash
# Login a ECR
aws ecr get-login-password --region us-east-1 | \
  docker login --username AWS --password-stdin ${AWS_ACCOUNT_ID}.dkr.ecr.us-east-1.amazonaws.com

# Construir imágenes
docker build -t relatos-backend:latest -f eureka-server/Dockerfile .
docker build -t relatos-frontend:latest -f Dockerfile.frontend ../relatos-de-papel-frontend

# Etiquetar
docker tag relatos-backend:latest ${AWS_ACCOUNT_ID}.dkr.ecr.us-east-1.amazonaws.com/relatos-backend:latest
docker tag relatos-frontend:latest ${AWS_ACCOUNT_ID}.dkr.ecr.us-east-1.amazonaws.com/relatos-frontend:latest

# Subir a ECR
docker push ${AWS_ACCOUNT_ID}.dkr.ecr.us-east-1.amazonaws.com/relatos-backend:latest
docker push ${AWS_ACCOUNT_ID}.dkr.ecr.us-east-1.amazonaws.com/relatos-frontend:latest
~~~~

### 6. Desplegar en EC2/ECS

Opciones:
1. **ECS (Elastic Container Service)** - Orquestación de contenedores
2. **EKS (Elastic Kubernetes Service)** - Kubernetes
3. **EC2 + Docker Compose** - Manual pero simple

Para esta actividad se recomienda **ECS** o **EC2 con Auto Scaling**.

## Monitoreo

~~~~bash
# Ver estado de instancias
aws ec2 describe-instances --filters "Name=tag:Name,Values=relatos*"

# Ver logs de ALB
aws logs tail /aws/elasticloadbalancing/app/relatos-alb --follow

# Ver métricas de RDS
aws cloudwatch get-metric-statistics \
  --namespace AWS/RDS \
  --metric-name CPUUtilization \
  --dimensions Name=DBClusterIdentifier,Value=relatos-db-cluster \
  --start-time 2024-01-01T00:00:00Z \
  --end-time 2024-01-02T00:00:00Z \
  --period 3600 \
  --statistics Average
~~~~

## Limpieza (después de terminar)

~~~~bash
# Eliminar Auto Scaling Group
aws autoscaling delete-auto-scaling-group \
  --auto-scaling-group-name relatos-asg \
  --force-delete

# Eliminar Load Balancer
aws elbv2 delete-load-balancer --load-balancer-arn arn:aws:...

# Eliminar RDS Cluster
aws rds delete-db-cluster \
  --db-cluster-identifier relatos-db-cluster \
  --skip-final-snapshot

# Eliminar VPC
aws ec2 delete-vpc --vpc-id vpc-xxxxx
~~~~

## Archivos de Referencia

- [Arquitectura del Profesor](https://github.com/santos-pardos/Hands-On-Lab-in-AWS/blob/main/Projects/3_Tier_Architecture/3_Tier_Architecture.png)
- [Videos de Ayuda](https://awsacademy.instructure.com/courses/160359/modules/items/15684121)

## Notas Importantes

⚠️ **AWS Academy tiene un tiempo limitado de uso**. Asegúrate de:
1. Eliminar recursos cuando no los uses
2. Monitorear gastos
3. Usar instancias pequeñas (t3.small/medium)
4. Apagar recursos por la noche

## Troubleshooting

### El ALB no recibe tráfico
- Verificar Security Groups (permitir puerto 80)
- Verificar Target Group health checks
- Ver logs de ASG

### Las instancias no inician
- Verificar IAM roles
- Ver User Data logs en `/var/log/cloud-init-output.log`
- Verificar subredes privadas tienen acceso a Internet a través de NAT

### RDS no conecta
- Verificar Security Group de RDS
- Verificar credenciales
- Verificar subnet group

## Referencias

- [AWS VPC Documentation](https://docs.aws.amazon.com/vpc/)
- [ALB Documentation](https://docs.aws.amazon.com/elasticloadbalancing/)
- [RDS Aurora Documentation](https://docs.aws.amazon.com/AmazonRDS/)
- [Auto Scaling Documentation](https://docs.aws.amazon.com/autoscaling/)

````

---

### <a id="📄-deploy-aws-sh"></a>📄 `deploy-aws.sh`

**File Info:**
- **Size**: 2.15 KB
- **Extension**: `.sh`
- **Language**: `bash`
- **Location**: `deploy-aws.sh`
- **Relative Path**: `root`
- **Created**: 2026-06-02 01:46:21 (America/Bogota / GMT-05:00)
- **Modified**: 2026-06-02 01:46:39 (America/Bogota / GMT-05:00)
- **MD5**: `94326b712370fccca64ddb561ac67c50`
- **SHA256**: `d968d258507766df38831a3ef516e401d1f6062e937ac44ea5bd1f8f663c5cbb`
- **Encoding**: ASCII

**File code content:**

```bash
#!/bin/bash

# Deploy script for Relatos de Papel on AWS
# This script builds and pushes Docker images to ECR

set -e

# Variables
AWS_REGION="us-east-1"
AWS_ACCOUNT_ID="${AWS_ACCOUNT_ID}"
ECR_REGISTRY="${AWS_ACCOUNT_ID}.dkr.ecr.${AWS_REGION}.amazonaws.com"
IMAGE_TAG="latest"

# Services to build
SERVICES=(
    "eureka-server"
    "cloud-gateway"
    "ms-books-catalogue"
    "ms-books-payments"
)

echo "======================================"
echo "Relatos de Papel - AWS Deployment"
echo "======================================"
echo "Region: $AWS_REGION"
echo "Registry: $ECR_REGISTRY"
echo ""

# Login to ECR
echo "1. Logging in to ECR..."
aws ecr get-login-password --region $AWS_REGION | docker login --username AWS --password-stdin $ECR_REGISTRY

# Build and push each service
for SERVICE in "${SERVICES[@]}"; do
    REPOSITORY="${SERVICE}"
    IMAGE_URI="${ECR_REGISTRY}/${REPOSITORY}:${IMAGE_TAG}"
    
    echo ""
    echo "2. Building $SERVICE..."
    docker build -t $IMAGE_URI -f ./$SERVICE/Dockerfile .
    
    echo "3. Creating ECR repository if it doesn't exist..."
    aws ecr create-repository \
        --repository-name $REPOSITORY \
        --region $AWS_REGION 2>/dev/null || true
    
    echo "4. Pushing $SERVICE to ECR..."
    docker push $IMAGE_URI
    
    echo "✓ $SERVICE pushed successfully"
done

# Build and push frontend
echo ""
echo "5. Building Frontend..."
FRONTEND_IMAGE_URI="${ECR_REGISTRY}/relatos-frontend:${IMAGE_TAG}"
docker build -t $FRONTEND_IMAGE_URI -f Dockerfile.frontend -C ../relatos-de-papel-frontend .

echo "6. Creating ECR repository for frontend..."
aws ecr create-repository \
    --repository-name relatos-frontend \
    --region $AWS_REGION 2>/dev/null || true

echo "7. Pushing Frontend to ECR..."
docker push $FRONTEND_IMAGE_URI

echo ""
echo "======================================"
echo "All images pushed successfully!"
echo "======================================"
echo ""
echo "Next steps:"
echo "1. Create VPC with public and private subnets"
echo "2. Create ALB in public subnet"
echo "3. Create ASG with EC2 instances in private subnet"
echo "4. Configure RDS in private subnet"
echo "5. Deploy services using ECS/EKS or EC2"

```

---

### <a id="📄-docker-compose-yml"></a>📄 `docker-compose.yml`

**File Info:**
- **Size**: 1.96 KB
- **Extension**: `.yml`
- **Language**: `yaml`
- **Location**: `docker-compose.yml`
- **Relative Path**: `root`
- **Created**: 2026-06-02 01:45:48 (America/Bogota / GMT-05:00)
- **Modified**: 2026-06-02 01:46:00 (America/Bogota / GMT-05:00)
- **MD5**: `4c3b40c549890aef1c48975409335686`
- **SHA256**: `bd6cb133061dd4baa1ba783b872e8700420af977ab66929a177c86d2edddcf91`
- **Encoding**: ASCII

**File code content:**

```yaml
version: '3.8'

services:
  # Eureka Discovery Service
  eureka-server:
    build:
      context: ./eureka-server
      dockerfile: Dockerfile
    ports:
      - "8761:8761"
    environment:
      - SPRING_PROFILES_ACTIVE=docker
    networks:
      - backend-network

  # Cloud Gateway (API Gateway)
  cloud-gateway:
    build:
      context: ./cloud-gateway
      dockerfile: Dockerfile
    ports:
      - "8080:8080"
    environment:
      - EUREKA_CLIENT_SERVICEURL_DEFAULTZONE=http://eureka-server:8761/eureka/
      - SPRING_PROFILES_ACTIVE=docker
    depends_on:
      - eureka-server
    networks:
      - backend-network

  # Books Catalogue Microservice
  ms-books-catalogue:
    build:
      context: ./ms-books-catalogue
      dockerfile: Dockerfile
    ports:
      - "8081:8081"
    environment:
      - EUREKA_CLIENT_SERVICEURL_DEFAULTZONE=http://eureka-server:8761/eureka/
      - SPRING_PROFILES_ACTIVE=docker
      - SERVER_PORT=8081
    depends_on:
      - eureka-server
    networks:
      - backend-network

  # Books Payments Microservice
  ms-books-payments:
    build:
      context: ./ms-books-payments
      dockerfile: Dockerfile
    ports:
      - "8082:8082"
    environment:
      - EUREKA_CLIENT_SERVICEURL_DEFAULTZONE=http://eureka-server:8761/eureka/
      - SPRING_PROFILES_ACTIVE=docker
      - SERVER_PORT=8082
    depends_on:
      - eureka-server
    networks:
      - backend-network

  # Frontend (React + Nginx)
  frontend:
    build:
      context: ../relatos-de-papel-frontend
      dockerfile: Dockerfile
    ports:
      - "80:80"
    depends_on:
      - cloud-gateway
    networks:
      - backend-network

  # MySQL Database (optional for local testing)
  mysql:
    image: mysql:8.0
    ports:
      - "3306:3306"
    environment:
      - MYSQL_ROOT_PASSWORD=root
      - MYSQL_DATABASE=relatos_db
    volumes:
      - mysql_data:/var/lib/mysql
    networks:
      - backend-network

networks:
  backend-network:
    driver: bridge

volumes:
  mysql_data:

```

---

### <a id="📄-nginx-conf"></a>📄 `nginx.conf`

**File Info:**
- **Size**: 1.9 KB
- **Extension**: `.conf`
- **Language**: `text`
- **Location**: `nginx.conf`
- **Relative Path**: `root`
- **Created**: 2026-06-02 01:45:54 (America/Bogota / GMT-05:00)
- **Modified**: 2026-06-02 01:46:00 (America/Bogota / GMT-05:00)
- **MD5**: `c123592777258a4a7197781df9d8bfd9`
- **SHA256**: `34465f81f0f639be76c2889fe5ba2ce16438797107f87640067db19d83a5ed96`
- **Encoding**: ASCII

**File code content:**

```text
user nginx;
worker_processes auto;
error_log /var/log/nginx/error.log warn;
pid /var/run/nginx.pid;

events {
    worker_connections 1024;
}

http {
    include /etc/nginx/mime.types;
    default_type application/octet-stream;

    log_format main '$remote_addr - $remote_user [$time_local] "$request" '
                    '$status $body_bytes_sent "$http_referer" '
                    '"$http_user_agent" "$http_x_forwarded_for"';

    access_log /var/log/nginx/access.log main;

    sendfile on;
    tcp_nopush on;
    tcp_nodelay on;
    keepalive_timeout 65;
    types_hash_max_size 2048;
    client_max_body_size 20M;

    gzip on;
    gzip_vary on;
    gzip_proxied any;
    gzip_comp_level 6;
    gzip_types text/plain text/css text/xml text/javascript application/json application/javascript application/xml+rss;

    server {
        listen 80;
        server_name _;
        root /usr/share/nginx/html;

        # SPA routing
        location / {
            try_files $uri $uri/ /index.html;
        }

        # Proxy API calls to backend
        location /api/ {
            proxy_pass http://cloud-gateway:8080/;
            proxy_http_version 1.1;
            proxy_set_header Upgrade $http_upgrade;
            proxy_set_header Connection 'upgrade';
            proxy_set_header Host $host;
            proxy_cache_bypass $http_upgrade;
            proxy_set_header X-Real-IP $remote_addr;
            proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
            proxy_set_header X-Forwarded-Proto $scheme;
        }

        # Cache static files
        location ~* \.(js|css|png|jpg|jpeg|gif|ico|svg|woff|woff2|ttf|eot)$ {
            expires 1y;
            add_header Cache-Control "public, immutable";
        }

        # Health check endpoint for ALB
        location /health {
            access_log off;
            return 200 "healthy\n";
            add_header Content-Type text/plain;
        }
    }
}

```

---

## 🚫 Binary/Excluded Files

The following files were not included in the text content:

- `Dockerfile`
- `Dockerfile.frontend`

