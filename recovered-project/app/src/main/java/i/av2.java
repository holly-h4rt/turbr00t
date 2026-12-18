package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.net.URI;
import java.net.URISyntaxException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class av2 extends ku2 {
    @Override // i.ku2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object mo3551(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        try {
            String nextString = jsonReader.nextString();
            if (nextString.equals("null")) {
                return null;
            }
            return new URI(nextString);
        } catch (URISyntaxException e) {
            throw new RuntimeException(e);
        }
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        URI uri = (URI) obj;
        jsonWriter.value(uri == null ? null : uri.toASCIIString());
    }
}
