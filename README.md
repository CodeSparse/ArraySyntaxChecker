# ArraySyntaxChecker
Project 2 for Formal Languages and Automata

## Objective

The goal of this project is to build a syntax checker that validates array initialization and access in a simple programming language. The syntax checker will verify the correctness of array declarations, initializations, and element access expressions.

## Project Scope

1. **Array Declaration:** Arrays can be declared with a specific size, such as `int arr[10];`.

2. **Array Initialization:** Arrays can be initialized with a set of values, such as `arr = {1, 2, 3};`.

3. **Array Access:** Individual array elements can be accessed and assigned values, such as `arr[2] = 5;`.

## Example of an Input Program

    int arr[5];
    arr[2] = 10;
    arr = {1, 2, 3, 4, 5};

## Grammar Definition

Here is a context-free grammar (CFG) that describes the syntax for array declarations, initializations, and element access.

### Grammar Rules

    Program     -> ArrayDecl ArrayAssign ArrayAccess
    ArrayDecl   -> Type 'var' '[' 'num' ']' ';'
    ArrayAssign -> 'var' '=' '{' NumList '}' ';'
    ArrayAccess -> 'var' '[' 'num' ']' '=' 'num' ';'
    Type        -> 'int' | 'float' | 'string'
    NumList     -> 'num' | 'num' ',' NumList

## Breakdown of the Grammar

1. **Program:** A program consists of array declarations, array assignments or initializations, and array access expressions.

2. **ArrayDecl:** Represents the declaration of an array, including its type, name, and size.

3. **ArrayAssign:** Represents the initialization of an array with a list of values.

4. **ArrayAccess:** Represents accessing an array element and assigning a value to it.

5. **Type:** Represents the data type of the array, such as `int`, `float`, or `string`.

6. **NumList:** Represents a list of numbers used for array initialization.

## List of Terminals

### 1. Keywords

- `int`
- `float`
- `string`

### 2. Operators

- `=` — Assignment operator
- `,` — Comma used to separate values in array initialization
- `{` and `}` — Braces used for array initialization
- `[` and `]` — Brackets used for array declaration and access

### 3. Punctuation

- `;` — Statement terminator

### 4. Literals

- **Identifiers:** Represent variables or array names and are represented as `var`.
- **Numeric literals:** Represent array sizes or numeric values and are represented as `num`.

## List of Non-Terminals

1. **Program:** Represents the entire program, including array declarations, array assignments or initializations, and array access.

2. **ArrayDecl:** Represents an array declaration that specifies the type, name, and size of the array, such as `int arr[5];`.

3. **ArrayAssign:** Represents array initialization with a set of values, such as `arr = {1, 2, 3};`.

4. **ArrayAccess:** Represents accessing an array element and assigning it a value, such as `arr[2] = 10;`.

5. **Type:** Represents the type of the array, such as `int`, `float`, or `string`.

6. **NumList:** Represents a list of numbers used to initialize the array, such as `{1, 2, 3}`.

7. **Expr:** Represents an expression used for array element assignment.

8. **var:** Represents a variable or array identifier, such as the name of the array.

9. **num:** Represents a numeric value used for an array size or array initialization.
