# Contact Book Console Application

## Description
This project is a console-based Contact Book application designed to manage a list of contacts. It demonstrates core Java concepts, including the use of collections (`List`, `Set`, `Map`), proper implementation of `equals()` and `hashCode()`, and iteration over collections using iterators.

## Objectives
- Practice working with core collection types
- Implement and understand `equals()` and `hashCode()`
- Use iterators for traversing collections
- Build a basic CRUD-style console application

## Features

### Add Contacts
- Create a new contact with name, phone number, and category

### Remove Contacts
- Delete an existing contact based on specified parameters

### View Contacts
- Display all contacts in the order they were added

### Search Contacts
- Search by name
- Search by category (group)

### Group Contacts
- Organize contacts into categories such as:
    - Work
    - Family
    - Friends
    - Others

### Data Uniqueness
- Prevent duplicate contacts using correctly overridden `equals()` and `hashCode()`

## Data Structures Used
- `List` — maintains insertion order of contacts
- `Set` — ensures uniqueness of contacts
- `Map` — groups contacts by category

## Collection Traversal
- Uses `Iterator` for safe traversal and modification of collections

## How to Run
1. Clone the repository
2. Compile the project
3. Run the main application class

## Notes
This project is intended for educational purposes and focuses on core Java concepts without a graphical user interface.