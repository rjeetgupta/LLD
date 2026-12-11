# Composite Pattern
* What is it ? What kind of problem does it solve it ?
* Real product example (Amazon shoping cart).
* What is a leaf and what is a composite ?
* When to use it ?
* Pros and Cons
* Class diagram


## What is it ?
* It is a structural design pattern that lets you composite objects into tree structures to represent part-whole hierarchies.
* You can treat a group of objects just like you would treat a single object.

## When to use it ?
* You have a hierachical structure.
* You want to treat indivisual and groups in the same way.
* You want to avoid client side logic to differentiate leaf and conposite.

## Pros
* Uniformity, treat them in the same way.
* Extensible
* Cleaner client code.
* Support OCP.

## Cons
* Violates SRP on the scale.
* Overkill for flat and simple structure.
* In the tightly regulated systems, uniform treatment can hide important distictions between items types.