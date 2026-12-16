import java.io.*;
import java.util.*;


class userexception extends Exception {

public userexception(String msg){
super(msg);
}

}


class demo {
    public static void main(String[] args) {

Scanner sc = new Scanner(System.in);
System.out.println("enter your age:");
int age = sc.nextInt();

try{
if(age > 16){
System.out.println("eligible to watch doomsday");
}else{
userexception obj = new userexception("not eligible to watch doomsday");
throw obj;
}

}
catch(userexception ex){
System.out.println(ex.getMessage());
}

}
}



