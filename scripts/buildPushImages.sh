#!/usr/bin/env bash
### Build the Docker images into the local Docker daemon, and optionally push them to Docker Hub.
# Usage (from any folder):
#   ./scripts/buildPushImages.sh                    build all services
#   ./scripts/buildPushImages.sh accounts message   build only the named services
#   ./scripts/buildPushImages.sh --push             build, then push each image (run `docker login` first)
# The tag is IMAGE_TAG from docker-compose/.env, so the images always match what docker compose runs.
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
TAG="$(grep -m1 '^IMAGE_TAG=' "$ROOT/docker-compose/.env" | cut -d= -f2 | tr -d '\r')"
PUSH=false
SERVICES=()

for arg in "$@"; do
  case "$arg" in
    --push) PUSH=true ;;
    *) SERVICES+=("$arg") ;;
  esac
done
[[ ${#SERVICES[@]} -eq 0 ]] && SERVICES=(configserver eurekaserver accounts loans cards gatewayserver message)

for service in "${SERVICES[@]}"; do
  image="fearaujo/$service:$TAG"
  echo "==> Building $image"
  # -Dimage overrides <to><image> in pom.xml.
  (cd "$ROOT/$service" && ./mvnw -q compile jib:dockerBuild -Dimage="$image")
  if [[ "$PUSH" == true ]]; then
    echo "==> Pushing $image"
    docker push "$image"
  fi
done
echo "==> Done: ${SERVICES[*]} ($TAG)"
