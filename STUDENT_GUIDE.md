# Student guide: GitHub Education and Copilot code review

## Before the practice
1. Create or sign in to a personal GitHub account at https://github.com/. Enable two-factor authentication and keep recovery codes secure. Never share your password or verification codes.
2. Apply for GitHub Education at https://github.com/settings/education/benefits using your own University of Guelph student email and requested proof of enrolment. Approval and activation can take several days.
3. After approval, activate Copilot Student through the Education benefits page. See https://docs.github.com/en/copilot/how-tos/copilot-on-github/set-up-copilot/enable-copilot/set-up-for-students. Check your Copilot settings at https://github.com/settings/copilot.
4. Ensure Git and the course's Java tools are working: `git --version`, `java -version`, `javac -version`. Configure Git using your preferred GitHub username and GitHub-provided no-reply address if desired.
5. Do not buy a subscription for this course. Copilot Student activation alone does not guarantee the pull request review feature; the practice checks actual availability. If unavailable, use the approved human-review fallback with no penalty.

## 1. Create your private working repository
Open https://github.com/ENGG1420/ENGG1420-W27-Copilot-Practice. Select **Use this template → Create a new repository**. Select your personal account, name it `ENGG1420-W27-Copilot-Practice`, choose **Private**, and create it. If the template option is unavailable, download the starter ZIP, extract it, create a new empty private repository, and push the unchanged files as the initial commit before branching.

If working with others, use Settings → Collaborators to invite partners and course staff when needed; do not disclose student IDs. Verify invitations are accepted. Keep the working repository private; **never make a PR against the public teaching repository**.

## 2. Create a branch and write your initial code
Clone the URL of **your own private repository** (use Code → HTTPS). In a terminal:
```sh
git clone YOUR_PRIVATE_REPOSITORY_URL
cd ENGG1420-W27-Copilot-Practice
git switch -c practice-review
javac ParkingSession.java PracticeTests.java PracticeTeamTest.java
java PracticeTests
```
Read README.md. Correct at least one defect yourself with AI generation/completion disabled. Run the public tests and save the outcome.
```sh
git add ParkingSession.java
git commit -m "Student-written initial correction"
git rev-parse HEAD
git push -u origin practice-review
```
Record the full initial commit SHA. If you cannot authenticate Git, follow the university's Git instructions; do not paste tokens into chat, documents, or repositories.

## 3. Request feedback on your pull request
Open your private repository → Pull requests → New pull request. Choose base **main**, compare **practice-review**, and create a non-draft PR. Include the initial commit SHA, test results (including failures), and the intended behavior.

In the right-hand Reviewers section, choose **Copilot** and request a review. See https://docs.github.com/en/copilot/how-tos/use-copilot-agents/use-code-review. Read the comments; they may be incomplete or wrong.

**If Copilot is missing, cannot review, takes more than five minutes, or provides fewer than two useful review items, ask your TA or partner to supply equivalent concerns.** Record the actual source honestly. No subscription or paid credits are required for the approved fallback. During graded challenges a TA must approve fallback use.

## 4. Evaluate, revise and verify
For each of two concerns, identify the requirement, decide whether to accept/adapt/reject/mark already addressed, explain why, and connect the decision to a test or code trace. Record this in REVIEW_LOG.md. Make manual corrections only; do not accept generated code, use Fix with Copilot, enable AI autocomplete, or request generated tests.

Add your own meaningful test in PracticeTeamTest.java. Run both test programs. Commit and push the final changes:
```sh
git add ParkingSession.java PracticeTeamTest.java REVIEW_LOG.md
git commit -m "Evaluate review feedback and verify manually"
git push
git rev-parse HEAD
```
Record the final pre-merge SHA and keep your pull request and branch. If you merge, choose a merge commit, not squash or rebase; leave the branch available. The practice is ungraded and requires no submission. The future graded challenges have their own submission instructions.

## Need help?
Ask your TA during tutorial or lab. Show the error or missing Reviewers option, without disclosing passwords or tokens. Technical or licensing limitations do not reduce your grade when you follow the approved alternative.
