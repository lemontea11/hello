import HelloApp.*;

public class HelloImpl extends HelloPOA {
    private org.omg.CORBA.ORB orb;

    public void setORB(org.omg.CORBA.ORB orb) {
        this.orb = orb;
    }

    @Override
    public String sayHello(String name) {
        return "Hello, " + name + "! Time=" + System.currentTimeMillis();
    }
}