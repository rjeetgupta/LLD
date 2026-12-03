# Singleton Pattern
* What is this ? Why do we need this ?
* Prime example
* Eager loading and lazy loading
* Thread safety
* Synchronized Keyword
* Double checked locking
* Bill pugh singleton --> Java 5+
* Pros and Cons


## What is this ? (JudgeAnalytics Example)
This singleton pattern ensure that the class has only one instance throughout the application's lifecycle and provide a global access point to that instance.

## Why do we need ?
- Should exist only once due to global state, resources constraints or logical reasoning
- Need to be accused from different parts of the system.

## Prime examples 
- DB
- Logging
- Analytics