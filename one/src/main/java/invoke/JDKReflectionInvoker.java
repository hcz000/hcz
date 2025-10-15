package invoke;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class JDKReflectionInvoker implements Invoker{

    private Map<Integer,MethodInvocation> methodCache = new HashMap<>();
    @Override
    public Object invoke(Invocation invocation) throws  Exception {
        final Integer methodCode = invocation.getMethodCode();
        if(!methodCache.containsKey(methodCode)){
            final Class<?> aClass = Class.forName(invocation.getClassName());
            final Method method = aClass.getMethod(invocation.getMethodName(), invocation.getParameterTypes());
            methodCache.put(methodCode,new MethodInvocation(aClass.getDeclaredConstructor().newInstance(),method));
        }
        return methodCache.get(methodCode).invoke(invocation.getParameters());
    }
}
