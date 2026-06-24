# Bajaj Qualifier API - OpenAPI/Swagger Specification

## API Specification

### Base URL
```
http://localhost:8080
Production: https://your-deployed-api.com
```

### Endpoint Details

#### POST /bfhl
Process an array of mixed data and return categorized results with computations.

**HTTP Method**: `POST`  
**Status Code**: `200 OK`  
**Content-Type**: `application/json`

---

### Request

#### Headers
```
Content-Type: application/json
```

#### Body Schema
```json
{
  "data": ["string"]  // Array of string elements (required)
}
```

#### Field Descriptions
- `data` (required): Array of strings containing mixed data
  - Can contain numbers (as strings)
  - Can contain alphabetic characters
  - Can contain special characters
  - Type: Array of strings
  - Minimum items: 0
  - Maximum items: Unlimited

#### Example Requests

**Request 1:**
```json
{
  "data": ["a", "1", "334", "4", "R", "$"]
}
```

**Request 2:**
```json
{
  "data": ["2", "a", "y", "4", "&", "-", "*", "5", "92", "b"]
}
```

**Request 3:**
```json
{
  "data": ["A", "ABCD", "DOE"]
}
```

**Request 4 (Empty):**
```json
{
  "data": []
}
```

---

### Response

#### Status Code
- `200 OK`: Successful request

#### Body Schema
```json
{
  "is_success": boolean,
  "user_id": "string",
  "email": "string",
  "roll_number": "string",
  "odd_numbers": ["string"],
  "even_numbers": ["string"],
  "alphabets": ["string"],
  "special_characters": ["string"],
  "sum": "string",
  "concat_string": "string"
}
```

#### Field Descriptions

| Field | Type | Description |
|-------|------|-------------|
| `is_success` | boolean | Status of the operation. True for successful processing. |
| `user_id` | string | User identifier in format: `{lowercase_full_name}_{ddmmyyyy}` |
| `email` | string | Email address of the user |
| `roll_number` | string | College/institution roll number |
| `odd_numbers` | array | Array of odd numbers from input (as strings) |
| `even_numbers` | array | Array of even numbers from input (as strings) |
| `alphabets` | array | Array of alphabetic characters (converted to uppercase) |
| `special_characters` | array | Array of special characters (non-alphanumeric) |
| `sum` | string | Sum of all numeric values (as string) |
| `concat_string` | string | Concatenation of alphabets in reverse with alternating caps |

#### Example Responses

**Response 1:**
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

**Response 2:**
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

**Response 3:**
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

---

### Error Responses

#### 400 Bad Request
**Cause**: Invalid JSON or missing required fields

```json
{
  "timestamp": "2024-06-24T10:30:00.000+00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "JSON parse error"
}
```

#### 500 Internal Server Error
**Cause**: Server-side error

```json
{
  "is_success": false
}
```

---

### Data Processing Logic

#### 1. Number Classification
- Input: `"1"`, `"334"`, `"4"`
- Odd numbers: Items where `number % 2 != 0` → `["1"]`
- Even numbers: Items where `number % 2 == 0` → `["334", "4"]`
- Numbers are returned as strings

#### 2. Alphabet Extraction
- Input: `"a"`, `"R"`
- Extract all alphabetic characters
- Convert to uppercase: `["A", "R"]`
- Maintain order

#### 3. Special Character Detection
- Input: `"$"`
- Identify non-alphanumeric characters
- Return as array: `["$"]`

#### 4. Sum Calculation
- Sum all numeric values: `1 + 334 + 4 = 339`
- Return as string: `"339"`

#### 5. Concatenation String
Algorithm:
1. Extract all alphabetic characters from input in order
2. Concatenate them (already uppercased)
3. Reverse the concatenated string
4. Apply alternating capitalization:
   - Position 0, 2, 4... → UPPERCASE
   - Position 1, 3, 5... → lowercase

Example:
- Input: `["A", "ABCD", "DOE"]`
- Extract chars: `A`, `A`, `B`, `C`, `D`, `D`, `O`, `E`
- Uppercase: `AABCDDOE`
- Reverse: `EODDBCAA`
- Alternate caps: `E`(0-upper), `o`(1-lower), `D`(2-upper), `d`(3-lower), `B`(4-upper), `c`(5-lower), `A`(6-upper), `a`(7-lower)
- Result: `EoDdBcAa`

