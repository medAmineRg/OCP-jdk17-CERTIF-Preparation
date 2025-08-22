# Java SE 17 Developer Certification Practice Exam

## 1Z0-829 Practice Test

**Instructions:**

- 50 Multiple Choice Questions
- 90 Minutes Duration
- Passing Score: 68% (34 correct answers)
- Choose the best answer for each question
- Some questions may have multiple correct answers where indicated

---

### Question 1

What is the output of the following code?

```java
int x = 10;
Integer y = x;
Integer z = x;
System.out.println(x == y);
System.out.println(y == z);
```

A) true, true
B) true, false
C) false, true
D) false, false
ANSWER: D

---

### Question 2

Which of the following are valid ways to create a String in Java? (Choose all that apply)
A) `String s = "Hello";`
B) `String s = new String("Hello");`
C) `String s = new String();`
D) `String s = String.valueOf(123);`
E) `String s = null;`
ANSWER: a b d

---

### Question 3

What is the result of the following code?

```java
LocalDate date = LocalDate.of(2025, 8, 22);
LocalTime time = LocalTime.of(14, 30);
LocalDateTime dateTime = date.atTime(time);
System.out.println(dateTime.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));
```

A) 2025-08-22T14:30:00
B) 2025-08-22 14:30:00
C) 22/08/2025T14:30:00
D) Compilation error
ANSWER: a

---

### Question 4

Which loop will execute exactly 5 times?
A) `for(int i = 0; i < 5; i++)`
B) `for(int i = 1; i <= 5; i++)`
C) `for(int i = 0; i <= 4; i++)`
D) All of the above
ANSWER: d

---

### Question 5

What is the output of this code?

```java
class Animal {
    void makeSound() { System.out.print("Animal sound "); }
}
class Dog extends Animal {
    void makeSound() { System.out.print("Bark "); }
}
public class Test {
    public static void main(String[] args) {
        Animal a = new Dog();
        a.makeSound();
    }
}
```

A) Animal sound
B) Bark
C) Animal sound Bark
D) Compilation error
ANSWER: b

---

### Question 6

Which exception will be thrown by the following code?

```java
try {
    String s = null;
    int length = s.length();
} catch (Exception e) {
    System.out.println(e.getClass().getSimpleName());
}
```

A) RuntimeException
B) NullPointerException
C) Exception
D) IllegalArgumentException
ANSWER: b

---

### Question 7

What is the output of this code?

```java
List<String> list = Arrays.asList("apple", "banana", "cherry");
list.stream()
    .filter(s -> s.startsWith("a"))
    .map(String::toUpperCase)
    .forEach(System.out::print);
```

A) APPLE
B) apple
C) APPLEBANANACHERRY
D) Compilation error
ANSWER: a

---

### Question 8

Which of the following statements about threads are true? (Choose all that apply)
A) A thread can be in the RUNNING state even when it's not currently executing
B) The join() method waits for a thread to complete
C) Synchronization prevents race conditions
D) volatile keyword ensures atomicity of operations
ANSWER: b c d

---

### Question 9

What will happen when this code is executed?

```java
try (FileReader fr = new FileReader("nonexistent.txt")) {
    // read file
} catch (IOException e) {
    System.out.println("File not found");
}
```

A) Prints "File not found"
B) Throws uncaught exception
C) Compilation error
D) Nothing happens
ANSWER: b

---

### Question 10

Which method correctly serializes an object to a file?
A) Using ObjectOutputStream with FileOutputStream
B) Using ObjectInputStream with FileInputStream
C) Using FileWriter
D) Using PrintWriter
ANSWER: b

---

### Question 11

What is the correct way to create a Path object?
A) `Path p = new Path("file.txt");`
B) `Path p = Path.of("file.txt");`
C) `Path p = File.getPath("file.txt");`
D) `Path p = FileSystems.getPath("file.txt");`
ANSWER:a

---

### Question 12

