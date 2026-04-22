package org.example;

import org.example.interfaces.ReaderInterface;
import org.example.models.Employee;
import org.example.readers.EmployeeReader;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        ReaderInterface<Employee> reader = new EmployeeReader();
        try{
            String fileName = UI.getUserInput("Enter the name of the file employee file to process: ");
            String fileToOutput = UI.getUserInput("Enter the name of the payroll file to create: ");

            // create a class that takes in the file name and outputs the proper reader
            List<Employee> employeeList = reader.getContent(fileName);

            String endsWith = fileToOutput.substring(fileToOutput.indexOf(".") + 1);

           switch (endsWith){
               case "csv" -> csv(employeeList, fileToOutput);
               case "json" -> json(employeeList, fileToOutput);
           }





        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    private static void json(List<Employee> employeeList, String filename) {
        ArrayList<String> employeeJSONList = new ArrayList<>();
        try(PrintWriter writer = new PrintWriter(new FileWriter(filename))){
            // write header


            for (Employee employee : employeeList){
                HashMap<String,String> employeeMap = new HashMap<>();
                String employeeJSON;
                employeeMap.put("\"id\"", "\""+String.valueOf(employee.getId())+"\"");
                employeeMap.put("\"name\"", "\""+String.valueOf(employee.getName())+"\"");

                employeeMap.put("\"gross pay\"", "\""+employee.grossPay()+"\"");
                employeeJSON = employeeMap.toString();

               employeeJSON = employeeJSON.replace("=", ":");

                employeeJSONList.add(employeeJSON);
            }

            writer.println(employeeJSONList.toString());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

    public static void csv(List<Employee> employeeList, String filename) throws IOException {


        try(PrintWriter writer = new PrintWriter(new FileWriter(filename))){
            // write header
            writer.printf("%s|%s|%s\n", "id", "name", "gross pay");

            for (Employee employee : employeeList){
                writer.printf("%d|%s|%.2f\n", employee.getId(),employee.getName(), employee.grossPay());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
