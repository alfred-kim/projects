package studentManagementSystem;

import java.util.ArrayList;

public class studentManager {

    private ArrayList<student>studentList  ;



    studentManager(){

        studentList = new ArrayList<>() ;



    }

    public void addStudent(student s){

        studentList.add(s) ;

    }

    public void displayStudents(){

        for(student s : studentList){
            System.out.println(s);
        }

    }

   public void removeStudent(student s){
        studentList.remove(s) ;
    }

    public student findStudentbyID(int ID){

        int id;

        for(student s : studentList){
             id= s.getID() ;

            if(id == ID){

                return s ;
            }

        }
        return null ;
    }

   public void displayAllStudents(){
        for(student s : studentList){

            System.out.println(s.toString());

        }
    }

   public boolean updateStudent(int id , String name , int age , String course , double grade) {

        student s = findStudentbyID(id) ;

        if(s==null){
            return false ;
        }

        s.setName(name) ;
        s.setAge(age);
        s.setCourse(course);
        s.setGrade(grade);


        return true ;



   }



}
