# API Documentation

## Authentication

### Register

POST /auth/register

### Login

POST /auth/login

Returns JWT Token.

---

## Jobs

### Get All Jobs

GET /api/jobs

### Get Job By ID

GET /api/jobs/{id}

### Create Job

POST /api/jobs

### Update Job

PUT /api/jobs/{id}

### Delete Job

DELETE /api/jobs/{id}

### Queue Statistics

GET /api/jobs/stats