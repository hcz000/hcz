package common.constants;

public enum RpcInvoker {
    JDK("jdk");
    private String name;
    RpcInvoker(String name) {
        this.name = name;
    }
}
