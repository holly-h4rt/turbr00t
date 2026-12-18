package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.Serializable;
import java.util.ArrayDeque;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class s51 extends ku2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final s51 f13363 = new s51();

    private s51() {
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static q51 m9102(JsonReader jsonReader, JsonToken jsonToken) {
        g61 g61Var;
        int i2 = r51.f12754[jsonToken.ordinal()];
        if (i2 == 3) {
            g61Var = new g61(jsonReader.nextString());
        } else if (i2 == 4) {
            g61Var = new g61(new r71(jsonReader.nextString()));
        } else {
            if (i2 != 5) {
                if (i2 == 6) {
                    jsonReader.nextNull();
                    return a61.f2558;
                }
                jw0.m6364(jsonToken, "Unexpected token: ");
                return null;
            }
            g61Var = new g61(Boolean.valueOf(jsonReader.nextBoolean()));
        }
        return g61Var;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static q51 m9103(JsonReader jsonReader, JsonToken jsonToken) {
        int i2 = r51.f12754[jsonToken.ordinal()];
        if (i2 == 1) {
            jsonReader.beginArray();
            return new m51();
        }
        if (i2 != 2) {
            return null;
        }
        jsonReader.beginObject();
        return new b61();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static q51 m9104(JsonReader jsonReader) {
        boolean z;
        JsonToken peek = jsonReader.peek();
        q51 m9103 = m9103(jsonReader, peek);
        if (m9103 == null) {
            return m9102(jsonReader, peek);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (jsonReader.hasNext()) {
                String nextName = m9103 instanceof b61 ? jsonReader.nextName() : null;
                JsonToken peek2 = jsonReader.peek();
                q51 m91032 = m9103(jsonReader, peek2);
                if (m91032 != null) {
                    z = true;
                } else {
                    m91032 = m9102(jsonReader, peek2);
                    z = false;
                }
                if (m9103 instanceof m51) {
                    ((m51) m9103).m7162(m91032);
                } else {
                    ((b61) m9103).f3009.put(nextName, m91032);
                }
                if (z) {
                    arrayDeque.addLast(m9103);
                    m9103 = m91032;
                }
            } else {
                if (m9103 instanceof m51) {
                    jsonReader.endArray();
                } else {
                    jsonReader.endObject();
                }
                if (arrayDeque.isEmpty()) {
                    return m9103;
                }
                m9103 = (q51) arrayDeque.removeLast();
            }
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static void m9105(JsonWriter jsonWriter, q51 q51Var) {
        if (q51Var == null || (q51Var instanceof a61)) {
            jsonWriter.nullValue();
            return;
        }
        if (q51Var instanceof g61) {
            g61 g61Var = (g61) q51Var;
            Serializable serializable = g61Var.f5966;
            if (serializable instanceof Number) {
                jsonWriter.value(g61Var.m5484());
                return;
            } else if (serializable instanceof Boolean) {
                jsonWriter.value(((Boolean) serializable).booleanValue());
                return;
            } else {
                jsonWriter.value(g61Var.mo5487());
                return;
            }
        }
        if (q51Var instanceof m51) {
            jsonWriter.beginArray();
            Iterator it = q51Var.m8346().f9405.iterator();
            while (it.hasNext()) {
                m9105(jsonWriter, (q51) it.next());
            }
            jsonWriter.endArray();
            return;
        }
        if (!(q51Var instanceof b61)) {
            ab2.m3406(q51Var.getClass(), "Couldn't write ");
            return;
        }
        jsonWriter.beginObject();
        Iterator it2 = ((y91) ((b61) q51Var).f3009.entrySet()).iterator();
        while (true) {
            x91 x91Var = (x91) it2;
            if (!x91Var.hasNext()) {
                jsonWriter.endObject();
                return;
            } else {
                z91 m9904 = x91Var.m9904();
                jsonWriter.name((String) m9904.getKey());
                m9105(jsonWriter, (q51) m9904.getValue());
            }
        }
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final /* bridge */ /* synthetic */ Object mo3551(JsonReader jsonReader) {
        return m9104(jsonReader);
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final /* bridge */ /* synthetic */ void mo3552(JsonWriter jsonWriter, Object obj) {
        m9105(jsonWriter, (q51) obj);
    }
}
