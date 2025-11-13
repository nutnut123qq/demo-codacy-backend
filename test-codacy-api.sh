#!/bin/bash

# Script để test Codacy API connection
# Usage: ./test-codacy-api.sh YOUR_TOKEN

TOKEN=${1:-$CODACY_API_TOKEN}

if [ -z "$TOKEN" ]; then
    echo "❌ Error: Codacy API token is required"
    echo "Usage: ./test-codacy-api.sh YOUR_TOKEN"
    echo "Or set CODACY_API_TOKEN environment variable"
    exit 1
fi

echo "🔍 Testing Codacy API connection..."
echo ""

# Test 1: List Repositories
echo "📦 Test 1: List Repositories"
RESPONSE=$(curl -s -w "\n%{http_code}" -X GET \
  "https://api.codacy.com/v2/repositories" \
  -H "Authorization: Bearer $TOKEN" \
  -H "Content-Type: application/json")

HTTP_CODE=$(echo "$RESPONSE" | tail -n1)
BODY=$(echo "$RESPONSE" | sed '$d')

if [ "$HTTP_CODE" -eq 200 ]; then
    echo "✅ Success! HTTP $HTTP_CODE"
    echo "$BODY" | jq '.' 2>/dev/null || echo "$BODY"
else
    echo "❌ Failed! HTTP $HTTP_CODE"
    echo "$BODY"
fi

echo ""
echo "---"
echo ""

# Test 2: Check token validity
echo "🔐 Test 2: Check Token Validity"
if [ "$HTTP_CODE" -eq 401 ]; then
    echo "❌ Token is invalid or expired"
elif [ "$HTTP_CODE" -eq 403 ]; then
    echo "⚠️  Token is valid but lacks permissions"
elif [ "$HTTP_CODE" -eq 200 ]; then
    echo "✅ Token is valid and working!"
fi

echo ""
echo "💡 Tip: If you see empty array [], make sure you have repositories in Codacy"

