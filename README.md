# BYT – Assignment 11: Refactoring

**Mehmet Durar (s33821), group 11C** – individual work

This repository contains the refactored code of `LabRefactorTasks` (six exercises, `src/ex1` … `src/ex6`). For every exercise this document lists the **bad smells** found, the **refactoring techniques** applied to remove each smell, and the **bugs** that were fixed. A description of every technique used is given in [Refactoring techniques used](#refactoring-techniques-used).

## How to run the tests

1. Open the project in IntelliJ and sync Maven (Maven panel → reload button).
2. Mark `src` as *Sources Root*.
3. Create a JUnit run configuration → *All in package* → default package → Run.

**Result: 29 tests, all green.**

- The **six original test classes are unchanged** (`MatcherTest`, `ConfigurationTest`, `ExpressionTest`, `PersonClientsTest`, `CsvWriterTest`, `TicTacToeTest`), so the public interface of every class used by the tests was kept.
- Additional tests written during refactoring are in separate classes (`*ExtraTest`, `PersonTest`). They cover the fixed bugs and the new methods.

---

## Ex1 – `Matcher`

### Bad smells

| Smell | Where / why it is a problem |
|---|---|
| **Long method** | `match()` does three different jobs (clipping, length check, delta check). The reader has to follow all of them to understand the method. |
| **Comments** | Each block is introduced by a comment (`// Clip "too-large" values` …). The comments only name the blocks; a method name can do the same job. |
| **Bug – side effect on a parameter** | Clipping wrote the clipped value back into the caller's `actual` array, so calling `match()` silently changed the caller's data. |
| Unnecessary work | The whole array was clipped before the length check, even when the method then returns `false`. |

### Refactorings applied

| Smell | Technique |
|---|---|
| Long method, Comments | **Extract Method** – `clip(value, clipLimit)` and `isWithinDelta(expected, actual, delta)`. The comments became method names and were removed. |
| Side effect bug | **Remove Assignments to Parameters** – the clipped value is a local value (`Math.min`); the array is never written. |
| Unnecessary work | **Slide Statements** – the length check moved to the top (fail fast). |
| Empty constructor | **Remove Dead Code**. |

New tests: `MatcherExtraTest` (input array is not changed; delta boundary).

---

## Ex2 – `Configuration`

### Bad smells

| Smell | Where / why it is a problem |
|---|---|
| **Duplicated code** | The block *read property → null check → parse → `> 0` check → `% interval` check* is written three times. A change to the rule has to be made in three places. |
| **Long method** | `load()` contains all three copies. |
| **Data class / public fields** | `interval`, `duration`, `departure` were `public`, so any class could change them without validation. |
| **Bug** | A non-numeric value (e.g. `interval = ten`) threw an unchecked `NumberFormatException` instead of the declared `ConfigurationException`. |
| Reused temporary variables | `valueString` and `value` are reused for three different properties. |

### Refactorings applied

| Smell | Technique |
|---|---|
| Duplicated code, Long method | **Extract Method** – `readPositiveInt(props, key, missingMessage)` and `requireMultipleOfInterval(value, key)`. `load()` is now five short lines. |
| Duplicated code | **Parameterize Method** – one method with a `key` parameter replaces three almost identical blocks. |
| Public fields | **Encapsulate Field** – fields are no longer `public`; other code reads them through `getInterval()`, `getDuration()`, `getDeparture()`. The fields are package-private so that the existing test in the same package still compiles without changes. |
| Reused temporary variables | **Split Temporary Variable** – each value lives only inside `readPositiveInt()`. |
| Bug | `NumberFormatException` is caught and wrapped in `ConfigurationException`. |

New tests: `ConfigurationExtraTest` (getters, missing values, non-numeric value).

---

## Ex3 – `Expression`

### Bad smells

| Smell | Where / why it is a problem |
|---|---|
| **Switch statements** | `evaluate()` switches on the type code `op`. Adding an operator means editing the `switch`; every new operation on expressions (e.g. printing) would need its own copy of the same `switch`. |
| **Primitive obsession (type code)** | The kind of expression is stored as a `char` (`'c'`, `'+'`, `'-'` …), including the invented code `'c'` for "constant". |
| **Temporary field** | A constant uses only `constant`; an operation uses only `left` and `right`. In every object half of the fields are unused. |
| Late error | An unknown operator was accepted by the constructor and failed only later, in `evaluate()`. |

### Refactorings applied

| Smell | Technique |
|---|---|
| Type code | **Replace Type Code with Class (enum)** – new enum `Operator` (`ADD`, `SUBTRACT`, `MULTIPLY`, `DIVIDE`), each with its symbol. |
| Switch statements | **Replace Conditional with Polymorphism** – each `Operator` constant implements its own `apply(left, right)`. The `switch` is gone; adding an operator means adding one enum constant. |
| Temporary field | **Replace Type Code with Strategy** – an `Expression` holds only one field, `evaluation`, which is either "return the constant" or "apply the operator to the two sub-expressions". The fields `op`, `constant`, `left`, `right` were removed. |
| Late error | `Operator.fromSymbol()` rejects an unknown symbol already in the constructor (`IllegalArgumentException`). |

The constructors `Expression(int)` and `Expression(char, Expression, Expression)` were kept, so the original test is unchanged. A new type-safe constructor `Expression(Operator, Expression, Expression)` was added.

New tests: `ExpressionExtraTest`.

---

## Ex4 – `Person` and `Client1` … `Client4`

### Bad smells

| Smell | Where / why it is a problem |
|---|---|
| **Duplicated code** | The format *"Last, First Middle"* is implemented three times (`Client2`, `Client3`, `Client4`) in three different styles. |
| **Shotgun surgery** | Changing the name format (e.g. adding a title) needs edits in every client class. |
| **Feature envy** | Every client method works only with the data of `Person`. |
| **Data class / Inappropriate intimacy** | `Person` has only public fields; clients depend on its internals, e.g. the convention "`middle == null` means no middle name". |

### Refactorings applied

| Smell | Technique |
|---|---|
| Feature envy, Duplicated code | **Extract Method + Move Method** – the formatting moved into `Person`: `getFullName()` → `"Jenny J Jones"`, `getLastNameFirst()` → `"Jones, Jenny J"`, helper `hasMiddle()`. |
| Shotgun surgery | Each client now calls one `Person` method, so a format change is made in one place. |
| Data class, Inappropriate intimacy | **Encapsulate Field** – fields are `private final` with getters. |

New tests: `PersonTest`.

---

## Ex5 – `CsvWriter`

### Bad smells

| Smell | Where / why it is a problem |
|---|---|
| **Divergent change** | One class changes for two unrelated reasons: the CSV rules (separator, when to quote, how to escape quotes) and the output destination (hard-coded `System.out`). |
| Hard-coded dependency | Output always goes to `System.out`, so the result cannot be checked – the original test has no assertion, the expected output is only in a comment. |
| **Magic literals** | `','` and `'"'` are repeated in several places. |
| Hand-written loop | Quotes are doubled character by character. |

### Refactorings applied

| Smell | Technique |
|---|---|
| Divergent change | **Extract Class** – `CsvFormatter` knows the CSV rules and returns `String`s; `CsvWriter` only writes lines. |
| Hard-coded dependency | **Add Parameter** (dependency injection) – new constructor `CsvWriter(Writer out)`. The old `CsvWriter()` still prints to `System.out`, so the original test and other callers work unchanged. |
| Magic literals | **Replace Magic Literal with Symbolic Constant** – `SEPARATOR`, `QUOTE`, `ESCAPED_QUOTE`. |
| Hand-written loop | **Substitute Algorithm** – `field.replace(QUOTE, ESCAPED_QUOTE)`; the condition became `needsQuotes()` (**Extract Method**). |

New tests: `CsvWriterExtraTest` compares the real output with the expected lines from the original comment.

---

## Ex6 – `TicTacToe`

### Bad smells

| Smell | Where / why it is a problem |
|---|---|
| **Long method / Duplicated code** | `winner()` has four nearly identical checks (rows, columns, two diagonals). `suggestMove()` contains two loops that do different jobs. |
| **Magic numbers / literals** | `'-'`, `9`, `-1` and the index steps `3`, `6`, `4`, `8`, `2`. |
| **Comments** | `// check for horizontal winner` etc. explain code that could explain itself. |
| **Public field** | `board` was a public `StringBuffer`; any caller could change the board. |
| Duplicated constructor code | Both constructors create the buffer. |

### Refactorings applied

| Smell | Technique |
|---|---|
| Magic numbers | **Replace Magic Literal with Symbolic Constant** – `EMPTY`, `NO_MOVE`, `BOARD_SIZE`. |
| Long method, Duplicated code in `winner()` | **Substitute Algorithm** (table-driven) – the eight winning lines are listed in `WINNING_LINES`; `winner()` loops over them with one helper `lineOwner(line)`. |
| Long method in `suggestMove()`, Comments | **Extract Method** – `findWinningMove()`, `findFirstEmptySquare()`, `isEmpty()`. `suggestMove()` now reads like its description. |
| Public field | **Encapsulate Field** – `board` is `private final`; `StringBuffer` replaced by `StringBuilder` (no synchronisation needed). |
| Duplicated constructor code | **Constructor chaining** – the second constructor calls `this(s)`. |

New tests: `TicTacToeExtraTest`.

---

## Refactoring techniques used

| Technique | Description |
|---|---|
| **Extract Method** | Move a fragment of code into a new method whose name explains what the fragment does, and call the method instead. Shortens long methods and replaces explanatory comments. |
| **Move Method** | Move a method to the class whose data it mostly uses. Removes feature envy and puts behaviour next to the data. |
| **Extract Class** | Split a class that has two responsibilities into two classes, each with one reason to change. Removes divergent change. |
| **Parameterize Method** | Several methods or blocks that differ only in some values are replaced by one method that takes those values as parameters. Removes duplicated code. |
| **Encapsulate Field** | Make a field non-public and give access through methods. The class controls its own state and can change its internals without breaking clients. |
| **Remove Assignments to Parameters** | Do not write to a parameter (or to an object received as a parameter); use a local variable instead. Prevents hidden side effects on the caller. |
| **Split Temporary Variable** | A variable that is reused for different purposes is replaced by a separate variable for each purpose. |
| **Slide Statements** | Move statements so related code is together, e.g. put a guard check at the beginning of a method. |
| **Replace Conditional with Polymorphism** | A `switch`/`if` chain that depends on the type of an object is replaced by an overridden method in each type. Adding a new type no longer needs edits in the conditional. |
| **Replace Type Code with Class / Strategy** | A primitive code (`char`, `int`, `String`) that stands for a kind of thing is replaced by a type (enum or class) that carries the related behaviour. |
| **Replace Magic Literal with Symbolic Constant** | A literal value with a special meaning is given a named constant, so its meaning is visible and it is defined in one place. |
| **Substitute Algorithm** | Replace the body of a method with a clearer algorithm that gives the same result (e.g. a table of winning lines, `String.replace`). |
| **Add Parameter (dependency injection)** | A dependency that was hard-coded (here `System.out`) is passed in from outside, so it can be replaced, e.g. in tests. |
| **Remove Dead Code** | Delete code that is never needed, such as an empty constructor. |
| **Constructor chaining** | One constructor calls another (`this(...)`) instead of repeating its code. |

## Changes in external behaviour

Refactoring should not change behaviour, so all changes are listed here. Apart from these, the classes behave exactly as before (confirmed by the unchanged original tests):

1. **Ex1** – `match()` no longer modifies the `actual` array (bug fix).
2. **Ex2** – a non-numeric value now throws `ConfigurationException` instead of `NumberFormatException` (bug fix); the "must be > 0" messages use the property key (e.g. `interval > 0` instead of `monitor interval > 0`).
3. **Ex3** – an unknown operator is rejected when the expression is created (`IllegalArgumentException`) instead of when it is evaluated (`IllegalStateException`).
4. **Ex4 / Ex6** – the public fields of `Person` and `TicTacToe` are no longer accessible; getters / methods are used instead.
