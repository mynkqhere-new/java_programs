# Java Programs

A collection of small Java examples covering basic calculations, classes,
inheritance, interfaces, and object-oriented programming.

## Programs

| File | Example |
| --- | --- |
| `BasicCalculator.java` | Basic arithmetic operations |
| `InheritanceCalculator.java` | Calculator inheritance |
| `InnerClassDemo.java` | An inner class |
| `PaymentInterfaceDemo.java` | Payment implementations using an interface |
| `PaymentClassDemo.java` | Payment classes without an interface |
| `AnimalInterfaceDemo.java` | Animal implementations using an interface |
| `BehaviourInterfaceDemo.java` | Different behaviours implemented by classes |
| `HumanInformation.java` | Read and display a person's information |

`Main3.java` is left unchanged because its code is incomplete.

## Compile and run

Compile and run each example separately from the repository directory. Use a
separate output directory for each program:

```sh
mkdir -p out/basic-calculator
javac -d out/basic-calculator BasicCalculator.java
java -cp out/basic-calculator BasicCalculator
```

Replace the example's file name, class name, and output directory with those
from the table to run another program. `HumanInformation` prompts for a name,
age, and country.
