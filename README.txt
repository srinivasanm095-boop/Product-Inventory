SET 3 - PRODUCT INVENTORY

Folder contents:
SectionA/
  DivisibleBy5And11.java
  NaturalNumbersDoWhile.java
  SumOfNumbers.java
  SimpleCalculator.java
  ArmstrongNumber.java
SectionB/
  store.sql
SectionC/
  Question1/ProductClass.java
  Question2/AbstractionAndOverriding.java
SectionD/
  DBConnection.java
  Main.java

HOW TO USE
1. Open this folder in VS Code.
2. Run SectionB/store.sql in MySQL Workbench to create store_db and products.
3. Open SectionD/DBConnection.java and replace YOUR_PASSWORD with your MySQL root password.
4. Put the MySQL Connector/J JAR file in the SectionD folder.
5. Open CMD in the SectionD folder and compile/run using the commands below.
   Replace mysql-connector-j-9.7.0.jar with your actual JAR filename.

   javac -cp ".;mysql-connector-j-9.7.0.jar" *.java
   java -cp ".;mysql-connector-j-9.7.0.jar" Main

SECTION A
Each Java file is a separate program. Compile and run one file at a time.
Example:
   cd SectionA
   javac DivisibleBy5And11.java
   java DivisibleBy5And11

SECTION C
Question 1 and Question 2 are separate programs. Both are in separate folders.
Compile and run each file from its own folder:
   javac ProductClass.java
   java Main

   javac AbstractionAndOverriding.java
   java Main

Note: Section C files contain a package-private class named Main, so run them separately.
