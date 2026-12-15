# ITMC212 Final Project — Object-Oriented Refactoring (`UniversityEntitySystem`)

## Overview
This repository contains the ITMC212 Object-Oriented Programming final project: auditing a monolithic legacy Java system (`UniversityLegacySystem`) and refactoring it into a modular, multi-file object-oriented system (`UniversityEntitySystem`) with a base entity class, role-specific subclasses, segregated role/capability interfaces, and input validation.

## Repository Structure
* `legacy/` — Original baseline implementation (`UniversityLegacySystem.java`) retained for comparison and audit reference.
* `src/` — Refactored modular OOP Java implementation:
  * Entry point & system runner: `UniversityEntitySystem.java`
  * Base class & validation: `UniversityPerson.java`, `Validator.java`
  * Entity subclasses: `RegularUndergrad.java`, `GraduateStudent.java`, `InternationalExchangeStudent.java`, `TeachingAssistant.java`, `ExternalAuditor.java`
  * Segregated interfaces: `Enrollable.java`, `Payable.java`, `GrantEligible.java`, `DiscountEligible.java`, `RecordHolder.java`, `StipendEarn.java`
* `docs/` — Project documentation, audit notes, UML/design diagrams, LaTeX report files, and presentation materials.

## Compiling and Running (Java)
From the repository root, compile all source files in `src/` into an output directory (`out`) and run `UniversityEntitySystem`:

```bash
javac -d out src/*.java
java -cp out UniversityEntitySystem
