# Milestone 01 — From vague preparation goal to auditable study system

## Problem

“Prepare for a computer-science master’s program” is not directly measurable.
It provides no proof of Java fluency, data-structure implementation ability,
algorithmic reasoning, or independent recall.

## Engineering response

This repository converts that goal into a bounded system with:

1. a sequenced curriculum;
2. stable exercise interfaces;
3. automated tests;
4. deterministic build commands;
5. continuous integration;
6. explicit pass/fail gates;
7. dated evidence and progress records.

## Automation boundary

A local autonomous workflow generated the initial scaffold inside an isolated
Git worktree with restricted paths and an evidence ledger. The publication
candidate was then copied into a clean source repository, repaired through real
Java compilation, and packaged with reproducible CI.

## Validation philosophy

The repository distinguishes three different claims:

- **structure exists** — verified by `verify_structure.sh`;
- **code compiles and tests execute** — verified by `test.sh` and CI;
- **the learner understands the material** — verified only by behavioral tests,
  complexity explanations, closed-book assessment, and reproduction from memory.

The first two do not imply the third.
