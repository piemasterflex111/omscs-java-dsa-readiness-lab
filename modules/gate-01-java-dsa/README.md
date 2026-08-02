# Gate 01 — Java, OOP, Data Structures, Recursion, and Big-O

## Purpose

This seven-day gate establishes the undergraduate foundation expected before
advanced algorithms, networking, artificial-intelligence, and systems courses.
The source files expose stable APIs but intentionally throw
`UnsupportedOperationException` until the learner implements each method.

## Seven-day sequence

| Day | Focus | Required evidence |
|---|---|---|
| 1 | Classes, constructors, encapsulation, composition | Implement and explain object state |
| 2 | Interfaces, inheritance, polymorphism | Explain “is-a” versus “has-a” |
| 3 | Generics, arrays, and `ArrayList` | Explain type safety and resize cost |
| 4 | Linked lists, stacks, and queues | Implement core operations from scratch |
| 5 | Hash maps | Explain hashing, collisions, and resizing |
| 6 | Recursion | Trace base cases and recursive state |
| 7 | Big-O review and assessment | Classify operations and pass the timed gate |

## Exercise inventory

- `Documentation`, `LibraryCard`, `BookReader`, `DeckOfCards`
- `GenericBox`, `ArrayListOperations`, `NumberListOperations`
- `SinglyLinkedList`, `Stack`, `Queue`
- `HashMapLesson`, `RecursionLesson`
- `BigOAnalysis`, `BigOReview`

## Daily workflow

```text
Read the objective
      ↓
Predict behavior without running code
      ↓
Implement one narrow TODO
      ↓
Replace its placeholder test with behavioral assertions
      ↓
Run the complete suite
      ↓
Record complexity and evidence
      ↓
Reimplement from memory later
```

## Commands

From the repository root:

```bash
bash modules/gate-01-java-dsa/scripts/verify_structure.sh
bash modules/gate-01-java-dsa/scripts/compile.sh
bash modules/gate-01-java-dsa/scripts/test.sh
bash modules/gate-01-java-dsa/scripts/clean.sh
```

## Concept checklist

### Java and object orientation

- [ ] Constructors initialize valid object state.
- [ ] Encapsulation protects invariants.
- [ ] Interfaces define behavior contracts.
- [ ] Inheritance is used only for a valid “is-a” relationship.
- [ ] Composition is preferred for a “has-a” relationship.
- [ ] Generic APIs preserve compile-time type safety.

### Data structures

- [ ] Dynamic-array growth and amortized insertion are explainable.
- [ ] Linked-list traversal and mutation are implemented from scratch.
- [ ] Stack LIFO and queue FIFO behavior are verified.
- [ ] Hash collisions and load-factor resizing are explainable.

### Algorithms

- [ ] Every recursive method has a valid base case.
- [ ] Linear and binary search are distinguishable.
- [ ] `O(1)`, `O(log n)`, `O(n)`, `O(n log n)`, and `O(n²)` are classified correctly.
- [ ] Time and space complexity are recorded for each completed method.

## Completion rule

Passing CI alone does not prove mastery. The learner must satisfy
[RUBRIC.md](RUBRIC.md), score at least 80% on
[CLOSED_BOOK_ASSESSMENT.md](CLOSED_BOOK_ASSESSMENT.md), and record proof in
[EVIDENCE.md](EVIDENCE.md).
