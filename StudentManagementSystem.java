import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

class Student{

    private final String id;
    private String name;
    private int age;
    private double cgpa;

    Student(String id, String name, int age, double cgpa){

        this.id = id.trim();
        this.name  = name.trim();
        this.age = age;
        this.cgpa = cgpa;
    }

    public String getId(){

        return this.id;
    }

    public String getName(){

        return this.name;
    }

    public int getAge(){

        return this.age;
    }

    public double getCgpa(){

        return this.cgpa;
    }

    public void setName(String name){

         if(name.isBlank()){

            System.out.println("Name can't be empty...");
            return;
        }
        
        this.name = name.trim();
        System.out.println("Updated Successfully...");
    }

    public void setAge(int age){


         if(age<=0 || age>100){
                System.out.println("Age is invalid, Try again...");
                return;
            }
        this.age = age;
        System.out.println("Updated Successfully...");
    }

    public void setCgpa(double cgpa){

        if(!Double.isFinite(cgpa) || cgpa<0 || cgpa>10){

            System.out.println("Invalid CGPA, Try again...");
            return;
        }

        this.cgpa = cgpa;
        System.out.println("Updated Successfully...");
    }

}

public class StudentManagementSystem {

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        
        ArrayList<Student> st = new ArrayList<>();
        loadStudent(st);
        int choice=0;

