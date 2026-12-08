# Java Interview Preparation – 4+ Years Experience

## Interview-Level Basic Programming Problems

A comprehensive collection of frequently asked Java programming interview questions and solutions for Java developers with **4+ years of experience**.

This repository focuses on writing **optimized, clean, readable, and maintainable Java code** while strengthening core programming concepts, problem-solving skills, and logical thinking.

The primary goal is to prepare for Java developer interviews by covering frequently asked coding problems from basic to intermediate levels.

---

## 🎯 Repository Objectives

- Practice frequently asked Java coding interview questions.
- Strengthen Core Java and Object-Oriented Programming concepts.
- Improve problem-solving and logical thinking skills.
- Understand multiple approaches to solving programming problems.
- Focus on optimized solutions with better time and space complexity.
- Follow clean code principles and meaningful naming conventions.
- Write reusable, readable, and maintainable Java code.
- Prepare for technical interviews targeting Java developers with 4+ years of experience.

---

## 🛠️ Technologies & Concepts Covered

| Technology / Concept | Topics |
|---|---|
| Java | Core Java, Java 8, Java 17 fundamentals |
| OOP | Encapsulation, Inheritance, Polymorphism, Abstraction |
| String | String manipulation, anagrams, palindrome, frequency |
| Arrays | Searching, sorting, rotation, subarrays |
| Collections | List, Set, Map, Queue, Stack |
| Java 8 | Lambda Expressions, Functional Interfaces, Method References |
| Stream API | Filtering, Mapping, Sorting, Grouping, Reducing |
| Basic DSA | Searching, Sorting, Two Pointers, Sliding Window, Recursion |
| Problem Solving | Logical programming and optimization |
| Clean Code | Readability, maintainability, and best practices |

---

## 📚 Topics & Problem Categories

### 1. Core Java & OOP Concepts

- Classes and Objects
- Constructor and Constructor Overloading
- Method Overloading and Overriding
- Inheritance
- Encapsulation
- Abstraction
- Polymorphism
- Interface vs Abstract Class
- Static and Final Keywords
- Shallow Copy vs Deep Copy
- Immutable Classes
- Exception Handling

### 2. String Programming Problems

- Reverse a String
- Reverse Words in a String
- Check Palindrome String
- Check Anagram Strings
- Find Duplicate Characters
- Find First Non-Repeated Character
- Find First Repeated Character
- Count Character Frequency
- Remove Duplicate Characters
- Find Longest Substring Without Repeating Characters
- Find Longest Palindromic Substring
- Check String Rotation
- Count Vowels and Consonants
- Find All Permutations of a String

### 3. Array Programming Problems

