public class Hello
{
    public static void main(String[] args)
    {
        String name = (args.length > 0 && args[0] != null && !args[0].isEmpty()) ? args[0] : "World";
        System.out.println("Hello CSCI 4485 " + name + "!");
    }
}