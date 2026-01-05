# **NestScore™ Scoring Engine: Technical Specification**

## **1. Overview**

The NestScore™ scoring engine is the core backend module of this project, designed to provide homebuyers with a data-driven and highly personalized tool for quantitative property evaluation. This engine avoids a fixed, one-size-fits-all scoring standard. Instead, it performs dynamic, real-time calculations based on the user's **Buyer Profile** and **Preferences (Weights)**, ensuring that each evaluation report accurately reflects the user's unique needs.

## **2. Core Algorithm: Dynamic Weighted Scoring Model**

The final score is calculated by a weighted sum of normalized scores from several core dimensions.

**General Formula:**
$$
Score_{Total} = \sum_{i=1}^{n} (S_i \times W_i)
$$

-   $S_i$: Represents the **normalized score** for the $i$-th dimension (on a scale of 0-100).
-   $W_i$: Represents the **user-defined weight** for the $i$-th dimension (the sum of all weights, $\sum W_i$, must equal 1.0).

For the MVP, we will implement four core dimensions, each with a reasonable default weight.

## **3. Core Dimension Calculation Logic**

### **3.1. Affordability ($S_{afford}$)**

-   **Default Weight**: 40%
-   **Objective**: To assess the pressure of the property's monthly payment on the user's cash flow, emphasizing financial health over just the total price.
-   **Inputs**:
    -   `Budget_max`: The user's defined maximum monthly payment.
    -   `Payment_est`: The property's estimated monthly payment.
-   **Calculation Logic**:
    -   **Safe Zone**: If `Payment_est` ≤ `Budget_max`, the score is **100**.
    -   **Stress Zone**: If `Payment_est` > `Budget_max`, a linear penalty is applied: for every **1%** the payment exceeds the budget, the score is reduced by **5** points.
-   **Normalization Formula**:
    $$
    S_{afford} = \max\left(0, 100 - \left(\frac{Payment_{est} - Budget_{max}}{Budget_{max}}\right) \times 500\right)
    $$

### **3.2. Space Fit ($S_{space}$)**

-   **Default Weight**: 20%
-   **Objective**: To evaluate whether the property's physical space meets the user's personalized living requirements (e.g., family members, home office).
-   **Inputs**:
    -   `Bed_target`: The user's desired number of bedrooms.
    -   `Bed_actual`: The property's actual number of bedrooms.
-   **Calculation Logic**:
    -   **Meets or Exceeds**: If `Bed_actual` ≥ `Bed_target`, the score is **100**.
    -   **Insufficient**: If `Bed_actual` < `Bed_target`, the score is reduced by **30** points for each missing bedroom.
-   **Normalization Formula**:
    $$
    S_{space} = \max(0, 100 - (Bed_{target} - Bed_{actual}) \times 30)
    $$

### **3.3. Commute Efficiency ($S_{commute}$)**

-   **Default Weight**: 20%
-   **Objective**: To translate geographical location into "time cost," directly reflecting the property's impact on the user's quality of life.
-   **Inputs**:
    -   `Time_target`: The user's ideal one-way commute time limit (in minutes).
    -   `Time_actual`: The actual commute time from the property to the destination (in minutes).
-   **Calculation Logic**:
    -   **Within Ideal Range**: If `Time_actual` ≤ `Time_target`, the score is **100**.
    -   **Exceeds Ideal Range**: For every **5** minutes the commute exceeds the ideal time, the score is reduced by **10** points.
-   **Normalization Formula**:
    $$
    S_{commute} = \max\left(0, 100 - \left(\frac{Time_{actual} - Time_{target}}{5}\right) \times 10\right)
    $$

### **3.4. School Quality ($S_{school}$)**

-   **Default Weight**: 20%
-   **Objective**: To provide a targeted evaluation for families with children or investors focused on the value of properties in good school districts.
-   **Inputs**:
    -   `School_Need`: Whether the user needs to consider school districts (Yes/No).
    -   `Rating_school`: The school rating for the property's district (on a scale of 1-10).
-   **Calculation Logic**:
    -   **No School Need**: If the user selects "No," this dimension will be excluded from the final score (its weight will be proportionally redistributed to other dimensions) or will be scored as **100**.
    -   **School Need**: If the user selects "Yes," the 1-10 school rating is directly mapped to a 0-100 scale.
-   **Normalization Formula**:
    $$
    S_{school} = Rating_{school} \times 10
    $$

## **4. Dynamic Weighting System**

To simplify the user experience and provide more intelligent recommendations, the system includes several built-in "Buyer Personas" (Priority Modes). Users can switch between these modes with a single click, and the system will automatically adjust the weights ($W_i$) of each dimension based on preset templates, quickly aligning the scoring with different user priorities.

| Priority Mode | Affordability ($W_{afford}$) | Space ($W_{space}$) | Commute ($W_{commute}$) | School ($W_{school}$) | Target User Profile |
| :--- | :---: | :---: | :---: | :---: | :--- |
| **Balanced** | 0.4 | 0.2 | 0.2 | 0.2 | The average homebuyer |
| **Education First** | 0.2 | 0.15 | 0.15 | **0.5** | Parents focused on top school districts |
| **Budget Driven** | **0.6** | 0.2 | 0.1 | 0.1 | First-time or budget-sensitive buyers |
| **Urban Professional** | 0.2 | 0.2 | **0.5** | 0.1 | Professionals prioritizing work-life balance |

