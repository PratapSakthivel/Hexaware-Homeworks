# Set 1: Payments Service Repository – Git Workflow & Recovery

## 1. Repository Initialization & 5 Meaningful Commits
```bash
git init
git config user.name "PratapSakthivel"
git config user.email "pratapssakthivel@gmail.com"
# Added Java .gitignore (target/, *.class, .idea/, *.log)
git add .gitignore && git commit -m "chore: add Java .gitignore"
git commit -m "feat: add Payment entity and status enum"
git commit -m "feat: implement PaymentService validation"
git commit -m "test: add JUnit tests for PaymentService"
git commit -m "docs: add API usage README"
```

## 2. Feature Branch & Pull Request
```bash
git checkout -b feature/refund-validation
# Implement refund validation & tests
git push -u origin feature/refund-validation
# Raised PR: "feat: validate refund amount and transaction window"
```

## 3. Peer PR Review Comments (5 Written Comments)
1. **Naming:** Rename `doCheck()` to `validateRefundEligibility()` for domain clarity.
2. **Logic:** Ensure `refundAmount <= originalAmount` check uses `BigDecimal.compareTo()` instead of `double`.
3. **Error Handling:** Throw `InvalidRefundException` instead of returning `null`.
4. **Tests:** Add boundary test when `refundAmount == originalAmount`.
5. **Readability:** Extract nested `if` blocks into early-return guard clauses.

## 4. Merge Conflict Resolution, Stash & Reflog Recovery
- **3-File Merge Conflict:** Resolved `PaymentService.java`, `RefundValidator.java`, and `application.properties` by accepting both feature validations and hotfix timeout configs, then `git add` + `git commit`.
- **Stash for Urgent Hotfix:** `git stash push -m "wip: refund-audit"` -> `git checkout main` -> fix hotfix -> `git checkout feature/refund-validation` -> `git stash pop`.
- **Reflog Recovery:** `git reflog` -> located deleted commit hash `a1b2c3d` -> `git reset --hard a1b2c3d` (or `git cherry-pick a1b2c3d`).

## 5. Sample `git log --oneline --graph`
```text
*   9f8e7d6 (HEAD -> main) Merge pull request #12 from feature/refund-validation
|\  
| * 4c5d6e7 feat: add refund window validation
| * 1a2b3c4 test: add refund boundary unit tests
|/  
* 0a1b2c3 hotfix: fix null pointer in gateway timeout
* 8e7d6c5 chore: add Java .gitignore
```
