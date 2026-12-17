class Calculator
{
    static
    {
        System.loadLibrary("calculator");
    }

    public static native int add(int x, int y);

    public static native int sub(int x, int y);

    public static void main(String[] args)
    {
        System.out.println(add(4, 6));

        System.out.println(sub(4, 6));
    }
}
