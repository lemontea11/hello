Remote Method Invocation => RMI => is a mechanism in DCS that allows us to invoke any method on an java object lying on any other jvm(also another pc) within the same network, from our client machine. as if it were local. 

One java object can remotely communicate kr sakta hai other java objects ke saath... yaha java objects ko hum java ke server-client consider krenge!!
It is an JAVA API.
part of the java.rmi package
** It facilitates this remote communication by using 2 objects => STUB and SKELETON

**3 LAYERED ARCHITECTURE**
1. Stub/Skeleton layer
2. Remote Reference layer RRL
3. Transport Layer

** Stub object resides on client side, and when a method call is made, builds an information block and sends this information to the server. Manages outgoing req from client side.

** Skeleton object resides on server side and it receives incoming remote object invocation request. It invokes the method on actual object.


Remote Object => The Object on server whose methods can be called remotely



1. Define the remote interface => here we specify an interface that tells this-this methode can be invoked by clients remotely. as it extends remote class.

2. Implement the remote interface => to tell what the method will do

3.