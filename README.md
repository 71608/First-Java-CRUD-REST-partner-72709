# First Java CRUD REST

Vistula student ID **72709**

Course **Team Project – IT**

A Spring Boot REST API for the customer database used by the Vaadin application. Both interfaces share the same H2 database. The application loads sample customers at startup and resets the in-memory database when it stops.

## Run locally

Install JDK 21 or later and run the Maven wrapper from the repository root.

**Windows PowerShell**

```powershell
.\mvnw.cmd spring-boot:run
```

**macOS or Linux**

```bash
./mvnw spring-boot:run
```

The Vaadin interface is at [http://localhost:8080](http://localhost:8080). The API is available without authentication. In IntelliJ IDEA, open `pom.xml` as a Maven project, select JDK 21 or later as the project SDK, and run the `spring-boot:run` Maven goal.

## API endpoints

| Method | Path | Behavior | Status |
|---|---|---|---|
| GET | `/api/customers` | List customers in ID order | `200 OK` |
| GET | `/api/customers/{id}` | Get a customer by ID | `200 OK`, `404 Not Found` |
| POST | `/api/customers` | Create a customer and return its URL in the `Location` header | `201 Created`, `400 Bad Request` |
| PUT | `/api/customers/{id}` | Replace both names and return the updated customer | `200 OK`, `400 Bad Request`, `404 Not Found` |
| DELETE | `/api/customers/{id}` | Delete a customer and return an empty body | `204 No Content`, `404 Not Found` |
| GET | `/api/customers?name=John` | Match a case-insensitive substring in the full name | `200 OK` |
| GET | `/api/info` | Return the student ID, application name, and version | `200 OK` |

Send POST and PUT bodies as JSON with `firstName` and `lastName`. Each field requires 1–255 characters after trimming. The server assigns the ID. An empty name filter lists all customers. Errors return JSON problem details.

## Example requests

Open [requests.http](doc/requests.http) in IntelliJ IDEA HTTP Client, or run these examples in Bash. Replace `7` with the ID from the POST response when needed.

```bash
curl -i http://localhost:8080/api/customers
curl -i http://localhost:8080/api/customers/1
curl -i http://localhost:8080/api/info

curl -i -X POST http://localhost:8080/api/customers \
  -H 'Content-Type: application/json' \
  -d '{"firstName":"John","lastName":"Reed"}'

curl -i -X PUT http://localhost:8080/api/customers/7 \
  -H 'Content-Type: application/json' \
  -d '{"firstName":"John","lastName":"Morgan"}'

curl -i 'http://localhost:8080/api/customers?name=John'
curl -i -X DELETE http://localhost:8080/api/customers/7
curl -i http://localhost:8080/api/customers/7
```

## Testing

Run `.\mvnw.cmd test` on Windows or `./mvnw test` on macOS and Linux to run the existing application tests. The screenshots below show the live API responses and a REST-created customer in the Vaadin grid.

- [Vaadin application running locally](doc/00-local-vaadin.png)
- [Application info, GET, and POST](doc/01-read-and-create.png)
- [PUT and case-insensitive filtering](doc/02-update-and-filter.png)
- [DELETE and 400/404 responses](doc/03-delete-and-errors.png)

## Team pull requests

| Contribution | Status |
|---|---|
| Student 71608 adds `GET /api/customers/statistics` in this repository | Partner pull request pending |
| Student 72709 adds the equivalent endpoint in the partner's repository | Partner REST repository URL pending |

The statistics endpoint will calculate `totalCustomers` from the shared customer database and return the contributor's student ID.
