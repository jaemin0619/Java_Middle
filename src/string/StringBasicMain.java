package string;

public class StringBasicMain
{
    static void main(String[] args) {
        String str1="hello";
        String str2= new String("hello");

        System.out.println("str1 = "+str1);
        System.out.println("str2 = "+str2);
    }
}

//String은 클래스다. int,boolean 같은 기본형이 아니라 참조형이다. 따라서 str1 변수에는 String 인스턴스의
//참조값만 들어갈 수 있다.
