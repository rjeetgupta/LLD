# Observer Pattern
* What is it ? What problem does it solve ?
* Real life example
* When to use it ?
* Pros and Cons
* Class diagram
* Real life use cases


## What is it
* It is behavioral design pattern that defines one to many dependency between objects so that when one object changes state, all its dependents are notified and updated accordingly. 


## When to use it ?
* A change in one object should automatically notify others.
* You want to decouple the subject from the subject.
* Dynamic subscription/unsubscription.

## When to avoid it ?
* You have too many observers (Celebrity goes live with 10M followers.)
    (Use Event queue, pub-sub system)
* Tight control over notification timing is required.(Message broker to publish event.)
* It works really well with small number of observer but to scale we need to move event driven architecture. 

## Pros
* Promotes loose coupling. Observers and subject are decoupled, They interact via interface only.
* Open for extension.
* Dyanamic subscription.
* Encourages re-usability.

## Cons
* Unexpected update sequences.
* Performance issue on scale.
* Memory leaks.
* Difficult debugging.
* Tight timing coupling.
