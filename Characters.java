class Characters{
    public static void main(String[] args){
        System.out.println("Hello world");

        char alphabet1 = 'A';
        System.out.println(alphabet1);

            
        char alphabet2 = 65;
        System.out.println(alphabet2);


        int i = 65;

        char alphabet3 = (char) i;

        while (alphabet3 != 100){
            System.out.println(alphabet3);
            i = i + 1;
            // alphabet3 = (char) i;
        }

        System.out.println("All the alphabets are printed");



    }
}