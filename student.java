package studentManagementSystem;

public class student {

    private int studentID ;
    private String name ;
    private int age ;
    private  String course ;
    private double grade ;

    student(int studentID ,String name , int age , String course , double grade){

        this.studentID = studentID ;
        this.name = name ;
        this.age = age ;
        this.course= course ;
        this.grade = grade ;

    }

    //Getters



    public int getID(){

        return this.studentID ;
    }

    public String getName(){

        return this.name ;
    }

    public int getAge(){

        return this.age ;
    }

    public String getCourse(){

        return this.course ;
    }

    public double getGrade(){

        return this.grade ;
    }

    //Setter methods

   public void setStudentID(int ID){

        this.studentID = ID ;

    }

    public void setName(String name){
        this.name = name ;

    }

    public void setAge(int Age){

        if(Age>0){
            this.age = Age ;
        }



    }

    public void setCourse(String course){
        this.course = course ;
    }

    public void setGrade(double grade){
        if(grade>0 && grade<=100){
            this.grade = grade ;
        }
    }

    @Override
    public String toString() {

        return this.studentID + " " + this.name + " " + this.age + " " + this.course + " " + this.grade ;
    }
}
