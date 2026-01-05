# houseScoring Engine  (score logic)

**Core Philosophy**: To accurately simulate real-world home-buying psychology by introducing a "Baseline Score," "Deal Breakers," and a "Total Score Cap Penalty."

---

## **1. Core Algorithm & Top-Level Rules**

#### **1.1. Core Algorithm: Dynamic Weighted Sum**
The base score is calculated by the weighted sum of all dimensions:
$$
Score_{Base} = \sum (S_i \times W_i)
$$
Where $S_i$ is the normalized score for each dimension and $W_i$ is its corresponding weight.

#### **1.2. Top-Level Rule: Total Score Cap Penalty**
This is the final rule executed after all base calculations are complete.

*   **Definition**: If any "core hard indicator" (Affordability, Space, Commute) has an individual score $S_i$ of **0**, the final total score will be capped at **45**.
*   **Formula**:
    ```
    if (S_afford == 0 || S_space == 0 || S_commute == 0):
        Score_Final = min(Score_Base, 45)
    else:
        Score_Final = Score_Base
    ```
*   **Purpose**: To explicitly warn the user of a **critical flaw** in the property.

---

## **2. Dynamic Weighting System**

To simplify user experience, the system features "Priority Modes" (Buyer Personas). Users can switch between modes with a single click, and the system will automatically apply a preset weight template ($W_i$) to the scoring algorithm.

*   **Default Mode**: The **"Balanced"** mode is the system's default weight configuration, designed to suit the needs of the average homebuyer.
*   **Preset Modes**:

| Priority Mode | Affordability ($W_{afford}$) | Space ($W_{space}$) | Commute ($W_{commute}$) | School ($W_{school}$) | Target User Profile |
| :--- | :---: | :---: | :---: | :---: | :--- |
| **Balanced** | **0.4** | **0.2** | **0.2** | **0.2** | **Default - The average homebuyer** |
| **Education First** | 0.2 | 0.15 | 0.15 | **0.5** | Parents focused on top school districts |
| **Budget Driven** | **0.6** | 0.2 | 0.1 | 0.1 | First-time or budget-sensitive buyers |
| **Urban Professional** | 0.2 | 0.2 | **0.5** | 0.1 | Professionals prioritizing work-life balance |

---

## **3. Dimension Logic Details**

### **3.1. Affordability ($S_{afford}$)**

*   **Deal Breaker**: If `Est_Payment` > `User_Budget` * 1.2 → **Score = 0**.
*   **Safe Zone (`Payment` ≤ `Budget`)**: `min(100, 85 + ((User_Budget - Est_Payment) / User_Budget) * 100)`
*   **Stress Zone (`Payment` > `Budget`)**: `max(0, 85 - ((Est_Payment - User_Budget) / User_Budget) * 200)`

### **3.2. Space Fit ($S_{space}$)**

*   Starts at 100 points.
*   **Bedroom Penalty**: -50 points for each missing bedroom.
*   **Bathroom Penalty**: -15 points for each missing bathroom.
*   **Deal Breaker**: `max(0, 100 - Bedroom_Penalty - Bathroom_Penalty)`

### **3.3. Commute Efficiency ($S_{commute}$)**

*   **Deal Breaker**: If `Actual_Time` > 90 minutes → **Score = 0**.
*   **Ideal Zone (`Actual` ≤ `Target`)**: `min(100, 85 + (Target_Time - Actual_Time) * 0.5)`
*   **Tolerable Zone (`Actual` > `Target`)**: `max(0, 85 - (Actual_Time - Target_Time) * 1.5)`

### **3.4. School Quality ($S_{school}$)**

*   If `Needs_School` is **false**: Returns **100**.
*   If `Needs_School` is **true**: `School_Rating * 10`
