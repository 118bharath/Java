package Strings;

public class Strings {
    
    public static String Alphabets(){
        String series="";
        for(int i=0;i<26;i++){
            char ch=(char)('a'+i);
            // Here we are creating N (series) objects for every series. so instead of creating N objects we can add the resulting char to the end of the series.
            // Inorder to do so we can use stringbuilder
            series=series+ch;
        }
        return series;
    }

    public static String OptimizedAlphabets(){
        StringBuilder builder=new StringBuilder();
        for(int i=0;i<26;i++){
            char ch=(char)('a'+i);
            builder.append(ch);
        }
        return builder.toString();
    }



    public static void main(String[] args) {
        String result=OptimizedAlphabets();
        System.out.println(result);
    }
}
