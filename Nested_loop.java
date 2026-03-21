class Nested_loop {
    public static void main (String [] args){
        int i=1;
        while(i<=10){
            System.out.println("Weed is "+i);
            
            int j=1;
            while(j<=3){
                System.out.println("work days are "+j); 
                j++;
            }
            i++;

        }
    }
    
}

 /*  loop under loop is called nested loop, and it is repeted until the condition of secound looop becomes false 
 for each first loop condition till the first loop conditions becomes false */