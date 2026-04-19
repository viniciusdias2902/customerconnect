#!/usr/bin/env bash
set -euo pipefail

# Seed the API with test customers via POST /customers.
# Usage:
#   ./scripts/seed-customers.sh                    # 50 clientes em http://localhost:8080
#   COUNT=100 ./scripts/seed-customers.sh          # quantidade customizada
#   BASE_URL=http://localhost:9090 ./scripts/seed-customers.sh

BASE_URL="${BASE_URL:-http://localhost:8080}"
COUNT="${COUNT:-50}"

FIRST_NAMES=(Ana Bruno Carla Daniel Eduarda Fernando Gabriela Henrique Isabela Joao
             Larissa Marcelo Natalia Otavio Paula Rafael Sabrina Thiago Ursula Vinicius
             William Yasmin Andre Beatriz Caio Debora Eliana Felipe Gustavo Helena
             Igor Juliana Kaique Leticia Mateus Nicole Otto Priscila Quintino Renata
             Samuel Tatiana Ulisses Vanessa Wagner Xavier Yuri Zilda Amanda Bernardo)

LAST_NAMES=(Silva Souza Oliveira Costa Pereira Almeida Ribeiro Ferreira Fernandes Martins
            Rocha Barbosa Cardoso Nunes Gomes Mendes Teixeira Araujo Moreira Pires
            Correia Duarte Farias Guimaraes Henriques Ishikawa Junqueira Krause Lopes Machado
            Nascimento Ortega Pinto Queiroz Ramos Santos Tavares Uchoa Vargas Wanderley
            Ximenes Yamaguchi Zambrano Aguiar Bastos Cavalcanti Dantas Esteves Freitas Galvao)

DDDS=(11 21 31 41 51 61 71 81 85 92)

SUCCESS=0
FAIL=0

echo "Seeding $COUNT customers -> $BASE_URL/customers"
echo ""

for ((i=1; i<=COUNT; i++)); do
  FIRST="${FIRST_NAMES[$((i % ${#FIRST_NAMES[@]}))]}"
  LAST="${LAST_NAMES[$(((i * 7) % ${#LAST_NAMES[@]}))]}"
  NAME="$FIRST $LAST"
  EMAIL="$(echo "${FIRST}.${LAST}" | tr '[:upper:]' '[:lower:]')${i}@example.com"
  RAW_CPF=$(printf "%011d" "$((10000000000 + i * 13579))")
  CPF="${RAW_CPF:0:3}.${RAW_CPF:3:3}.${RAW_CPF:6:3}-${RAW_CPF:9:2}"
  DDD="${DDDS[$((i % ${#DDDS[@]}))]}"
  RAW_PHONE=$(printf "%08d" "$((10000000 + i * 97))")
  PHONE="(${DDD}) 9${RAW_PHONE:0:4}-${RAW_PHONE:4:4}"

  STATUS=$(curl -s -o /dev/null -w "%{http_code}" -X POST "$BASE_URL/customers" \
    -H "Content-Type: application/json" \
    -d "{\"name\":\"$NAME\",\"email\":\"$EMAIL\",\"cpf\":\"$CPF\",\"phoneNumber\":\"$PHONE\"}")

  if [ "$STATUS" = "201" ]; then
    SUCCESS=$((SUCCESS + 1))
  else
    FAIL=$((FAIL + 1))
    echo "FAIL [$STATUS]: $NAME / $EMAIL / $CPF"
  fi
done

echo ""
echo "Criados: $SUCCESS | Falhas: $FAIL"
