# HamaERP make script for local - Makefile
# Usage: make <target> [args]
# 로컬 빌드를 make 로 처리하기 위한 스크립트입니다
# author : 임지훈

# Load environment variables from root .env file
include ../.env
export

.PHONY: help build test clean run docker-build docker-push up down local-up local-down \
        logs health infra clean-all external-up external-down external-info external-status \
        swarm-init swarm-build swarm-up swarm-down swarm-scale swarm-logs swarm-status swarm-clean \
        n8n-local-up n8n-local-down n8n-prod-up n8n-prod-down n8n-logs n8n-status

# Default target
help:
	@echo "$(PROJECT_NAME) make script for local - Makefile:"
	@echo "로컬 빌드를 make 로 처리하기 위한 스크립트입니다"
	@echo "author : 임지훈"
	@echo "Project: $(PROJECT_NAME)"
	@echo "Available Commands:"
	@echo ""
	@echo "Build Operations:"
	@echo "  make build                           - Build the application"
	@echo "  make test                            - Run all tests"
	@echo "  make clean                           - Clean build everything"
	@echo "  make run                             - Run locally with Spring Boot"
	@echo ""
	@echo "Docker Operations:"
	@echo "  make docker-build                    - Build Docker image locally"
	@echo "  make docker-push                     - Build and push to ECR"
	@echo "  make up                              - Start production stack (nginx + api)"
	@echo "  make down                            - Stop production stack"
	@echo "  make local-up                        - Start local development stack (api + mysql + redis)"
	@echo "  make local-down                      - Stop local development stack"
	@echo "  make external-up                     - Start services for external access (other developers)"
	@echo "  make external-down                   - Stop external access services"
	@echo ""
	@echo "Development Utilities:"
	@echo "  make logs [service=name]            - View service logs (default: all)"
	@echo "  make health                         - Check service health"
	@echo "  make infra                          - Start infrastructure only (mysql + redis)"
	@echo "  make clean-all                      - Full cleanup and restart"
	@echo "  make external-info                  - Show external access connection info"
	@echo "  make external-status                - Check external services status"
	@echo ""
	@echo "Docker Swarm Operations:"
	@echo "  make swarm-init                     - Initialize Docker Swarm mode"
	@echo "  make swarm-build                    - Build image for Swarm deployment"
	@echo "  make swarm-up                       - Deploy stack to Swarm (3 replicas)"
	@echo "  make swarm-down                     - Remove stack from Swarm"
	@echo "  make swarm-scale [replicas=N]       - Scale app service (default: 5)"
	@echo "  make swarm-logs [service=name]      - View Swarm service logs"
	@echo "  make swarm-status                   - Show stack and service status"
	@echo "  make swarm-clean                    - Full Swarm cleanup and redeploy"
	@echo ""
	@echo "n8n Workflow Automation:"
	@echo "  make n8n-local-up                   - Start n8n locally (http://localhost:5678)"
	@echo "  make n8n-local-down                 - Stop local n8n"
	@echo "  make n8n-prod-up                    - Start n8n production with SSL"
	@echo "  make n8n-prod-down                  - Stop production n8n"
	@echo "  make n8n-logs                       - View n8n service logs"
	@echo "  make n8n-status                     - Check n8n service status"

# Build operations
build:
	@echo "Building application..."
	cd .. && ./gradlew build -x test

test:
	@echo "Running tests..."
	cd .. && ./gradlew test

clean:
	@echo "Clean building application..."
	cd .. && ./gradlew clean build -x test

run:
	@echo "Running application locally..."
	cd .. && ./gradlew bootRun -x test

# Docker operations
docker-build:
	@echo "Building Docker image locally..."
	cd .. && ./gradlew jibDockerBuild -x test

docker-push:
	@echo "Building and pushing Docker image to ECR..."
	cd .. && ./gradlew jib -x test

up:
	@echo "Starting production stack..."
	cd .. && ./gradlew build -x test
	docker-compose --env-file ../.env -p $(PROJECT_NAME) -f $(LOCAL_COMPOSE_FILE) up -d

down:
	@echo "Stopping production stack..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME) -f $(LOCAL_COMPOSE_FILE) down

local-up:
	@echo "Starting local development stack..."
	cd .. && ./gradlew build -x test
	docker-compose --env-file ../.env -p $(PROJECT_NAME) -f $(LOCAL_COMPOSE_FILE) up -d --build

local-down:
	@echo "Stopping local development stack..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME) -f $(LOCAL_COMPOSE_FILE) down

# Development utilities
logs:
ifdef service
	@echo "Showing logs for $(service)..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME) -f $(LOCAL_COMPOSE_FILE) logs -f $(service)
else
	@echo "Showing all service logs..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME) -f $(LOCAL_COMPOSE_FILE) logs -f
endif

