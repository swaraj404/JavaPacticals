# Java Practicals - Eclipse IDE Guide

This repository contains Java practical exercises covering fundamental programming concepts including basic operations, object-oriented programming, and inheritance.

## Project Structure

```
Practical_try1/
├── src/                    # Source code files
│   ├── Practical_2/        # Calculator with menu-driven operations
│   ├── practical1/         # Basic Java programs (factorial, primes, sum/average)
│   ├── Practical3/         # Rectangle class implementation
│   ├── practical4/         # Constructor examples
│   ├── practical5/         # (Empty - ready for future practicals)
│   ├── practical6/         # Matrix operations
│   ├── practical7/         # Sports player inheritance (Cricket, Football, Hockey)
│   └── practical8/         # Shape inheritance (Circle, Sphere)
└── bin/                    # Compiled class files (auto-generated)
```

## How to Run in Eclipse IDE

### Prerequisites
- Eclipse IDE for Java Developers
- Java Development Kit (JDK) 8 or higher

### Setup Instructions

1. **Import the Project**
   - Open Eclipse IDE
   - Go to `File` → `Import`
   - Select `General` → `Existing Projects into Workspace`
   - Click `Next`
   - Browse and select the `Practical_try1` folder
   - Click `Finish`

2. **Verify Java Build Path**
   - Right-click on the project in Package Explorer
   - Select `Properties`
   - Go to `Java Build Path` → `Libraries`
   - Ensure JRE System Library is present

### Running Individual Programs

#### Method 1: Using Package Explorer
1. Navigate to the desired `.java` file in the `src` folder
2. Right-click on the file
3. Select `Run As` → `Java Application`
4. The program will execute in the Console tab

#### Method 2: Using Main Menu
1. Open the desired `.java` file in the editor
2. Click on the file to ensure it's selected
3. Go to `Run` → `Run As` → `Java Application`
4. Or use the keyboard shortcut `Ctrl + F11`

#### Method 3: Using Toolbar
1. Open the desired `.java` file
2. Click the green "Run" button (▶) in the toolbar
3. Select `Java Application` if prompted

### Available Programs

| Practical | Program | Description |
|-----------|---------|-------------|
| **Practical 1** | `factorial.java` | Calculate factorial of a number |
| | `fifty_prime.java` | Display first 50 prime numbers |
| | `sum_avgg.java` | Calculate sum and average of numbers |
| **Practical 2** | `calculator.java` | Menu-driven calculator (add, subtract, multiply, divide, factorial) |
| **Practical 3** | `Rectangle.java` | Rectangle class with area and perimeter methods |
| **Practical 4** | `Constructor.java` | Demonstrates constructor usage |
| **Practical 6** | `TwoMatrix.java` | Matrix operations |
| **Practical 7** | `player.java` | Sports player inheritance example |
| **Practical 8** | `shape.java` | Shape inheritance with Circle and Sphere |

### Running Specific Programs

#### Calculator (Practical 2)
```
File: src/Practical_2/calculator.java
Features: Addition, Subtraction, Multiplication, Division, Factorial
Input: Menu-driven interface with numeric choices
```

#### Sports Player System (Practical 7)
```
File: src/practical7/player.java
Features: Inheritance example with Cricket, Football, and Hockey players
```

#### Shape Hierarchy (Practical 8)
```
File: src/practical8/shape.java
Features: Abstract shapes with Circle and Sphere implementations
```

### Console Input/Output

- **Input**: Most programs use `Scanner` class for user input
- **Output**: Results are displayed in Eclipse Console tab
- **Interactive Programs**: Follow the on-screen prompts for input

### Troubleshooting

#### Common Issues and Solutions

1. **"Main method not found"**
   - Ensure the class contains: `public static void main(String[] args)`
   - Check that the file is saved before running

2. **Package Declaration Errors**
   - Verify the package statement matches the folder structure
   - Ensure proper capitalization (case-sensitive)

3. **Compilation Errors**
   - Check the Problems tab for detailed error messages
   - Ensure all import statements are correct
   - Verify proper Java syntax

4. **Scanner Input Issues**
   - When prompted for input, type in the Console tab
   - Press Enter after each input
   - For multiple inputs, enter them one by one

### Eclipse Shortcuts

| Action | Shortcut |
|--------|----------|
| Run Program | `Ctrl + F11` |
| Debug Program | `F11` |
| Save File | `Ctrl + S` |
| Auto-format Code | `Ctrl + Shift + F` |
| Auto-import | `Ctrl + Shift + O` |

### Building and Cleaning

- **Auto-build**: Eclipse automatically compiles Java files when saved
- **Manual build**: `Project` → `Build Project` or `Ctrl + B`
- **Clean build**: `Project` → `Clean` → Select project → `Clean`

### Notes

- The `bin/` folder contains compiled `.class` files (ignored by Git)
- Always work with `.java` files in the `src/` folder
- Console output appears in the Console tab at the bottom of Eclipse
- Use the Package Explorer to navigate between different practicals

## Contributing

When adding new practicals:
1. Create appropriate package folders in `src/`
2. Follow Java naming conventions
3. Include proper documentation and comments
4. Test thoroughly before committing

---

*Happy Coding! 🚀*
