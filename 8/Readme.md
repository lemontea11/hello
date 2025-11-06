for 9

message broadcasting system using REST + JMS + ActiveMQ + Camel.

**Apache ActiveMQ**
=> open source, message broker, built on top of java ;; works as Message oriented Middleware (MoM), i.e. used to send messages between two or more apps.

Different components can be hosted on diff servers, aur unhe communication facilitate krne ke liye iska use krte hai!!!




















CORBA is a middleware standard that lets objects on different machines, written in different languages, invoke methods on each other. It uses an Object Request Broker (ORB) — think of it as a global phone switchboard. Every machine runs an ORB. When a client wants to call a method, it doesn’t call the server directly. It calls a proxy object (a local stand-in), which talks to its ORB, which finds the server’s ORB over the network, delivers the request, executes the method, and returns the result.
The key is IDL — Interface Definition Language. This is a neutral contract written in a simple syntax that describes the methods, parameters, and return types. You write one .idl file, and IDL compilers generate stubs (for clients) and skeletons (for servers) in Java, C++, Python, etc. The client uses the stub like a local object. The stub packs the call into a GIOP message (General Inter-ORB Protocol), sends it over IIOP (Internet Inter-ORB Protocol, which runs on TCP/IP), and the server’s skeleton unpacks it and calls the real object.