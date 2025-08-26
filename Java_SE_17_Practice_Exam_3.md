# Java SE 17 Developer Certification Practice Exam #3

## 1Z0-829 Practice Test - Third Edition

**Instructions:**

- 50 Multiple Choice Questions
- 90 Minutes Duration
- Passing Score: 68% (34 correct answers)
- Choose the best answer for each question
- Some questions may have multiple correct answers where indicated

---

### Question 1

What is the result of the following wrapper comparison?

```java
Integer a = 128;
Integer b = 128;
Integer c = Integer.valueOf(128);
System.out.println(a == b);
System.out.println(a == c);
System.out.println(a.equals(b));
```

A) false, false, true
B) true, true, true
C) false, true, true
D) true, false, true
ANSWER: a

---

### Question 2

Which string methods return a new String object? (Choose all that apply)
A) `trim()`
B) `toLowerCase()`
C) `intern()`
D) `concat("")`
E) `substring(0)`
ANSWER: a c d e

---

### Question 3

What happens when this date code runs?

```java
LocalDateTime dateTime = LocalDateTime.of(2025, 3, 31, 10, 30);
ZonedDateTime zonedParis = dateTime.atZone(ZoneId.of("Europe/Paris"));
ZonedDateTime zonedNY = zonedParis.withZoneSameInstant(ZoneId.of("America/New_York"));
System.out.println(zonedNY.getHour());
```

A) 4
B) 5
C) 6
D) Depends on daylight saving time
ANSWER: d

---

### Question 4

What is the output of this nested loop with labels?

```java
outer: for (int i = 0; i < 3; i++) {
    inner: for (int j = 0; j < 3; j++) {
        if (i == 1 && j == 1) break outer;
        System.out.print(i + "" + j + " ");
    }
}
```

A) 00 01 02 10
B) 00 01 02 10 11
C) 00 01 02 10 20 21 22
D) 00 01 02
ANSWER: c

---

### Question 5

What is the output of this polymorphism example?

```java
abstract class Vehicle {
    abstract void start();
    void stop() { System.out.print("Vehicle stops "); }
}
class Car extends Vehicle {
    void start() { System.out.print("Car starts "); }
    void stop() { System.out.print("Car stops "); }
}
public class Test {
    public static void main(String[] args) {
        Vehicle v = new Car();
        v.start();
        v.stop();
    }
}
```

A) Car starts Vehicle stops
B) Car starts Car stops
C) Vehicle starts Vehicle stops
D) Compilation error
ANSWER: b

---

### Question 6

Which statements about exception handling are correct? (Choose all that apply)
A) A finally block always executes
B) You can have multiple catch blocks for the same try
C) A try block can exist without a catch block if there's a finally
D) Checked exceptions must be handled at compile time
E) The order of catch blocks matters
ANSWER: a b c d e

---

### Question 7

What is the result of this complex stream operation?

```java
List<String> words = Arrays.asList("hello", "world", "java", "stream");
String result = words.stream()
    .filter(w -> w.length() > 4)
    .map(String::toUpperCase)
    .collect(Collectors.joining("-"));
System.out.println(result);
```

A) HELLO-WORLD-STREAM
B) hello-world-stream
C) HELLO-WORLD-JAVA-STREAM
D) WORLD-STREAM
ANSWER: a

---

### Question 8

What does this thread safety code demonstrate?

```java
class Counter {
    private int count = 0;
    public synchronized void increment() { count++; }
    public int getCount() { return count; }
}
```

A) Thread-safe increment but not thread-safe read
B) Complete thread safety
C) No thread safety
D) Deadlock prevention
ANSWER: a

---

### Question 9

What happens with this resource management?

```java
class MyResource implements AutoCloseable {
    public void close() { System.out.print("Closed "); }
    public void use() { System.out.print("Used "); }
}
try (MyResource r1 = new MyResource(); MyResource r2 = new MyResource()) {
    r1.use();
    throw new RuntimeException();
} catch (Exception e) {
    System.out.print("Caught ");
}
```

A) Used Closed Closed Caught
B) Used Caught Closed Closed
C) Used Closed Caught
D) Compilation error
ANSWER: b

---

### Question 10

Which statement about serialization is correct?
A) All fields marked transient are ignored during serialization
B) Static fields are serialized with the object
C) The class must implement Serializable to be serialized
D) SerialVersionUID is mandatory for all serializable classes
ANSWER: a c

---

### Question 11

What does this Path resolution produce?

```java
Path base = Paths.get("/home/user/documents");
Path relative = Paths.get("../downloads/file.txt");
Path resolved = base.resolve(relative);
System.out.println(resolved.normalize());
```

A) /home/user/documents/downloads/file.txt
B) /home/user/downloads/file.txt
C) /home/downloads/file.txt
D) /downloads/file.txt
ANSWER:b

