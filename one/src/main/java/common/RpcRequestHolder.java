package common;

import common.constants.RpcInvoker;
import socket.codec.RpcResponse;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public class RpcRequestHolder {
    private final static AtomicLong REQUEST_ID_GEN = new AtomicLong(0);

    private static final Map<Long, RpcFuture<RpcResponse>> REQUEST_MAP = new ConcurrentHashMap<>();

    public static Long getRequestId() {
        if(REQUEST_ID_GEN.get() == Long.MAX_VALUE){
            REQUEST_ID_GEN.set(0);
        }
        return REQUEST_ID_GEN.getAndIncrement();
    }
}
