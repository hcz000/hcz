package socket.client;

import common.constants.MsgType;
import common.constants.ProtocolConstants;
import common.constants.RpcSerializationEnum;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioSocketChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import socket.codec.MsgHeader;
import socket.codec.RpcDecoder;
import socket.codec.RpcEncoder;
import socket.codec.RpcProtocol;

public class Client {
    private Logger logger = LoggerFactory.getLogger(Client.class);

    private final String host;

    private final int port;

    private final Bootstrap bootstrap;

    private final EventLoopGroup eventLoopGroup;

    private ChannelFuture channelFuture;

    public Client(String host, int port) throws InterruptedException{
        this.host = host;
        this.port = port;
        bootstrap = new Bootstrap();
        eventLoopGroup = new NioEventLoopGroup(4);
        bootstrap.group(eventLoopGroup).channel(NioSocketChannel.class)
                 .handler(new ChannelInitializer<SocketChannel>() {
                     @Override
                      protected void initChannel(SocketChannel socketChannel) throws Exception {
                         socketChannel.pipeline()
                                 .addLast(new RpcDecoder())
                                 .addLast(new RpcEncoder());
                     }
                 });
        channelFuture = bootstrap.connect(host, port).sync();
    }
    public void sendRequest(Object o){
        channelFuture.channel().writeAndFlush(o);
    }

    public static void main(String[] args) throws  Exception{
        final Client nettyClient = new Client("127.0.0.1",8081);
        final RpcProtocol rpcProtocol = new RpcProtocol();
        // 构建消息头
        MsgHeader header = new MsgHeader();
        long requestId = 123;
        header.setMagic(ProtocolConstants.MAGIC);
        header.setVersion(ProtocolConstants.VERSION);
        header.setRequestId(requestId);


        final byte[] serialization = RpcSerializationEnum.JSON.name.getBytes();
        header.setSerializationLen(serialization.length);
        header.setSerialization(serialization);
        header.setMsgType((byte) MsgType.REQUEST.ordinal());
        header.setStatus((byte) 0x1);
        rpcProtocol.setHeader(header);
        rpcProtocol.setBody(new MyObject());
        nettyClient.sendRequest(rpcProtocol);
    }
}
class MyObject {
    String name;
    int age;

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    Address address = new Address();
    @Override
    public String toString() {
        return "MyObject [name=" + name + ", age=" + age + ", address=" + address + "]";
    }

}
class Address{
    String host = "localhost";
    int port = 8080;

    public String getHost() {
        return host;
    }

    public void setHost(String host) {
        this.host = host;
    }

    public int getPort() {
        return port;
    }

    public void setPort(int port) {
        this.port = port;
    }
    @Override
    public String toString() {
        return "Address [host=" + host + ", port=" + port + "]";
    }
}

