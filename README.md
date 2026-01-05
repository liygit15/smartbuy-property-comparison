# SmartBuy

SmartBuy is an intelligent property comparison and scoring system that helps homebuyers make data-driven decisions.

## Project Structure

```
capstone/
├── backend/          # Spring Boot backend
│   ├── src/
│   │   └── main/
│   │       ├── java/com/smartbuy/
│   │       │   ├── model/           # JPA entities
│   │       │   ├── repository/      # Data repositories
│   │       │   ├── service/         # Business logic
│   │       │   ├── controller/      # REST controllers
│   │       │   └── dto/             # Data transfer objects
│   │       └── resources/
│   │           ├── application.properties
│   │           └── schema.sql
│   └── pom.xml
│
└── frontend/         # React + TypeScript frontend
    ├── src/
    │   ├── components/      # Reusable components
    │   ├── pages/           # Page components
    │   ├── services/        # API services
    │   └── types/           # TypeScript types
    ├── package.json
    └── vite.config.ts
```

## Prerequisites

- Java 17+
- Node.js 18+
- PostgreSQL 14+
- ATTOM API Key (get from https://api.developer.attomdata.com)

## Setup Instructions

### Database Setup

1. Install PostgreSQL and create database:
```bash
createdb smartbuy
```

2. Run the schema:
```bash
psql smartbuy < backend/src/main/resources/schema.sql
```

### Backend Setup

1. Navigate to backend directory:
```bash
cd backend
```

2. Update `src/main/resources/application.properties`:
   - Set your PostgreSQL credentials
   - Add your ATTOM API key

3. Run the Spring Boot application:
```bash
./mvnw spring-boot:run
```

Backend will run on `http://localhost:8080`

### Frontend Setup

1. Navigate to frontend directory:
```bash
cd frontend
```

2. Install dependencies:
```bash
npm install
```

3. Start development server:
```bash
npm run dev
```

Frontend will run on `http://localhost:5173`

## Features

- 🏠 **Smart Property Scoring** - Automated scoring based on price, space, safety, and schools
- 📊 **Comparison Dashboard** - Side-by-side comparison of multiple properties
- 🎯 **Priority Modes** - Customize scoring weights (Balanced, Budget-Driven, Safety First, Education First)
- 🔍 **ATTOM API Integration** - Real-time property data from ATTOM Data Solutions
- 📱 **Responsive Design** - Modern, mobile-friendly interface

## Usage

1. **Create Buyer Profile**: Set your budget, space requirements, and priorities
2. **Add Properties**: Enter property addresses to compare
3. **View Rankings**: See properties ranked by SmartScore with detailed breakdowns
4. **Make Decision**: Use the insights to choose your ideal property

## Scoring Algorithm

Properties are scored on a 0-100 scale across four dimensions:
- **Price Fit** (weighted by priority mode)
- **Space Fit** (bedroom/bathroom requirements)
- **Crime Safety** (neighborhood safety index)
- **School Quality** (nearby school ratings)

Deal Breaker Rule: If space fit or crime safety scores 0, total score is capped at 40.

## Tech Stack

**Backend:**
- Spring Boot 3.2
- PostgreSQL
- ATTOM API

**Frontend:**
- React 18
- TypeScript
- Vite
- Axios

## License

MIT
