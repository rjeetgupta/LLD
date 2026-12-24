# Interator Pattern
* What is it ? What problem does it solve ?
* Real world product example (Youtube playlist)
* When to use it ?
* Example of where do we use it ?
* Pros and Cons
* Class diagram 


## What is it ?
* It is a behavioral design pattern that extract the traversals behavior of a collection into a seperate design pattern. It traverse the pattern elements without exposing the underlying operation.

* It encapsulates all of the traversal details. Several iterator can go through the same collection at the same time. 


## When to use it ?
* You want to traverse a collection without exposing its internal structure.
* You need multiple ways to traverse a collection.
* You want an verified way to traverse different types of collection.
* You want to decouple iteration logic from collection logic.

## Pros
* Hides internal structure of the collection.
* Unified way to traverse.
* Supports multiple traversal algorithms.
* SRP and OCP followed.


## Cons
* Add extra interfaces/classes
* Might be overkill simple DS.
* External iteration is needed.
