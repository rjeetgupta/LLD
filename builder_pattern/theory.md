# Builder Pattern
* What is it ? What problems does it solve ?
* Telescoping constructor anti pattern ( Java lack of optional/defaults params)
* Implement in code
* When to use and when to avoid
* Pros and Cons
* Real world products

## What is it ?
* It is a creational pattern used to construct complex object step by step. It seperates the construction of object from it's representation, allowing them same consturctions process to create different representation.

## Problems - Burger Meal
* choose bun type
* add patty
* add cheese
* add sides
* add drink
* add toppins


## When to use it
* An object has multiple fields
* immutability is prefered
* You want readable, maintainable, Object creation

## When to avoid it
* Your class is with simple 1 - 2 fields
* You don't need object customization or immutability

## Pros
* Avoid constructor telescoping
* Ensure immutability
* clearn readable object creation
* greate for complex configuration

## Cons
* Slightly tough to set up
* Over kill for small classes
* Seperate builder class needed.

## Real world product
* Lombok
* Amazon cart