- Find Largest and Smallest Element
- Find Second Largest Element
- Reverse an Array
- Rotate an Array
- Move All Zeros to the End
- Remove Duplicates from Sorted Array
- Find Missing Number
- Find Duplicate Numbers
- Find Common Elements in Three Arrays
- Two Sum Problem
- Maximum Subarray Sum (Kadane's Algorithm)
- Maximum Product Subarray
- Merge Two Sorted Arrays
- Find Leaders in an Array
- Find Majority Element
- Find Median of Two Sorted Arrays

### 4. Collections Framework

- ArrayList vs LinkedList
- HashMap Internal Working
- HashSet Internal Working
- HashMap vs Hashtable
- HashMap vs ConcurrentHashMap
- Comparable vs Comparator
- Sort Employees Using Comparator
- Remove Duplicates Using Set
- Find Duplicate Elements Using Map
- Iterate Map Using Different Approaches
- Sort Map by Keys and Values
- Frequency Counting Using HashMap

### 5. Java 8 Features

- Lambda Expressions
- Functional Interfaces
- Predicate
- Function
- Consumer
- Supplier
- Method References
- Optional Class
- Default and Static Interface Methods
- Stream API
- Parallel Streams

### 6. Stream API Programming Problems

- Find Even and Odd Numbers
- Find Maximum and Minimum Number
- Find Second Highest Number
- Find Duplicate Elements
- Find Unique Elements
- Count Element Frequency
- Sort a List
- Sort Employees by Salary
- Group Employees by Department
- Find Highest Salary Employee
- Find Average Salary
- Convert List into Map
- Find First Non-Repeated Character
- Find Top N Highest Elements
- Partition Numbers into Even and Odd
- Flatten Nested Lists Using flatMap
- Find Common Elements Between Two Lists

### 7. Basic Data Structures & Algorithms

- Linear Search
- Binary Search
- Bubble Sort
- Selection Sort
- Insertion Sort
- Merge Sort
- Quick Sort
- Two Pointer Technique
- Sliding Window Technique
- Recursion
- Stack-Based Problems
- Queue-Based Problems
- Basic Linked List Problems
- Basic Tree Traversal
- BFS and DFS Fundamentals

---

## 💡 Solution Guidelines

Every programming problem should follow these coding standards:

1. **Question-Based Class Naming:** Use meaningful class names related to the actual programming problem.

2. **Optimal Solution:** Prefer the most efficient approach in terms of time and space complexity.

3. **Clean Code:** Follow Java naming conventions and write readable code.

4. **Multiple Approaches:** Where useful, explain brute-force and optimized approaches.

5. **Java Best Practices:** Use appropriate collections, data structures, and Java 8 features.

6. **Edge Cases:** Handle empty inputs, null values where applicable, duplicates, negative numbers, and boundary conditions.

7. **Complexity Analysis:** Mention time and space complexity for every algorithmic solution.

8. **Meaningful Methods:** Keep methods small, reusable, and focused on a single responsibility.

---

## 📂 Project Structure

Organize programming problems into separate packages based on their categories.

```text
java-interview-preparation/
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── sanjay/
│                   │
│                   ├── oops/
│                   │   ├── InheritanceExample.java
│                   │   ├── PolymorphismExample.java
│                   │   └── EncapsulationExample.java
│                   │
│                   ├── strings/
│                   │   ├── ReverseString.java
│                   │   ├── StringPalindrome.java
│                   │   ├── AnagramString.java
│                   │   └── LongestPalindromicSubstring.java
│                   │
│                   ├── arrays/
│                   │   ├── ReverseArray.java
│                   │   ├── RotateArray.java
│                   │   ├── TwoSum.java
│                   │   └── MaximumProductSubarray.java
│                   │
│                   ├── collections/
│                   │   ├── HashMapExample.java
│                   │   ├── DuplicateElements.java
│                   │   └── SortEmployee.java
│                   │
│                   ├── java8/
│                   │   ├── LambdaExpression.java
│                   │   ├── OptionalExample.java
│                   │   └── FunctionalInterfaceExample.java
│                   │
│                   ├── streamapi/
│                   │   ├── FindDuplicates.java
│                   │   ├── SecondHighestNumber.java
│                   │   └── GroupEmployeesByDepartment.java
│                   │
│                   └── dsa/
│                       ├── BinarySearch.java
│                       ├── SlidingWindow.java
│                       ├── TwoPointer.java
│                       └── BFSGraphTraverse.java
│
└── README.md
```

---

## 📝 Recommended Coding Format

For every programming question, follow this structure:

**Problem:** Clearly describe the programming question.

**Example Input:**
```java
int[] arr = {1, 2, 3, 4, 5};
```

**Expected Output:**
```text
[5, 4, 3, 2, 1]
```

**Solution:**
- Write an optimized Java solution.
- Use meaningful class and method names.
- Explain the important logic.

**Complexity Analysis:**
- Time Complexity: O(n)
- Space Complexity: O(n) or O(1), depending on the implementation.

---

## 🚀 Learning Approach

Follow this progression while practicing:

1. Understand the problem statement.
2. Identify input, output, and edge cases.
3. Develop the basic logical approach.
4. Analyze time and space complexity.
5. Optimize the solution.
6. Implement clean Java code.
7. Test with different inputs.
8. Explain the solution as if answering an interviewer.

---

## 👨‍💻 About This Repository

This repository is maintained as a personal Java interview preparation and coding practice collection.

It is designed for Java developers preparing for technical interviews, especially candidates with **4+ years of experience in Java development**.

The focus is not just on solving problems but also on understanding the underlying concepts, choosing the right data structures, writing optimized solutions, and maintaining professional code quality.

**Author:** Sanjay Prasad Verma

**Primary Focus:** Core Java | Java 8 | OOP | Collections | Stream API | Arrays | Strings | Basic DSA

---

⭐ If you find this repository useful, feel free to star it and use it for your Java interview preparation.

**Keep Practicing. Keep Improving. Keep Coding!**
