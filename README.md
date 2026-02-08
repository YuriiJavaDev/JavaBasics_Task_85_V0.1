# Array Boundaries & Midpoint (JavaBasics_Task_85_V0.1)

## 📖 Description
This project focuses on accessing specific strategic points within an array: the beginning, the end, and the mathematical middle. It demonstrates how to use the array size variable $n$ to calculate indices dynamically, which is essential for algorithms like binary search.

## 📋 Requirements Compliance
Task 85:
**Manipulate start, end, and middle elements of a 50-element array.**

**Requirements:**
- Create an array `data` with size `n = 50`.
- Store `10` in the first element (`index 0`).
- Store `20` in the last element (`index n-1`).
- Calculate the sum of these two and store it in the middle element (`index n/2`).
- Output all three specific elements to the console.

## 🚀 Architectural Stack
- **Dynamic Indexing**: Calculating positions based on the total length $n$.
- **Integer Division**: Understanding that $n/2$ always results in a whole number (index) in Java.

## 🏗️ Implementation Details
- **The n-1 Principle**: Since arrays are 0-indexed, the last slot in array have index always one less than the count.
- **Midpoint Logic**: In an array of 50 elements, `n/2` targets index `25`. In Java, if $n$ were odd (e.g., 51), $n/2$ would truncate to `25` as well.



## 📋 Expected result
```text
First element (index 0): 10
Last element (index 49): 20
Middle element (index 25): 30
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── ArrayBoundaries.java # Main Entry Point & Logic

Code
```java
package com.yurii.pavlenko;

public class ArrayBoundaries {
    public static void main(String[] args) {

        int n = 50;
        int[] data = new int[n];

        data[0] = 10;
        data[n - 1] = 20;
        data[n / 2] = data[0] + data[n - 1];

        System.out.println("First element (index 0): " + data[0]);
        System.out.println("Last element (index " + (n - 1) + "): " + data[n - 1]);
        System.out.println("Middle element (index " + (n / 2) + "): " + data[n / 2]);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
