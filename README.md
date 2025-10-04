# Banking Pro Sim (Professional UI + Features)

This is a fully working demo of a banking/payment simulation with:
- Spring Boot backend (JWT auth, user/wallet/transaction services)
- H2 in-memory DB (for quick local testing)
- Polished frontend with animations and UX

## Run locally
1. Java 17+ and Maven installed.
2. Build: `mvn clean package -DskipTests`
3. Run: `java -jar target/banking-pro-sim-0.1.0.jar`
4. Open: `http://localhost:8080`

## Features
- Register / Login (JWT)
- Wallet per user (seeded 1000.00)
- Check balance, Deposit, Withdraw
- Send money with optional note
- Transaction history

## Notes
- JWT secret is in `application.yml` for demo. Change for production.
- Switch to MySQL/Postgres by updating `application.yml` and JDBC settings.
