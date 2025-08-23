# Java SE 17 Developer Certification Practice Exam #2

## 1Z0-829 Practice Test - Second Edition

**Instructions:**

- 50 Multiple Choice Questions
- 90 Minutes Duration
- Passing Score: 68% (34 correct answers)
- Choose the best answer for each question
- Some questions may have multiple correct answers where indicated

---

### Question 1

What is the result of the following code?

```java
Double d1 = 127.0;
Double d2 = 127.0;
System.out.println(d1 == d2);
```

A) true
B) false
C) Compilation error
D) Runtime exception
ANSWER:a

---

### Question 2

Which of the following string operations are correct? (Choose all that apply)
A) `"Hello".substring(1, 3)` returns "el"
B) `"Hello".charAt(5)` throws StringIndexOutOfBoundsException
C) `"Hello".indexOf("ll")` returns 2
D) `"Hello".replace('l', 'x')` returns "Hexxo"
E) `"Hello".length()` returns 5
ANSWER: a b d e

---

### Question 3

What will this date/time code output?

```java
LocalDate date = LocalDate.of(2025, Month.FEBRUARY, 28);
Period period = Period.ofDays(1);
LocalDate newDate = date.plus(period);
System.out.println(newDate);
```

A) 2025-03-01
B) 2025-02-29
C) 2025-03-02
D) Exception is thrown
ANSWER:b

---

### Question 4

How many times will "Hello" be printed?

```java
for (int i = 0; i < 3; i++) {
    for (int j = 0; j < 2; j++) {
        if (i == 1 && j == 0) continue;
        System.out.println("Hello");
    }
}
```

A) 4
B) 5
C) 6
D) 3
ANSWER:B

---

### Question 5

What is the output of this inheritance example?

```java
class Shape {
    protected String name = "Shape";
    public void display() { System.out.println("Shape: " + name); }
}
class Circle extends Shape {
    protected String name = "Circle";
    public void display() { System.out.println("Circle: " + super.name); }
}
public class Test {
    public static void main(String[] args) {
        Shape s = new Circle();
        s.display();
    }
}
```

A) Shape: Shape
B) Circle: Circle
C) Circle: Shape
D) Shape: Circle
ANSWER: c

---

### Question 6

Which statements about checked exceptions are true? (Choose all that apply)
A) They must be caught or declared
B) They extend RuntimeException
C) IOException is a checked exception
D) They can be thrown in constructors
E) They are checked at compile time
ANSWER: a c e

---

### Question 7

What does this stream operation produce?

```java
List<String> words = Arrays.asList("apple", "banana", "apricot", "cherry");
long count = words.stream()
    .filter(w -> w.startsWith("a"))
    .count();
System.out.println(count);
```

A) 1
B) 2
C) 3
D) 4
ANSWER: b

---

### Question 8

Which statement about the volatile keyword is correct?
A) It makes operations atomic
B) It provides mutual exclusion
C) It ensures visibility of changes across threads
D) It prevents race conditions completely
ANSWER: d

---

### Question 9

What happens when this try-with-resources code runs and the file doesn't exist?

```java
try (BufferedReader br = Files.newBufferedReader(Paths.get("missing.txt"))) {
    return br.readLine();
} catch (IOException e) {
    return "Error";
}
```

A) Returns null
B) Returns "Error"
C) Throws uncaught exception
D) Compilation error
ANSWER: b

---

### Question 10

Which serialization concept prevents a field from being serialized?
A) static
B) final
C) transient
D) volatile
ANSWER: c

---

### Question 11

What is the result of this Path operation?

```java
Path path = Paths.get("/home/user/../documents/./file.txt");
System.out.println(path.normalize());
```

A) /home/user/../documents/./file.txt
B) /home/documents/file.txt
C) /documents/file.txt
D) /home/user/documents/file.txt
ANSWER: d

---

### Question 12

What will this JDBC transaction code do?

```java
conn.setAutoCommit(false);
try {
    stmt.executeUpdate("INSERT INTO users VALUES (1, 'John')");
    stmt.executeUpdate("INSERT INTO users VALUES (1, 'Jane')"); // Duplicate key
    conn.commit();
} catch (SQLException e) {
    conn.rollback();
}
```

