# ENGG*1420 W27 — Copilot code-review practice

**Ungraded | 25–35 minutes | Java | No CourseLink submission or grade**

Learn the Git/GitHub and code-review workflow before Challenge 1 (February 12, 2027). This exercise is deliberately simpler and separate from the five graded challenges. Work with a partner or your eventual project team if available; each student should understand every step.

Read [STUDENT_GUIDE.md](STUDENT_GUIDE.md) first. Use this template to create a **private** repository in your own account; do not open a pull request against this public teaching repository.

## Exercise: Campus parking fee calculator

The starter class `ParkingSession` compiles but contains deliberate defects. It must follow this specification:

- Constructor: accept a duration of 1–480 minutes inclusive; otherwise throw `IllegalArgumentException`. Store the duration privately.
- `feeCents()`: bill once per started 30-minute block, at 150 cents per block. There is no free grace period or daily cap.
- `extend(int extraMinutes)`: accept a positive extension only if the new duration does not exceed 480. Return true and update the duration when accepted; otherwise return false and leave the state unchanged.
- `getMinutes()`: return the current duration.

Examples: 1 or 30 minutes costs 150 cents; 31 minutes costs 300 cents. A 470-minute session can extend by 10 minutes, but cannot extend by 11 minutes.

## Do the exercise

1. Copy the template to your own private repository, clone it, and branch from `main` (see the guide).
2. Run the supplied tests before editing. Some tests should fail. **Do not modify the supplied tests.**
3. Identify and manually correct at least one defect. Run the tests again and commit your own initial change.
4. Push your branch, create a pull request against your own repository's `main`, and request Copilot code review (or the approved substitute).
5. Examine at least two review concerns. If Copilot provides fewer than two, ask your partner or TA for the remaining concern. Accept, adapt, reject, or mark already addressed; explain your reasoning with evidence in `REVIEW_LOG.md`. Do not use AI to write fixes or tests.
6. Correct remaining defects yourselves, add one meaningful team-authored test in `PracticeTeamTest.java`, and rerun both test programs. Commit and push.
7. Keep your PR, commit history and review log. No marks are assigned and nothing needs to be submitted to CourseLink.

## Run the tests

Use JDK 11 or later (use the course's installed Java version).

```sh
javac ParkingSession.java PracticeTests.java PracticeTeamTest.java
java PracticeTests
java PracticeTeamTest
```

The starter public test run intentionally fails; the team test intentionally fails until replaced. Completion means all five supplied test groups pass, your own meaningful test passes, and your review decisions are recorded. You are not graded on the number of comments Copilot produces.

No AI-generated implementation, autocomplete, automated fixes, or AI-written tests; use AI only to review student-written code. Never post student IDs, university emails, or credentials in the repository.
