# Set 2: Healthcare Reporting Repository – Rebase, Revert & Branching Strategy

## 1. Branching, Conventional Commits & Amend
```bash
git clone <repo-url>
git checkout -b develop
git checkout -b feature/monthly-discharge-report
git commit -m "feat: add discharge query"
git commit --amend -m "feat: add monthly discharge summary report query"
```

## 2. Rebase & Merge (Merge Commit vs Fast-Forward)
```bash
git checkout feature/monthly-discharge-report
git rebase develop
# Fast-forward merge:
git checkout develop && git merge --ff-only feature/monthly-discharge-report
# Explicit merge commit:
git merge --no-ff feature/monthly-discharge-report
```
- **History Difference:** Fast-forward produces a linear history; `--no-ff` preserves a merge bubble showing when the feature branch was integrated.

## 3. Tagging & Safe Undo (`git revert` vs `git reset`)
```bash
git tag -a v1.0.0 -m "Release v1.0.0: Monthly Discharge Report"
git push origin v1.0.0
# Undo faulty commit on shared branch safely:
git revert <faulty-commit-hash>
```
- **Why `revert` instead of `reset`:** `git reset` rewrites shared commit history, breaking teammates' local branches; `git revert` appends a new inverse commit preserving auditability.

## 4. Branching Strategy Recommendation: **GitFlow**
For a healthcare analytics team where **release stability matters more than speed**:
1. Dedicated `develop` and `release/*` branches allow thorough QA/UAT sign-off without blocking ongoing feature work.
2. `main` always reflects production-certified, tagged (`v1.0.0`) releases.
3. `hotfix/*` branches enable urgent production patches without shipping unfinished `develop` features.