A) Insert both records
B) Insert only John
C) Insert only Jane
D) Insert neither record
ANSWER: d

---

### Question 13

Which ResourceBundle will be loaded for Locale.CANADA_FRENCH?

```java
ResourceBundle.getBundle("messages", Locale.CANADA_FRENCH)
```

Available files: messages.properties, messages_fr.properties, messages_en.properties
A) messages.properties
B) messages_fr.properties
C) messages_en.properties
D) Throws MissingResourceException
ANSWER: a

---

### Question 14

What is the output of this array code?

```java
int[][] matrix = {{1, 2}, {3, 4, 5}};
System.out.println(matrix[1].length);
```

A) 2
B) 3
C) 5
D) Compilation error
ANSWER: b

---

### Question 15

Which Map implementation maintains insertion order?
A) HashMap
B) TreeMap
C) LinkedHashMap
D) ConcurrentHashMap
ANSWER: c

---

### Question 16

What is the result of this stream reduction?

```java
List<Integer> numbers = Arrays.asList(1, 2, 3, 4);
Optional<Integer> result = numbers.stream()
    .reduce((a, b) -> a * b);
System.out.println(result.get());
```

A) 10
B) 24
C) 4
D) Exception is thrown
ANSWER: b

---

### Question 17

Which statement creates a thread-safe collection?
A) `List<String> list = new ArrayList<>();`
B) `List<String> list = Collections.synchronizedList(new ArrayList<>());`
C) `List<String> list = new Vector<>();`
D) Both B and C
ANSWER: b

---

### Question 18

What does this concurrent code demonstrate?

```java
CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> "Hello")
    .thenApply(s -> s + " World");
System.out.println(future.get());
```

A) Asynchronous computation chaining
B) Thread synchronization
C) Parallel stream processing
D) Lock-free programming
ANSWER: a

---

### Question 19

Which access modifier allows access from anywhere?
A) private
B) protected
C) package-private
D) public
ANSWER: d

---

### Question 20

What is the output of this String comparison?

```java
String s1 = "ABC";
String s2 = "AB" + "C";
String s3 = "AB" + new String("C");
System.out.println(s1 == s2);
System.out.println(s1 == s3);
```

A) true, true
B) true, false
C) false, true
D) false, false
ANSWER: b

---

### Question 21

Which exception is thrown when a method is called on a null reference?
A) IllegalArgumentException
B) NullPointerException
C) IllegalStateException
D) RuntimeException
ANSWER: b

---

### Question 22

What does this Collector do?

```java
Map<Integer, List<String>> result = words.stream()
    .collect(Collectors.groupingBy(String::length));
```

A) Groups words by their first character
B) Groups words by their length
C) Counts words by length
D) Sorts words by length
ANSWER: b

---

### Question 23

Which keyword is used to prevent method overriding?
A) static
B) final
C) private
D) abstract
ANSWER: b

---

### Question 24

What is the result of this StringBuilder operation?

```java
StringBuilder sb = new StringBuilder("Hello");
sb.insert(5, " World").reverse();
System.out.println(sb);
```

A) Hello World
B) dlroW olleH
C) dlroW olleH
D) World Hello
ANSWER: b

---

### Question 25

Which BlockingQueue method blocks until space is available?
A) add()
B) offer()
C) put()
D) poll()
ANSWER: a

---

### Question 26

What will this Period calculation output?

```java
LocalDate start = LocalDate.of(2025, 1, 15);
LocalDate end = LocalDate.of(2025, 3, 20);
Period period = Period.between(start, end);
System.out.println(period.getMonths() + " months, " + period.getDays() + " days");
```

A) 2 months, 5 days
B) 2 months, 35 days
C) 3 months, 5 days
D) 65 days total
ANSWER: a

---

### Question 27

Which is the correct syntax for try-with-resources with multiple resources?
A) `try (Resource1 r1; Resource2 r2) { }`
B) `try (Resource1 r1, Resource2 r2) { }`
C) `try (Resource1 r1 && Resource2 r2) { }`
D) `try (Resource1 r1 | Resource2 r2) { }`
ANSWER: a

---

### Question 28