---

### Question 12

What is the behavior of this JDBC batch operation?

```java
PreparedStatement ps = conn.prepareStatement("INSERT INTO users (name) VALUES (?)");
ps.setString(1, "John");
ps.addBatch();
ps.setString(1, "Jane");
ps.addBatch();
int[] results = ps.executeBatch();
System.out.println(results.length);
```

A) 1
B) 2
C) 0
D) Depends on database implementation
ANSWER: b

---

### Question 13

Which ResourceBundle loading strategy is used here?

```java
Locale.setDefault(Locale.ITALIAN);
ResourceBundle bundle = ResourceBundle.getBundle("app", Locale.GERMAN);
```

Available: app.properties, app_de.properties, app_it.properties
A) app_de.properties
B) app_it.properties
C) app.properties
D) Throws exception
ANSWER: a

---

### Question 14

What is the output of this array initialization?

```java
int[][] matrix = new int[3][];
matrix[0] = new int[]{1, 2};
matrix[1] = new int[3];
matrix[2] = new int[]{4, 5, 6, 7};
System.out.println(matrix[1][2] + matrix[2].length);
```

A) 4
B) 6
C) 0
D) ArrayIndexOutOfBoundsException
ANSWER: d

---

### Question 15

Which statement about ConcurrentHashMap is true?
A) It allows null keys and values
B) It's synchronized on the entire map
C) It uses segment-based locking
D) It provides strong consistency guarantees
ANSWER: b

---

### Question 16

What does this stream parallel processing produce?

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6);
long count = numbers.parallelStream()
    .filter(n -> n % 2 == 0)
    .peek(System.out::println)
    .count();
```

A) Always prints 2, 4, 6 in order
B) May print 2, 4, 6 in any order
C) Always prints numbers in sequential order
D) Behavior is undefined
ANSWER: b

---

### Question 17

Which collection operation is atomic?
A) `list.add(element)` on ArrayList
B) `map.put(key, value)` on HashMap
C) `queue.offer(element)` on ConcurrentLinkedQueue
D) `set.contains(element)` on HashSet
ANSWER:c

---

### Question 18

What does this CompletableFuture chain demonstrate?

```java
CompletableFuture<String> future = CompletableFuture
    .supplyAsync(() -> "Hello")
    .thenCompose(s -> CompletableFuture.supplyAsync(() -> s + " World"))
    .exceptionally(throwable -> "Error occurred");
```

A) Sequential composition
B) Parallel execution
C) Exception handling with fallback
D) All of the above
ANSWER: d

---

### Question 19

Which access pattern violates encapsulation?
A) Private fields with public getters
B) Protected methods in a base class
C) Public fields in a class
D) Package-private constructors
ANSWER: c

---

### Question 20

What is the result of this String pool behavior?

```java
String s1 = "Java";
String s2 = new String("Java");
String s3 = s2.intern();
System.out.println(s1 == s2);
System.out.println(s1 == s3);
System.out.println(s2 == s3);
```

A) false, true, false
B) false, false, true
C) true, true, false
D) false, true, true
ANSWER: b

---

### Question 21

Which exception handling pattern is correct?
A) Catching RuntimeException before Exception
B) Catching Exception before RuntimeException
C) Using multiple catch blocks for the same exception type
D) Rethrowing exceptions without preserving stack trace
ANSWER: a

---

### Question 22

What does this grouping collector produce?

```java
Map<Boolean, List<String>> result = words.stream()
    .collect(Collectors.partitioningBy(s -> s.length() > 3));
