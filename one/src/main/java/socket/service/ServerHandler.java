package socket.service;

import common.constants.MsgType;
import common.constants.RpcInvoker;
import invoke.Invocation;
import invoke.Invoker;
import invoke.InvokerFactory;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import socket.codec.MsgHeader;
import socket.codec.RpcProtocol;
import socket.codec.RpcRequest;
import socket.codec.RpcResponse;

public class ServerHandler extends SimpleChannelInboundHandler<RpcProtocol<RpcRequest>> {


    @Override
    protected void channelRead0(ChannelHandlerContext channelHandlerContext, RpcProtocol<RpcRequest> rpcProtocol) throws Exception {

        final RpcRequest rpcRequest = rpcProtocol.getBody();
        final RpcResponse response = new RpcResponse();
        final RpcProtocol<RpcResponse> resRpcProtocol = new RpcProtocol();
        final MsgHeader header = rpcProtocol.getHeader();
        header.setMsgType((byte) MsgType.RESPONSE.ordinal());
        resRpcProtocol.setHeader(header);
        final Invoker invoker = InvokerFactory.get(RpcInvoker.JDK);
        try {
            final Object data = invoker.invoke(new Invocation(rpcRequest));
            response.setDate(data);
        }catch (Exception e){
            response.setException(e);
        }
        resRpcProtocol.setBody(response);
        channelHandlerContext.writeAndFlush(resRpcProtocol);
    }
}