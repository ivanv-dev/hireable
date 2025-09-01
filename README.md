# Hireable - Job Opportunity Management System

A Spring Boot application for collecting, searching, and managing job opportunities with automated data fetching from external APIs.

## Features

- **Job Management**: Create, read, update, and delete job postings
- **Automated Job Fetching**: Scheduled service that fetches worldwide software engineering jobs every 24 hours
- **Search & Filter**: Search jobs by title, filter by experience level, salary range, and required skills
- **External API Integration**: Consumes job data from RapidAPI's JSearch service
- **PostgreSQL Database**: Persistent storage with JPA/Hibernate
- **RESTful API**: Complete CRUD operations with JSON responses

## Tech Stack

- **Java 17**
- **Spring Boot 3.5.5**
- **Spring Data JPA**
- **Spring Batch**
- **PostgreSQL**
- **Lombok**
- **Maven**
- **Docker Compose** (for database)

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker & Docker Compose (for PostgreSQL)
- RapidAPI Key for JSearch (optional, for external job fetching)

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd hireable
   ```

2. **Set up the database**
   ```bash
   docker-compose up -d
   ```

3. **Configure API Key (Optional)**
   Set your RapidAPI key for external job fetching:
   ```bash
   export RAPIDAPI_KEY=your_rapidapi_key_here
   ```

4. **Run the application**
   ```bash
   ./mvnw spring-boot:run
   ```

The application will start on `http://localhost:8080`

## Database Configuration

The application is configured to use PostgreSQL:

```properties
spring.datasource.url=jdbc:postgresql://localhost:50283/mydatabase
spring.datasource.username=myuser
spring.datasource.password=secret
```

## API Endpoints

### Job Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/jobs` | Get all jobs |
| GET | `/api/jobs/{id}` | Get job by ID |
| POST | `/api/jobs` | Create new job |
| PUT | `/api/jobs/{id}` | Update existing job |
| DELETE | `/api/jobs/{id}` | Delete job |
| GET | `/api/jobs/level/{level}` | Get jobs by experience level |
| GET | `/api/jobs/search?title=keyword` | Search jobs by title |
| POST | `/api/jobs/fetch-external` | Manually trigger external job fetch |

### Job Levels

- `JUNIOR` - Entry level positions
- `MEDIOR` - Mid-level positions  
- `SENIOR` - Senior level positions

### Example Request/Response

**Create Job (POST /api/jobs)**
```json
{
  "title": "Senior Java Developer",
  "description": "Looking for an experienced Java developer...",
  "salaryLowerEnd": 80000,
  "salaryHigherEnd": 120000,
  "level": "SENIOR"
}
```

**Response:**
```json
{
  "id": 1,
  "title": "Senior Java Developer", 
  "description": "Looking for an experienced Java developer...",
  "salaryLowerEnd": 80000,
  "salaryHigherEnd": 120000,
  "level": "SENIOR"
}
```

## Automated Job Fetching

The application includes a scheduler service that automatically fetches jobs from external APIs:

### Scheduler Configuration

- **Frequency**: Runs every 24 hours
- **API Source**: JSearch via RapidAPI
- **Search Queries**: 
  - Software Engineer
  - Java Developer
  - Python Developer
  - JavaScript Developer
  - React Developer
  - Node.js Developer

### Features

- **Duplicate Prevention**: Uses `externalId` to avoid saving duplicate jobs
- **Smart Level Detection**: Automatically determines job level from title and requirements
- **Data Cleaning**: Removes HTML tags and limits description length
- **Rate Limiting**: 1-second delay between API calls
- **Error Handling**: Comprehensive logging and error recovery

### Configuration

Set the following environment variables:

```bash
# Required for external job fetching
RAPIDAPI_KEY=your_rapidapi_key_here

# Optional (uses defaults if not set)
JOB_API_URL=https://jsearch.p.rapidapi.com/search
JOB_API_HOST=jsearch.p.rapidapi.com
```

## Project Structure

```
src/main/java/com/ivan_dev/hireable/
├── config/
│   └── RestTemplateConfig.java        # HTTP client configuration
├── controller/
│   └── JobController.java             # REST API endpoints
├── dto/
│   ├── JobCreateDTO.java             # Request DTO
│   ├── JobResponseDTO.java           # Response DTO
│   └── external/
│       ├── ExternalJobDTO.java       # External API response mapping
│       └── JobApiResponse.java       # API wrapper response
├── model/
│   ├── entity/
│   │   ├── Job.java                  # Job entity
│   │   └── Skill.java                # Skill entity
│   └── enums/
│       └── JobLevel.java             # Job level enumeration
├── repository/
│   └── JobRepository.java            # Data access layer
└── service/
    ├── JobService.java               # Business logic
    └── JobSchedulerService.java      # Automated job fetching
```

## Database Schema

### Jobs Table
- `id` (BIGSERIAL PRIMARY KEY)
- `title` (VARCHAR NOT NULL)
- `description` (TEXT)
- `salary_lower_end` (DECIMAL(10,2))
- `salary_higher_end` (DECIMAL(10,2))
- `level` (VARCHAR NOT NULL)
- `company` (VARCHAR)
- `location` (VARCHAR)
- `external_id` (VARCHAR) - For duplicate prevention

### Skills Table  
- `id` (BIGSERIAL PRIMARY KEY)
- `title` (VARCHAR NOT NULL)
- `description` (TEXT)
- `job_id` (BIGINT FOREIGN KEY)

## Development

### Building

```bash
# Compile
./mvnw compile

# Run tests
./mvnw test

# Package
./mvnw package

# Clean build
./mvnw clean compile
```

### Code Style

The project uses:
- **Lombok** for reducing boilerplate code
- **JPA/Hibernate** for database operations
- **Spring Boot** conventions and best practices
- **RESTful** API design principles

## Monitoring

The scheduler service provides comprehensive logging:

```java
// View logs for scheduler activity
tail -f logs/application.log | grep JobScheduler
```

Log levels:
- `INFO`: Successful operations and scheduled runs
- `WARN`: Missing API configuration
- `ERROR`: API failures and data processing errors
- `DEBUG`: Detailed job processing information

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add some amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## Support

For issues and questions:
- Create an issue in the repository
- Check the logs for detailed error information
- Verify database connectivity and API key configuration