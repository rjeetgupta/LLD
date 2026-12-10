# Facade Pattern
* What is it ? What problem does it solve?
* Product example (Movie booking system)
* When to use ?
* Pros and Cons
* class diagram

## What is it ?
* It is a structural design pattern that provide a simplified, unified interface to a set of interfaces in a subsystem.
* for example ***Manual Car*** - User will handle all of this by himself/herself like : **Gear, clutch, break and accelerator**. But in the ***Automatic Car*** User will care about only the break and accelerator that the same way ***Facade Pattern*** work.

## When to use it ?
* **Subsystem** are complex.(too many classes, too many dependency)
* You want to provide a simple API for all the outer world.
* You want to reduce the coupling between subsystem and client code.
* You want to layer your architecture clearly.

## Pros
* Light weight coupling.
* Flexibility
* Simplifies client design.
* Promotes layered architecture.
* Better testability.

## Cons
* Fragile coupling.
* Hidden Coupling
* Run time error.
* Difficult to trace.
* Violaion of SRP.

## ***Expert tips***:
Always try to depend on abstraction (interfaces) rather than concrete classes to minimise tight coupling.

