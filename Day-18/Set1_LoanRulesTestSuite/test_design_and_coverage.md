# Set 1: Loan Rules Test Suite – Design Table & Coverage Report

| Test Case | Type | Input | Expected |
|:---|:---|:---|:---|
| TC01 | Positive | Age 28, Score 810, EMI 25% | APPROVED |
| TC02 | Boundary | Age 21 / 60 | APPROVED |
| TC03 | Negative | Age 20 / 61 | REJECTED |
| TC04 | Edge | Income <= 0 | IllegalArgumentException |

- **JaCoCo Coverage Note:** >90% line/branch coverage confirms tests executed the code, but does not prove all business invariants or edge-case assertions are meaningful.
