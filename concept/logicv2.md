# **NestScore™ 智能评分引擎 v2.1 (Technical Specification)**

**版本**: 2.1 (Final MVP Logic)
**适用阶段**: Capstone Project MVP

**核心理念**: 引入“基准分 (Baseline)”、“一票否决 (Deal Breaker)”及“总分封顶惩罚 (Total Score Cap)”机制，精准模拟真实购房决策心理。

---

## **1. 核心算法与顶层规则 (Core Algorithm & Top-Level Rules)**

#### **1.1. 核心算法：动态加权求和**
系统的基础得分由各维度加权求和得出：
$$
Score_{Base} = \sum (S_i \times W_i)
$$
其中，$S_i$ 是各维度的归一化得分，$W_i$ 是对应的权重。

#### **1.2. 顶层规则：总分封顶惩罚 (Total Score Cap Penalty)**
这是在所有计算完成后，最后执行的一条规则。

*   **定义**: 如果任意一个“核心硬指标” (财务、空间、通勤) 的单项得分 $S_i$ 为 **0**，最终总分将被强制封顶在 **45分**。
*   **公式**:
    ```
    if (S_afford == 0 || S_space == 0 || S_commute == 0):
        Score_Final = min(Score_Base, 45)
    else:
        Score_Final = Score_Base
    ```
*   **目的**: 明确警示用户该房源存在**致命缺陷**，避免高分误导。

---

## **2. 动态权重系统 (Dynamic Weighting System)**

为了简化用户操作并提供更智能的建议，系统内置了多种“购房人格”（Priority Mode）。用户可在App中一键切换，系统将根据预设的权重模板自动调整各维度的权重($W_i$)。

*   **默认模式 (Default Mode)**: **“平衡模式 (Balanced)”** 是系统的默认权重设置，适用于大多数普通购房者。
*   **预设模式 (Preset Modes)**:

| 权重模式 (Priority Mode) | 财务 ($W_{afford}$) | 空间 ($W_{space}$) | 通勤 ($W_{commute}$) | 学校 ($W_{school}$) | 适用人群 |
| :--- | :---: | :---: | :---: | :---: | :--- |
| **平衡模式 (Balanced)** | **0.4** | **0.2** | **0.2** | **0.2** | **默认 - 大多数普通购房者** |
| **学区至上 (Education First)** | 0.2 | 0.15 | 0.15 | **0.5** | 精准锁定学区房的家长 |
| **经济实用 (Budget Driven)** | **0.6** | 0.2 | 0.1 | 0.1 | 首次购房、预算敏感型 |
| **职场精英 (Commuter)** | 0.2 | 0.2 | **0.5** | 0.1 | 追求工作生活平衡的职场人士 |

---

## **3. 维度计算逻辑详解 (Dimension Logic)**

### **3.1. 财务可负担性 (Affordability) - $S_{afford}$**

*   **Deal Breaker**: 若 `Est_Payment` > `User_Budget` * 1.2 (超支 20%) → **Score = 0**。
*   **安全区 (`Payment` ≤ `Budget`)**: `min(100, 85 + ((User_Budget - Est_Payment) / User_Budget) * 100)`
*   **压力区 (`Payment` > `Budget`)**: `max(0, 85 - ((Est_Payment - User_Budget) / User_Budget) * 200)`

### **3.2. 空间匹配度 (Space Fit) - $S_{space}$**

*   初始分: 100 分。
*   卧室缺失 (重罚): 每少 1 间卧室，扣 **50** 分。
*   卫浴缺失 (轻罚): 每少 1 间卫浴，扣 **15** 分。
*   **Deal Breaker**: `max(0, 100 - 卧室惩罚 - 卫浴惩罚)`

### **3.3. 通勤效率 (Commute Efficiency) - $S_{commute}$**

*   **Deal Breaker**: 若 `Actual_Time` > 90 分钟 → **Score = 0**。
*   **达标区 (`Actual` ≤ `Target`)**: `min(100, 85 + (Target_Time - Actual_Time) * 0.5)`
*   **超标区 (`Actual` > `Target`)**: `max(0, 85 - (Actual_Time - Target_Time) * 1.5)`

### **3.4. 教育资源 (School Quality) - $S_{school}$**

*   若 `Needs_School` 为 **false**: 返回 **100**。
*   若 `Needs_School` 为 **true**: `School_Rating * 10`
