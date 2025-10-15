package socket.codec;

import common.constants.MsgType;
import common.constants.ProtocolConstants;
import common.constants.RpcSerializationEnum;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageDecoder;
import socket.serialization.RpcSerialization;
import socket.serialization.SerializableFactory;

import java.io.IOException;
import java.util.List;

public class RpcDecoder extends ByteToMessageDecoder {
    @Override
    protected void decode(ChannelHandlerContext channelHandlerContext, ByteBuf in, List<Object> out) throws Exception {
        if(in.readableBytes() < ProtocolConstants.HEADER_TOTAL_LEN){
            return;
        }
        in.markReaderIndex();
        short magic = in.readShort();
        if(magic != ProtocolConstants.MAGIC){
            throw new IllegalArgumentException("magic number is illegal, " + magic);
        }
        byte version = in.readByte();
        if(version != ProtocolConstants.VERSION){
            throw new IllegalArgumentException("version is illegal, " + version);
        }
        byte msgtype = in.readByte();
        byte status = in.readByte();
        long requestId = in.readLong();
        final int len = in.readInt();
        if(in.readableBytes() < len){
            in.resetReaderIndex();
            return;
        }
        final byte[] bytes = new byte[len];
        in.readBytes(bytes);
        final String serialization = new String( bytes);
        int dataLength = in.readInt();
        if(in.readableBytes() < dataLength){
            in.resetReaderIndex();
            return;
        }
        final byte[] data = new byte[dataLength];
        in.readBytes(data);
        MsgType msgTypeEnum = MsgType.findByType(msgtype);
        if(msgTypeEnum == null){
            throw new IOException("未知消息类型");
        }

        MsgHeader header = new MsgHeader();
        header.setMagic(magic);
        header.setVersion(version);
        header.setStatus(status);
        header.setRequestId(requestId);

        header.setMsgType(msgtype);
        header.setSerialization(bytes);
        header.setSerializationLen(len);
        header.setMsgLen(data.length);

        RpcSerialization rpcSerialization = SerializableFactory.get(RpcSerializationEnum.get(serialization));
        switch (msgTypeEnum) {
            case REQUEST: {
                RpcRequest body = rpcSerialization.deserialize(data, RpcRequest.class);
                RpcProtocol<RpcRequest> protocol = new RpcProtocol<>();
                protocol.setHeader(header);
                protocol.setBody(body);
                out.add(protocol);
                break;
            }
            case RESPONSE: {
                RpcResponse body = rpcSerialization.deserialize(data, RpcResponse.class);
                RpcProtocol<RpcResponse> protocol = new RpcProtocol<>();
                protocol.setHeader(header);
                protocol.setBody(body);
                out.add(protocol);
                break;
            }
            default:
                throw new IOException("不支持的消息类型: " + msgTypeEnum);
        }



    }
}
