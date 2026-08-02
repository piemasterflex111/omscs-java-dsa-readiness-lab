# OMSCS Java and Data Structures Readiness Lab

[![CI](https://github.com/piemasterflex111/omscs-java-dsa-readiness-lab/actions/workflows/ci.yml/badge.svg)](https://github.com/piemasterflex111/omscs-java-dsa-readiness-lab/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-17-blue)
![Status](https://img.shields.io/badge/milestone-Gate%2001-orange)

An evidence-based active-learning system for building the Java, object-oriented
programming, data-structure, recursion, and Big-O foundations needed before
advanced graduate computer-science coursework.

This repository is intentionally **not a completed solutions repository**. The
exercise methods compile as explicit TODO stubs. The learner must implement the
algorithms, pass the automated tests, explain complexity, and pass a timed
closed-book assessment.

> Independent preparation project. It is not affiliated with or endorsed by
> Georgia Tech.

## Why this is a portfolio milestone

The project converts a vague goal—“prepare for a computer-science master’s
program”—into an auditable engineering workflow:

- bounded seven-day curriculum;
- Java 17 source exercises with stable public APIs;
- deterministic JUnit 5 test discovery;
- reproducible Bash build tooling;
- GitHub Actions continuous integration;
- objective grading and readiness gates;
- progress and evidence records rather than self-reported completion.

The initial scaffold was produced through a bounded, evidence-gated automation
workflow and then curated, compiled, tested, and packaged as a standalone
public repository.

## Repository structure

```text
.
├── .github/workflows/ci.yml
├── docs/
│   └── MILESTONE-01.md
├── modules/
│   └── gate-01-java-dsa/
│       ├── CLOSED_BOOK_ASSESSMENT.md
│       ├── EVIDENCE.md
│       ├── PROGRESS.csv
│       ├── README.md
│       ├── RUBRIC.md
│       ├── scripts/
│       └── src/
├── LICENSE
├── README.md
└── ROADMAP.md
```

## Quick start

Requirements: Linux or macOS shell, Java 17, `curl` or `wget`, and internet
access for the one-time JUnit console download.

```bash
git clone https://github.com/piemasterflex111/omscs-java-dsa-readiness-lab.git
cd omscs-java-dsa-readiness-lab

bash modules/gate-01-java-dsa/scripts/verify_structure.sh
bash modules/gate-01-java-dsa/scripts/test.sh
```

At the initial scaffold milestone, tests confirm that TODO methods are still
unimplemented. As exercises are completed, replace those placeholder assertions
with behavioral assertions described in the module instructions.

## Readiness gate

Gate 01 is complete only when all of these are true:

1. Every behavioral test passes.
2. The closed-book assessment score is at least 80%.
3. Every implemented operation has a written time- and space-complexity explanation.
4. The learner can rebuild the core structures without copying a prior solution.
5. `EVIDENCE.md` and `PROGRESS.csv` contain dated proof.

## Current milestone

**v0.1.0 — Gate 01 scaffold**

- curriculum and concept checklist established;
- Java exercise APIs created;
- JUnit test scaffold created;
- deterministic local and CI tooling added;
- rubric, assessment, evidence template, and roadmap published.

The next milestone is learner implementation and mastery evidence, not more
generated scaffolding.

## License

MIT. See [LICENSE](LICENSE).

## Degree-plan source of truth

The current auditable ten-course planning baseline is maintained in:

- [`docs/OMSCS_COURSE_PLAN_CONTRACT.md`](docs/OMSCS_COURSE_PLAN_CONTRACT.md)
- [`docs/omscs-course-plan.yaml`](docs/omscs-course-plan.yaml)
- [`docs/COURSE_PLAN_CHANGELOG.md`](docs/COURSE_PLAN_CHANGELOG.md)

Course substitutions require a dated change record, official-source verification, owner approval, a contract-version update, and a Git commit.
