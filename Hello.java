public class Hello
{
    public static void main( String argv[] )
        {
            if (argv == null || argv.length == 0)
                {
                    System.out.println("Hello CSCI 4485!");
                    return;
                }

            System.out.println( "Hello CSCI 4485 " + argv[0]+ "!");
        }
}