What will this JDBC code do?

```java
PreparedStatement ps = conn.prepareStatement("SELECT * FROM users WHERE age > ?");
ps.setInt(1, 25);
ResultSet rs = ps.executeQuery();
```

A) Select all users
B) Select users older than 25
C) Compilation error
D) Runtime exception
ANSWER: b

---

### Question 13

Which locale will be used by this code?

```java
Locale.setDefault(Locale.FRANCE);
ResourceBundle bundle = ResourceBundle.getBundle("messages");
```

A) Default system locale
B) French locale
C) US locale
D) Depends on the messages.properties file
ANSWER: a

---

### Question 14

What is the output of this code?

```java
int[] arr = {1, 2, 3, 4, 5};
System.out.println(arr[5]);
```

A) 5
B) 0
C) ArrayIndexOutOfBoundsException
D) Compilation error
ANSWER: c

---

### Question 15

Which collection allows duplicate elements?
A) Set
B) List
C) Map
D) Both B and C
ANSWER: b

---

### Question 16

What is the result of this lambda expression?

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
int result = numbers.stream()
    .filter(n -> n % 2 == 0)
    .mapToInt(Integer::intValue)
    .sum();
```

A) 15
B) 6
C) 9
D) 10
ANSWER:b

---

### Question 17

Which of these creates an immutable list?
A) `List.of(1, 2, 3)`
B) `Arrays.asList(1, 2, 3)`
C) `new ArrayList<>(Arrays.asList(1, 2, 3))`
D) `Collections.emptyList()`
ANSWER:a

---

### Question 18

What happens when you call wait() on an object?
A) The current thread stops permanently
B) The current thread releases the lock and waits
C) The object is destroyed
D) All threads are notified
ANSWER:d

---

### Question 19

Which statement about interfaces is correct?
A) Interfaces can have constructors
B) Interface methods are public by default
C) Interfaces can extend classes
D) Interface variables are mutable by default
ANSWER: b

---

### Question 20

What is the output of this code?

```java
String s1 = "Hello";
String s2 = new String("Hello");
System.out.println(s1 == s2);
System.out.println(s1.equals(s2));
```

A) true, true
B) false, true
C) true, false
D) false, false
ANSWER:b

---

### Question 21

Which exception hierarchy is correct?
A) Exception -> RuntimeException -> NullPointerException
B) Throwable -> Exception -> RuntimeException
C) Error -> Exception -> RuntimeException
D) Object -> Throwable -> Exception
ANSWER: d

---

### Question 22

What does this stream operation do?

```java
list.stream().collect(Collectors.groupingBy(String::length))
```

A) Groups strings by their length
B) Counts the length of strings
C) Filters strings by length
D) Sorts strings by length
ANSWER:a

---

### Question 23

Which modifier allows a subclass in a different package to access a member?
A) private
B) protected
C) package-private (default)
D) public
ANSWER: b

---

### Question 24

What is the output of this code?

```java
StringBuilder sb = new StringBuilder("Hello");
sb.append(" World");
String s = sb.toString();
System.out.println(s);
```

A) Hello
B) World
C) Hello World
D) Compilation error
ANSWER:c

---

### Question 25

Which statement about concurrent collections is true?
A) ConcurrentHashMap allows null keys
B) CopyOnWriteArrayList is best for frequent writes
C) Collections.synchronizedList() provides thread safety
D) Vector is preferred over ArrayList for thread safety
ANSWER: d

---

### Question 26

What will this code print?

```java
LocalDate date = LocalDate.of(2025, 2, 28);
date.plusDays(1);
System.out.println(date);
```

A) 2025-03-01
B) 2025-02-28
C) 2025-03-02
D) Exception is thrown
ANSWER: a

---

### Question 27

Which is the correct way to handle multiple exceptions?
A) `catch (IOException | SQLException e)`
B) `catch (IOException, SQLException e)`
C) `catch (IOException || SQLException e)`
D) `catch (IOException & SQLException e)`
ANSWER: a

---

### Question 28

What is the purpose of the transient keyword?
A) Makes variables thread-safe
B) Prevents serialization of fields
C) Makes variables immutable
D) Allows null values
ANSWER:b

---

### Question 29

Which statement creates an infinite stream?
A) `Stream.generate(() -> 1)`
B) `Stream.of(1, 2, 3)`
C) `Arrays.stream(new int[]{1, 2, 3})`
D) `Stream.empty()`
ANSWER:a

---

### Question 30

What is the output of this code?

```java
try {
    throw new RuntimeException();
} catch (Exception e) {
    System.out.print("A");
} catch (RuntimeException e) {
    System.out.print("B");
}
```

A) A
B) B
C) AB
D) Compilation error
ANSWER:c

---

### Question 31

Which NumberFormat method formats currency?
A) `NumberFormat.getInstance()`
B) `NumberFormat.getCurrencyInstance()`
C) `NumberFormat.getPercentInstance()`
D) `NumberFormat.getNumberInstance()`
ANSWER:b

---

### Question 32

What happens when you try to add an element to a full ArrayBlockingQueue?
A) It throws an exception
B) It waits until space is available
C) It returns false
D) Depends on the method used
ANSWER:d

---

### Question 33

Which Path method removes redundant elements?
A) `resolve()`
B) `normalize()`
C) `relativize()`
D) `toAbsolutePath()`
ANSWER:b

---

### Question 34

What is the output of this code?

```java
Optional<String> opt = Optional.of("Hello");
System.out.println(opt.map(String::toUpperCase).orElse("WORLD"));
```

A) Hello
B) HELLO
C) WORLD
D) Optional[HELLO]
ANSWER:d

---

### Question 35

Which JDBC interface is used for prepared statements?
A) Statement
B) PreparedStatement
C) CallableStatement
D) DatabaseMetaData
ANSWER: b

---

### Question 36

What does this code demonstrate?

```java
synchronized(this) {
    // critical section
}
```

A) Method synchronization
B) Block synchronization
C) Class synchronization
D) Variable synchronization
ANSWER:b

---

### Question 37

Which collection maintains insertion order?
A) HashSet
B) LinkedHashSet
C) TreeSet
D) All of the above
ANSWER:c

---

### Question 38

What is the output of this code?

```java
List<String> list = new ArrayList<>();
list.add("A");
list.add("B");
list.add(1, "C");
System.out.println(list);
```

A) [A, B, C]
B) [A, C, B]
C) [C, A, B]
D) Exception is thrown
ANSWER:b

---

### Question 39

Which statement about resource bundles is correct?
A) They must be in the classpath root
B) They use locale-specific naming conventions
C) They can only contain String values
D) They are compiled into bytecode
ANSWER:d

---

### Question 40

What happens with this code?

```java
Thread t = new Thread(() -> System.out.println("Hello"));
t.start();
t.start();
```

A) Prints "Hello" twice
B) Prints "Hello" once
C) Throws IllegalThreadStateException
D) Compilation error
ANSWER: c

---

### Question 41

Which stream terminal operation returns a boolean?
A) `collect()`
B) `forEach()`
C) `anyMatch()`
D) `reduce()`
ANSWER:c

---

### Question 42

What is the correct way to create an immutable map?
A) `Map.of("key", "value")`
B) `new HashMap<>().put("key", "value")`
C) `Collections.unmodifiableMap(map)`
D) Both A and C
ANSWER:d

---

### Question 43

Which statement about sealed classes is true?
A) They were introduced in Java 8
B) They can be extended by any class
C) They restrict which classes can extend them
D) They cannot have subclasses
ANSWER:c

---

### Question 44

What is the output of this code?

```java
String s = "Hello World";
String[] parts = s.split(" ");
System.out.println(parts.length);
```

A) 1
B) 2
C) 11
D) Exception is thrown
ANSWER: b

---

### Question 45

Which method is used to wait for all tasks to complete in ExecutorService?
A) `shutdown()`
B) `shutdownNow()`
C) `awaitTermination()`
D) `submit()`
ANSWER: d

---

### Question 46

What does the Files.walk() method return?
A) List<Path>
B) Stream<Path>
C) Iterator<Path>
D) Set<Path>
ANSWER: b

---

### Question 47

Which annotation indicates a method parameter should not be null?
A) @NotNull
B) @NonNull
C) @Nonnull
D) All of the above (depending on the library)
ANSWER:a

---

### Question 48

What is the output of this code?

```java
int x = 5;
System.out.println(++x + x++);
```

A) 11
B) 12
C) 13
D) Compilation error
ANSWER:b

---

### Question 49

Which statement about records is correct?
A) Records can extend other classes
B) Records can have instance variables
C) Records are immutable by default
D) Records can implement interfaces
ANSWER: c

---

### Question 50

What is the correct way to handle a checked exception in a lambda?
A) Use try-catch inside the lambda
B) Wrap it in an unchecked exception
C) Use a method reference that handles the exception
D) All of the above are valid approaches
ANSWER:d

---

## Answer Key

**Do not look at this section until you complete the exam!**

<details>
<summary>Click to reveal answers (Don't peek!)</summary>

1. B (true, false - autoboxing creates new Integer objects for values outside cache range) x
2. A, B, C, D, E (All are valid) x
3. A (ISO format with T separator)
4. D (All execute exactly 5 times)
5. B (Polymorphism - Dog's method is called)
6. B (NullPointerException is thrown)
7. A (Filters and converts "apple" to "APPLE")
8. B, C (join() waits, synchronization prevents race conditions) x
9. A (FileNotFoundException is a subclass of IOException) x
10. A (ObjectOutputStream for serialization) x
11. B (Path.of() is the modern way) x
12. B (Selects users with age > 25)
13. B (French locale was set as default) x
14. C (Array index out of bounds)
15. B (List allows duplicates)
16. B (Sum of even numbers: 2 + 4 = 6)
17. A (List.of() creates immutable list)
18. B (Releases lock and waits) x
19. B (Interface methods are public by default)
20. B (Different objects, same content)
21. B (Correct hierarchy) x
22. A (Groups by string length)
23. B (protected allows subclass access)
24. C (StringBuilder concatenation)
25. C (Collections.synchronizedList provides thread safety) x
26. B (LocalDate is immutable) b
27. A (Multi-catch syntax)
28. B (Prevents field serialization)
29. A (generate() creates infinite stream)
30. D (Unreachable catch block) x
31. B (getCurrencyInstance())
32. D (Depends on add/offer/put method)
33. B (normalize() removes redundant elements)
34. B (Maps to uppercase)x
35. B (PreparedStatement interface)
36. B (Synchronized block)
37. B (LinkedHashSet maintains order)x
38. B (Inserts at index 1)
39. B (Locale-specific naming)x
40. C (Cannot start thread twice)
41. C (anyMatch returns boolean)
42. D (Both create immutable maps)
43. C (Restricts inheritance)
44. B (Splits into 2 parts)
45. C (awaitTermination waits) x
46. B (Returns Stream<Path>)
47. D (Library dependent)x
48. C (++x makes x=6, then 6+6=12, then x++ makes x=7, so 6+6=12... wait, let me recalculate: ++x makes x=6, so first part is 6, then x++ uses 6 and increments to 7, so 6+6=12)
49. C, D (Records are immutable and can implement interfaces) x
50. D (All are valid approaches)

</details>

## Scoring Guide

- 50-47 correct: Excellent (94-100%)
- 46-42 correct: Very Good (84-92%)
- 41-37 correct: Good (74-82%)
- 36-34 correct: Pass (68-72%)
- Below 34: Need more study
