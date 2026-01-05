# Backend Setup Guide

## Current Status

✅ **Completed:**
- PostgreSQL database `smartbuy` created
- All tables created (buyer_profiles, properties, property_scores)
- Mock ATTOM API service added (no API key needed for testing)
- All backend code written

❌ **Missing Dependencies:**
- Java 17 or higher
- Maven

## Installation Instructions

### Install Java 17
```bash
brew install openjdk@17
```

### Install Maven
```bash
brew install maven
```

### Verify Installation
```bash
java -version  # Should show Java 17+
mvn -version   # Should show Maven 3.x
```

## Starting the Backend

Once Java and Maven are installed:

```bash
cd /Users/liyan/ada/Developer/capstone/backend
mvn spring-boot:run
```

Backend will start on `http://localhost:8080`

## Testing Without Real ATTOM API

The mock service will automatically generate realistic fake data for any address you enter, so you can test the full application workflow without an API key!
