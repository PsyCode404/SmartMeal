# SmartMeal Backend - Setup from GitHub

This guide explains how to clone and set up the SmartMeal backend from GitHub.

## Prerequisites

- Git installed
- Java 17+ installed
- Maven 3.6+ installed
- MongoDB running (local or remote)
- Google Gemini API key

## Step 1: Clone the Repository

```bash
git clone https://github.com/PsyCode404/SmartMeal.git
cd SmartMeal/backend
```

## Step 2: Set Up Environment Variables

### Create .env file from template

```bash
cp .env.example .env
```

### Edit .env file

Open `.env` and add your actual values:

```env
GEMINI_API_KEY=your-actual-gemini-api-key-here
SPRING_DATA_MONGODB_URI=mongodb://localhost:27017/smartmeal
```

**Important:** Never commit the `.env` file to Git. It's already in `.gitignore`.

### Alternative: Set Environment Variables

**Windows (PowerShell):**
```powershell
$env:GEMINI_API_KEY = "your-api-key-here"
```

**Windows (Command Prompt):**
```cmd
set GEMINI_API_KEY=your-api-key-here
```

**Linux/Mac:**
```bash
export GEMINI_API_KEY="your-api-key-here"
```

## Step 3: Build the Project

```bash
mvn clean install
```

## Step 4: Run the Application

```bash
mvn spring-boot:run
```

The API will be available at: `http://localhost:8080/api`

## Step 5: Test the API

### Using Postman

1. Import `SmartMeal-API.postman_collection.json` into Postman
2. Test the endpoints

### Using cURL

```bash
# Create a category
curl -X POST http://localhost:8080/api/categories \
  -H "Content-Type: application/json" \
  -d '{"name": "Italian"}'

# Get all categories
curl http://localhost:8080/api/categories
```

## Troubleshooting

### MongoDB Connection Error
- Ensure MongoDB is running: `mongod`
- Verify connection URI in `.env` or `application.yml`

### Gemini API Error
- Verify API key is correct in `.env`
- Check API key has appropriate permissions
- Ensure internet connection is available

### Port Already in Use
- Change port in `src/main/resources/application.yml`
- Or kill the process using port 8080

## Project Structure

```
backend/
├── src/main/java/com/smartmeal/
│   ├── SmartMealApplication.java
│   ├── config/
│   ├── controller/
│   ├── dto/
│   ├── entity/
│   ├── exception/
│   ├── repository/
│   └── service/
├── src/main/resources/
│   └── application.yml
├── pom.xml
├── README.md
├── QUICKSTART.md
├── TEST_RESULTS.md
├── .env.example
└── .gitignore
```

## Important Security Notes

⚠️ **NEVER commit these files to Git:**
- `.env` - Contains API keys
- `target/` - Build artifacts
- `.idea/` - IDE configuration

These are already in `.gitignore`, but always verify before pushing.

## Next Steps

1. Read [README.md](README.md) for full API documentation
2. Check [QUICKSTART.md](QUICKSTART.md) for quick start guide
3. Review [TEST_RESULTS.md](TEST_RESULTS.md) for test verification
4. Integrate with frontend application
5. Deploy to production

## Support

For issues or questions:
1. Check the README.md for detailed documentation
2. Review QUICKSTART.md for common setup issues
3. Check TEST_RESULTS.md for verified functionality

## License

This project is open source and available under the MIT License.
