import random

DAYS = ["Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"]
SHIFTS = ["Morning", "Afternoon", "Evening"]

class Employee:
    def __init__(self, name):
        self.name = name
        self.preferences = [None] * 7   # Preferred shift identifier per day
        self.assigned = [None] * 7      # Assigned shift identifier per day
        self.assignedDays = 0          # Total days assigned

    def workableDays(self, day_index):
        """Check if employee can be assigned on this day."""
        return self.assigned[day_index] is None and self.assignedDays < 5

def scanInput(prompt, min_val=0):
    while True:
        try:
            v = int(input(prompt).strip())
            if v < min_val:
                print(f"Please enter an integer >= {min_val}.")
                continue
            return v
        except ValueError:
            print("Not an integer. Try again.")

def askShift(prompt):
    while True:
        s = input(prompt).strip().upper()
        if s in ("M", "A", "E"):
            return {"M":0, "A":1, "E":2}[s]
        print("Enter M (morning), A (afternoon), or E (evening).")

def writeOutput(output_lines, filename="schedule.txt"):
    with open(filename, "w", encoding="utf-8") as f:
        for line in output_lines:
            print(line)
            f.write(line + "\n")
    print(f"\nSchedule saved to {filename}")

def main():
    print("Employee Shift Scheduling")
    
    n = scanInput("Number of employees: ", min_val=1)
    employees = []
    for i in range(n):
        name = input(f"Employee #{i+1} name: ").strip()
        while not name:
            name = input("Name cannot be empty. Please enter name: ").strip()
        emp = Employee(name)
        print(f"Enter {name}'s preferred shift for each day (M/A/E):")
        for d_idx, day in enumerate(DAYS):
            emp.preferences[d_idx] = askShift(f"  {day}: ")
        employees.append(emp)
        print("")

    # Initialize schedule -> day
    schedule = [ [ [] for _ in SHIFTS ] for _ in DAYS ]

    # Employee Assignment
    for e_idx, emp in enumerate(employees):
        for d_idx in range(7):
            if not emp.workableDays(d_idx):
                continue
            preferedShift = emp.preferences[d_idx]
            emp.assigned[d_idx] = preferedShift
            emp.assignedDays += 1
            schedule[d_idx][preferedShift].append(e_idx)

    # Shift Assginment
    for d_idx in range(7):
        for s_idx in range(3):
            while len(schedule[d_idx][s_idx]) < 2:
                availableShift = [i for i, emp in enumerate(employees) if emp.workableDays(d_idx)]
                if not availableShift:
                    print(f"Warning: {DAYS[d_idx]} {SHIFTS[s_idx]} understaffed, no available employees.")
                    break
                chosen = random.choice(availableShift)
                employees[chosen].assigned[d_idx] = s_idx
                employees[chosen].assignedDays += 1
                schedule[d_idx][s_idx].append(chosen)

    lines = []
    lines.append("Final Weekly Schedule")
    lines.append("***********************\n")
    for d_idx, day in enumerate(DAYS):
        lines.append(f"{day}:")
        for s_idx, shift in enumerate(SHIFTS):
            assigned_list = [employees[i].name for i in schedule[d_idx][s_idx]]
            lines.append(f"  {shift} ({len(assigned_list)}): {', '.join(assigned_list) if assigned_list else '---'}")
        lines.append("")

    lines.append("Each employee assignment summary:")
    for emp in employees:
        employeeAssignment = []
        for d_idx, shift_idx in enumerate(emp.assigned):
            if shift_idx is not None:
                employeeAssignment.append(f"{DAYS[d_idx]}:{SHIFTS[shift_idx][:3]}")
        lines.append(f"  {emp.name} - total days: {emp.assignedDays} - {', '.join(employeeAssignment) if employeeAssignment else 'No shifts assigned'}")

    writeOutput(lines)

if __name__ == "__main__":
    main()