health:
	@echo "Checking service health..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME) -f $(LOCAL_COMPOSE_FILE) ps
	@echo ""
	@echo "Service endpoints:"
	@curl -s $(HEALTH_ENDPOINT) | jq '.' || echo "$(PROJECT_NAME)-api: DOWN or not accessible"

infra:
	@echo "Starting infrastructure services only..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME) -f $(LOCAL_COMPOSE_FILE) up -d $(MYSQL_SERVICE) $(REDIS_SERVICE)
	@echo "Infrastructure ready for local development"

clean-all:
	@echo "Full cleanup and restart..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME) -f $(LOCAL_COMPOSE_FILE) down
	docker-compose --env-file ../.env -p $(PROJECT_NAME) -f $(LOCAL_COMPOSE_FILE) down
	cd .. && ./gradlew clean build -x test
	docker-compose --env-file ../.env -p $(PROJECT_NAME) -f $(LOCAL_COMPOSE_FILE) up -d --build

# External access operations for other developers
external-up:
	@echo "Starting services for external access..."
	@echo "Building application..."
	cd .. && ./gradlew build -x test
	@echo "Starting external Docker stack..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME)-external -f $(EXTERNAL_COMPOSE_FILE) up -d --build
	@echo ""
	@echo "External access enabled! Share this information with other developers:"
	$(MAKE) external-info

external-down:
	@echo "Stopping external access services..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME)-external -f $(EXTERNAL_COMPOSE_FILE) down
	@echo "External access disabled."

external-info:
	@echo "=========================================="
	@echo "  EXTERNAL ACCESS INFORMATION"
	@echo "=========================================="
	@echo "Local IP Address: $(shell hostname -I | awk '{print $$1}')"
	@echo ""
	@echo "Service Endpoints:"
	@echo "  • SSE API: http://$(shell hostname -I | awk '{print $$1}'):$(API_PORT)/api/v1/sse/global"
	@echo "  • Health Check: http://$(shell hostname -I | awk '{print $$1}'):$(API_PORT)/actuator/health"
	@echo "  • Swagger UI: http://$(shell hostname -I | awk '{print $$1}'):$(API_PORT)/swagger-ui.html"
	@echo ""
	@echo "Database Access (if needed):"
	@echo "  • MySQL: $(shell hostname -I | awk '{print $$1}'):$(MYSQL_PORT)"
	@echo "  • Redis: $(shell hostname -I | awk '{print $$1}'):$(REDIS_PORT)"
	@echo ""
	@echo "Example SSE Connection (JavaScript):"
	@echo "  const eventSource = new EventSource('http://$(shell hostname -I | awk '{print $$1}'):$(API_PORT)/api/v1/sse/global');"
	@echo "  eventSource.onmessage = (event) => console.log(JSON.parse(event.data));"
	@echo ""
	@echo "Example curl command:"
	@echo "  curl -N http://$(shell hostname -I | awk '{print $$1}'):$(API_PORT)/api/v1/sse/global"
	@echo "=========================================="

external-status:
	@echo "External Services Status:"
	docker-compose --env-file ../.env -p $(PROJECT_NAME)-external -f $(EXTERNAL_COMPOSE_FILE) ps
	@echo ""
	@echo "Testing API connectivity..."
	@curl -s --max-time 5 http://$(shell hostname -I | awk '{print $$1}'):$(API_PORT)/actuator/health | jq '.' || echo "API: Not accessible or down"

# Docker Swarm operations
swarm-init:
	@echo "Initializing Docker Swarm..."
	docker swarm init || echo "Swarm already initialized"

swarm-build:
	@echo "Building Docker image for Swarm deployment..."
	cd .. && ./gradlew clean build -x test
	cd .. && ./gradlew jibDockerBuild -x test
	@echo "Image $(APP_IMAGE_NAME):latest built successfully"

swarm-up:
	@echo "Deploying stack to Docker Swarm... (Foreground just in case)"
	docker stack deploy -c $(SWARM_COMPOSE_FILE) $(STACK_NAME) --detach=false
	@echo "Stack deployed with $(DEFAULT_REPLICAS) $(SPRING_SERVICE) replicas"
	@echo "Services will be available at:"
	@echo "  - API: http://localhost:$(API_PORT)"
	@echo "  - MySQL: localhost:$(MYSQL_PORT)"
	@echo "  - Redis: localhost:$(REDIS_PORT)"

swarm-down:
	@echo "Removing stack from Docker Swarm..."
	docker stack rm $(STACK_NAME)
	@echo "Waiting for services to stop..."
	sleep 10

swarm-scale:
ifdef replicas
	@echo "Scaling $(SPRING_SERVICE) to $(replicas) replicas..."
	docker service scale $(STACK_NAME)_$(SPRING_SERVICE)=$(replicas)
else
	@echo "Scaling $(SPRING_SERVICE) to $(SCALE_REPLICAS) replicas..."
	docker service scale $(STACK_NAME)_$(SPRING_SERVICE)=$(SCALE_REPLICAS)
