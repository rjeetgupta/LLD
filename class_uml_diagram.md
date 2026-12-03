# UML Class Diagram
* UML class notation
* Perspective of class diagram
* Relationships between classes
  - Association
  - Aggregation
  - Composition
  - Inheritance
  - Realization (Implementation)
  - Dependency

## UML Class Notation

  * Class Notation
    - Class Name(Top Compartment)
    - Attributes (Middle Compartment)
    - Operations (Bottom Compartment)
  * Visibility markers
    - Public (+)
    - Private (-)
    - Protected (#)
    - Package (~)
  * Attributes and Methods
    - Attributes : visibility name: type = default value
      - Example : public double price = 0
        - + price : double = 0
    - Methods : visibility name(parameters name: type): return type
        - Example : private int sum(int a, int b) {
                        return a + b;
                    }
        - sum (a: int, b: int): int


  * Interfaces
    - <<interface>>
        name

  * Abstract Classes
    - <<abstract>>
        name   --> Name in italics

  * Enumerations
    - <<enumeration>>
        name

    enum PaymentMethod {
        CREDIT_CARD,
        DEBIT_CARD,
        PAYPAL,
        UPI
    }



# Perspective of Class Diagram

* **Bussiness, Analyst** - Conceptual Perspective (Represents the concept in the domain)
* **Architect, Designers** - Specification Perspective (Focus is on the interfaces of the ADTs(Abstract Data Types) of software)
* **Developers** - Implementation Perspective (Describe how classes will implement their interfaces)


Customer ---> Places ---> Orders ---> Contains ---> Products
Here Customer, Orders, and Products are classes.

Example - ```

        <<Interface>>                                               <<Order Implementation>>
           Order                                                      - Product List : List<Implementaton>
        - addProduct(): void                                          + addProduct(p): void
        - removeProduct(): void                                       + removeProduct(p): void
        - getTotalPrice(): double                                     + getTotalPrice(): double
        
```
