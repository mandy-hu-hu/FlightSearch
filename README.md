# FlightSearch Validation Program  

---

## Overview
This project implements the `runFlightSearch()` method in Java to **validate flight search inputs** such as passenger counts, seating classes, airport codes, and travel dates.  
It enforces strict business rules before initializing attributes and includes a **JUnit 5 test suite** that verifies each validation condition.

---

## Key Validations
- Total passengers must be **between 1 and 9**  
- **Children** cannot sit in emergency rows or first class  
- **Infants** cannot sit in emergency rows or business class  
- Each adult can accompany **≤ 2 children** and **1 infant**  
- Dates must be **strictly valid (“DD/MM/YYYY”)** and not in the past  
- Return date must be **after** departure date  
- Seating class must be one of: `economy`, `premium economy`, `business`, or `first`  
- Only **economy** can use emergency rows  
- Valid airports: `syd`, `mel`, `lax`, `cdg`, `del`, `pvg`, `doh`  
- Departure and destination airports **cannot be the same**

---

## File Structure

FlightSearch/
│
├── FlightSearch.java # Main class with runFlightSearch() validation logic
├── FlightSearchTest.java # JUnit 5 test cases
└── README.md # Project documentation


---

## How to Run

### Compile
```bash
javac FlightSearch.java
java FlightSearch
```

### Run Unit Tests
```bash
javac -cp .:junit-platform-console-standalone-1.10.0.jar *.java
java -jar junit-platform-console-standalone-1.10.0.jar -cp . --scan-classpath
```

Author

Name: [MENGTI-HU]
Institution: RMIT University
Date: October 2025
Repository: https://github.com/mandy-hu-hu/FlightSearch