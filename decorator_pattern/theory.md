# Decorator Pattern
* What is it ? What problems does it solve ?
* The pizza problem
* Keys takeways
* When to use it ?
* Pros and Cons
* Class diagram
* Real world product


## What is it ?
* It is a structural design pattern that allow you to add new behaviour to objects dynamically at runtime without modifying their original structures.

## Key takeways
* Abstract classes can have constructor and they do not get executed when a subclass is initiated.
* Each decorator is a layer, like wrapping gift bonus, and each one just adds behavior to the one if wraps.
* The decorator pattern works like a call stack when behavior accummulatted as calls.


## When to use it
* You need to add responsibilities to object dynamically.
* You want to avoid an explosion of subclasses.
* You want to follow OCP.
* You want to use reusable and composable behavior.
* You need layered step by step enhancement.

## Pros
* Follows OCP.
* Runtime flexibility to compose features.
* Avoid class explosion.
* Promotes single responsibilities for each add-on

## Cons
* Can result in small classes.
* Stack trace debugging is difficult.
* Overhead of multiple wrapping classes.
* Developer must understand decorator flow.