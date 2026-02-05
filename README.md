# ESPL ERP (Java + Angular + MySQL)

This repository contains a starter implementation for the ESPL ERP system described in the requirements. It includes:

- **Spring Boot backend** with MySQL connectivity and starter endpoints for dashboard KPIs and company (unit) search.
- **Angular frontend** with a dashboard view showing KPI cards and a sample client list.
- **Database schema** starter with core tables to extend.

## Backend (Spring Boot)

```bash
cd backend
./mvnw spring-boot:run
```

Update `backend/src/main/resources/application.yml` with your MySQL credentials.

### API Endpoints

- `GET /api/dashboard/kpis` – returns KPI totals.
- `GET /api/companies` – list/search companies with pagination.
- `POST /api/companies` – create a new company.

## Frontend (Angular)

```bash
cd frontend
npm install
npm run start
```

## Database

Use `backend/src/main/resources/schema.sql` as a starting point to create the MySQL schema.

## Next Steps

- Expand entities/controllers for the remaining modules (PO, BOM, challan, invoices, inventory, etc.).
- Connect the Angular UI to the API with real-time data updates.
- Add authentication, RBAC, and audit logging.