endif
	@echo "Scaling completed"

swarm-logs:
ifdef service
	@echo "Showing logs for $(service) service..."
	docker service logs -f $(STACK_NAME)_$(service)
else
	@echo "Showing all stack service logs..."
	docker service logs -f $(STACK_NAME)_$(SPRING_SERVICE)
endif

swarm-status:
	@echo "Docker Swarm Stack Status:"
	docker stack ls
	@echo ""
	@echo "Service Status:"
	docker service ls --filter label=com.docker.stack.namespace=$(STACK_NAME)
	@echo ""
	@echo "Service Details:"
	docker service ps $(STACK_NAME)_$(SPRING_SERVICE) --no-trunc
	@echo ""
	@echo "Health Check:"
	@curl -s $(HEALTH_ENDPOINT) | jq '.' || echo "API: DOWN or not accessible"

swarm-clean:
	@echo "Full Swarm cleanup and redeploy..."
	docker stack rm $(STACK_NAME) || echo "No stack to remove"
	@echo "Waiting for cleanup..."
	sleep 15
	cd .. && ./gradlew clean build -x test
	cd .. && ./gradlew jibDockerBuild -x test
	docker stack deploy -c $(SWARM_COMPOSE_FILE) $(STACK_NAME)
	@echo "Clean deployment completed"

# n8n Workflow Automation operations
n8n-local-up:
	@echo "Starting n8n locally..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-local -f ../docker/test/n8n-local.yml up -d
	@echo ""
	@echo "n8n local instance started!"
	@echo "Access n8n at: http://localhost:5678"
	@echo ""
	@echo "Default credentials (first time setup):"
	@echo "  You will be prompted to create an account on first access"

n8n-local-down:
	@echo "Stopping local n8n..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-local -f ../docker/test/n8n-local.yml down
	@echo "Local n8n stopped."

n8n-prod-up:
	@echo "Starting n8n production with SSL..."
	@if [ -z "$(SSL_EMAIL)" ] || [ -z "$(SUBDOMAIN)" ] || [ -z "$(DOMAIN_NAME)" ]; then \
		echo "Error: SSL_EMAIL, SUBDOMAIN, and DOMAIN_NAME must be set in .env file"; \
		echo "Example:"; \
		echo "  SSL_EMAIL=admin@example.com"; \
		echo "  SUBDOMAIN=n8n"; \
		echo "  DOMAIN_NAME=example.com"; \
		exit 1; \
	fi
	@echo "Creating external volumes if not exists..."
	docker volume create traefik_data || true
	docker volume create n8n_data || true
	docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-prod -f ../docker/test/n8n-prod.yml up -d
	@echo ""
	@echo "n8n production instance started!"
	@echo "Access n8n at: https://$(SUBDOMAIN).$(DOMAIN_NAME)"
	@echo ""
	@echo "Traefik dashboard: http://localhost:8080 (if enabled)"

n8n-prod-down:
	@echo "Stopping production n8n..."
	docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-prod -f ../docker/test/n8n-prod.yml down
	@echo "Production n8n stopped."
	@echo "Note: Volumes (traefik_data, n8n_data) are preserved for data persistence."

n8n-logs:
	@echo "Showing n8n logs..."
	@if docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-local -f ../docker/test/n8n-local.yml ps | grep -q n8n; then \
		echo "=== Local n8n logs ==="; \
		docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-local -f ../docker/test/n8n-local.yml logs -f n8n; \
	elif docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-prod -f ../docker/test/n8n-prod.yml ps | grep -q n8n; then \
		echo "=== Production n8n logs ==="; \
		docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-prod -f ../docker/test/n8n-prod.yml logs -f n8n; \
	else \
		echo "No n8n instance is running."; \
	fi

n8n-status:
	@echo "n8n Service Status:"
	@echo ""
	@echo "=== Local n8n ==="
	@docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-local -f ../docker/test/n8n-local.yml ps 2>/dev/null || echo "Local n8n not running"
	@echo ""
	@echo "=== Production n8n ==="
	@docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-prod -f ../docker/test/n8n-prod.yml ps 2>/dev/null || echo "Production n8n not running"
	@echo ""
	@if docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-local -f ../docker/test/n8n-local.yml ps 2>/dev/null | grep -q Up; then \
		echo "Local n8n endpoint: http://localhost:5678"; \
	fi
	@if docker-compose --env-file ../.env -p $(PROJECT_NAME)-n8n-prod -f ../docker/test/n8n-prod.yml ps 2>/dev/null | grep -q Up && [ ! -z "$(SUBDOMAIN)" ] && [ ! -z "$(DOMAIN_NAME)" ]; then \
		echo "Production n8n endpoint: https://$(SUBDOMAIN).$(DOMAIN_NAME)"; \
	fi