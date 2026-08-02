
# Design Notes

## Why ArrayList instead of Array?
We used `ArrayList` because:
- It allows dynamic resizing (no need to predefine size).
- Provides built-in methods like `add`, `remove`, `stream`, which simplify operations.
- Easier to iterate and filter compared to raw arrays.

## Where Static Members Were Used and Why?
- `IdGenerator` uses static counters (`studentIdCounter`, `courseIdCounter`, `enrollmentIdCounter`) and static methods (`getNextStudentId()`, etc.).
- This ensures unique IDs across the application without needing to instantiate `IdGenerator`.

## Where Inheritance Was Used and What We Gained?
- `Student` and `Trainer` extend `Person`.
- Benefits:
  - Code reuse: Common fields (`id`, `firstName`, `lastName`, `email`) are defined once in `Person`.
  - Polymorphism: Overriding `getDisplayName()` allows specialized behavior in subclasses.
  - Cleaner design: Clear hierarchy showing shared attributes and specialized roles.
