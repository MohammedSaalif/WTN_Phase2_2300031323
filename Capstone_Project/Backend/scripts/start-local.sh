#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
if [ -f .env ]; then set -a; . ./.env; set +a
elif [ -f ../.env ]; then set -a; . ../.env; set +a
elif [ -f ../../.env ]; then set -a; . ../../.env; set +a; fi
: "${DB_USERNAME:?Set DB_USERNAME}"
: "${DB_PASSWORD:?Set DB_PASSWORD}"
: "${JWT_SECRET:?Set JWT_SECRET to at least 32 bytes}"
export EUREKA_INSTANCE_IP_ADDRESS="${EUREKA_INSTANCE_IP_ADDRESS:-127.0.0.1}"
mkdir -p logs
pids=()
cleanup(){ for pid in "${pids[@]}";do kill "$pid" 2>/dev/null || true;done;wait || true;}
trap cleanup EXIT INT TERM
services=(eureka-server user-service notification-service auth-service property-service search-service enquiry-service visit-service api-gateway)
for service in "${services[@]}";do
  jar="$service/target/$service-1.0.0-SNAPSHOT.jar"
  test -f "$jar" || { echo "Run mvn clean package first";exit 1; }
  java ${JAVA_OPTS:--Xms64m -Xmx256m} -jar "$jar" --server.address=127.0.0.1 --eureka.instance.ip-address="${EUREKA_INSTANCE_IP_ADDRESS}" > "logs/$service.log" 2>&1 &
  pids+=("$!")
  echo "Starting $service"
  if [ "$service" = eureka-server ]; then
    for i in $(seq 1 90);do curl -fsS http://127.0.0.1:8761/actuator/health >/dev/null 2>&1 && break; sleep 1;done
  fi
done
echo "Services starting. Wait for Eureka registrations and check logs/ plus http://localhost:8761."
wait
