package socket.serialization;

import common.constants.RpcSerializationEnum;

import java.util.HashMap;
import java.util.Map;

public class SerializableFactory {
    private static Map<RpcSerializationEnum, RpcSerialization> serializationMap = new HashMap<RpcSerializationEnum, RpcSerialization>();
    static {
        serializationMap.put(RpcSerializationEnum.JSON, new JsonSerialization());
    }
    public static RpcSerialization get(RpcSerializationEnum serializationEnum) {
        return serializationMap.get(serializationEnum);
    }
}
