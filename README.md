# 🚀 Trading Scanner Platform

<p align="center">
  <img src="./docs/images/banner.svg" alt="Trading Scanner Platform Banner" width="100%">
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot">
  <img src="https://img.shields.io/badge/MongoDB-Database-47A248?style=for-the-badge&logo=mongodb&logoColor=white" alt="MongoDB">
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/Backend-100%25-success?style=for-the-badge" alt="Backend Status">
  <img src="https://img.shields.io/badge/License-Educational-lightgrey?style=for-the-badge" alt="License">
</p>

<p align="center">
  A production-grade <b>Stock Scanner Backend</b> built with <b>Java, Spring Boot, and MongoDB</b> — executes custom stock screeners, integrates live broker data, computes technical indicators, and lets users save, manage, and export scan results at scale.
</p>

<p align="center">
  <a href="#-key-features">Key Features</a> •
  <a href="#-screenshots">Screenshots</a> •
  <a href="#-tech-stack">Tech Stack</a> •
  <a href="#-project-architecture">Architecture</a> •
  <a href="#-getting-started">Getting Started</a> •
  <a href="#-api-overview">API</a> •
  <a href="#-roadmap">Roadmap</a>
</p>

---

## 📖 Overview

**Trading Scanner Platform** is a backend system that lets traders define custom, multi-condition stock screeners — combining price data and technical indicators like EMA, RSI, MACD, Supertrend, and Bollinger Bands — and run them across configurable stock universes (NIFTY 50 → NIFTY 500, BSE indices, or the full CASH universe of 7,000+ instruments).

It's built the way a real trading product would be: broker-independent market data, a pluggable indicator engine, a generic condition-evaluation engine, JWT-secured multi-user access with Google Sign-In, and saved/manageable scanners with exportable results — not a single-script prototype.

---

## ✨ Key Features

### 👤 User Management
- User registration & login
- Spring Security + JWT authentication
- 🔐 **Google OAuth 2.0 Login/Signup** — one-click sign-in and account creation using a Google account, alongside standard email/password auth
- Stateless, multi-user ready

### 📚 Stock Master Database
- Loads and stores NSE & BSE instruments from the Angel One Scrip Master
- Stores exchange, trading symbol, company name, instrument token, and type
- Exchange-aware symbol token mapping
- **7,295 / 7,313** StockMaster records successfully mapped and validated

### 🌍 Stock Universe Management

| 🟦 NSE | 🟧 BSE | 🟨 Indices |
|---|---|---|
| 🟦 NIFTY 50 / 100 / 200 / 500 | 🟧 BSE 100 | 🟨 Bank Nifty |
| 🟦 NIFTY Midcap 50 / 100 / 150 | 🟧 BSE 200 | 🟨 Fin Nifty |
| 🟦 NIFTY Smallcap 250 | 🟧 BSE 500 | |
| 🟦 NIFTY SmallMidcap 400 | | |
| 🟦 NIFTY Multicap 500 | | |
| 🟩 **CASH Universe** — all 7,295 valid stocks | | |

- Dedicated universe layer: entity, repository, CSV reader, seeder, and token-sync service
- **CASH universe** — dynamically built from all valid StockMaster records (7,295 stocks), no CSV required
- Exchange-aware synchronization between universes and the StockMaster collection

### 📡 Broker Integration — Angel One SmartAPI
- Login authentication with automatic session recovery
- Refresh-token handling and auto re-login on expiry
- Historic candle data fetching with retry mechanism
- Structured SLF4J logging and custom exception handling
- Architected so additional brokers can be added by implementing only a mapper + client — no core logic changes

### 📈 Broker-Independent Market Data Layer
- Internal candle model decoupled from broker-specific responses
- Generic timeframe enum and request/response mapping layer
- Reusable historical-candle-fetch pipeline shared across the platform

### 📊 Technical Indicator Engine
`EMA` · `SMA` · `RSI` · `MACD` · `Supertrend` · `ATR` · `Bollinger Bands` · `Donchian Channels` · `VWAP` · `Volume SMA` · `CCI` · `Williams %R`