What happens to static fields during serialization?
A) They are serialized normally
B) They are not serialized
C) They cause a compilation error
D) They throw a runtime exception
ANSWER: a

---

### Question 29

Which stream operation is lazy?
A) forEach()
B) collect()
C) filter()
D) count()
ANSWER: b

---

### Question 30

What is the output of this exception handling code?

```java
try {
    throw new IllegalArgumentException();
} catch (RuntimeException e) {
    System.out.print("A");
    throw new IllegalStateException();
} catch (Exception e) {
    System.out.print("B");
} finally {
    System.out.print("C");
}
```

A) A
B) AC
C) ABC
D) AC followed by uncaught exception
ANSWER: c

---

### Question 31

Which method parses a currency value in German locale?

```java
NumberFormat nf = NumberFormat.getCurrencyInstance(Locale.GERMANY);
```

A) `nf.format("123,45 €")`
B) `nf.parse("123,45 €")`
C) `nf.parseNumber("123,45 €")`
D) `nf.valueOf("123,45 €")`
ANSWER: a

---

### Question 32

What is the initial capacity of a default ArrayList?
A) 0
B) 10
C) 16
D) Implementation dependent
ANSWER: c

---

### Question 33

Which Files method checks if a path exists?
A) `Files.isExists(path)`
B) `Files.exists(path)`
C) `Files.checkExists(path)`
D) `path.exists()`
ANSWER: a

---

### Question 34

What does this Optional chain return?

```java
Optional<String> opt = Optional.empty();
String result = opt.map(String::toUpperCase)
    .orElse("DEFAULT");
System.out.println(result);
```

A) null
B) DEFAULT
C) Empty string
D) Exception is thrown
ANSWER: b

---

### Question 35

Which JDBC ResultSet method moves to the next row?
A) moveNext()
B) next()
C) forward()
D) advance()
ANSWER: b

---

### Question 36

What is demonstrated by this code?

```java
Object lock = new Object();
synchronized(lock) {
    // critical section
    lock.notify();
}
```

A) Thread communication
B) Deadlock prevention
C) Race condition
D) Thread interruption
ANSWER: a

---

### Question 37

Which Set implementation sorts elements?
A) HashSet
B) LinkedHashSet
C) TreeSet
D) EnumSet
ANSWER: c

---

### Question 38

What is the output of this List operation?

```java
List<String> list = new ArrayList<>(Arrays.asList("A", "B", "C"));
list.remove(1);
list.add(1, "X");
System.out.println(list);
```

A) [A, X, C]
B) [A, B, X]
C) [X, A, C]
D) [A, X, B, C]
ANSWER: a

---

### Question 39

Which statement about MessageFormat is correct?
A) It can format dates automatically
B) It uses {0}, {1} as placeholders
C) It's thread-safe
D) It only works with String arguments
ANSWER: b

---

### Question 40

What happens when you interrupt a waiting thread?

```java
Thread t = new Thread(() -> {
    try {
        Thread.sleep(1000);
    } catch (InterruptedException e) {
        System.out.println("Interrupted");
    }
});
t.start();
t.interrupt();
```

A) Thread stops immediately
B) InterruptedException is thrown and caught
C) Thread continues sleeping
D) Compilation error
ANSWER: b

---

### Question 41

Which stream operation produces another stream?
A) forEach()
B) reduce()
C) flatMap()
D) collect()
ANSWER: d

---

### Question 42

What is the difference between fail-fast and fail-safe iterators?
A) Fail-fast throws exceptions, fail-safe doesn't
B) Fail-fast works with concurrent modifications, fail-safe doesn't
C) No difference
D) Fail-safe is faster
ANSWER: a

---

### Question 43

Which is a valid record declaration?
A) `record Person(String name) { }`
B) `record Person(String name) extends Object { }`
C) `record Person(var name) { }`
D) `record Person(String name) implements Serializable { }`
ANSWER: a

---

### Question 44

What is the result of this text block?

```java
String sql = """
    SELECT *
    FROM users
    WHERE active = true
    """;
System.out.println(sql.lines().count());
```

A) 1
B) 3
C) 4
D) Compilation error
ANSWER: d

---

### Question 45

Which ExecutorService method submits a task that returns a result?
A) execute()
B) submit()
C) invoke()
D) schedule()
ANSWER: b

