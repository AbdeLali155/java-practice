package TP1;

public class test implements Cloneable  {
    int x;
    int y;
    public test(int x, int y) {
        this.x = x;
        this.y = y;
    }
     @Override
    public Object clone() throws CloneNotSupportedException {
        return super.clone(); 
    }

public static void main(String[] args) throws CloneNotSupportedException {
    
    test t1= new test(1, 2);
    test t2 = new test(3, 4);

    test t3=t1;
    test t4=(test) t2.clone();

    if(t1==t3){
        System.out.println("t1 et t3 sont copie serface");
    }
    if (t2==t4) {
                System.out.println("t1 et t3 sont copie serface");
    }else{
        System.out.println("t2 et t4 sont copie profonde");
    }
    t3.x=10;
    t3.y=20;
    t4.x=10;
    t4.y=20;
    System.out.println(t1.equals(t3));
    System.out.println(t2.equals(t4)); 
}}