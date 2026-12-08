# Adapter Pattern
* What is it ? What problem does it solve ?
* Real life analogy (Chargers)
* Real life coding example(Payment gateway)
* When to use ?
* Pros and Cons
* Real Product use case
* Class diagram


## What is it ?
* It is a structural design pattern that allows two incompatible interfaces to work with each other. It acts as a bridge between the interface of a client input and the actual interface of an existing class.

## When to use it ?
* We want to use existing class but it's interface does not match the one we need.
* We want to use legacy code without modifying it.
* You are integrating third party APIs or external services.

## Pros
* Code reusability
* Code extensibility
* Minimises changes to client code.
* Helps with integrating third party.

## Cons
* Adds extra layer of abstraction.
* Can lead to overuse of adapter making the systerm harder to understand.

