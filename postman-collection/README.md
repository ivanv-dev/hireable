# Hireable Job API - Postman Collection

This directory contains a complete Postman collection for testing the Hireable Job API with comprehensive mock data and environments.

## Structure

```
postman-collection/
├── Hireable-Job-API.postman_collection.json  # Main collection file
├── environments/                              # Environment configurations
│   ├── Development.postman_environment.json  # Local development
│   └── Production.postman_environment.json   # Production environment
├── mocks/                                     # Mock data files
│   ├── get-all-jobs-response.json           # GET /api/jobs response
│   ├── get-job-by-id-response.json          # GET /api/jobs/{id} response
│   ├── create-job-requests.json             # POST /api/jobs request bodies
│   ├── create-job-response.json             # POST /api/jobs response
│   ├── update-job-request.json              # PUT /api/jobs/{id} request body
│   ├── update-job-response.json             # PUT /api/jobs/{id} response
│   ├── search-jobs-by-title-response.json   # GET /api/jobs/search response
│   └── get-jobs-by-level-response.json      # GET /api/jobs/level/{level} response
└── README.md                                 # This file
```

## Available Endpoints

### CRUD Operations
- **GET /api/jobs** - Get all jobs
- **GET /api/jobs/{id}** - Get job by ID
- **POST /api/jobs** - Create new job
- **PUT /api/jobs/{id}** - Update existing job
- **DELETE /api/jobs/{id}** - Delete job

### Search & Filter Operations
- **GET /api/jobs/level/{level}** - Get jobs by level (JUNIOR, MEDIOR, SENIOR)
- **GET /api/jobs/search?title={title}** - Search jobs by title

## How to Use

1. **Import Collection**: Import `Hireable-Job-API.postman_collection.json` into Postman
2. **Import Environment**: Import either Development or Production environment
3. **Select Environment**: Choose the appropriate environment in Postman
4. **Run Requests**: Execute requests using the provided mock data

## Environment Variables

### Development Environment
- `base_url`: http://localhost:8080
- `api_version`: v1

### Production Environment
- `base_url`: https://api.hireable.com
- `api_version`: v1

## Mock Data Examples

### Job Levels
- **JUNIOR**: Entry-level positions (45K-55K salary range)
- **MEDIOR**: Mid-level positions (60K-85K salary range)
- **SENIOR**: Senior-level positions (75K-120K salary range)

### Sample Job Types
- Senior Java Developer
- Junior Frontend Developer
- DevOps Engineer
- Full Stack Developer
- Data Scientist
- UI/UX Designer
- React Native Developer

## Request Examples

All request bodies follow the JobCreateDTO structure:
- `title` (required): Job title
- `description` (optional): Job description
- `salaryLowerEnd` (required): Minimum salary
- `salaryHigherEnd` (required): Maximum salary
- `level` (required): Job level enum (JUNIOR, MEDIOR, SENIOR)

## Response Format

All responses follow the JobResponseDTO structure with an additional `id` field for created/updated jobs.