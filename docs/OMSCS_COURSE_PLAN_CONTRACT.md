# OMSCS Course Plan Contract

**Contract ID:** OMSCS-PLAN-2026-08-02-v1.0  
**Owner:** Payam Adloo  
**Program:** Georgia Tech Online Master of Science in Computer Science  
**Specialization:** Artificial Intelligence  
**Target entry:** Spring 2027  
**Status:** Approved planning baseline, subject to registration-time verification  
**Effective date:** 2026-08-02

## Purpose

This file is the auditable source of truth for the ten-course plan. It separates pre-degree preparation from degree-credit courses and prohibits undocumented substitutions. Georgia Tech remains authoritative for current rules, offerings, prerequisites, registration, and graduation audits.

## Official constraints verified on 2026-08-02

- 30 credit hours, normally ten courses.
- One specialization is required.
- The Artificial Intelligence specialization uses 15 credit hours.
- The remaining 15 credit hours may be OMSCS free electives.
- Two courses marked foundational must be completed with grades of B or better within the first 12 months.
- Course availability and seats are not guaranteed.

Official sources:

- https://omscs.gatech.edu/degree-requirements
- https://omscs.gatech.edu/current-courses
- https://omscs.gatech.edu/specialization-artificial-intelligence-formerly-interactive-intelligence

## Approved ten-course baseline

| Order | Course | Official title | Degree allocation | Agentic-autopilot value |
|---:|---|---|---|---|
| 1 | CS 6250 | Computer Networks | Free elective | Service communication, streaming, latency, protocols, and network failures |
| 2 | CS 6300 | Software Development Process | AI Algorithms and Design | Requirements, tests, releases, maintenance, and team-owned software |
| 3 | CS 6400 | Database Systems Concepts and Design | Free elective | Durable state, transactions, indexes, audit history, and agent memory |
| 4 | CS 6200 | Graduate Introduction to Operating Systems | Free elective | Processes, memory, concurrency, synchronization, files, and isolation |
| 5 | CS 6515 | Introduction to Graduate Algorithms | Free elective | Graphs, scheduling, dynamic programming, complexity, and optimization |
| 6 | CS 6601 | Artificial Intelligence | AI core | Search, planning, heuristics, logic, uncertainty, and decisions |
| 7 | CS 7641 | Machine Learning | AI core | Generalization, model comparison, evaluation, and prediction |
| 8 | CS 7210 | Distributed Computing | Free elective | Consensus, replication, clocks, fault tolerance, and multi-worker correctness |
| 9 | CS 7650 | Natural Language | AI elective through excess core | Retrieval, semantic search, language processing, and agent interfaces |
| 10 | CS 7643 | Deep Learning | AI elective through excess core | Neural networks, model training, architecture, and model limitations |

## Specialization audit

- Algorithms and Design: CS 6300
- AI core 1: CS 6601
- AI core 2: CS 7641
- AI elective 1: CS 7650 as an excess core course
- AI elective 2: CS 7643 as an excess core course
- Specialization: 15 credits
- Free electives: 15 credits
- Total: 30 credits

## Pre-OMSCS foundation bridge

These are readiness modules, not Georgia Tech degree-credit courses:

1. Java and object-oriented programming
2. Data structures
3. Undergraduate algorithms
4. Discrete mathematics and proof writing
5. C and C++
6. Linux processes, memory, files, compilers, and debugging
7. Networking fundamentals
8. Linear algebra, probability, statistics, and calculus review
9. Closed-book implementation and explanation

## Readiness gates

- **CS 6200:** Pass C, C++, pointers, processes, threads, synchronization, Linux, compiler, debugger, and build-tool checks.
- **CS 6515:** Pass undergraduate algorithms, asymptotic analysis, graphs, greedy methods, dynamic programming, recurrences, and proof-writing checks.
- **CS 6601:** Demonstrate Python, algorithms, probability, linear algebra, calculus, and independent search implementation.
- **CS 7210:** Demonstrate systems/networking depth plus leases, heartbeats, duplicate-safe work, and recovery in the autopilot project.
- **CS 7643:** Complete CS 7641 or equivalent and demonstrate strong Python and mathematical readiness.

The intended first-year foundational pair is CS 6250 and CS 6300, subject to current official designation, availability, and seat access.

## Course-to-project evidence contract

Each completed course must produce one reproducible improvement to the agentic-autopilot project:

- CS 6250: timeout, streaming-recovery, latency, and health evidence
- CS 6300: requirements, test plan, release checklist, and maintenance record
- CS 6400: transactional claims, schema migration, constraints, indexes, and audit trail
- CS 6200: process isolation, cancellation, resource limits, and concurrency tests
- CS 6515: dependency graph, cycle detection, topological scheduling, and complexity analysis
- CS 6601: search- or constraint-based planning with deterministic safety enforcement
- CS 7641: evaluation data, metrics, experiment comparison, and regression report
- CS 7210: multi-worker leases, heartbeats, duplicate-safe execution, and recovery
- CS 7650: semantic mission search, grounded retrieval, and language evaluations
- CS 7643: model experiment covering architecture, quality, cost, training behavior, and limitations

A grade alone does not satisfy the project-evidence contract. A project artifact alone does not prove academic mastery. Both are required.

## Change control

No course may be silently replaced. Every substitution requires:

1. a dated entry in `COURSE_PLAN_CHANGELOG.md`;
2. an official source confirming degree validity and current availability;
3. specialization, prerequisite, workload, career, and graduation impact analysis;
4. explicit owner approval;
5. a version update to this contract and the YAML manifest;
6. a Git commit.

**Pre-approved candidate only:** CS 6310 Software Architecture and Design may replace CS 7210 if the distributed-computing gate is not passed. The replacement is not automatic and still requires change control.

## Registration verification

Before each registration:

- verify course number and title;
- verify current online offering and foundational status;
- verify degree allocation;
- review current suggested background;
- pass the applicable readiness gate;
- record the semester and decision;
- commit the evidence.

## Acceptance

This establishes the current ten-course baseline. It does not guarantee future course availability or unchanged Georgia Tech rules.

**Approved by:** Payam Adloo  
**Recorded:** 2026-08-02
