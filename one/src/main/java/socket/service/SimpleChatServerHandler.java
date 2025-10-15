package socket.service;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import socket.codec.RpcProtocol;
import socket.codec.RpcRequest;

public class SimpleChatServerHandler extends SimpleChannelInboundHandler<RpcProtocol<RpcRequest>> {
    @Override
    protected void channelRead0(ChannelHandlerContext channelHandlerContext, RpcProtocol rpcRequestRpcProtocol) throws Exception {
        System.out.println(rpcRequestRpcProtocol.getBody());
    }
}
