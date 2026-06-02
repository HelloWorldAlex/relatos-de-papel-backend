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
