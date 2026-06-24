# API Testing Examples

This file contains example requests and expected responses for testing the API.

## Using cURL

### Example 1: Test Case A
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a", "1", "334", "4", "R", "$"]}'
```

**Expected Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["1"],
  "even_numbers": ["334", "4"],
  "alphabets": ["A", "R"],
  "special_characters": ["$"],
  "sum": "339",
  "concat_string": "Ra"
}
```

### Example 2: Test Case B
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]}'
```

**Expected Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": ["5"],
  "even_numbers": ["2", "4", "92"],
  "alphabets": ["A", "Y", "B"],
  "special_characters": ["&", "-", "*"],
  "sum": "103",
  "concat_string": "ByA"
}
```

### Example 3: Test Case C
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["A", "ABCD", "DOE"]}'
```

**Expected Response:**
```json
{
  "is_success": true,
  "user_id": "john_doe_17091999",
  "email": "john@xyz.com",
  "roll_number": "ABCD123",
  "odd_numbers": [],
  "even_numbers": [],
  "alphabets": ["A", "A", "B", "C", "D", "D", "O", "E"],
  "special_characters": [],
  "sum": "0",
  "concat_string": "EoDdCbAa"
}
```

## Using PowerShell

### Example 1
```powershell
$uri = "http://localhost:8080/bfhl"
$headers = @{"Content-Type" = "application/json"}
$body = @{data = @("a", "1", "334", "4", "R", "$")} | ConvertTo-Json

Invoke-WebRequest -Uri $uri -Method POST -Headers $headers -Body $body | Select-Object -ExpandProperty Content | ConvertFrom-Json | ConvertTo-Json
```

### Example 2
```powershell
$uri = "http://localhost:8080/bfhl"
$headers = @{"Content-Type" = "application/json"}
$body = @{data = @("2", "a", "y", "4", "&", "-", "*", "5", "92", "b")} | ConvertTo-Json

Invoke-WebRequest -Uri $uri -Method POST -Headers $headers -Body $body | Select-Object -ExpandProperty Content | ConvertFrom-Json | ConvertTo-Json
```

## Using Python

```python
import requests
import json

base_url = "http://localhost:8080/bfhl"

# Example 1
data1 = {"data": ["a", "1", "334", "4", "R", "$"]}
response1 = requests.post(base_url, json=data1)
print("Example 1:")
print(json.dumps(response1.json(), indent=2))

# Example 2
data2 = {"data": ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]}
response2 = requests.post(base_url, json=data2)
print("\nExample 2:")
print(json.dumps(response2.json(), indent=2))

# Example 3
data3 = {"data": ["A", "ABCD", "DOE"]}
response3 = requests.post(base_url, json=data3)
print("\nExample 3:")
print(json.dumps(response3.json(), indent=2))
```

## Using JavaScript/Node.js

```javascript
const axios = require('axios');

const baseUrl = 'http://localhost:8080/bfhl';

// Example 1
const data1 = { data: ["a", "1", "334", "4", "R", "$"] };
axios.post(baseUrl, data1)
  .then(response => {
    console.log("Example 1:");
    console.log(JSON.stringify(response.data, null, 2));
  });

// Example 2
const data2 = { data: ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"] };
axios.post(baseUrl, data2)
  .then(response => {
    console.log("\nExample 2:");
    console.log(JSON.stringify(response.data, null, 2));
  });

// Example 3
const data3 = { data: ["A", "ABCD", "DOE"] };
axios.post(baseUrl, data3)
  .then(response => {
    console.log("\nExample 3:");
    console.log(JSON.stringify(response.data, null, 2));
  });
```

## Using Postman

1. **Create New Request**
   - Method: POST
   - URL: `http://localhost:8080/bfhl`

2. **Set Headers**
   - Key: `Content-Type`
   - Value: `application/json`

3. **Set Body (JSON)**
   ```json
   {
     "data": ["a", "1", "334", "4", "R", "$"]
   }
   ```

4. **Click Send**

5. **Expected Response**
   ```json
   {
     "is_success": true,
     "user_id": "john_doe_17091999",
     "email": "john@xyz.com",
     "roll_number": "ABCD123",
     "odd_numbers": ["1"],
     "even_numbers": ["334", "4"],
     "alphabets": ["A", "R"],
     "special_characters": ["$"],
     "sum": "339",
     "concat_string": "Ra"
   }
   ```

## Using Insomnia

1. Import cURL request from above
2. Set URL to `http://localhost:8080/bfhl`
3. Set method to POST
4. Paste JSON in body
5. Send request

## Testing Edge Cases

### Empty Array
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": []}'
```

### Only Numbers
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["1", "2", "3", "4", "5"]}'
```

### Only Alphabets
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["abc", "def", "ghi"]}'
```

### Only Special Characters
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["@", "#", "!", "$", "%"]}'
```

### Large Numbers
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["1000000", "999999", "123456"]}'
```

### Negative Numbers
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["-5", "-4", "-3", "-2", "-1"]}'
```

### Mixed Case Alphabets
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["aBc", "DeF", "GhI"]}'
```

## Error Testing

### Missing Data Field
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{}'
```

**Expected:** 400 Bad Request

### Invalid JSON
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d 'invalid json'
```

**Expected:** 400 Bad Request

### GET Request (Should Work)
```bash
curl -X GET http://localhost:8080/bfhl
```

**Expected Response:**
```
Welcome to Bajaj Qualifier API. Use POST /bfhl
```

## Validation Checklist

- [ ] odd_numbers contains all odd numbers as strings
- [ ] even_numbers contains all even numbers as strings
- [ ] alphabets contains all letters converted to uppercase
- [ ] special_characters contains all special characters
- [ ] sum is string representation of total numeric sum
- [ ] concat_string is reverse of concatenated alphabets with alternating caps
- [ ] is_success is true for valid requests
- [ ] user_id follows format: "john_doe_17091999"
- [ ] email is "john@xyz.com"
- [ ] roll_number is "ABCD123"

## Performance Testing

### Load Test with Apache Bench
```bash
ab -n 100 -c 10 -p data.json -T application/json http://localhost:8080/bfhl
```

### Load Test with wrk
```bash
wrk -t4 -c100 -d30s -s script.lua http://localhost:8080/bfhl
```

---

## Notes

- All responses have status code 200 for valid requests
- Numbers are returned as strings, not integers
- Alphabets are always uppercase
- Order of arrays matches order of input (except special_characters which are in order they appear)
- Concatenation string calculation:
  1. Extract all alphabetic characters
  2. Convert to uppercase
  3. Reverse the string
  4. Apply alternating capitalization starting with uppercase

---

For more information, see README.md and DEPLOYMENT.md
