package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.net.InetAddress;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class bv2 extends ku2 {
    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        if (jsonReader.peek() != JsonToken.NULL) {
            return InetAddress.getByName(jsonReader.nextString());
        }
        jsonReader.nextNull();
        return null;
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        InetAddress inetAddress = (InetAddress) obj;
        jsonWriter.value(inetAddress == null ? null : inetAddress.getHostAddress());
    }
}
