
# FindIt - Campus Lost & Found Management System

## About the Project

FindIt is a beginner-friendly Java-based console
application designed to help college students report,
search and manage lost and found belongings.

The application allows users to register lost and
found items and identify possible matches based on
item names and categories.

## Features

- Report Lost Items
- Report Found Items
- View All Registered Items
- Search Items by Keyword
- Find Possible Lost and Found Matches
- Delete Resolved Reports
- Save and Load Records Automatically

## Technologies Used

- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Java Collections
- File Handling
- Object Serialization

## Project Structure

FindIt/
│
├── src/
│   ├── Main.java
│   ├── Item.java
│   └── LostFoundManager.java
│
├── README.md
└── .gitignore

## How to Run

### Step 1: Clone the Repository

git clone YOUR_GITHUB_REPOSITORY_URL

### Step 2: Open the Project

cd FindIt

### Step 3: Compile the Java Files

javac -d out src/*.java

### Step 4: Run the Application

java -cp out Main

## Data Storage

The application uses Java object serialization
to save registered items in a local file named
items.dat.

Previously saved records are loaded when the
application starts again.

## Future Improvements

- Java Swing GUI
- MySQL Database Integration
- Student Login System
- Admin Dashboard
- Advanced Item Matching
- Email Notifications

## Author

Ragul Balajee G.K.
