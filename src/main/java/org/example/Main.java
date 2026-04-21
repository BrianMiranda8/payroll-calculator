package org.example;

import org.example.models.Employee;

import java.util.HashMap;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {

        try{
            // I have no idea where its looking for the file but the whole path is what i had to use
            List<Employee> content = Reader.getContent("C:\\Users\\Omar\\IdeaProjects\\workbook-1\\payroll-calculator\\src\\main\\java\\org\\example\\employees.csv");

            for(Employee employee : content){
                IO.println(employee);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }
}
