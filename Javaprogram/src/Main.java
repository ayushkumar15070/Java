class Student{
    int rollno;
    String name;
    String branch;

    void setdetails(String name, String branch, int rollno){
        this.rollno = rollno;
        this.name = name;
        this.branch = branch;
    }

    void displaydetails(){
        System.out.println("Roll no: " + this.rollno);
        System.out.println("Name: " + this.name);
        System.out.println("Branch: " + this.branch);
    }

}

class test{
    public static void main(String[] args){
        Student s1 = new Student();
        Student s2 = new Student();

        s1.setdetails("Ayush", "CSE", 275);
        s2.setdetails("Ayush", "CSE", 274);

        s1.displaydetails();
        s2.displaydetails();
    }

}


