# Prototype Pattern
* What is it ? What problem does it solve ?
* When should you use it ?
* Real life example (Template based email)
* Shallow vs Deep cloning
* Pros and Cons
* Class Diagram

## What is it ?
* It is a creational design pattern used when the creation of an object is costly or time consuming and we want to clone object instead of creating new onces from scratch.

## When should you use it ?
* When object creaton is expensive (DB calls, expensive computation).
* When a system should be independent on how it's products are created.
* When you need to create a large number of similar object with slight modification.

## shallow
* Only copies reference to object inside the class.
* If internal objects are mutable and shared both original and clone affect each other.

## Deep copy
* Recursively copies everything inside the object.
* safer but havier.

## Pros
* Faster object creation.
* Reduces subclassing.
* Runtime object configuration.
* Great for UI/UX Cloning.

## Cons
* Deep cloning can be hard.
* Difficult with circular reference.
* might introduce bug.

