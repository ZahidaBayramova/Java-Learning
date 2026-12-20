
class Mainn{ 
    public static void main(String[] args){
        StudentService service=new StudentService();
        service.addStudent(new Student(1, "Ali", 20, 85));
        service.addStudent(new Student(2,"Aysel",21,45));
        service.addStudent(new Student(3,"Murad",19,92));
        service.addStudent(new Student(4,"Leyla",22,67));
        service.addStudent(new Student(5,"Nigar",20,38));
        service.addStudent(new Student(6,"Kamran",23,76));
        service.displayStudents();
        service.displaySuccesfulStudents();
    } 

}