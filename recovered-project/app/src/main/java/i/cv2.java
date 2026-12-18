package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class cv2 extends ku2 {
    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        String nextString = jsonReader.nextString();
        try {
            return UUID.fromString(nextString);
        } catch (IllegalArgumentException e) {
            StringBuilder m9758 = vs1.m9758("Failed parsing '", nextString, "' as UUID; at path ");
            m9758.append(jsonReader.getPreviousPath());
            throw new RuntimeException(m9758.toString(), e);
        }
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        UUID uuid = (UUID) obj;
        jsonWriter.value(uuid == null ? null : uuid.toString());
    }
}
