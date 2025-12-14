

public static class Cat {
    public String color;
    public String action = "sitting";
    public int x = 10;

//    public void m1(){
//        int x = 586;
//        System.out.println(x);
//        System.out.println(this);
//    }

    public void details(){
        System.out.println(color+" cat is "+action);
    }
    public void changeAction(String action){
     this.action = action;


    }

}

public static void main(String[] args){

    Cat cat1 = new Cat();
////    cat1.m1();
//    System.out.println(cat1);


    cat1.color = "red";
    cat1.details();
    cat1.changeAction("lapping");
    cat1.details();
    cat1.details();

}