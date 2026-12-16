class Java_Constants{
    public static void main(String[] args){
        System.out.println("Hello world");

        final int a = 10;
        final int b = 30;
        System.out.println(a + b);

        int length = 34;
        int width  = 45;
        int area;

        area = length * width * (length / width) * length * 2;

        System.out.println(area);
    }
}