# Add Prefix and Suffix to a String using Java Streams

## Problem Statement

You are given a string as input.  
Write a Java program to add the prefix `<<` at the beginning of the string and the suffix `>>` at the end of the string **using Java Streams**.

### Mandatory Requirement
The solution **must use Java Streams**, as this task focuses on learning streams and custom collectors.

---

## Input
- A single string input

## Output
- A new string with `<<` added at the start and `>>` added at the end

---

## Examples

| Input     | Output        |
|----------|---------------|
| `Java`   | `<<Java>>`    |
| `Stream`| `<<Stream>>`  |
| `""`     | `<<>>`        |

---

## Constraints
- `0 ≤ input.length() ≤ 10^5`
- Input may contain spaces or special characters

---

## Learning Objectives
- Understand the internal structure of a Java `Collector`
- Learn the roles of:
    - Supplier
    - Accumulator
    - Combiner
    - Finisher
- Practice advanced Java Streams customization

---

## Git Essentials – Java Custom Collector Example

This project demonstrates:
- Creating a Git repository
- Pushing Java code
- Raising a Merge Request (MR)
- Getting the code reviewed by a peer

The task is based on **“Add Prefix & Suffix using Streams”**.

---

## Project Folder Structure
Create a **Maven-based Java project**.

---

## Step-by-Step Git Workflow

### Step 1: Set Up Your Environment

#### Install Required Tools
- JDK 21 or above
- Git

#### Verify Installation
```bash
java --version
git --version
