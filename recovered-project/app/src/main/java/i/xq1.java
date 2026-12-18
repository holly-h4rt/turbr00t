package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xq1 extends ku2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final vq1 f16367 = new vq1(new xq1(2), 0);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f16368;

    public xq1(int i2) {
        this.f16368 = i2;
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        JsonToken peek = jsonReader.peek();
        int i2 = wq1.f15865[peek.ordinal()];
        if (i2 == 1) {
            jsonReader.nextNull();
            return null;
        }
        if (i2 == 2 || i2 == 3) {
            return zw1.m10449(this.f16368, jsonReader);
        }
        StringBuilder sb = new StringBuilder("Expecting number, got: ");
        sb.append(peek);
        String path = jsonReader.getPath();
        sb.append("; at path ");
        sb.append(path);
        throw new RuntimeException(sb.toString());
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        jsonWriter.value((Number) obj);
    }
}
