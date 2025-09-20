package studentManagementSystem;


public class main {

    public static void main(String [] args){
        student student1 = new student(001 , "Dedan" , 22 , "Computer Science" , 76.22) ;
        student student2 = new student(002 ,"Angel" , 19 , "Data Science" , 70.21) ;
        student student3 = new student(003 , "Omwami" , 15 , "B-Com" , 90.21) ;

       studentManager manager = new studentManager() ;

       manager.addStudent(student1);
       manager.addStudent(student2);
       manager.addStudent(student3);

       manager.displayAllStudents();

       student s = manager.findStudentbyID(002) ;

        System.out.println();

        System.out.println(s.toString());


        manager.updateStudent(001 , "otieno" , 21 , "hunting and gathering" , 78.90) ;

        student student = manager.findStudentbyID(001) ;

        System.out.println();

        System.out.println(student.toString());





    }




}
