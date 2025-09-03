import java.io.*;
import java.util.*;

public class patientRecordManagement{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" patient Record Management ");
        System.out.println("1. Add New Patient");
        System.out.println("2. Show All Patients");
        System.out.print("Choose an option: ");
        int choice = sc.nextInt();
        sc.nextLine();  

        if (choice == 1) {
            
            try {
                FileWriter fw = new FileWriter("patients.txt", true);

                System.out.print("Enter Patient Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Age: ");
                int age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Disease: ");
                String disease = sc.nextLine();

                fw.write("Name: " + name + ", Age: " + age + ", Disease: " + disease + "\n");
                fw.close(); 
                System.out.println(" Patient record added successfully!");
            } 
            catch (IOException e) {
                System.out.println("Error writing to file: " + e.getMessage());
            }

        } else if (choice == 2) {
            
            System.out.println("\n All Patients ");
            try {
                FileReader fr = new FileReader("patients.txt");
                BufferedReader br = new BufferedReader(fr);

                String line;
                while ((line = br.readLine()) != null) {
                    System.out.println(line);
                }

                br.close(); 
                fr.close(); 
            } 
            catch (IOException e) {
                System.out.println(" No patient records found yet!");
            }

        } else {
            System.out.println(" Invalid choice!");
        }
    }
}
