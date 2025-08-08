class Test {
    char var1;
    double var2;
    float var3;

    public static void main(String[] args) {
        boolean flag1 = true;
        boolean flag2 = false;
        boolean flag3 = true;
        boolean flag4 = false;

        System.out.println(!flag1 == flag2 != flag3 == !flag4); // Line n1
        System.out.println(flag1 = flag2 != flag3 == !flag4); // Line n2
    }
}
