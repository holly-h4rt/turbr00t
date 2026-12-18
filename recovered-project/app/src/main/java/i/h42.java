package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class h42 extends ku2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final j42 f6456;

    public h42(j42 j42Var) {
        this.f6456 = j42Var;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public abstract Object mo5716(Object obj);

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public abstract void mo5717(Object obj, JsonReader jsonReader, g42 g42Var);

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public abstract Object mo5718();

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
        } else {
            Object mo5718 = mo5718();
            Map map = this.f6456.f7560;
            try {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    g42 g42Var = (g42) map.get(jsonReader.nextName());
                    if (g42Var == null) {
                        jsonReader.skipValue();
                    } else {
                        mo5717(mo5718, jsonReader, g42Var);
                    }
                }
                jsonReader.endObject();
                return mo5716(mo5718);
            } catch (IllegalAccessException e) {
                ji jiVar = e42.f4843;
                jk.m6320("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
            } catch (IllegalStateException e2) {
                throw new RuntimeException(e2);
            }
        }
        return null;
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginObject();
        try {
            Iterator it = this.f6456.f7559.iterator();
            while (it.hasNext()) {
                ((g42) it.next()).m5479(jsonWriter, obj);
            }
            jsonWriter.endObject();
        } catch (IllegalAccessException e) {
            ji jiVar = e42.f4843;
            jk.m6320("Unexpected IllegalAccessException occurred (Gson 2.14.0). Certain ReflectionAccessFilter features require Java >= 9 to work correctly. If you are not using ReflectionAccessFilter, report this to the Gson maintainers.", e);
        }
    }
}
