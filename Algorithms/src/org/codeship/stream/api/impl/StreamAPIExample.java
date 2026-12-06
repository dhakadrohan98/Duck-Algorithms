package org.codeship.stream.api.impl;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamAPIExample {

    public static void main(String[] args) {
        List<Employee> list = Arrays.asList(

                new Employee(101, "Rohan", "rohan@gmail.com",
                        "Male", "IT", "Software Engineer", 80000),

                new Employee(102, "Amit", "amit@gmail.com",
                        "Male", "HR", "HR Manager", 95000),

                new Employee(103, "Priya", "priya@gmail.com",
                        "Female", "IT", "Senior Software Engineer", 120000),

                new Employee(104, "Neha", "neha@gmail.com",
                        "Female", "Finance", "Accountant", 70000),

                new Employee(105, "Rahul", "rahul@gmail.com",
                        "Male", "IT", "Tech Lead", 150000),

                new Employee(106, "Sneha", "sneha@gmail.com",
                        "Female", "HR", "HR Executive", 65000),

                new Employee(107, "Vikas", "vikas@gmail.com",
                        "Male", "Finance", "Manager", 110000),

                new Employee(108, "Anjali", "anjali@gmail.com",
                        "Female", "IT", "Software Engineer", 85000),

                new Employee(109, "Karan", "karan@gmail.com",
                        "Male", "Sales", "Sales Executive", 60000),

                new Employee(110, "Pooja", "pooja@gmail.com",
                        "Female", "Sales", "Sales Manager", 100000)
        );

        //1.1 Find all employee from IT department
        System.out.println("1.1 Find all employee from IT department");
        List<Employee> itDpetList = list.stream()
                .filter(e -> e.getDeptName().equals("IT"))
                .collect(Collectors.toList());
        System.out.println(itDpetList);
        System.out.println();

        //1.2 Find total salary disbursement departmentWise
        System.out.println("1.2 Find total salary disbursement departmentWise");
        Map<String, Double> deptWiseSalary = list.stream()
                .collect(Collectors.groupingBy(e -> e.getDeptName(),
                        Collectors.summingDouble(e -> e.getSalary())));
        System.out.println(deptWiseSalary);
        System.out.println();

        //2. Find all female employees
        System.out.println("2. Find all female employees");
        List<Employee> allFemaleEmployees = list
                .stream()
                .filter(e -> e.getGender().equals("Female"))
                .collect(Collectors.toList());
        System.out.println(allFemaleEmployees);
        System.out.println();

        //3. Count employees in each department
        System.out.println("3. Count employees in each department");
        Map<String, Long> deptWiseEmpCount =
        list.stream().collect(Collectors.groupingBy(e -> e.getDeptName(), Collectors.counting()));
        System.out.println(deptWiseEmpCount);
        System.out.println();

        //4. Find employees grouped by designation
        System.out.println("4. Find employees grouped by designation");
        Map<String, List<Employee>> designationWiseEmployee =
                list.stream().collect(Collectors.groupingBy(e -> e.getDesignation()));
        System.out.println(designationWiseEmployee);
        System.out.println();

        //5. Find names of employees from IT department
        System.out.println("5. Find names of employees from IT department");
       list.stream()
                .filter(e -> e.getDeptName().equals("IT"))
                .map(e -> e.getName())
                .forEach(System.out::println);
        System.out.println();

        //6.Sort Employees by name in Lexicographically opposite order
        System.out.println("6. Sort Employees by name in Lexicographically opposite order");
        list.stream()
                .sorted((e1, e2) -> e2.getName().compareTo(e1.getName()))
                .forEach(System.out::println);
        System.out.println();

        //7. Find the number of male/female employees: (groupingBy on gender + Collectors.counting)
        //8. Group employees by department
        //9. Find employees whose designation is Software Engineer (filter on designation)

        //10.Find the department having maximum employees: very tricky (Hint: entrySet after
        // terminal operations)

        System.out.println("10. Find the department having maximum employees");
        String maxEmployeeDepartment = list.stream()
                .collect(Collectors.groupingBy(e -> e.getDeptName(),
                        Collectors.counting()))
                .entrySet()
                .stream()
                .max((d1, d2) -> d1.getValue().compareTo(d2.getValue()))
                .map(e -> e.getKey())
                .orElse(null);

        System.out.println(maxEmployeeDepartment);
        System.out.println();

        //11.Convert List<Employee> to Map<empId, Employee>
        System.out.println("11. Convert List<Employee> to Map<empId, Employee>");
        Map<Integer, Employee> mapOfEmployee = list.stream()
                .collect(Collectors.toMap(e -> e.getEmpId(), e -> e));
        System.out.println(mapOfEmployee);
        System.out.println();

        //12. Find distinct departments
        System.out.println("12. Find Distinct departments");
        List<String> distinctDept = list.stream()
                .map(e -> e.getDeptName())
                .distinct()
                .collect(Collectors.toList());
        System.out.println(distinctDept);

    }
}
