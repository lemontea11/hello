javac EchoServer.java
javac EchoClient.java

java EchoServer 5000
java EchoClient 127.0.0.1 5000 (new terminal) ===> java EchoClient <ip> <port>
127.0.0.1 is localhost


Here we have used Socket programming for TCP , as in this code ServerSocket, Socket, InputStream, OutputStream → These are TCP-only classes in Java. 

for each client, new thread. therefore concurrent client handling.