        do{


            System.out.println("\t\t\t\t\t ___________________________");
            System.out.println("\t\t\t\t\t|                           |");
            System.out.println("\t\t\t\t\t| STUDENT MANAGEMENT SYSTEM |");
            System.out.println("\t\t\t\t\t|___________________________|");
            System.out.println();
            System.out.println("\t\t\t\t\t    1. Add Student");
            System.out.println("\t\t\t\t\t    2. View All Students");
            System.out.println("\t\t\t\t\t    3. Search Student");
            System.out.println("\t\t\t\t\t    4. Update Student");
            System.out.println("\t\t\t\t\t    5. Delete Student");
            System.out.println("\t\t\t\t\t    6. Sort Students By CGPA");
            System.out.println("\t\t\t\t\t    7. Display Highest CGPA");
            System.out.println("\t\t\t\t\t    8. Exit");
            System.out.println();
            System.out.print("Enter your choice: ");
            // Handles the invalid options or Excceptions
            try{
                choice = sc.nextInt();
                sc.nextLine();
            }
            catch(InputMismatchException e){

                System.out.println("Enter only option...");
                sc.nextLine();
                continue;
                
            }
            



            switch(choice){
                case 0: break;
                case 1: addStudent(st); break;
                case 2: viewStudent(st); break;
                case 3: searchStudent(st); break;
                case 4: updateStudent(st); break;
                case 5: deleteStudent(st); break;
                case 6: sortByCgpa(st); break;
                case 7: displayHighestCgpa(st); break;
                case 8: System.out.println("Thank you..........."); break;
                default : System.out.println("Invalid choice"); break;
            }

        }while(choice != 8);



    }

    static void addStudent(ArrayList<Student> st){

        
        System.out.println("__________________\n");
        System.out.println("Adding new Student");
        System.out.println("__________________\n");

        System.out.print("Enter id  : ");
        String id = sc.nextLine().trim();
        //sc.nextLine();

        // id validation
        if(id.isBlank()){

            System.out.println("ID can't be empty...");
            return;
        }
        for(Student s : st){

            if(s.getId().equalsIgnoreCase(id)){

                System.out.println("ID already exist, Enter correct id");
                return ;
            }
        }
        System.out.print("Enter name : ");
        String name = sc.nextLine().trim();

        //name validate
        if(name.isBlank()){

            System.out.println("Name can't be empty...");
            return;
        }
        int age=0;
        double cgpa=0;
        try{

            System.out.print("Enter age  : ");
            age = sc.nextInt();

            // Age validation

            if(age<=0 || age>100){
                System.out.println("Age is invalid, Try again...");
                return;
            }

            System.out.print("Enter cgpa : ");
            cgpa = sc.nextDouble();
            sc.nextLine();

            //cgpa validation

            if(!Double.isFinite(cgpa) || cgpa<0 || cgpa>10){

                System.out.println("CGPA is invalid, Try again...");
                return;
            }

        }
        catch(InputMismatchException e){

            System.out.println("Please enter a valid numeric value.");
            sc.nextLine();
            return;
        }
       

       

        Student student = new Student(id,name,age,cgpa);

        st.add(student); 
        saveStudent(st);
        System.out.println();
        System.out.println("Student Added Successfully...");



    }

    static void viewStudent(ArrayList<Student> st){

        // checks for is the arralist is empty
        if(st.isEmpty()){

            System.out.println("Student Not Found, Empty file!");
            return;
        }

        for(Student s : st){

            System.out.println("ID      : "+s.getId());
            System.out.println("Name    : "+s.getName());
            System.out.println("Age     : "+s.getAge());
            System.out.println("Cgpa    : "+s.getCgpa());
            System.out.println("\n");
        }

    }


    static void searchStudent(ArrayList<Student> st){

        // checks for is the arralist is empty
        if(st.isEmpty()){
            System.out.println("No Student Found, Empty file");
            return;
        }

        System.out.println("__________________\n");
        System.out.println("  Search Student");
        System.out.println("__________________\n");

        System.out.print("Enter Student ID  : ");
        String id = sc.nextLine().trim();

        for(Student s : st){
            
            if(s.getId().equalsIgnoreCase(id)){

                System.out.println("_________________\n");
                System.out.println("  Student Found  ");
                System.out.println("_________________\n");

                System.out.println("ID      : "+s.getId());
                System.out.println("Name    : "+s.getName());
                System.out.println("Age     : "+s.getAge());
                System.out.println("Cgpa    : "+s.getCgpa());
                System.out.println("\n");


                return;


            }
            
        }

        System.out.println("Student Not Found or Invalid ID");
    }



    static void updateStudent(ArrayList<Student> st){


        // checks for is the arralist is empty
        if(st.isEmpty()){

            System.out.println("No Students Found...");
            return ;

        }
        System.out.println("________________________\n");
        System.out.println("  Update Student Detail  ");
        System.out.println("________________________\n");

        System.out.print("Enter Student ID : ");
        String id = sc.nextLine().trim();

        for(Student s : st){

            if(s.getId().equalsIgnoreCase(id)){

                System.out.println("_________________\n");
                System.out.println("  Student Found  ");
                System.out.println("_________________\n");

                System.out.println("ID    : "+s.getId());
                System.out.println("Name  : "+s.getName());
                System.out.println("Age   : "+s.getAge());
                System.out.println("CGPA  : "+s.getCgpa());
                System.out.println();

                int choice=0;
                do{


                    System.out.println("What would you like to update ?\n");
                    System.out.println("1.Name");
                    System.out.println("2.Age");
                    System.out.println("3.CGPA");
                    System.out.println("4.Exit\n");
                    System.out.print("Enter your choice / If no updates needed enter no:4 ->  ");
                     
                    try{

                        choice = sc.nextInt();
                        System.out.println("\n");
                        sc.nextLine();

                    }
                    catch(InputMismatchException e){

                        System.out.println("Enter only numeric options");
                        sc.nextLine();
                        continue;

                    }
                    

                    switch(choice){

                        case 1: System.out.print("Enter Name : ");
                                String name = sc.nextLine().trim();
                                s.setName(name);
                                System.out.println("\n");
                                
                                break;
                        
                        case 2: System.out.print("Enter Age : ");
                                try{

                                    int age = sc.nextInt();
                                    sc.nextLine();   // gets the input from buffer
                                    s.setAge(age);
                                    System.out.println("\n");
                                
                                    break;
                                    
                                }
                                catch(InputMismatchException e){

                                    System.out.println("Age must be in numeric");
                                    sc.nextLine();   // gets the input from buffer
                                    continue;

                                }
                                
                        
                        case 3: System.out.print("Enter CGPA : ");
                                try{

                                    double cgpa = sc.nextDouble();
                                    sc.nextLine();  
                                    s.setCgpa(cgpa);
                                    System.out.println("\n");
                                    
                                    break;

                                }
                                catch(InputMismatchException e){

                                    System.out.println("CGPA must be numeric or decimal");
                                    sc.nextLine();   // gets the input from buffer
                                    continue;

                                }
                               

                        case 4: System.out.println("\n"); break;
                        
                        default: System.out.println("Invalid choice");
                                break;
                    }
                }while(choice != 4);

                saveStudent(st);
                

                return;
                

            }
        }

        System.out.println("Student Not Found...\n\n");
    }
    


    static void deleteStudent(ArrayList<Student> st){

        if(st.isEmpty()){

            System.out.println("No Students Found");
            return;

        }

        System.out.println("____________________\n");
        System.out.println("  Deleting Student  ");
        System.out.println("____________________\n");

        System.out.print("Enter the Student ID To Be Deleted  : ");
        String id = sc.nextLine().trim();

        for(int i=0; i<st.size(); i++){

            if(st.get(i).getId().equalsIgnoreCase(id)){

                st.remove(i);
                System.out.println("Student Deleted Successfully...\n");
                saveStudent(st);
                return;

            }
        }

        System.out.println("Student Not Found...");

    }


    static void sortByCgpa(ArrayList<Student> st){

        if(st.isEmpty()){

            System.out.println("No Students Found");
            return;

        }

        if(st.size() <2){

            System.out.println("Only one student found. Sorting not required.");
            return;
        }

        // Here we use Bubble sort

        for(int i=0; i<st.size()-1; i++){

            for(int j=0; j<st.size()-1-i; j++){

                // swpaing algorithm
                if(st.get(j).getCgpa() > st.get(j+1).getCgpa()){

                    Student temp = st.get(j);
                    st.set(j, st.get(j+1));
                    st.set(j+1, temp);
                }
            }
        }

        System.out.println("Sorting done successfully...");
        saveStudent(st);
        viewStudent(st); // invoking viewstudent() to display the sorted students
    }



    static void displayHighestCgpa(ArrayList<Student> st){

        //empty validation AL
        if(st.isEmpty()){

            System.out.println("No Student Found");
            return;

        }


        // checks for the hihest cgpa
        double maxcgpa = st.get(0).getCgpa();
        for(int i=0; i<st.size(); i++){

            if(maxcgpa < st.get(i).getCgpa()){

                maxcgpa = st.get(i).getCgpa();
                
            }

        }

        System.out.println("_____________________________\n");
        System.out.println("  Student With Highest CGPA  ");
        System.out.println("_____________________________\n");
        // displays the student details who has same higheset cgpa
        for(Student s : st){


            if(s.getCgpa() == maxcgpa){

                System.out.println("ID    : "+s.getId());
                System.out.println("Name  : "+s.getName());
                System.out.println("Age   : "+s.getAge());
                System.out.println("CGPA  : "+s.getCgpa());
                System.out.println("\n");

            }
        }
        


    }




    static void saveStudent(ArrayList<Student> st){

        try{

            File file = new File("SMS.txt");
            FileWriter fw = new FileWriter(file);

            for(Student s: st){

                fw.write("ID : "+s.getId()+", Name : "+s.getName()+", Age : "+s.getAge()+", CGPA : "+s.getCgpa()+"\n");
            }

            fw.close();
        }
        catch(IOException e){

            System.out.println("File Not Found");
        }
        
    }




    static void loadStudent(ArrayList<Student> st){


        try{

            
            FileReader fr = new FileReader("SMS.txt");
            BufferedReader br = new BufferedReader(fr);

            String line;

            while((line = br.readLine()) != null){


                String[] strarr = line.split(",");
                String id = strarr[0].substring(5).trim();
                String name = strarr[1].substring(7).trim();
                int age = Integer.parseInt(strarr[2].substring(7).trim());
                double cgpa = Double.parseDouble(strarr[3].substring(8).trim());

                Student student = new Student(id, name, age, cgpa);

                st.add(student);

            }


            br.close();
            
            
        }

        catch(IOException e){

            System.out.println("File Not Found");

        }

    }
   

    
}