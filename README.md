# survey-service

A Spring Boot service for managing survey data, including members, surveys, participations, and points, with a REST API and Swagger documentation.

---

## Overview

This service provides endpoints to query survey-related data, such as completed surveys, member participation, and survey statistics.  
The project was bootstrapped using [Spring Initializr](https://start.spring.io/).

---

## Tech Stack

- Java 21
- Spring Boot
- OpenCSV (for CSV parsing)
- Lombok
- MapStruct
- Swagger (OpenAPI)

---

## Running the Service

You can run the service directly from your IDE (e.g., IntelliJ IDEA or Eclipse).

After starting the application, access the Swagger UI for API exploration at:
http://localhost:8080/swagger-ui/index.html

---

## API Documentation
The API exposes endpoints for:

Fetching members who completed a survey
Fetching surveys completed by a member
Fetching collected points for a member
Fetching invitable members for a survey
Fetching survey statistics
See Swagger UI for full details and try out the endpoints.

---

## Implementation Notes
- CSV Files:
The task did not explicitly require reading all CSV files.
To simplify, the `statuses.csv` file is not read. If status values were dynamic, a dedicated class would be needed; since they are static, they are stored in an `Enum`.

- Code Structure:
  - Data is loaded into memory at startup for fast access.
  - Javadocs and code comments were generated and refined with AI assistance.

- Extensibility:
The service is structured for easy extension (e.g., adding new endpoints or supporting dynamic status values).

---

## AI Assistance
- Javadocs were generated using AI with prompts such as:
  - "Given the following service class and its interface, generate Javadoc for the interface."
- The README was rephrased and clarified using AI suggestions.
- Initial solutions to the coding tasks were generated, validated, and finalized with AI support.