- Modular calculator-per-indicator design
- Multi-output indicator support (MACD → line/signal/histogram, Bollinger/Donchian → upper/middle/lower)
- Automatic historical data fetch + date range resolution per indicator

### 🔍 Scanner Engine
- Dynamic, multi-condition scanner execution across any stock universe
- **ALL** / **ANY** condition-matching logic
- Generic comparison engine: Indicator ↔ Indicator, Indicator ↔ Price, Price ↔ Price, Indicator ↔ fixed value
- Loosely coupled design — new indicators or comparison types plug in without touching the core engine

### 💾 Saved Scanner Management
- **Create** a scanner from any condition set and save it against the user's account
- **Update** an existing saved scanner's name, universe, or conditions
- **Delete** saved scanners the user no longer needs
- **Run** a saved scanner on demand and get fresh live results without rebuilding it from scratch

### 📤 Export Module
- **Export scan results to Excel (`.xlsx`)** — one click turns a scanner run into a downloadable, shareable spreadsheet with matched symbols, prices, and indicator values
- Built for analysts and traders who want to review or archive scan output outside the platform

---

## 🖼 Screenshots

> These are original UI/architecture mockups created to visually represent how each module works — not live screenshots of a deployed frontend, since this repo is currently backend-only. Swap them out for real Postman/UI captures as you build the frontend — instructions are at the bottom of this section.

<p align="center">
  <img src="./docs/images/scanner-run-output.svg" alt="Scanner run output" width="85%"><br>
  <sub><b>Scanner Execution</b> — matched symbols against a custom multi-condition scan</sub>
</p>

<p align="center">
  <img src="./docs/images/saved-scanners.svg" alt="Saved scanners list" width="85%"><br>
  <sub><b>Saved Scanners</b> — create, update, delete, and re-run saved screeners</sub>
</p>

<p align="center">
  <img src="./docs/images/excel-export.svg" alt="Excel export output" width="85%"><br>
  <sub><b>Excel Export</b> — one-click download of scan results as a spreadsheet</sub>
</p>

<p align="center">
  <img src="./docs/images/architecture-diagram.svg" alt="System architecture diagram" width="95%"><br>
  <sub><b>System Architecture</b> — controller → service → broker/universe → MongoDB</sub>
</p>

**To replace these with real screenshots later:** run each flow in Postman or your frontend, capture it, and drop the images into `docs/images/` under the same filenames used above (`scanner-run-output`, `saved-scanners`, `excel-export`) — the README won't need any other changes.

---

## 🛠 Tech Stack

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java">
  <img src="https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot">
  <img src="https://img.shields.io/badge/Spring_Security-JWT-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white" alt="Spring Security">
  <img src="https://img.shields.io/badge/Google_OAuth_2.0-Sign--In-4285F4?style=for-the-badge&logo=google&logoColor=white" alt="Google OAuth">
  <img src="https://img.shields.io/badge/MongoDB-Database-47A248?style=for-the-badge&logo=mongodb&logoColor=white" alt="MongoDB">
  <img src="https://img.shields.io/badge/Maven-Build-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/Apache_POI-Excel_Export-C71A36?style=for-the-badge&logo=apache&logoColor=white" alt="Apache POI">
  <img src="https://img.shields.io/badge/SLF4J-Logging-000000?style=for-the-badge" alt="SLF4J">
  <img src="https://img.shields.io/badge/Git-F05032?style=for-the-badge&logo=git&logoColor=white" alt="Git">
  <img src="https://img.shields.io/badge/GitHub-181717?style=for-the-badge&logo=github&logoColor=white" alt="GitHub">
</p>

