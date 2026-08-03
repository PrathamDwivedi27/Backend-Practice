public class Main {
    public static void main(String[] args){
        System.out.println("Hello, World!");

        Main myObject= new Main();
        myObject.practiceString();
    }

    public void practiceString(){
        String str = "  Hello World PC";

        int len=str.length(); 
        char ch=str.charAt(5);

        int num= Integer.parseInt("42");
        String s= String.valueOf(num);

        System.out.println("Length: " + len + ", Character: " + ch + ", Number: " + num + ", String: " + s);
    }
}