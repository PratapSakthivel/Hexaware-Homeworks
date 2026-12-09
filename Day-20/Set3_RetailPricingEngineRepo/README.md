# Set 3: Retail Pricing Engine Repository – Fork Sync, Bisect & Cherry-Pick

## 1. Fork & Upstream Sync
```bash
git clone https://github.com/PratapSakthivel/retail-pricing-engine.git
git remote add upstream https://github.com/org/retail-pricing-engine.git
git fetch upstream
git checkout main && git merge upstream/main
```

## 2. Feature Branch & PR Code-Review Checklist
- Branch: `feature/festive-discount`
- **Checklist:**
  - Correctness: Discount percentage capped at 40%.
  - Tests: JUnit 5 boundary tests pass.
  - Security: No hardcoded API keys or SQL injection.
  - Readability: Clean method names and Javadoc.

## 3. `git bisect`, `git stash` & `git cherry-pick`
```bash
git stash
git bisect start
git bisect bad HEAD
git bisect good v1.2.0
# Binary search identifies culprit commit e4f5a6b ("fix: rounding edge case")
git bisect reset
git cherry-pick <fix-commit-hash>
git stash pop
```

## 4. Branching Strategy Recommendation: **Trunk-Based Development**
For a retail tech team shipping **weekly price-rule changes** with `main` always deployable:
1. Short-lived feature branches (<1-2 days) merged directly to `main` via automated CI gates.
2. Eliminates long-lived merge conflicts on shared pricing files.
3. Supports rapid weekly (or daily) continuous delivery with feature flags.
