package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gr1 extends ku2 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final er1 f6287 = new er1(1);

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f6288;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final y92 f6289;

    public gr1(y92 y92Var, int i2) {
        this.f6289 = y92Var;
        this.f6288 = i2;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static Serializable m5694(JsonReader jsonReader, JsonToken jsonToken) {
        int i2 = fr1.f5720[jsonToken.ordinal()];
        if (i2 == 1) {
            jsonReader.beginArray();
            return new ArrayList();
        }
        if (i2 != 2) {
            return null;
        }
        jsonReader.beginObject();
        return new aa1(true);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Serializable m5695(JsonReader jsonReader, JsonToken jsonToken) {
        int i2 = fr1.f5720[jsonToken.ordinal()];
        if (i2 == 3) {
            return jsonReader.nextString();
        }
        if (i2 == 4) {
            return zw1.m10449(this.f6288, jsonReader);
        }
        if (i2 == 5) {
            return Boolean.valueOf(jsonReader.nextBoolean());
        }
        if (i2 == 6) {
            jsonReader.nextNull();
            return null;
        }
        jw0.m6364(jsonToken, "Unexpected token: ");
        return null;
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        boolean z;
        JsonToken peek = jsonReader.peek();
        Object m5694 = m5694(jsonReader, peek);
        if (m5694 == null) {
            return m5695(jsonReader, peek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jsonReader.hasNext()) {
                String nextName = m5694 instanceof Map ? jsonReader.nextName() : null;
                JsonToken peek2 = jsonReader.peek();
                Serializable m56942 = m5694(jsonReader, peek2);
                if (m56942 != null) {
                    z = true;
                } else {
                    m56942 = m5695(jsonReader, peek2);
                    z = false;
                }
                if (m5694 instanceof List) {
                    ((List) m5694).add(m56942);
                } else {
                    ((Map) m5694).put(nextName, m56942);
                }
                if (z) {
                    arrayDeque.addLast(m5694);
                    m5694 = m56942;
                }
            } else {
                if (m5694 instanceof List) {
                    jsonReader.endArray();
                } else {
                    jsonReader.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return m5694;
                }
                m5694 = arrayDeque.removeLast();
            }
        }
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        ku2 m10080 = this.f6289.m10080(obj.getClass());
        if (!(m10080 instanceof gr1)) {
            m10080.mo3552(jsonWriter, obj);
        } else {
            jsonWriter.beginObject();
            jsonWriter.endObject();
        }
    }
}
