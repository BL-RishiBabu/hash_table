# 📊 Hash Table Implementation

A comprehensive Hash Table implementation using LinkedList and custom Map Node structures to solve real-world text processing problems.

---

## 🎯 Project Overview

This project implements a hash table data structure to efficiently handle word frequency analysis and text manipulation operations. It utilizes a LinkedList-based approach with custom `MyMapNode` objects that store Key-Value pairs for optimal performance.

---

## 💡 Use Cases

### 🔤 **UC 1: Word Frequency in a Simple Sentence**

**Objective:** Find the frequency of words in a sentence like *"To be or not to be"*

**Implementation:**
- Use LinkedList to perform Hash Table operations
- Create `MyMapNode` with Key-Value pairs
- Build a LinkedList of `MyMapNode` objects to store word frequencies

**Example:**
```
Input: "To be or not to be"
Output: {To: 1, be: 2, or: 1, not: 1}
```

---

### 📖 **UC 2: Word Frequency in a Large Paragraph**

**Objective:** Analyze word frequency in large text like *"Paranoids are not paranoid because they are paranoid but because they keep putting themselves deliberately into paranoid avoidable situations"*

**Implementation:**
- Use LinkedList to find the index of words in the paragraph
- Create a LinkedList for each index to store words and their frequency
- Implement Hash Table operation with `MyMapNode` storing Key-Value pairs
- Build a LinkedList of `MyMapNode` objects

**Example:**
```
Input: Large paragraph text
Output: Frequency map with all unique words and their counts
```

---

### 🗑️ **UC 3: Remove Avoidable Words**

**Objective:** Remove specific words from a phrase while maintaining word frequency tracking

**Example:**
```
Input: "Paranoids are not paranoid because they are paranoid but 
        because they keep putting themselves deliberately into paranoid avoidable situations"
Remove: "avoidable"
Output: Updated phrase without the avoidable word
```

**Implementation:**
- Use LinkedList to perform Hash Table removal operations
- Create `MyMapNode` with Key-Value pairs
- Update LinkedList of `MyMapNode` objects after word removal

---

## 🛠️ Core Components

### MyMapNode
- **Purpose:** Represents a key-value pair node in the hash table
- **Structure:** 
  - `Key`: Word/identifier
  - `Value`: Frequency count
  - `LinkedList`: Chain for collision handling

### Hash Table Structure
- **Implementation:** LinkedList-based with collision handling
- **Operations:** Insert, Search, Remove, Update
- **Data Structure:** LinkedList of MyMapNode objects

---

## 🚀 Features

✅ Efficient word frequency calculation  
✅ LinkedList-based collision handling  
✅ Remove specific words from text  
✅ Handle large paragraphs efficiently  
✅ Key-Value pair management with MyMapNode

---

## 📋 Requirements

- Java 8 or higher
- Basic understanding of LinkedLists and Hash Tables
- Understanding of Key-Value data structures

---

## 📝 License

This project is part of the Bridgelabz RFP (Request for Project) initiative.

---

**Happy Hashing! 🎉**
