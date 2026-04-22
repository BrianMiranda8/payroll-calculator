package org.example.readers;

import org.example.interfaces.ReaderInterface;
import org.example.models.Employee;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class EmployeeReader implements ReaderInterface<Employee> {

    // TODO: fix error exceptions for parsed values
    public List<Employee> getContent(String File){
        ArrayList<Employee> content = new ArrayList<>();
        BufferedReader bufferedReader;

        try (FileReader fileReader = new FileReader(File)) {

            bufferedReader = new BufferedReader(fileReader);

            String header = bufferedReader.readLine();
            String line;

            while ((line = bufferedReader.readLine()) != null) {

                content.add(new Employee(line));
            }

        } catch (Exception e) {
            IO.println(e.toString());
        }



        return content;


    }

}
