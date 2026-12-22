class if_statement_example {
    public static void main(String[] args) {
        int x, y;

        x=10;
        y=20;

        if(x < y)
            System.out.println("x is less than y");

        x = x * 2;

        if(x == y)
            System.out.println("x is now equal to y");

        x = x * 2;

        if(x > y)
            System.out.println("x is now greater than y");

        if(x == y) 
            System.out.println("you won't see this");

        //This won't display anything.
    }    
}

/**
 * ----OUTPUT----
 * 
 * x is less than y
 * 
 * x now equal to y
 * 
 * x now greater than y
 * 
 * int x, y; declares two variables by use of comma-separated list.
 * 
 */
