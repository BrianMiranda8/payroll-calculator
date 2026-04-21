package org.example;

import org.example.models.Employee;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class Reader {

    // TODO: fix error exceptions for parsed values
    static List<Employee> getContent(String File){
        ArrayList<Employee> content = new ArrayList<>();

        try {
            FileReader fileReader = new FileReader(File);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String header  = bufferedReader.readLine();
            String line ;



            while ((line = bufferedReader.readLine()) != null){

                String[] employeeInfo = line.split("\\|");
                int id = Integer.parseInt(employeeInfo[0]);
                String name = employeeInfo[1];
                double hoursWorked = Double.parseDouble(employeeInfo[2]);
                double payRate = Double.parseDouble(employeeInfo[3]);

                content.add(new Employee(id,name,hoursWorked,payRate));

            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }




        return content;


    }

}
