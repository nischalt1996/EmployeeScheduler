import java.util.*;
import java.io.*;

public class EmployeeScheduler {
    static final String[] DAYS = {"Monday","Tuesday","Wednesday","Thursday","Friday","Saturday","Sunday"};
    static final String[] SHIFTS = {"Morning","Afternoon","Evening"};

    static class Employee {
        String name;
        int[] preferences = new int[7]; // preferred shift identifier per day
        int[] assigned = new int[7];    // assigned shift identifier per day
        int assignedDays = 0;

        Employee(String name) {
            this.name = name;
            Arrays.fill(assigned, -1);
        }

        boolean workableDay(int d) {
            return assigned[d] == -1 && assignedDays < 5;
        }
    }

    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();

    static int askInt(String prompt, int minVal) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = Integer.parseInt(scanner.nextLine().trim());
                if (v >= minVal) return v;
                System.out.println("Please enter integer greater or equal to " + minVal);
            } catch (Exception e) {
                System.out.println("Invalid integer, please try again.");
            }
        }
    }

    static int shiftAsker(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim().toUpperCase();
            switch(s) {
                case "M": return 0;
                case "A": return 1;
                case "E": return 2;
                default: System.out.println("Enter M, A, or E");
            }
        }
    }

    public static void main(String[] args) throws IOException {
        System.out.println("Employee Shift Scheduling Application (Java)");
        int n = askInt("How many employees? ",1);
        List<Employee> employees = new ArrayList<>();

        for(int i=0;i<n;i++){
            System.out.print("Employee #" + (i+1) + " name: ");
            String name = scanner.nextLine().trim();
            while(name.isEmpty()) {
                System.out.print("Name cannot be empty. Please enter name: ");
                name = scanner.nextLine().trim();
            }
            Employee emp = new Employee(name);
            System.out.println("Please enter " + name + "'s preferred shift for each day (M/A/E):");
            for(int d=0; d<7; d++){
                emp.preferences[d] = shiftAsker("  " + DAYS[d] + ": ");
            }
            employees.add(emp);
            System.out.println();
        }

        List<List<List<Integer>>> schedule = new ArrayList<>();
        for(int d=0; d<7; d++){
            List<List<Integer>> dayShifts = new ArrayList<>();
            for(int s=0; s<3; s++) dayShifts.add(new ArrayList<>());
            schedule.add(dayShifts);
        }

        // Ask Work day
        for(int e=0; e<employees.size(); e++){
            Employee emp = employees.get(e);
            for(int d=0; d<7; d++){
                if(emp.workableDay(d)){
                    int p = emp.preferences[d];
                    emp.assigned[d] = p;
                    emp.assignedDays++;
                    schedule.get(d).get(p).add(e);
                }
            }
        }

        // Ask shift
        for(int d=0; d<7; d++){
            for(int s=0; s<3; s++){
                List<Integer> assignedList = schedule.get(d).get(s);
                if(assignedList.size()>=2) continue;
                int needed = 2 - assignedList.size();
                List<Integer> pool = new ArrayList<>();
                for(int i=0; i<employees.size(); i++){
                    if(employees.get(i).workableDay(d)) pool.add(i);
                }
                if(pool.isEmpty()) {
                    System.out.println("Warning: " + DAYS[d]+" "+SHIFTS[s]+" has "+assignedList.size()+" assigned, no available employees");
                    continue;
                }
                Collections.shuffle(pool, random);
                for(int i=0; i<Math.min(needed,pool.size()); i++){
                    int idx = pool.get(i);
                    employees.get(idx).assigned[d] = s;
                    employees.get(idx).assignedDays++;
                    schedule.get(d).get(s).add(idx);
                }
            }
        }

        // Build output
        List<String> lines = new ArrayList<>();
        lines.add("Final Weekly Schedule");
        lines.add("********************n");

        for(int d=0; d<7; d++){
            lines.add(DAYS[d]+":");
            for(int s=0; s<3; s++){
                List<Integer> assignedList = schedule.get(d).get(s);
                String names = assignedList.isEmpty() ? "   " :
                        String.join(", ", assignedList.stream().map(i->employees.get(i).name).toArray(String[]::new));
                lines.add("  "+SHIFTS[s]+" ("+assignedList.size()+"): "+names);
            }
            lines.add(" ");
        }

        lines.add("Each employee assignment summary:");
        for(Employee emp: employees){
            StringBuilder sb = new StringBuilder();
            sb.append("  ").append(emp.name).append(" - total days: ").append(emp.assignedDays).append("Shift: ");
            List<String> summaries = new ArrayList<>();
            for(int d=0; d<7; d++){
                if(emp.assigned[d]!=-1) summaries.add(DAYS[d]+":"+SHIFTS[emp.assigned[d]].substring(0,3));
            }
            sb.append(summaries.isEmpty()?"No shifts assigned":String.join(", ",summaries));
            lines.add(sb.toString());
        }

        try(BufferedWriter bw = new BufferedWriter(new FileWriter("schedule.txt"))){
            for(String line: lines){
                System.out.println(line);
                bw.write(line);
                bw.newLine();
            }
            System.out.println("\nSchedule saved to schedule.txt");
        } catch(IOException e){
            System.err.println("Error writing file: "+e.getMessage());
        }
    }
}

