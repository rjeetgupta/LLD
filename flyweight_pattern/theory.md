# Flyweight Pattern
* What is it ? What problem does it solve ?
* Product example
* When to use ?
* Pros and Cons
* Class Diagram
* Example of real world apps that use it - **Google Map**


## What is it ?
* It is a structural design pattern which is used to minimize memory usage or computational cost by sharing as much as data is possible with similar object.

* Think of it as a data re-use pattern, if many objects are similar, store their common data in one place and share it across instances.

* ***Intrinsic*** and ***Extrinsic*** attribute

#### Intrinsic attribute
* Shared or common attribute

#### Extrinsic attribute
* Keep changing


## When to use it ?
* When you need to create a large number of similar object. 
* When memory and performance optimization is crucial.
* When the object intrinsic properties could be shared independently of its extrinsic properties.

## Pros
* Greatly reduces memory uses when there are a lot of similar objects.
* Improve performance in resource constrained environment.
* Fater object creation.

## Cons
* Add complexity (Factory + Management).
* Harder to debug because of shared state.
* Can lead to tightly coupling between flyweight and client code if design well.