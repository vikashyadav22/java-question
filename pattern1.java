class pattern1{
    public static void main(String[] args){
        System.out.println("welcome to my plateform");
printFirstPattern();
    }
    public static void printFirstPattern(){
       int rows = 0;
       while(rows<5){
        System.out.println(" * ");
        int i = 0;
        while (i< rows) {
            System.out.print(" *");
            i++;
        }
        System.out.println();
        rows++;
       } 

    }
}