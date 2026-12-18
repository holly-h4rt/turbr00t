package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ru2 extends ku2 {
    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String nextString = jsonReader.nextString();
        if (nextString.length() == 1) {
            return Character.valueOf(nextString.charAt(0));
        }
        StringBuilder m9758 = vs1.m9758("Expecting character, got: ", nextString, "; at ");
        m9758.append(jsonReader.getPreviousPath());
        throw new RuntimeException(m9758.toString());
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        Character ch = (Character) obj;
        jsonWriter.value(ch == null ? null : String.valueOf(ch));
    }
}
