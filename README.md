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

##### Command Pattern
```bash
javac -d . BehavioralDesignPatterns/CommandDP/*.java
java BehavioralDesignPatterns.CommandDP.Main
```

##### Interpretor Pattern
```bash
javac -d . BehavioralDesignPatterns/InterpretorDP/*.java
java BehavioralDesignPatterns.InterpretorDP.Main
```

##### Iterator Pattern
```bash
javac -d . BehavioralDesignPatterns/IteratorDP/*.java
java BehavioralDesignPatterns.IteratorDP.Main
```

##### Mediator Pattern
```bash
javac -d . BehavioralDesignPatterns/MediatorDP/*.java
java BehavioralDesignPatterns.MediatorDP.Main
```

##### Memento Pattern
```bash
javac -d . BehavioralDesignPatterns/MementoDP/*.java
java BehavioralDesignPatterns.MementoDP.Main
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

##### Template Pattern
```bash
javac -d . BehavioralDesignPatterns/TemplateDP/*.java
java BehavioralDesignPatterns.TemplateDP.Main
```

##### Visitor Pattern
```bash
javac -d . BehavioralDesignPatterns/VisitorDP/*.java
java BehavioralDesignPatterns.VisitorDP.Main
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

##### Object Pool Pattern
```bash
javac -d . CreationalDesignPatterns/ObjectPoolDP/*.java
java CreationalDesignPatterns.ObjectPoolDP.Main
```

##### Prototype Pattern
```bash
javac -d . CreationalDesignPatterns/PrototypeDP/*.java
java CreationalDesignPatterns.PrototypeDP.Main
```

##### Singleton Pattern
```bash
javac -d . CreationalDesignPatterns/SingletonDP/*.java
java CreationalDesignPatterns.SingletonDP.Main
```

#### Structural Design Patterns

##### Adapter Pattern
```bash
javac -d . StructuralDesignPatterns/AdapterDP/*.java
java StructuralDesignPatterns.AdapterDP.Main
```

##### Bridge Pattern
```bash
javac -d . StructuralDesignPatterns/BridgeDP/*.java
java StructuralDesignPatterns.BridgeDP.Main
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

##### Facade Pattern
```bash
javac -d . StructuralDesignPatterns/FacadeDP/*.java
java StructuralDesignPatterns.FacadeDP.Main
```

##### Flyweight Pattern
```bash
javac -d . StructuralDesignPatterns/FlyweightDP/*.java
java StructuralDesignPatterns.FlyweightDP.Main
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