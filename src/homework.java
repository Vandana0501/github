interface I3{
   int a=30;
   final int b=99;
   static int c=11;
   default int add(int a, int b){
       return(a+b);
    }
    static void demo9()
    {
        System.out.println("java interface");
    }
}
class demoA implements I3{
}
class homework{
    public static void main(String[] args) {
        demoA obj=new demoA();
        System.out.println(obj.a);
        System.out.println(obj.b);
        System.out.println(I3.c);
        System.out.println(obj.add(11,20));
        I3.demo9();
    }

}
