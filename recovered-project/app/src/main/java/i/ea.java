package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ea extends ku2 {

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final da f4944 = new da();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final v41 f4945;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Class f4946;

    public ea(y92 y92Var, ku2 ku2Var, Class cls) {
        this.f4945 = new v41(y92Var, ku2Var, cls, 2);
        this.f4946 = cls;
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(this.f4945.f14984.mo3551(jsonReader));
        }
        jsonReader.endArray();
        int size = arrayList.size();
        Class cls = this.f4946;
        boolean isPrimitive = cls.isPrimitive();
        Object newInstance = Array.newInstance((Class<?>) cls, size);
        if (!isPrimitive) {
            return arrayList.toArray((Object[]) newInstance);
        }
        for (int i2 = 0; i2 < size; i2++) {
            Array.set(newInstance, i2, arrayList.get(i2));
        }
        return newInstance;
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        if (obj == null) {
            jsonWriter.nullValue();
            return;
        }
        jsonWriter.beginArray();
        int length = Array.getLength(obj);
        for (int i2 = 0; i2 < length; i2++) {
            this.f4945.mo3552(jsonWriter, Array.get(obj, i2));
        }
        jsonWriter.endArray();
    }
}