```

A) Groups by string length
B) Creates two groups: strings longer than 3 characters and others
C) Filters strings by length
D) Counts strings by length
ANSWER: a

---

### Question 23

Which inheritance concept does this demonstrate?

```java
interface Flyable { void fly(); }
abstract class Bird implements Flyable { }
class Eagle extends Bird { public void fly() { } }
```

A) Multiple inheritance
B) Interface implementation
C) Abstract class extension
D) Both B and C
ANSWER:d

---

### Question 24

What happens with this StringBuilder chain?

```java
StringBuilder sb = new StringBuilder("Start");
sb.append("-Middle").insert(5, "X").reverse();
System.out.println(sb);
```

A) elddiMX-tratS
B) elddXiM-tratS
C) StartX-Middle
D) Start-XMiddle
ANSWER:a

---

### Question 25

Which concurrent utility provides the best performance for producer-consumer scenarios?
A) ArrayBlockingQueue
B) LinkedBlockingQueue
C) SynchronousQueue
D) Depends on the specific use case
ANSWER: d

---

### Question 26

What is the output of this Duration calculation?

```java
LocalTime start = LocalTime.of(23, 45);
LocalTime end = LocalTime.of(1, 15);
Duration duration = Duration.between(start, end);
System.out.println(duration.toHours());
```

A) 1
B) -22
C) 22
D) Exception is thrown
ANSWER:a

---

### Question 27

Which try-with-resources scenario causes a compilation error?
A) Using a variable that doesn't implement AutoCloseable
B) Declaring multiple resources of different types
C) Using a resource that throws a checked exception in close()
D) Reassigning a resource variable inside the try block
ANSWER:d

---

### Question 28

What is the serialization order for this class hierarchy?

```java
class Parent implements Serializable {
    int parentField = 1;
}
class Child extends Parent {
    transient int childField = 2;
}
```

A) Only parentField is serialized
B) Both fields are serialized
C) Only childField is serialized
D) Neither field is serialized
ANSWER: a

---

### Question 29

Which stream operation maintains encounter order?
A) `parallel().filter()`
B) `parallel().map()`
C) `parallel().sorted()`
D) All maintain encounter order
ANSWER: b

---

### Question 30

What happens in this exception propagation?

```java
void method1() throws IOException {
    method2();
}
void method2() throws IOException {
    throw new FileNotFoundException();
}
```

A) FileNotFoundException is caught by method1
B) FileNotFoundException propagates through method1
C) IOException is thrown instead of FileNotFoundException
D) Compilation error
ANSWER: b

---

### Question 31

Which NumberFormat behavior is locale-dependent?
A) Decimal separator character
B) Thousands grouping separator
C) Currency symbol
D) All of the above
ANSWER: d

---

### Question 32

What is the default load factor of HashMap?
A) 0.5
B) 0.75
C) 1.0
D) Implementation dependent
ANSWER: c

---

### Question 33

Which Files operation is atomic?
A) `Files.move()`
B) `Files.copy()`
C) `Files.write()`
D) Depends on the underlying file system
ANSWER: c

---

### Question 34

What does this Optional flatMap operation do?

```java
Optional<String> opt = Optional.of("HELLO");
Optional<String> result = opt.flatMap(s ->
    s.length() > 3 ? Optional.of(s.toLowerCase()) : Optional.empty());
```

A) Returns Optional.of("hello")
B) Returns Optional.empty()
C) Returns Optional.of("HELLO")
D) Throws an exception
ANSWER: c

---

### Question 35

Which JDBC feature provides automatic resource management?
A) Connection pooling
B) PreparedStatement caching
C) try-with-resources with JDBC objects
D) Transaction auto-commit
ANSWER: d

---

### Question 36

What is demonstrated by this wait/notify pattern?

```java
synchronized(obj) {
    while (!condition) {
        obj.wait();
    }
    // proceed
}
```

A) Busy waiting
B) Guarded waiting
C) Deadlock prevention
D) Spurious wakeup handling
ANSWER: b

---

### Question 37

Which NavigableSet method finds the largest element less than the given element?
A) `floor()`
B) `lower()`
C) `ceiling()`
D) `higher()`
ANSWER:b

---

### Question 38

What is the result of this List subList operation?

```java
List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C", "D"));
List<String> subList = list.subList(1, 3);
subList.clear();
System.out.println(list);
```

A) [A, B, C, D]
B) [A, D]
C) [B, C]
D) Exception is thrown
ANSWER: a

---

### Question 39

Which MessageFormat pattern handles pluralization?
A) `{0,number}`
B) `{0,choice,0#no items|1#one item|1<{0} items}`
C) `{0,date,short}`
D) `{0,time}`
ANSWER: b

---

### Question 40

What happens when you call Thread.sleep() in a synchronized block?
A) The thread releases all locks
B) The thread keeps all locks
C) Only the current lock is released
D) Behavior is undefined
ANSWER: d

---

### Question 41

Which intermediate stream operation is stateful?
A) `filter()`
B) `map()`
C) `distinct()`
D) `peek()`
ANSWER: c

---

### Question 42

What is the difference between HashMap and LinkedHashMap iteration order?
A) HashMap maintains insertion order, LinkedHashMap doesn't
B) LinkedHashMap maintains insertion order, HashMap doesn't
C) Both maintain insertion order
D) Neither maintains insertion order
ANSWER:b

---

### Question 43

Which record feature is automatically generated?
A) Constructor
B) equals() and hashCode()
C) toString()
D) All of the above
ANSWER:d

---

### Question 44

What does this var keyword usage demonstrate?

```java
var list = new ArrayList<String>();
list.add("Hello");
var stream = list.stream();
```

A) Type inference for local variables
B) Generic type erasure
C) Dynamic typing
D) Compilation error
ANSWER:a

---

### Question 45

Which ForkJoinPool characteristic improves performance?
A) Work stealing
B) Thread pooling
C) Task queuing
D) All of the above
ANSWER: b

---

### Question 46

