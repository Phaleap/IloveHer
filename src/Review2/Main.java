package Review2;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        ArrayList<String> colors = new ArrayList<>();
        colors.add("Red");
        colors.add("Blue");
        colors.add("Purple");
        colors.add("Yellow");
        colors.add("Green");
        for(String color: colors){
            System.out.println(color);
        }
        System.out.println("=====");
        System.out.println(colors.get(1));
        System.out.println("=====");
        colors.set(1, "Gold");
        for(String color: colors){
            System.out.println(color);
        }
        System.out.println("=====");
        colors.remove(1);
        for(String color: colors){
            System.out.println(color);
        }
        System.out.println("=====");
        String findColor = "Yellow";
        if(colors.contains(findColor)){
            System.out.println("Color is found");
        }else{
            System.out.println("Color is not found");
        }
    }
}
