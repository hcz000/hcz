package socket.serialization;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;

import java.io.IOException;

public class JsonSerialization implements RpcSerialization{
    @Override
    public <T> byte[] serialize(T obj) throws IOException{
        try{
            String json = JSON.toJSONString(obj);
            return json.getBytes("UTF-8");
        }catch (JSONException e){
            throw new IOException("json serialize error", e);
        }
    }

    @Override
    public <T> T deserialize(byte[] data, Class<T> clz) throws IOException {
        try {
            return JSON.parseObject(new String(data, "UTF-8"), clz);
        }catch (JSONException e){
            throw new IOException("json deserialize error", e);
        }
    }
}