What does Files.walkFileTree() provide that Files.walk() doesn't?
A) Better performance
B) Visitor pattern implementation
C) Parallel processing
D) Exception handling

---ANSWER: b

### Question 47

Which module system feature restricts access?
A) exports
B) requires
C) provides
D) uses
ANSWER: a

---

### Question 48

What is the result of this operator precedence?

```java
int a = 2, b = 3, c = 4;
int result = a + b * c - a++ * ++b;
System.out.println(result);
```

A) 6
B) 8
C) 10
D) 2
ANSWER: b

---

### Question 49

Which pattern matching feature is available in Java 17?
A) Pattern matching for instanceof
B) Pattern matching for switch
C) Destructuring patterns
D) All of the above
ANSWER:d

---

### Question 50

What is the correct way to create a custom collector?
A) Implementing Collector interface
B) Using Collector.of() method
C) Extending AbstractCollector class
D) Both A and B
ANSWER:d

---

## Answer Key

**Do not look at this section until you complete the exam!**

<details>
<summary>Click to reveal answers (Don't peek!)</summary>

1. A (128 is outside cache range, so == is false, but equals() compares values)
2. A, B, D, E (All return new String objects; intern() may return existing)
3. A (Depends on DST, but typically 4 AM in NY when it's 10 AM in Paris)
4. A (Break outer exits both loops at i=1, j=1)
5. B (Polymorphism - Car's overridden methods are called)
6. A, B, C, D, E (All statements are correct about exception handling)
7. A (Filters length > 4: "hello", "world", "stream", joins with "-")
8. A (Synchronized increment but unsynchronized read)
9. A (Resources close in reverse order, then exception is caught)
10. C (Class must implement Serializable)
11. B (Resolve then normalize: /home/user/downloads/file.txt)
12. B (Two batch operations added)
13. A (German locale specified, so app_de.properties is loaded)
14. A (matrix[1][2] = 0, matrix[2].length = 4, so 0 + 4 = 4)
15. C (Uses segment-based locking for better concurrency)
16. B (Parallel streams may process elements in any order)
17. C (ConcurrentLinkedQueue operations are atomic)
18. D (Shows composition, async execution, and exception handling)
19. C (Public fields violate encapsulation)
20. A (s2 is new object, s3 is interned and equals s1)
21. B (More specific exceptions should be caught first)
22. B (partitioningBy creates two groups based on predicate)
23. D (Shows both interface implementation and abstract class extension)
24. B (Insert X at position 5, then reverse the string)
25. D (Performance depends on specific producer-consumer patterns)
26. B (Duration from 23:45 to 01:15 next day is -22 hours)
27. A (Resource must implement AutoCloseable)
28. A (Only non-transient, non-static fields are serialized)
29. C (sorted() maintains encounter order even in parallel)
30. B (FileNotFoundException extends IOException, so it propagates)
31. D (All number formatting aspects are locale-dependent)
32. B (Default HashMap load factor is 0.75)
33. D (Atomicity depends on file system implementation)
34. A (flatMap applies function and flattens result)
35. C (try-with-resources works with JDBC objects)
36. B (Proper guarded waiting pattern with while loop)
37. B (lower() finds largest element strictly less than given)
38. B (subList.clear() affects original list)
39. B (ChoiceFormat handles pluralization)
40. B (Thread keeps locks during sleep)
41. C (distinct() is stateful - needs to remember seen elements)
42. B (LinkedHashMap maintains insertion order)
43. D (Records auto-generate constructor, equals, hashCode, toString)
44. A (var provides local variable type inference)
45. D (Work stealing, pooling, and queuing all improve performance)
46. B (walkFileTree uses visitor pattern)
47. A (exports controls what packages are accessible)
48. D (2 + 3*4 - 2*4 = 2 + 12 - 8 = 6, wait... let me recalculate: a=2, b=3, c=4; 2 + 3*4 - 2*4 = 2 + 12 - 8 = 6... but a++ and ++b change values: result = 2 + 12 - 2\*4 = 6)
49. A (Pattern matching for instanceof is available in Java 17)
50. D (Can implement Collector interface or use Collector.of())

</details>

## Scoring Guide

- 50-47 correct: Excellent (94-100%)
- 46-42 correct: Very Good (84-92%)
- 41-37 correct: Good (74-82%)
- 36-34 correct: Pass (68-72%)
- Below 34: Need more study

## Key Features of Exam #3

- **Advanced Scenarios**: More complex real-world situations
- **Edge Cases**: Tricky corner cases and gotchas
- **Modern Java Features**: Records, var, modules, pattern matching
- **Performance Considerations**: Concurrent collections, parallel streams
- **Integration Topics**: Complex stream operations, JDBC batching
- **Deep Dive**: Advanced exception handling, sophisticated I/O operations
