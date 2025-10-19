
class test {
    static int count=0;
    test(){
        count++;
    }
}
class second extends test{
    static int count=0;
    second(){
        count++;
    }
}
class third extends test{
    static int count=0;
    third(){
        count++;
    }
    public static void main(String[] args) {
        test xy=new test();
        second xq=new second();
        third wq=new third();
        System.out.println(xy.count);
        System.out.println(xq.count);
        System.out.println(wq.count);


    }
}
class main {

}