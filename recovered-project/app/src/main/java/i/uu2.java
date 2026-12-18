package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.math.BigInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class uu2 extends ku2 {
    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String nextString = jsonReader.nextString();
        try {
            y21.m9973(nextString);
            return new BigInteger(nextString);
        } catch (NumberFormatException e) {
            StringBuilder m9758 = vs1.m9758("Failed parsing '", nextString, "' as BigInteger; at path ");
            m9758.append(jsonReader.getPreviousPath());
            throw new RuntimeException(m9758.toString(), e);
        }
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        jsonWriter.value((BigInteger) obj);
    }
}
