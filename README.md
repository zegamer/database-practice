
# Flight Scheduling & Pricing Strategy Backend
### A continuous learning project

I started this project to get a better understanding of Spring Boot, RESTful API design, database management with PostgreSQL, and Liquibase for schema migrations.
No vibecoding, just 

The initial focus is on managing airline flight schedules, with plans to expand into a dynamic pricing strategy platform for pricing analysts.

> Note: While I am good at a lot of things, I am not an expert in pricing strategies or airline management.  
> Also I suck at naming things. So if you see it, say it, sorted.

## 📋 Table of Contents
- [Current Features](#current-features)
- [Technology Stack](#technology-stack)
- [API Endpoints](#api-endpoints)
- [Future Roadmap](#future-roadmap)
- [Pricing Strategy Implementation Checklist](#pricing-strategy-implementation-checklist)

---  

## Current Features

✅ **Flight Management**
- Airline CRUD operations (not all implemented yet, see [API Endpoints](#api-endpoints))
- Flight information management
- Flight schedule tracking

✅ **Database Management**
- PostgreSQL database with Docker Compose
- Liquibase for database version control
- Automated schema migrations

✅ **RESTful API**
- Spring Boot REST controllers
- JPA/Hibernate for data persistence
- Repository pattern implementation

---  

## Technology Stack

- **Framework**: Spring Boot 3.x
- **Language**: Java 21+
- **Database**: PostgreSQL (via Docker)
- **Migration Tool**: Liquibase
- **ORM**: Hibernate/JPA
- **Build Tool**: Gradle
- **Containerization**: Docker Compose

---  

## Database Schema Overview

The application uses PostgreSQL with the `flight_history` schema.

**Core Entities:**
- **Airline** - Airline information (IATA/ICAO codes, country)
- **Flight Information** - Flight details (plane type, capacity, flight number)
    - *References:* Airline (many-to-one)
- **Flight Schedule** - Schedule information (departure/arrival times, airports)
    - *References:* Flight Information (many-to-one)

> See `src/main/resources/db/changelog/` for detailed schema definitions and migrations.
  
---  

## API Endpoints
> Not all implemented yet. And yet to create a proper Open API spec

### Airlines
- `GET /airlines` - List all airlines
- `GET /airlines/{icao_code}` - Get airline by ICAO code
- `POST /airlines` - Create new airline
- `PATCH /airlines/{icao_code}` - Update airline
- `DELETE /airlines/{icao_code}` - Delete airline

### Flight Information
- `GET /flights` - List all flight configurations
- `GET /flights/{flight_number}` - Get flight details by flight number
- `GET /flights/airline/{icao_code}` - Get all flights for an airline
- `POST /flights` - Create new flight configuration
- `PATCH /flights/{flight_number}` - Update flight configuration
- `DELETE /flights/{flight_number}` - Delete flight configuration

### Flight Schedules
- `GET /schedules` - List all flight schedules with filter query parameters
- `POST /schedules` - Create new flight schedule
- `PATCH /schedules/{schedule_id}` - Update a schedule
- `DELETE /schedules/{schedule_id}` - Delete a schedule
- (TBD) Additional endpoints for filtering by date, airport, etc.

---  

## Future Roadmap

### Pricing Strategy Expansion

I have no idea how to transform this into a pricing strategy platform for analysts, but I like to read and do stuff.  
I (& copilot) thought these features would be a good idea to implement.

**Pricing Tier Management**
- Define multiple pricing tiers (Economy, Premium, Business, First Class)
- Configure base prices, rules, and seat allocations per tier
- Dynamic seat inventory management

**Dynamic Pricing Rules**
- Demand-based pricing adjustments
- Time-to-departure pricing curves
- Seasonal pricing variations
- Remaining capacity-based pricing
- Promotional and surge pricing support

**Analyst Tools**
- API endpoints for pricing simulation
- "What-if" scenario analysis
- Price optimization recommendations
- A/B testing framework for pricing strategies

**Analytics & Reporting**
- Revenue analysis dashboards
- Tier occupancy metrics
- Price elasticity reports
- Competitor pricing comparison

**Integration**
- Real-time booking integration
- Automated price updates
- Revenue management system integration

**Audit & Compliance**
- Pricing change history
- Version control for pricing rules
- Rollback capabilities
- Compliance reporting

---  

## Pricing Strategy Implementation Checklist

### Phase 0: Project Setup
- [ ] **Application setup**
  - [x] Initialize Spring Boot project with necessary (initial) dependencies
  - [x] Set up PostgreSQL database with Docker Compose
  - [x] Configure Liquibase for database migrations
  - [x] Create default open api spec
  - [x] Create base packages (controller, service, repository, model, dto)
  - [x] Create base entities for Airline, Flight Information, Flight Schedule
  - [ ] Implement basic CRUD APIs for Airlines, Flights, and Schedules
- [ ] **Testing and error handling**
  - [ ] Implement basic error handling and logging
  - [ ] Write unit tests for initial entities and services
  - [ ] Set up integration testing framework

### Phase 1: Foundation & Data Model
- [ ] **Database Schema Design**
    - [ ] Create `pricing_tier` table (tier_name, tier_code, description)
    - [ ] Create `seat_inventory` table (flight_schedule_id, tier_id, total_seats, available_seats)
    - [ ] Create `base_pricing` table (flight_id, tier_id, base_price, currency)
    - [ ] Create `pricing_rule` table (rule_name, rule_type, parameters, priority)
    - [ ] Create `pricing_rule_assignment` table (flight_id, rule_id, active, start_date, end_date)
    - [ ] Create `price_history` table (flight_schedule_id, tier_id, calculated_price, timestamp, rule_snapshot)
    - [ ] Add Liquibase changelogs for all new tables
    - [ ] Add appropriate indexes for query performance

- [ ] **Entity & Repository Layer**
    - [ ] Create `PricingTier` entity with JPA annotations
    - [ ] Create `SeatInventory` entity with relationships
    - [ ] Create `BasePricing` entity
    - [ ] Create `PricingRule` entity with JSON/JSONB for parameters
    - [ ] Create `PricingRuleAssignment` entity
    - [ ] Create `PriceHistory` entity for audit trail
    - [ ] Implement repositories for all entities
    - [ ] Add custom query methods (findByFlightScheduleId, findActivePricingRules, etc.)

### Phase 2: Core Pricing Logic
- [ ] **Pricing Service Layer**
    - [ ] Create `PricingTierService` for tier management
    - [ ] Create `PricingCalculationService` for price computation
    - [ ] Implement strategy pattern for different pricing rules
    - [ ] Create `DemandBasedPricingStrategy`
    - [ ] Create `TimeBasedPricingStrategy` (early bird, last minute)
    - [ ] Create `SeasonalPricingStrategy`
    - [ ] Create `CapacityBasedPricingStrategy`
    - [ ] Create `CompetitorPricingStrategy` (future integration)
    - [ ] Implement rule priority and composition logic
    - [ ] Add price floor and ceiling constraints
    - [ ] Create `PriceHistoryService` for audit logging

- [ ] **Seat Inventory Management**
    - [ ] Create `SeatInventoryService`
    - [ ] Implement seat allocation logic per tier
    - [ ] Add seat availability checks
    - [ ] Create seat blocking/release mechanisms
    - [ ] Add concurrent booking safeguards (optimistic locking)

### Phase 3: Analyst API Endpoints
- [ ] **Pricing Tier Management APIs**
    - [ ] `POST /api/pricing/tiers` - Create pricing tier
    - [ ] `GET /api/pricing/tiers` - List all tiers
    - [ ] `GET /api/pricing/tiers/{id}` - Get tier details
    - [ ] `PUT /api/pricing/tiers/{id}` - Update tier
    - [ ] `DELETE /api/pricing/tiers/{id}` - Delete tier

- [ ] **Base Pricing APIs**
    - [ ] `POST /api/pricing/base` - Set base price for flight/tier
    - [ ] `GET /api/pricing/base/flight/{flightId}` - Get base prices for flight
    - [ ] `PUT /api/pricing/base/{id}` - Update base price
    - [ ] `GET /api/pricing/base/bulk` - Bulk pricing upload endpoint

- [ ] **Pricing Rule Management APIs**
    - [ ] `POST /api/pricing/rules` - Create new pricing rule
    - [ ] `GET /api/pricing/rules` - List all rules
    - [ ] `GET /api/pricing/rules/{id}` - Get rule details
    - [ ] `PUT /api/pricing/rules/{id}` - Update rule
    - [ ] `DELETE /api/pricing/rules/{id}` - Deactivate rule
    - [ ] `POST /api/pricing/rules/{ruleId}/assign/{flightId}` - Assign rule to flight
    - [ ] `DELETE /api/pricing/rules/{ruleId}/assign/{flightId}` - Unassign rule

- [ ] **Pricing Calculation & Simulation APIs**
    - [ ] `GET /api/pricing/calculate/{scheduleId}` - Get current prices for a schedule
    - [ ] `POST /api/pricing/simulate` - Simulate pricing with custom parameters
    - [ ] `POST /api/pricing/what-if` - What-if scenario analysis
    - [ ] `GET /api/pricing/preview/{scheduleId}/{tierCode}` - Preview price for specific tier

- [ ] **Seat Inventory APIs**
    - [ ] `GET /api/inventory/{scheduleId}` - Get inventory for schedule
    - [ ] `PUT /api/inventory/{scheduleId}/tier/{tierId}` - Update seat allocation
    - [ ] `GET /api/inventory/availability/{scheduleId}` - Check seat availability

### Phase 4: Analytics & Reporting
- [ ] **Reporting Service Layer**
    - [ ] Create `RevenueAnalyticsService`
    - [ ] Create `PricePerformanceService`
    - [ ] Implement aggregation queries for metrics
    - [ ] Add date range filtering

- [ ] **Analytics APIs**
    - [ ] `GET /api/analytics/revenue` - Revenue by flight/tier/date range
    - [ ] `GET /api/analytics/occupancy` - Tier occupancy rates
    - [ ] `GET /api/analytics/price-performance` - Price vs. bookings correlation
    - [ ] `GET /api/analytics/rule-effectiveness` - Which rules drive revenue
    - [ ] `GET /api/analytics/price-history/{scheduleId}` - Price changes over time
    - [ ] `GET /api/analytics/demand-forecast` - Demand prediction (ML integration)

### Phase 5: Integration & Business Logic
- [ ] **Booking Integration**
    - [ ] Create `BookingService` or integrate with existing
    - [ ] Add price lock mechanism (temporary hold)
    - [ ] Implement real-time price retrieval during booking
    - [ ] Add seat inventory decrement on booking
    - [ ] Create booking confirmation with price snapshot
    - [ ] Add cancellation/refund price calculation

- [ ] **Event-Driven Updates**
    - [ ] Implement event listener for booking events
    - [ ] Add scheduled job for periodic price recalculation
    - [ ] Create webhook support for external integrations
    - [ ] Add cache invalidation on price updates

### Phase 6: Advanced Features
- [ ] **Audit & Compliance**
    - [ ] Enhance `PriceHistory` with detailed change tracking
    - [ ] Create `PricingAuditLog` for all analyst actions
    - [ ] Add versioning for pricing rules
    - [ ] Implement rollback functionality
    - [ ] Create compliance reports (price discrimination checks)
    - [ ] Add user attribution for all changes

- [ ] **Security & Authorization**
    - [ ] Add Spring Security configuration
    - [ ] Create role-based access (ANALYST, ADMIN, VIEWER)
    - [ ] Restrict pricing rule modifications to authorized users
    - [ ] Add API key authentication for external systems
    - [ ] Implement rate limiting

- [ ] **Validation & Error Handling**
    - [ ] Add DTO validation for all request bodies
    - [ ] Create custom exceptions (InvalidPriceException, etc.)
    - [ ] Implement global exception handler
    - [ ] Add meaningful error messages for analysts
    - [ ] Create validation for business rules (min price, max discount, etc.)

### Phase 7: Testing & Quality
- [ ] **Unit Testing**
    - [ ] Test all pricing calculation strategies
    - [ ] Test seat inventory logic
    - [ ] Test pricing rule composition
    - [ ] Mock external dependencies
    - [ ] Achieve >80% code coverage

- [ ] **Integration Testing**
    - [ ] Test API endpoints with TestRestTemplate
    - [ ] Test database transactions
    - [ ] Test Liquibase migrations
    - [ ] Test concurrent booking scenarios

- [ ] **Performance Testing**
    - [ ] Load test pricing calculation endpoints
    - [ ] Optimize database queries (add indexes)
    - [ ] Add caching layer (Redis) for frequently accessed prices
    - [ ] Test with realistic data volumes

### Phase 8: DevOps & Deployment
- [ ] **Documentation**
    - [ ] Generate OpenAPI/Swagger documentation
    - [ ] Create API usage guide for analysts
    - [ ] Document pricing rule DSL/parameters
    - [ ] Add code comments and JavaDocs

- [ ] **Monitoring & Observability**
    - [ ] Add application metrics (Micrometer/Actuator)
    - [ ] Configure logging (SLF4J + Logback)
    - [ ] Add health checks
    - [ ] Create dashboards (Grafana/Prometheus)
    - [ ] Add alerting for pricing anomalies

- [ ] **Deployment**
    - [ ] Create production-ready Docker image
    - [ ] Set up CI/CD pipeline
    - [ ] Configure environment-specific properties
    - [ ] Add database backup strategy
    - [ ] Create deployment documentation

### Phase 9: Machine Learning Integration (Advanced)
- [ ] **ML-Powered Pricing**
    - [ ] Integrate with ML service for demand forecasting
    - [ ] Implement price optimization algorithms
    - [ ] Add competitor price scraping and analysis
    - [ ] Create A/B testing framework for pricing experiments
    - [ ] Build recommendation engine for optimal pricing

---  

## Learning Resources

Copilot suggested learning topics
- **Spring Boot Best Practices**: Controllers, Services, DTOs, Exception Handling
- **JPA/Hibernate**: Lazy vs. Eager loading, N+1 problem, Query optimization
- **Database Design**: Normalization, indexing, constraints
- **REST API Design**: Resource naming, HTTP methods, status codes
- **Testing**: Unit tests (JUnit), Integration tests (Wiremock, Testcontainers)
- **Design Patterns**: Strategy pattern, Factory pattern, Repository pattern
- **Liquibase**: Database versioning and migration strategies
- **Docker**: Containerization, Docker Compose for multi-container apps
- **Performance Tuning**: Caching strategies, query optimization
- **Hosting**: Kubernetes
- **Monitoring**: Prometheus, Grafana, ELK stack

Good to do:
- **Machine Learning Basics**: Demand forecasting, price optimization algorithms
- **DevOps**: CI/CD pipelines, automated testing, deployment strategies
- **Security**: Spring Security, OAuth2, JWT (AWS, Azure or GCP hosted active directory)

  
---  

## Contributing

This is simply my personal learning project. Feel free to fork and experiment! Hit [me](email:mak17593@outlook.com) up if you want to collaborate.
  
---  

## License

MIT License - Use for learning purposes