| Layer | Technology |
|---|---|
| 🧠 Language | ![Java](https://img.shields.io/badge/Java-21-ED8B00?logo=openjdk&logoColor=white) |
| ⚙️ Framework | ![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-6DB33F?logo=springboot&logoColor=white) |
| 🔐 Security | ![Spring Security](https://img.shields.io/badge/Spring_Security-JWT-6DB33F?logo=springsecurity&logoColor=white) ![Google OAuth](https://img.shields.io/badge/Google_OAuth_2.0-4285F4?logo=google&logoColor=white) |
| 🗄️ Database | ![MongoDB](https://img.shields.io/badge/MongoDB-Spring_Data-47A248?logo=mongodb&logoColor=white) |
| 🏗️ Build Tool | ![Maven](https://img.shields.io/badge/Maven-C71A36?logo=apachemaven&logoColor=white) |
| 📡 Broker API | ![Angel One](https://img.shields.io/badge/Angel_One-SmartAPI-2E5BFF) |
| 📤 Export | ![Apache POI](https://img.shields.io/badge/Apache_POI-Excel-C71A36?logo=apache&logoColor=white) |
| 📝 Logging | ![SLF4J](https://img.shields.io/badge/SLF4J-Logging-000000) |
| 🗂️ Version Control | ![Git](https://img.shields.io/badge/Git-F05032?logo=git&logoColor=white) ![GitHub](https://img.shields.io/badge/GitHub-181717?logo=github&logoColor=white) |

---

## 🏗 Project Architecture

- Layered Spring Boot architecture (Controller → Service → Repository)
- DTO, Mapper, and Repository patterns throughout
- Broker Abstraction Layer — isolates business logic from broker-specific APIs
- Generic Condition Evaluation Engine — powers scanner matching independent of indicator type
- Global exception handling + structured logging
- Designed for loose coupling: brokers, market data, indicators, scanners, and export are all independently extensible

### 📂 Project Structure

```text
src
└── main
    └── java
        └── com.lovish.tradingscanner
            ├── broker
            ├── client
            ├── config
            ├── controller
            ├── dto
            ├── entity
            ├── enums
            ├── exception
            ├── export              # Excel export module
            ├── indicators
            ├── mapper
            ├── marketdata
            ├── repository
            ├── scanner
            │   ├── ScannerEngineRequestDto
            │   ├── ScannerEngineResponseDto
            │   └── ScannerMatchDto
            ├── scannerEngine
            │   ├── ScannerEngine
            │   ├── ScannerEngineImpl
            │   ├── UniverseLoader
            │   ├── UniverseLoaderImpl
            │   ├── ConditionEvaluator
            │   └── ConditionEvaluatorImpl
            ├── savedscanner         # Create / Update / Delete / Run saved scanners
            ├── security             # JWT + Google OAuth 2.0
            ├── seeder
            ├── service
            └── util
```

---

## 🚀 Getting Started

### Prerequisites
- Java 21+
- Maven 3.9+
- MongoDB (local or Atlas)
- Angel One SmartAPI credentials (for live broker data)
- Google OAuth 2.0 Client ID & Secret (for Google Sign-In)

### Setup

```bash
# 1. Clone the repository
git clone https://github.com/iLovishSaluja/trading-scanner-platform.git
cd trading-scanner-platform

# 2. Configure application.yml / application.properties
# Set MongoDB URI, JWT secret, Angel One API credentials,
# and Google OAuth 2.0 client-id / client-secret

# 3. Build the project
mvn clean install

# 4. Run the application
mvn spring-boot:run
```

The API will be available at `http://localhost:8080` (adjust to your configured port).

> Add a `.env.example` or a sample `application-example.yml` to the repo so recruiters/contributors can spin this up without guessing your config keys.

---

## 📡 API Overview

> Fill this in with your real endpoints — a table like this is one of the fastest ways to impress a reviewer skimming the README.

| Method | Endpoint | Description |
|---|---|---|
| ![POST](https://img.shields.io/badge/POST-49cc90?style=for-the-badge) | `/api/auth/register` | Register a new user |
| ![POST](https://img.shields.io/badge/POST-49cc90?style=for-the-badge) | `/api/auth/login` | Authenticate and receive a JWT |
| ![POST](https://img.shields.io/badge/POST-49cc90?style=for-the-badge) | `/api/auth/google` | Login/signup using Google OAuth 2.0 |
| ![POST](https://img.shields.io/badge/POST-49cc90?style=for-the-badge) | `/api/scanner/run` | Run a scanner against a universe with given conditions |
| ![POST](https://img.shields.io/badge/POST-49cc90?style=for-the-badge) | `/api/scanners` | Save a new scanner |
| ![GET](https://img.shields.io/badge/GET-61affe?style=for-the-badge) | `/api/scanners` | List the user's saved scanners |
| ![PUT](https://img.shields.io/badge/PUT-fca130?style=for-the-badge) | `/api/scanners/{id}` | Update a saved scanner |
| ![DELETE](https://img.shields.io/badge/DELETE-f93e3e?style=for-the-badge) | `/api/scanners/{id}` | Delete a saved scanner |
| ![POST](https://img.shields.io/badge/POST-49cc90?style=for-the-badge) | `/api/scanners/{id}/run` | Run a saved scanner and get live results |
| ![GET](https://img.shields.io/badge/GET-61affe?style=for-the-badge) | `/api/scanners/{id}/export/excel` | Export scan results as an Excel file |

---

## 🧪 Validation & Testing

- Angel One Scrip Master downloaded and processed — **152,044** total instruments validated
- NSE and BSE instrument mappings validated end-to-end
- **7,295 / 7,313** StockMaster records successfully populated with valid symbol tokens
- NIFTY and BSE universe synchronization validated
- CASH universe generated and validated with 7,295 stocks
- Saved scanner CRUD (create, update, delete, run) validated end-to-end
- Excel export validated against multiple scanner result sets
- Google OAuth 2.0 login/signup flow validated end-to-end
- Universe and scanner data persisted and verified in MongoDB

---

## 📈 Development Status

| Module | Status |
|---|:---:|
| Project Setup | ✅ |
| Authentication (Spring Security + JWT) | ✅ |
| Google OAuth 2.0 Login/Signup | ✅ |
| Stock Master & Token Mapping | ✅ |
| NSE/BSE Instrument Mapping | ✅ |
| Universe Management & Sync | ✅ |
| CASH Universe | ✅ |
| Angel SmartAPI Integration | ✅ |
| Market Data Layer | ✅ |
| Session Recovery & Retry | ✅ |
| Technical Indicator Engine | ✅ |
| Scanner Engine (ALL/ANY, generic comparisons) | ✅ |
| Saved Scanners — Create / Update / Delete / Run | ✅ |
| Excel Export | ✅ |
| **Backend** | **✅ 100%** |
| React Frontend | ⏳ Planned |

---

## 🔮 Version 1 Roadmap

- ✅ Project architecture and Spring Boot backend setup
- ✅ MongoDB database integration and data persistence
- ✅ User registration and email/password authentication
- ✅ JWT-based authentication and authorization
- ✅ Google OAuth 2.0 login and signup
- ✅ Angel One SmartAPI broker integration
- ✅ NSE & BSE stock master database and token mapping
- ✅ Configurable stock universe management
- ✅ Broker-independent market data abstraction
- ✅ Technical indicator calculation engine
- ✅ Dynamic multi-condition stock scanner engine
- ✅ Saved scanner CRUD and re-execution
- ✅ Excel export for scanner results
- ✅ Backend validation, testing, logging, and exception handling

---

## 🎯 Vision

To build a scalable, production-grade stock scanning platform that lets traders create custom screeners, run them across thousands of stocks in seconds, manage and re-run saved strategies, export results for analysis, and eventually scale to multi-broker, real-time, enterprise-level architecture.

---

## 📜 License

This project is developed for **educational and portfolio purposes**.

---

## 👨‍💻 Author

**Lavish Saluja**
B.Tech Computer Science Engineering Student
Java • Spring Boot • MongoDB • Backend Development

Building a production-grade stock scanner platform completely from scratch.

📫 GitHub: [@iLovishSaluja](https://github.com/iLovishSaluja)

---

<p align="center">⭐ If you find this project interesting, consider giving it a star on GitHub!</p>
