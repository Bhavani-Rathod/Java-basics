package basics;

import java.io.File;

public class FileCLass {
    public static void main(String[] args) {
//        File file = new File("C:\\Java and Kotlin Practice\\Java Basics Practice\\src\\basics\\file1.txt");

        File file = new File("file1.txt"); //file1.txt should be pasted directly under project folder

        //some useful methods of FIle class
        System.out.println(file.isFile());
        System.out.println(file.getPath());
        System.out.println(file.getAbsolutePath());
//        file.delete();   //it deletes file

        if(file.exists()){
            System.out.println("File exists");
        }else {
            System.out.println("Files does not exists");
        }
    }
}
