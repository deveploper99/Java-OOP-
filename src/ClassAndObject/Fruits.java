

public static class Fruits {
    int apple;
    int banana;
    int vegitable;

    public void showItem(){
        System.out.println("Apple: "+apple+"\nBanana: "+banana +"\nVegitable: "+vegitable);
    }


    protected void addApple(int addedA) {
        apple+=addedA;
        System.out.println("Added Apple: "+addedA +"\nTotal Apple: "+apple);

//        if (apple+=addedA){
//            System.out.println("Added Apple: "+addedA +"\nTotal Apple: "+apple);
//        }
    }

    public void deleteAppl(int deletA){
        apple-=deletA;
        System.out.println("Delete Apple: "+deletA +"\nTotal Apple: "+apple);
    }

    // add banana
    public void addBanana(int addB){
        banana+=addB;
        System.out.println("Added Banana: "+addB +"\nTotal Banana: "+banana);
    }
    //delete banana
    public void deleteBanana(int deletB){
        banana-=deletB;
        System.out.println("Delete Banana: "+deletB +"\nTotal Banana: "+banana);
    }


    public void addvegitable(int addV){
        vegitable+=addV;
        System.out.println("Added vegitable: "+addV +"\nTotal vagitable: "+vegitable);
    }
    //delete banana
    public void deleteVegitable(int deletV){
        vegitable-=deletV;
        System.out.println("Delete vegitable: "+deletV +"\nTotal Vegitable: "+vegitable);
    }


}

public static void main(String[]args){
    Fruits day1 = new Fruits();
    day1.apple =30;
    day1.banana = 40;
    day1.vegitable = 10;
    day1.showItem();
    day1.addApple(5); //added Apple
    day1.deleteAppl(23);
    day1.addBanana(34);
    day1.deleteBanana(56);
    day1.addvegitable(345);
    day1.deleteVegitable(350);

    //System.out.println(day1.apple);
}
