package invoke;

import common.constants.RpcInvoker;

import java.util.HashMap;
import java.util.Map;

public class InvokerFactory {
    public static Map<RpcInvoker,Invoker> invokerMap = new HashMap<>();
    static {
        invokerMap.put(RpcInvoker.JDK,new JDKReflectionInvoker());
    }
    public Invoker getInvoker(RpcInvoker rpcInvoker){
        return invokerMap.get(rpcInvoker);
    }
}
