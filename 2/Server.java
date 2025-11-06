import java.rmi.*;
import java.rmi.registry.*;
public class Server {
    public static void main(String[] args) throws Exception {
        int port = (args.length > 0) ? Integer.parseInt(args[0]) : 1099;
        HelloImpl obj = new HelloImpl();
        LocateRegistry.createRegistry(port); //Starts an rmi registry on specified port
        Naming.rebind("rmi://localhost:" + port + "/HelloService", obj); //binds the remote object to the registry under the name HelloServices
        System.out.println("RMI Server ready on port " + port);
    }
}
