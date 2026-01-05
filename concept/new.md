# Project Selection
We have chosen **Project 2: SmartBuy** as our capstone project.

---

## 1. Backend Scoring Logic

### Core Philosophy
The SmartBuy scoring engine evaluates the overall relative value of residential properties by performing a customizable, weighted comparison across four core dimensions:

- **Price**
- **Space**
- **Safety**
- **School Quality**

All scoring logic is custom-built and implemented in the backend to ensure transparency, flexibility, and extensibility.

---

### 1.1 Core Algorithm: Dynamic Weighted Sum

$$
Score_{Total} = \sum (S_i \times W_i)
$$

Where:
- \(S_i\) is the normalized score (0–100) for each dimension
- \(W_i\) is the dynamically selected weight based on the user’s priority mode

---

### 1.2 Top-Level Rule: Total Score Cap Penalty

**Rule Definition:**  
If either **Space Fit** or **Crime Safety** receives a score of **0**, the final total score is capped at **40**, regardless of other scores.

**Rationale:**  
Space adequacy and neighborhood safety are treated as non-negotiable deal breakers in the home-buying decision process.

---

### 1.3 Scoring Dimensions Overview

| Dimension | Symbol | Description |
|--------|--------|-------------|
| Price Fit | \(S_{price}\) | Measures how competitively priced a home is relative to other options |
| Space Fit | \(S_{space}\) | Evaluates whether bedroom and bathroom needs are met |
| Crime Safety | \(S_{crime}\) | Assesses neighborhood safety using crime risk indicators |
| School Quality | \(S_{school}\) | Evaluates nearby school quality based on user requirements |

---

### 1.4 Dynamic Weighting System

#### Default Mode
**Balanced Mode** is the system default.

#### Preset Priority Modes

| Mode | Price | Space | Safety | School |
|---|---|---|---|---|
| Balanced | 0.40 | 0.25 | 0.20 | 0.15 |
| Budget Driven | 0.50 | 0.20 | 0.20 | 0.10 |
| Safety First | 0.25 | 0.15 | 0.50 | 0.10 |
| Education First | 0.20 | 0.15 | 0.15 | 0.50 |

---

### 1.5 Dimension Logic Details

#### 1.5.1 Price Fit Score (\(S_{price}\))

**Inputs:**
- \(AVM_i\): Estimated value of the house  
- \(AVM_{avg}\): Average AVM of all compared houses

**Relative Difference:**

$$
\Delta = \frac{|AVM_i - AVM_{avg}|}{AVM_{avg}}
$$

**Tiered Scoring Rules:**

$$
S_{price} =
\begin{cases}
100, & \text{if } \Delta < 0.05 \\
90, & \text{if } 0.05 \le \Delta < 0.10 \\
80, & \text{if } 0.10 \le \Delta < 0.15 \\
70, & \text{if } 0.15 \le \Delta < 0.20 \\
60, & \text{if } \Delta \ge 0.20
\end{cases}
$$

---

#### 1.5.2 Space Fit (\(S_{space}\))

- Starts at 100 points  
- Bedroom penalty: −50 per missing bedroom  
- Bathroom penalty: −15 per missing bathroom  

$$
S_{space} = \max(0, 100 - BedroomPenalty - BathroomPenalty)
$$

---

#### 1.5.3 Crime Safety Score (\(S_{crime}\))

**Input:** Community crime index \(C\)

$$
S_{crime} =
\begin{cases}
100, & C < 35 \\
90, & 35 \le C < 50 \\
75, & 50 \le C < 65 \\
60, & 65 \le C < 80 \\
0, & C \ge 80
\end{cases}
$$

---

#### 1.5.4 School Quality (\(S_{school}\))

- If `Needs_School = false` → 100  
- If `Needs_School = true`:

$$
S_{school} = SchoolRating \times 10
$$

---

## 2. Data Sources & API Validation

### External Data Provider
- **ATTOM Data Solutions**
- https://api.developer.attomdata.com
- 30-day free tier for development and testing

All APIs have been tested and verified. External APIs are used exclusively by the backend and abstracted from the front-end.

### Key ATTOM Endpoints

#### 2.1 Property Basic Profile
- **Endpoint:** `GET /propertyapi/v1.0.0/property/basicprofile`  
- **Purpose:** Resolve an address to property identifiers  
- **Data Used:** `attomId`, `geoIdV4`

#### 2.2 Property Detail
- **Endpoint:** `GET /propertyapi/v1.0.0/property/detail`  
- **Purpose:** Retrieve property type information such as how many rooms, bathrooms  
- **Data Used:** `summary.proptype`

#### 2.3 Automated Valuation Model (AVM)
- **Endpoint:** `GET /propertyapi/v1.0.0/avm/detail`  
- **Purpose:** Retrieve estimated home value for price comparison  
- **Data Used:** `avm.amount.value`

#### 2.4 Property Detail with Schools
- **Endpoint:** `GET /propertyapi/v1.0.0/property/detailwithschools`  
- **Purpose:** Retrieve nearby school information  
- **Data Used:** School ratings (aggregated score)

#### 2.5 Neighborhood Community (Crime)
- **Endpoint:** `GET /v4/neighborhood/community`  
- **Purpose:** Retrieve neighborhood crime indicators  
- **Data Used:** Crime level or risk index

---

## 3. MVP Feature Set

- **Buyer Profile Setup**
  - Financial constraints (Property price, Max Monthly Payment – Optional)
  - Space requirements (Target Bedrooms/Bathrooms)
  - Crime rate and safety concerns
  - Priority Mode: a selection (e.g., "Balanced", "Budget Driven", "School First") that adjusts scoring weights in the backend

- **Add House Options**
  - User can add a house simply by entering the address
  - Backend calls ATTOM API to populate details (Beds, Baths, SqFt)

- **SmartScore Generation**
  - Generates a score (0–100) for each house
  - Scores broken down by Price, Space, Crime, and Schools
  - Deal Breaker Logic: if a critical metric (like Affordability) fails completely, total score is capped to indicate a mismatch

- **View Smart Ranked List**
  - Houses displayed in list format, sorted by Total Score by default (best option highlighted at top)
  - Users can toggle sorting by Price or Square Footage
  - Visual cues (green/red indicators) warn if a metric (e.g., Commute Time) exceeds user-defined limits

---

## 4. Potential Additional Features

- Deep Community Data Integration: Add air conditional, community statistics and proximity analysis for amenities (supermarkets, parks) as additional scoring dimensions.


- The users can create a secure account and log in to save their home-buying project.

---

## 5. Technical Stack

### Front-End
- React.js
- TypeScript
- React Router
- Axios / Fetch

### Back-End
- Java
- Spring Boot
- Spring Web (REST APIs)

### Database
- PostgreSQL (single database choice for consistency)

---

## 6. Scoring Output

- All user-entered houses are automatically scored
- Houses are ranked from highest to lowest score
- Each house includes:
  - A numeric score
  - A clear, human-readable explanation of how the score was calculated
