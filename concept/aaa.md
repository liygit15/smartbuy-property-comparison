# **NestScore™ Scoring Engine v3.2 (Technical Specification - Final)**

**Version**: 3.2 (Final with Sharpened Weights)
**Core Philosophy**: To evaluate the overall relative value of properties by conducting a comprehensive, customizable-weight comparison across the **four core dimensions: Price, Space, Safety, and School Quality**.

---

## **1. Core Algorithm**

#### **1.1. Core Algorithm: Dynamic Weighted Sum**
$$
Score_{Total} = \sum (S_i \times W_i)
$$

#### **1.2. Top-Level Rule: Total Score Cap Penalty**
*   **Definition**: If the individual score for "Space Fit" or "Crime Safety" ($S_i$) is **0**, the final total score will be capped at **45**.

---

## **2. Dynamic Weighting System (Final Version)**

*   **Default Mode**: The **"Balanced"** mode is the system's default weight configuration.
*   **Preset Modes**:

| Priority Mode | Price ($W_{price}$) | Space ($W_{space}$) | Safety ($W_{safety}$) | School ($W_{school}$) | Target User Profile |
| :--- | :---: | :---: | :---: | :---: | :--- |
| **Balanced** | **0.4** | 0.25 | 0.2 | 0.15 | **Default - Considers all factors** |
| **Budget Driven** | **0.5** | 0.2 | 0.2 | 0.1 | First-time buyers, most sensitive to price |
| **Safety First** | 0.25 | 0.15 | **0.5** | 0.1 | Families with high community safety standards |
| **Education First** | 0.2 | 0.15 | 0.15 | **0.5** | Families prioritizing their children's education |

---

## **3. Dimension Logic Details (v3.2)**

### **3.1. Price Fit Score ($S_{price}$)**

*   **Inputs**: `AVM_i` (current house AVM), `AVM_avg` (average AVM of all options)
*   **Calculate Relative Difference Ratio (Δ)**:
    $$
    \Delta = \frac{|AVM_i - AVM_{avg}|}{AVM_{avg}}
    $$
*   **Tiered Scoring Rules**:
    *   If `Δ < 5%` → **$S_{price} = 100$**
    *   If `5% ≤ Δ < 10%` → **$S_{price} = 90$**
    *   If `10% ≤ Δ < 15%` → **$S_{price} = 80$**
    *   If `15% ≤ Δ < 20%` → **$S_{price} = 70$**
    *   If `Δ ≥ 20%` → **$S_{price} = 60$**

### **3.2. Space Fit ($S_{space}$)**

*   **Logic**:
    *   Starts at 100 points.
    *   **Bedroom Penalty**: -50 points for each missing bedroom.
    *   **Bathroom Penalty**: -15 points for each missing bathroom.
    *   **Deal Breaker**: `max(0, 100 - Bedroom_Penalty - Bathroom_Penalty)`

### **3.3. Crime Safety Score ($S_{crime}$)**

*   **Input**: `C` = The community crime index.
*   **Tiered Scoring Rules (Inverse Mapping)**:
    *   **Very Safe**: If `C < 35` → **$S_{crime} = 100$**
    *   **Low Risk**: If `35 ≤ C < 50` → **$S_{crime} = 90$**
    *   **Moderate Risk**: If `50 ≤ C < 65` → **$S_{crime} = 75$**
    *   **High Risk**: If `65 ≤ C < 80` → **$S_{crime} = 60$**
    *   **Very Unsafe (Deal Breaker)**: If `C ≥ 80` → **$S_{crime} = 0$**

### **3.4. School Quality ($S_{school}$)**

*   **Logic**:
    *   If `Needs_School` is **false**: Returns **100**.
    *   If `Needs_School` is **true**: `School_Rating * 10`
