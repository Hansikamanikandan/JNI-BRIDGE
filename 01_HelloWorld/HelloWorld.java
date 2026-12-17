class HelloWorld
{
    static
    {
        System.loadLibrary("helloworld");
    }

    public static native void print();

    public static void main(String[] args)
    {
        print();
    }
}
