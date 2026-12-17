# 🌉 JNI-BRIDGE
### Connecting Java and Native C Programming

![JNI Bridge Banner](https://capsule-render.vercel.app/api?type=waving&color=0:101828,40:164E63,75:0891B2,100:67E8F9&height=220&section=header&text=JNI%20BRIDGE&fontSize=60&fontColor=FFFFFF&fontAlignY=38&desc=JAVA%20%2B%20C%20%7C%20NATIVE%20INTEGRATION&descSize=15&descAlignY=60&animation=twinkling)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![C](https://img.shields.io/badge/Language-C-A8B9CC?style=for-the-badge&logo=c&logoColor=black)
![JNI](https://img.shields.io/badge/Technology-JNI-0891B2?style=for-the-badge)
![Platform](https://img.shields.io/badge/Platform-Linux-333333?style=for-the-badge&logo=linux)

---

## 🌐 PROJECT OVERVIEW

What happens when Java needs to execute a function written in C?

**Java Native Interface (JNI)** makes this communication possible.

JNI allows Java applications to call native methods implemented in languages such as C and C++.

This repository contains two practical experiments demonstrating Java-to-C communication.

---

## 🧪 TWO NATIVE EXPERIMENTS

### 01 — HELLO WORLD

**Java meets native C**

A Java program declares a native method. Its implementation is written in C and compiled into a shared library.

- Load the native library using `System.loadLibrary()`.
- Declare a method using the `native` keyword.
- Generate the JNI header using `javac -h`.
- Implement the native method in C.
- Compile and execute the shared library.

**Expected output:**

```text
Hello World
```

### 02 — JNI CALCULATOR

**Native arithmetic operations**

A Java application calls two C functions through JNI.

| Native Method | Operation | Example Result |
|---|---|---:|
| `add(4, 6)` | Addition | 10 |
| `sub(4, 6)` | Subtraction | -2 |

The arithmetic operations are implemented in C and invoked from Java.

---

## 🔗 HOW JAVA COMMUNICATES WITH C

```mermaid
flowchart TD
    A([Java Application]) --> B[Declare Native Method]
    B --> C[System.loadLibrary]
    C --> D[Generate JNI Header]
    D --> E[Implement Function in C]
    E --> F[Compile Shared Library]
    F --> G[Load Native Library]
    G --> H[Execute Native Function]
    H --> I([Return Result to Java])

    style A fill:#164E63,color:#fff
    style E fill:#0891B2,color:#fff
    style I fill:#67E8F9,color:#101828
```

---

## ⚙️ JNI ARCHITECTURE

```mermaid
flowchart LR
    A["Java Code"] --> B["Native Method"]
    B --> C["JNI Interface"]
    C --> D["C Implementation"]
    D --> E["Shared Library (.so)"]
    E --> F["Native Execution"]
```

---

## 📂 PROJECT STRUCTURE

```text
JNI-BRIDGE/
│
├── 01_HelloWorld/
│   ├── HelloWorld.java
│   └── HelloWorld.c
│
├── 02_Calculator/
│   ├── Calculator.java
│   └── Calculator.c
│
└── README.md
```

---

## 🛠️ TECHNOLOGIES USED

| Technology | Purpose |
|---|---|
| Java | Declaring and calling native methods |
| C | Implementing native functions |
| JNI | Connecting Java and C |
| GCC | Compiling C programs |
| JDK | Compiling Java and generating JNI headers |
| Linux | Building and executing shared libraries |

---

## 🚀 EXECUTION GUIDE

**Prerequisites**

- Java Development Kit (JDK)
- GCC compiler
- Linux environment
- JNI headers included with the JDK

### EXPERIMENT 01 — HELLO WORLD

**Step 1: Create the Java file**

```bash
vi HelloWorld.java
```

**Step 2: Generate the JNI header**

Set your JDK installation path:

```bash
export JAVA_HOME=/usr/lib/jvm/java
```

Compile the Java source and generate its native header:

```bash
javac -h . HelloWorld.java
```

This generates `HelloWorld.h`.

**Step 3: Create the C implementation**

```bash
vi HelloWorld.c
```

```c
#include <jni.h>
#include <stdio.h>
#include "HelloWorld.h"

JNIEXPORT void JNICALL Java_HelloWorld_print
(JNIEnv *env, jclass cls)
{
    printf("Hello World");
}
```

**Step 4: Generate the shared library**

```bash
gcc -I"$JAVA_HOME/include" \
-I"$JAVA_HOME/include/linux" \
-fPIC -shared -o libhelloworld.so HelloWorld.c
```

**Step 5: Execute**

```bash
java -Djava.library.path=. HelloWorld
```

### EXPERIMENT 02 — CALCULATOR

Generate the JNI header:

```bash
javac -h . Calculator.java
```

Create `Calculator.c`:

```c
#include <jni.h>
#include <stdio.h>
#include "Calculator.h"

JNIEXPORT jint JNICALL Java_Calculator_add
(JNIEnv *env, jclass cls, jint a, jint b)
{
    return a + b;
}

JNIEXPORT jint JNICALL Java_Calculator_sub
(JNIEnv *env, jclass cls, jint a, jint b)
{
    return a - b;
}
```

Compile the C implementation:

```bash
gcc -I"$JAVA_HOME/include" \
-I"$JAVA_HOME/include/linux" \
-fPIC -shared -o libcalculator.so Calculator.c
```

Execute:

```bash
java -Djava.library.path=. Calculator
```

**Expected output:**

```text
10
-2
```

---

## 🧠 IMPORTANT JNI CONCEPTS

| Concept | Explanation |
|---|---|
| JNI | Connects Java with native languages |
| `native` | Declares a method implemented outside Java |
| `System.loadLibrary()` | Loads the native shared library |
| `javac -h` | Generates JNI header files |
| `JNIEnv` | Provides access to JNI functions |
| `jclass` | Represents the Java class |
| `jint` | JNI equivalent of Java `int` |
| `.so` | Linux shared library extension |
| `-fPIC` | Generates position-independent code |
| `-shared` | Creates a shared library |

---

## 🎯 LEARNING OUTCOMES

- Understand Java Native Interface.
- Connect Java applications with C functions.
- Generate JNI header files.
- Implement native methods in C.
- Compile shared libraries using GCC.
- Execute native functions from Java.

---

## 👩‍💻 AUTHOR

**Hansika B. M**

Computer Science and Engineering

[GitHub Profile](https://github.com/Hansikamanikandan)

---

<p align="center">

### JAVA CALLS. C EXECUTES. JNI CONNECTS.

![Footer](https://capsule-render.vercel.app/api?type=waving&color=0:101828,50:164E63,100:67E8F9&height=130&section=footer&animation=twinkling)

</p>
