// Online Java Compiler (Editor)
// Write and run Java online using this editor.

public class Demo{
    int a1=2; //instance variable  
    int a2=20; //static variable
    void add(){
        // int b = 10;//local variable
        System.out.println(a2+a1);
        }
    void sub(){
        // int b = 10;//local variable
        System.out.println(a2-a1);
        }
    void mul(){
        // int b = 10;//local variable
        System.out.println(a2*a1);
        }
    void div(){
        // int b = 10;//local variable
        System.out.println(a2/a1);
        }
public static void main(String[] args){
    Demo srm= new Demo();
    srm.add();
    srm.sub();
    srm.mul();
    srm.div();
    
}
}

//instance belongs to niside the class outside the variable
//static belongs to class
//local variable == inside the method

