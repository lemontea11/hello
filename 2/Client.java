import java.rmi.*;
public class Client {
    public static void main(String[] args) throws Exception {
        String host = (args.length > 0) ? args[0] : "localhost";
        int port = (args.length > 1) ? Integer.parseInt(args[1]) : 1099;
        Hello h = (Hello) Naming.lookup("rmi://" + host + ":" + port + "/HelloService"); 
        //Looks up the remote object in the RMI registry using the given host, port, and service name.
        System.out.println(h.sayHello("RMI User"));
        // Calls the remote method sayHello on the stub, passing "RMI User" as the argument.
    }
}