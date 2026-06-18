## Design Patterns Implementation

A comprehensive collection of Design Patterns implementations in Java including Behavioral, Structural, and Creational patterns.

### Pre-requisites 
- Java and javac installed
- Check using:
```bash
java --version
javac --version
```

### How to Run and Test Code

#### Behavioral Design Patterns

##### Observer Pattern - Pull Model
```bash
javac -d . BehavioralDesignPatterns/ObserverDP/PullModel/*.java
java BehavioralDesignPatterns.ObserverDP.PullModel.Main
```

##### Observer Pattern - Push Model
```bash
javac -d . BehavioralDesignPatterns/ObserverDP/PushModel/*.java
java BehavioralDesignPatterns.ObserverDP.PushModel.Main
```

##### Strategy Pattern
```bash
javac -d . BehavioralDesignPatterns/StrategyDP/*.java
java BehavioralDesignPatterns.StrategyDP.Main
```

#### Structural Design Patterns

##### Decorator Pattern
```bash
javac -d . StructuralDesignPatterns/DecoratorDP/*.java
java StructuralDesignPatterns.DecoratorDP.Main
```

#### Creational Design Patterns

##### Factory Pattern - SimpleFactory Method
```bash
javac -d . CreationalDesignPatterns/FactoryDP/SimpleFactoryPattern/*.java
java java CreationalDesignPatterns.FactoryDP.SimpleFactoryPattern.Main
```

##### Factory Pattern - Factory Method (Creates complete family)
```bash
javac -d . CreationalDesignPatterns/FactoryDP/FactoryMethodPattern/*.java
java java CreationalDesignPatterns.FactoryDP.FactoryMethodPattern.Main
```

##### Abstract Factory Pattern - SimpleFactory Method
```bash
javac -d . CreationalDesignPatterns/AbstractFactoryDP/SimpleFactoryPattern/*.java
java java CreationalDesignPatterns.AbstractFactoryDP.SimpleFactoryPattern.Main
```

##### Abstract Factory Pattern - Factory Method (Creates complete family)
```bash
javac -d . CreationalDesignPatterns/AbstractFactoryDP/FactoryMethodPattern/*.java
java java CreationalDesignPatterns.AbstractFactoryDP.FactoryMethodPattern.Main
```

### (Optional) Cleanup .class files [Ubuntu]
```bash
find . -name "*.class" -delete
```