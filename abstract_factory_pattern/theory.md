# Abstract factory pattern
* What is it ? When to use it ? What problem does it solve ?
* Real life example (Payment and Invoice generation)
* Pros and Cons
* Class Diagram

## Simple defination
* A group of multiple factories unwrapped inside a single interface.


## What is it ?
* It's a creational design pattern that provides an interface for creating families of dependent objects without specifying their concrete classes.


## Abstract and concrete product
Will express in code

## Pros
* Consistency (Stripe + USInvoice)
* Decouple clients from concrete implementation
* Promotes OCP (ADD JAPAN)
* Scalable and flexible (ADD PHONEPE)
* Centralized object creation logic


## Cons
* Increased complexity
* Over Engineering
* Addition of more code