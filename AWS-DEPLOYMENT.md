# Relatos de Papel - Arquitectura de 3 Capas en AWS

Esta es la documentación para desplegar la aplicación "Relatos de Papel" en AWS Academy con una arquitectura de 3 capas en alta disponibilidad.

## Arquitectura

```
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
```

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

```bash
# Clonar repositorio
git clone https://github.com/HelloWorldAlex/relatos-de-papel-backend.git
cd relatos-de-papel-backend

# Verificar que todos los Dockerfiles están presentes
ls -la */Dockerfile
ls -la Dockerfile.frontend
```

### 2. Pruebas Locales con Docker Compose

```bash
# Construir y ejecutar todos los servicios
docker-compose up -d

# Verificar que los servicios están corriendo
docker-compose ps

# Ver logs
docker-compose logs -f cloud-gateway

# Probar endpoints
curl http://localhost:8080/api/health
curl http://localhost:8761  # Eureka Dashboard
```

### 3. Preparar AWS Academy

1. Accede a **AWS Academy** (awsacademy.instructure.com)
2. Abre tu cuenta de **AWS Learner Lab**
3. Copia el **AWS_ACCOUNT_ID**
4. Configura AWS CLI:

```bash
# Obtener credenciales temporales de AWS Academy
# (Copiar desde el dashboard de AWS Academy)

aws configure
# Región: us-east-1
# Access Key: [De AWS Academy]
# Secret Key: [De AWS Academy]
```

### 4. Crear Infraestructura en AWS

#### 4.1 Crear VPC

```bash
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
```

#### 4.2 Crear Internet Gateway

```bash
aws ec2 create-internet-gateway
aws ec2 attach-internet-gateway \
  --internet-gateway-id igw-xxxxx \
  --vpc-id vpc-xxxxx
```

#### 4.3 Crear NAT Gateway (para subredes privadas)

```bash
# Asignar Elastic IP
aws ec2 allocate-address --domain vpc

# Crear NAT Gateway
aws ec2 create-nat-gateway \
  --subnet-id subnet-xxxxx-publica \
  --allocation-id eipalloc-xxxxx
```

#### 4.4 Configurar Route Tables

```bash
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
```

#### 4.5 Crear RDS Aurora MySQL

```bash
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
```

#### 4.6 Crear Load Balancer

```bash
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
```

#### 4.7 Crear Auto Scaling Group

```bash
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
```

### 5. Construir y Subir Imágenes a ECR

```bash
# Ejecutar script de despliegue
chmod +x deploy-aws.sh
./deploy-aws.sh
```

O manualmente:

```bash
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
```

### 6. Desplegar en EC2/ECS

Opciones:
1. **ECS (Elastic Container Service)** - Orquestación de contenedores
2. **EKS (Elastic Kubernetes Service)** - Kubernetes
3. **EC2 + Docker Compose** - Manual pero simple

Para esta actividad se recomienda **ECS** o **EC2 con Auto Scaling**.

## Monitoreo

```bash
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
```

## Limpieza (después de terminar)

```bash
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
```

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
