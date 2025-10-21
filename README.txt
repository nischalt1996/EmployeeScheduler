Employee Shift Scheduling Application
This code is developed in Java and Python as a console-based application.
The program collects employee shift preferences, builds a weekly schedule, and saves the results to a text file.

ASSUMPTIONS FOR BOTH CODES:
* The company runs 7 days a week (Monday through Sunday).Each day includes three shifts — Morning, Afternoon, and Evening.
* There’s no set limit on how many employees can share a shift.
* Rules:
	* One shift per employee per day.
	* Up to 5 working days per employee per week.
	* At least 2 employees per shift each day; if fewer, available employees (under 5 days) are randomly added. ﻿ ﻿
	* A “full” shift means an employee can’t take their preferred shift because they’re already scheduled that day or have reached 5 workdays.
	* When that happens, the program tries to: 
		* Reassign them to another open shift the same day, or
		* Move them to an available shift on the next day, cycling through the week if needed.

WHAT BOTH THE PROGRAMS DOES:
* Ask for the number of employees and gather names.
* Request each person’s shift preference for all seven days.
* Apply scheduling logic to assign shifts while respecting the maximum of one shift per day and five days per week.
* Fill any understaffed shifts randomly.
* Print and save the completed weekly schedule.

CONTROL FLOW & KEY STRUCTURES USED:
Loops: Used for and while loops to handle user input, day-by-day scheduling, and random assignment when shifts had too few employees.
Conditionals: Applied if and else statements to check constraints such as one shift per day and a five-day weekly limit.
Branching: Used conditional logic (if/elif in Python and switch/if in Java) to interpret shift choices (M,A,E).
Data Structures: Implemented lists and maps/arrays to store preferences and build the weekly schedule.
Randomization: Both programs use random selection (random in Python and Random in Java) to fill open shifts fairly.

FILES:
* Java:
	* 'EmployeeScheduler.java': single-file console program
* Python:
	* 'EmployeeScheduler.py': single-file console program
* Output: 'schedule.txt' (created by each program in the working directory when run)

USAGE INSTRUCTIONS
Python
------
Requirements: Python 3.x installed.

Run:
$ python3 EmployeeScheduler.py

Follow prompts. After completion:
* Console shows schedule.
* 'schedule.txt' is created/overwritten in same folder.

Java
----
Requirements: JDK 8+ installed (javac/java available).

Compile:
$ javac EmployeeScheduler.java

Run:
$ java EmployeeScheduler

Follow prompts. After completion:
* Console shows schedule.
* 'schedule.txt' created/overwritten in same folder.

Notes:
* Inputs are validated (e.g., shift must be M/A/E).
* The programs are deterministic except where random selection is used to fill understaffed shifts so different runs can vary in random choices.

