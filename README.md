# Facade in Java

**Pattern type:** Structural (GoF).

Checkout coordinates inventory, approval, and shipment through one method.

## Design tradeoff

Callers share the ordering rule. Real external calls would need recovery for partial failures.

## Big O complexity

O(1) coordination time and space beyond the three service calls.

## Run the example and tests

```sh
javac FacadeExample.java PatternTest.java
java FacadeExample
java -ea PatternTest
```

Example output

```text
book
```
