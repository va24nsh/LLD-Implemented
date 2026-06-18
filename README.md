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

##### Chain of Responsibility Pattern
```bash
javac -d . BehavioralDesignPatterns/ChainOfResponsibilityDP/*.java
java BehavioralDesignPatterns.ChainOfResponsibilityDP.Main
```

##### Null Object Pattern
```bash
javac -d . BehavioralDesignPatterns/NullObjectDP/*.java
java BehavioralDesignPatterns.NullObjectDP.Main
```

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

##### State Pattern
```bash
javac -d . BehavioralDesignPatterns/StateDP/*.java
java BehavioralDesignPatterns.StateDP.Main
```


##### Strategy Pattern
```bash
javac -d . BehavioralDesignPatterns/StrategyDP/*.java
java BehavioralDesignPatterns.StrategyDP.Main
```

#### Creational Design Patterns

##### Abstract Factory Pattern - Factory Method (Creates complete family)
```bash
javac -d . CreationalDesignPatterns/AbstractFactoryDP/FactoryMethodPattern/*.java
java java CreationalDesignPatterns.AbstractFactoryDP.FactoryMethodPattern.Main
```

##### Abstract Factory Pattern - SimpleFactory Method
```bash
javac -d . CreationalDesignPatterns/AbstractFactoryDP/SimpleFactoryPattern/*.java
java java CreationalDesignPatterns.AbstractFactoryDP.SimpleFactoryPattern.Main
```

##### Builder Pattern
```bash
javac -d . CreationalDesignPatterns/BuilderDP/*.java
java java CreationalDesignPatterns.BuilderDP.Main
```

##### Factory Pattern - Factory Method (Creates complete family)
```bash
javac -d . CreationalDesignPatterns/FactoryDP/FactoryMethodPattern/*.java
java java CreationalDesignPatterns.FactoryDP.FactoryMethodPattern.Main
```

##### Factory Pattern - SimpleFactory Method
```bash
javac -d . CreationalDesignPatterns/FactoryDP/SimpleFactoryPattern/*.java
java java CreationalDesignPatterns.FactoryDP.SimpleFactoryPattern.Main
```

#### Structural Design Patterns

##### Adapter Pattern
```bash
javac -d . StructuralDesignPatterns/AdapterDP/*.java
java StructuralDesignPatterns.AdapterDP.Main
```

##### Composite Pattern
```bash
javac -d . StructuralDesignPatterns/CompositeDP/*.java
java StructuralDesignPatterns.CompositeDP.Main
```

##### Decorator Pattern
```bash
javac -d . StructuralDesignPatterns/DecoratorDP/*.java
java StructuralDesignPatterns.DecoratorDP.Main
```

##### Proxy Pattern
```bash
javac -d . StructuralDesignPatterns/ProxyDP/*.java
java StructuralDesignPatterns.ProxyDP.Main
```

### (Optional) Cleanup .class files [Ubuntu]
```bash
find . -name "*.class" -delete
```