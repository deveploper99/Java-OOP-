public static class Student {
    public String name = "rass";
    public String department;
    public int roll;

    void showInfo(){
        System.out.println("Student name: "+name+"\nDepartment: "+department+"\nRoll: "+roll );
    }

    public void number(int a, int b){
       int sum = a+b;
       System.out.println("is Result is: "+sum);

    }
}


public static void main(String[]args){
    Student s1 = new Student();
    System.out.println(s1.name);
    s1.name = "Rassel Hassan";
    s1.roll = 23;
    s1.department = "CST";
    s1.showInfo();
    s1.number(12,8);;
    Student s2 = new Student();
    System.out.println(s2.name);

    s1 = s2;
    System.out.println(s1);


}


