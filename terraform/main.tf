# AWS Terraform configurations as example of Infrastructure as Code
provider "aws" {
  region = "us-east-1"
}

# RDS Subnet Group and Instance
resource "aws_db_instance" "franchise_db" {
  allocated_storage    = 20
  engine               = "mysql"
  engine_version       = "8.0"
  instance_class       = "db.t3.micro"
  db_name              = "franchisedb"
  username             = "root"
  password             = "root1234"
  parameter_group_name = "default.mysql8.0"
  skip_final_snapshot  = true
  publicly_accessible  = true
}

# ECS Cluster for Application
resource "aws_ecs_cluster" "franchise_cluster" {
  name = "franchise-api-cluster"
}

# This file is illustrative for the Point 6 requirement.
# In a real environment, you'd add task definitions, VPC configurations, IAM Roles, and API Gateways/Load Balancers.