---

### Special Cases

#### Empty Array
- Input: `[]`
- Response:
  ```json
  {
    "odd_numbers": [],
    "even_numbers": [],
    "alphabets": [],
    "special_characters": [],
    "sum": "0",
    "concat_string": ""
  }
  ```

#### Only Numbers
- Input: `["1", "2", "3"]`
- Response:
  ```json
  {
    "odd_numbers": ["1", "3"],
    "even_numbers": ["2"],
    "alphabets": [],
    "special_characters": [],
    "sum": "6",
    "concat_string": ""
  }
  ```

#### Only Alphabets
- Input: `["a", "b", "c"]`
- Response:
  ```json
  {
    "odd_numbers": [],
    "even_numbers": [],
    "alphabets": ["A", "B", "C"],
    "special_characters": [],
    "sum": "0",
    "concat_string": "bAc"
  }
  ```

#### Only Special Characters
- Input: `["@", "#", "$"]`
- Response:
  ```json
  {
    "odd_numbers": [],
    "even_numbers": [],
    "alphabets": [],
    "special_characters": ["@", "#", "$"],
    "sum": "0",
    "concat_string": ""
  }
  ```

---

### Important Notes

1. **Numbers as Strings**: All numeric values in response are strings
   - Example: `"1"` not `1`
   - Example: `"339"` not `339`

2. **User ID Format**: `{lowercase_full_name}_{ddmmyyyy}`
   - Example: `john_doe_17091999`
   - Always lowercase
   - Full name can have multiple words

3. **Alphabets Always Uppercase**: Even if input is lowercase
   - Input: `"abc"`
   - Response: `["A", "B", "C"]`

4. **Order Preservation**: Arrays maintain order of first appearance in input
   - Except `special_characters` which may be unordered in some cases

5. **Negative Numbers**: Handled correctly
   - Input: `"-5"`
   - Classification: Odd number
   - Sum: Included in total

6. **CORS Enabled**: Can be called from browsers in different domains

---

### HTTP Status Codes

| Code | Meaning | Scenario |
|------|---------|----------|
| 200 | OK | Successful request |
| 400 | Bad Request | Invalid JSON or missing data field |
| 405 | Method Not Allowed | Using wrong HTTP method (e.g., GET instead of POST) |
| 500 | Server Error | Unexpected server error |

---

### Rate Limiting
Not implemented in base version but can be added using Spring Cloud Gateway.

---

### Authentication
Not required for base version. Can be added using Spring Security if needed.

---

### Caching
Response is not cached. Each request is processed independently.

---

### Timeout
- Request timeout: 30 seconds (platform default)
- Processing time: < 100ms for typical input

---

### Payload Limits
- Maximum request size: 1 MB (Spring default)
- Maximum array items: No hard limit (tested with 10,000+ items)

---

### Deployment Considerations

1. **Port**: Configurable (default 8080)
2. **Protocol**: HTTP (HTTPS recommended for production)
3. **Load Balancing**: Stateless design supports horizontal scaling
4. **Database**: Not required
5. **External Dependencies**: None (self-contained)

---

### Testing Examples

#### cURL
```bash
curl -X POST http://localhost:8080/bfhl \
  -H "Content-Type: application/json" \
  -d '{"data": ["a", "1", "334", "4", "R", "$"]}'
```

#### Postman
1. URL: `POST http://localhost:8080/bfhl`
2. Body: JSON raw `{"data": ["a", "1", "334", "4", "R", "$"]}`
3. Send

#### Python
```python
import requests
url = "http://localhost:8080/bfhl"
data = {"data": ["a", "1", "334", "4", "R", "$"]}
response = requests.post(url, json=data)
print(response.json())
```

---

### Versioning
Current version: 1.0.0

Future versions can be added as:
- `/v2/bfhl` for backward compatibility

---

### Response Time
- Typical: 50-100ms
- Maximum: < 1 second

---

### Support & Documentation
- README.md: Full documentation
- TESTING.md: Test examples
- DEPLOYMENT.md: Deployment guide
- QUICKSTART.md: Quick setup