---

### Question 46

What does Files.copy() do when the target exists?
A) Overwrites the target
B) Throws an exception
C) Skips the operation
D) Depends on options provided
ANSWER: d

---

### Question 47

Which annotation is part of the standard Java API for null checking?
A) @Nullable
B) @NonNull
C) @NotNull
D) None of the above
ANSWER: c

---

### Question 48

What is the output of this increment operation?

```java
int i = 5;
int j = ++i + i++ + ++i;
System.out.println(j);
```

A) 18
B) 19
C) 20
D) 21
ANSWER: b

---

### Question 49

Which statement about switch expressions (Java 14+) is correct?
A) They must have a default case
B) They can use -> arrows
C) They return a value
D) All of the above
ANSWER:d

---

### Question 50

What is the correct way to create a custom exception?
A) `class MyException extends Exception { }`
B) `class MyException extends RuntimeException { }`
C) `class MyException extends Throwable { }`
D) All of the above are valid
ANSWER: b

---

## Answer Key

**Do not look at this section until you complete the exam!**

<details>
<summary>Click to reveal answers (Don't peek!)</summary>

1. B (Double objects are not cached, so == compares references)
2. A, B, C, D, E (All statements are correct)
3. A (February 28 + 1 day = March 1 in 2025, not a leap year)
4. B (Skips one iteration when i=1, j=0, so 6-1=5)
5. C (Circle's display() method prints super.name which is "Shape")
6. A, C, D, E (Checked exceptions must be handled, IOException is checked, can be in constructors, checked at compile time)
7. B ("apple" and "apricot" start with "a")
8. C (volatile ensures visibility, not atomicity or mutual exclusion)
9. B (IOException is caught and "Error" is returned)
10. C (transient fields are not serialized)
11. B (normalize() resolves .. and . in paths)
12. D (Transaction is rolled back due to duplicate key exception)
13. B (messages_fr.properties matches the French language)
14. B (Second row has 3 elements)
15. C (LinkedHashMap maintains insertion order)
16. B (1*2*3\*4 = 24)
17. D (Both Collections.synchronizedList and Vector are thread-safe)
18. A (CompletableFuture chains asynchronous operations)
19. D (public allows access from anywhere)
20. B (Compile-time concatenation vs runtime)
21. B (NullPointerException for null method calls)
22. B (Groups words by their length)
23. B (final prevents overriding)
24. C (Insert, then reverse: "Hello World" becomes "dlroW olleH")
25. C (put() blocks until space available)
26. A (Period between Jan 15 and Mar 20 is 2 months, 5 days)
27. B (Comma separates multiple resources)
28. B (Static fields are not serialized)
29. C (filter() is a lazy intermediate operation)
30. D (Finally block executes, then exception propagates)
31. B (parse() method parses formatted strings)
32. B (Default ArrayList capacity is 10)
33. B (Files.exists() checks existence)
34. B (Empty optional returns orElse value)
35. B (next() moves to next row)
36. A (notify() is for thread communication)
37. C (TreeSet sorts elements)
38. A (Remove B, insert X at position 1)
39. B (Uses {0}, {1} placeholders)
40. B (InterruptedException thrown and caught)
41. C (flatMap() returns a stream)
42. A (Fail-fast throws ConcurrentModificationException)
43. A, D (Valid record syntax, can implement interfaces)
44. B (Text block has 3 lines of content)
45. B (submit() returns Future for result)
46. D (Behavior depends on CopyOption parameters)
47. D (Standard Java doesn't include null annotations)
48. C (i becomes 6, then 6+6+8=20, i ends at 8)
49. D (All statements about switch expressions are correct)
50. D (All are valid ways to create custom exceptions)

</details>

## Scoring Guide

- 50-47 correct: Excellent (94-100%)
- 46-42 correct: Very Good (84-92%)
- 41-37 correct: Good (74-82%)
- 36-34 correct: Pass (68-72%)
- Below 34: Need more study

## Key Differences from Exam #1

- More focus on advanced features (text blocks, records, switch expressions)
- Different scenarios for similar concepts
- More complex code analysis questions
- Additional edge cases and tricky situations
- Emphasis on newer Java features and best practices
