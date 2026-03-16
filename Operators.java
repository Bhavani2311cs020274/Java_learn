class Literals {
    public static void main(String[] args) {
        int a= 1;
        int b=2;
        int c=2;
        
        //u need to use boolean data type for relational and logical operators because they return only true or false
        //arithmetic operators
        double add=a+b;
        int sub=a-b;
        int mult=a*b;
        float divide=a/b;
        double modulas =b%c; // 2%2=0
        
        System.out.println(add);
        System.out.println(sub);
        System.out.println(mult);
        System.out.println(divide);
        System.out.println(modulas);

        //relational operators or camparison operators
        boolean lesser = a>b;
        boolean grater = a<b;
        boolean lesser_then = a>=b;
        boolean grater_then = a<=b;
        boolean equal = a==b;
        boolean not_equal = a!=b;
        
        System.out.println(lesser);
        System.out.println(grater);
        System.out.println(lesser_then);
        System.out.println(grater_then);
        System.out.println(equal);
        System.out.println(not_equal);
        
        //Logical Operators
        boolean and_true = b==c && b>a;
        boolean and_false = a==c && b==a;
        boolean or_true = a>b || b>=c || a==b;
        boolean or_false = a==b || a>b;
        boolean not = a>b ;
        
        System.out.println("it will be true if both conditions are only true: "+and_true);
        System.out.println("it will be true if both conditions are only true: "+and_false);
        System.out.println("if any one condition is true then result will be True: "+or_true);
        System.out.println("if any one condition is true then result will be True: "+or_false);
        System.out.println("resutl changes to oppsite: "+!not);

        
    }
}