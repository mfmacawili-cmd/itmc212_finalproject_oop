University Legacy System Audit Noted 

1. Summarry of the Current System
  * UniversityLegacySystem.java
        - single-file
        - console-based for all transactions
        * `RegularUndergrad`
        * `GraduateStudent`
        * `InternationalExchangeStudent`
        * `TeachingAssistant`
        * `ExternalAuditor`

2. Architechtural Problems
   A. Bloated (Fat) Interface
      - `UniversityEntityOperations` bundles all operations into one interface.
      - `applyScholarshipOrGrant(double)` has inconsistent meaning across classes (percentage discount in some cases, flat PHP amount in others, stipend adjustment for TAs).
      - `TeachingAssistant` conflates tuition owed with monthly stipend in a single balance calculation.
  
  B. Lack of Encapsulation
      - Entity fields (`id`, `fullName`, `balance`, `visaStatus`, `monthlyStipend`, etc.) are declared `public`.
      - External menu code can overwrite values directly without validation (e.g., negative balances, invalid visa strings, or bad unit counts).

  C. Code Duplication
      - Core attributes (`id`, `fullName`, course lists, unit totals, balances, clearance flags) and similar workflows (`enrollCourse`, `dropCourse`, `processPayment`, `approveClearance`) are repeated across classes.

  D. Rigid Conditionals & Naive Downcasting
      - The console loop relies on repetitive `if-else` chains and direct downcasts (such as `(GraduateStudent) target` in Option 7) without safe type verification, risking `ClassCastException` when an index does not match the expected type.

  E. Monolithic File Structure
      - All interfaces, domain models, and console controller logic reside in a single file rather than separated packages/files.

3. Refactoring Plan (OOP Targets)
- Modularization: Split into clean packages/files using standard JDK only while keeping console menu behavior intact.
- Interface Segregation & Inheritance: Replace the monolithic interface with focused contracts and a clean inheritance hierarchy (`abstract` base/student classes + concrete entities).
- Encapsulation & Constructor Chaining: Restrict fields to `private`/`protected`, initialize via `super(...)`, and validate updates through methods/setters.
- Safe Polymorphism: Replace unsafe casts and repetitive type checks with polymorphic behavior and safe `instanceof` guards.
