import java.util.Scanner;
class person{
    String name;
    int age;
    String education;
    String working;
    person(String name,int age,String education,String working){
        this.name = name;
        this.age = age;
        this.education=education;
        this.working=working;
    }
}class student extends person{
    student(String name,int age,String education,String working){
        super( name, age, education,working);
            System.out.println("***STUDENT DETAILS***");
            System.out.println("NAME:"+this.name);    
            System.out.println("AGE:"+this.age);
            System.out.println("EDUCATION:"+this.education);
            System.out.println("WORKING:"+this.working);
    }
}class teacher extends person{
    teacher(String name,int age,String education,String working){
        super( name, age, education,working);
            System.out.println("***TEACHER DETAILS***");
            System.out.println("NAME:"+this.name);    
            System.out.println("AGE:"+this.age);
            System.out.println("EDUCATION:"+this.education);
            System.out.println("WORKING:"+this.working);
    }
}class details{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("YOUR ARE A STUDENT/TEACHER");
        String choose = sc.nextLine();
        System.out.println("ENTER YOUR NAME:");
        String name = sc.nextLine();
         System.out.println("ENTER YOUR AGE:");
         int age = sc.nextInt();
         sc.nextLine();
         System.out.println("ENTER YOUR EDUCATION:");
         String education =sc. nextLine();

         if(choose.equalsIgnoreCase("student")){
            student obj = new student(name,age,education,choose);
         }else if(choose.equalsIgnoreCase("teacher")){
            teacher obj2 = new teacher(name,age,education,choose);
         }else{
            System.out.println("YOU SHOULD CHOSE STUDENT OR TEACHER");
         }
    }
}