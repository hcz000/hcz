package common.constants;

public enum RpcSerializationEnum {
    JSON( "json"),
    PROTOSTUFF("jdk");
    public String name;
    RpcSerializationEnum(String name) {
        this.name = name;
    }
    public static RpcSerializationEnum get(String name) {
        for (RpcSerializationEnum value : values()) {
            if (value.name.equals(name)) {
                return value;
            }
        }
        return null;
    }


}
