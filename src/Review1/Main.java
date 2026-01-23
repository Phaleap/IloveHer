package Review1;

import java.util.HashMap;

class Book{
    int code;
    String title;
    double price;
    Book(int code, String title, double price){
        this.code = code;
        this.title = title;
        this.price = price;
    }
    public String toString(){
        return "Code: " + code + ", Title: " + title + ", Price: " + price;
    }
}
public class Main {
    public static void main(String[] args) {
        HashMap<Integer, Book> dataList = new HashMap<Integer, Book>();
        dataList.put(1, new Book(1, "The war of art", 12));
        dataList.put(2, new Book(2, "Crime and Punishment", 15));
        dataList.put(3, new Book(3, "The daily laws", 20));
        for(Integer data:dataList.keySet()){
            Book value = dataList.get(data);
            System.out.println(value);
        }
    }
}
