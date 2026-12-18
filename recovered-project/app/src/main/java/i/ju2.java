package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ju2 extends ku2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ ku2 f8012;

    public ju2(ku2 ku2Var) {
        this.f8012 = ku2Var;
    }

    public final String toString() {
        return "NullSafeTypeAdapter[" + this.f8012 + "]";
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        if (jsonReader.peek() != JsonToken.NULL) {
            return this.f8012.mo3551(jsonReader);
        }
        jsonReader.nextNull();
        return null;
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        if (obj == null) {
            jsonWriter.nullValue();
        } else {
            this.f8012.mo3552(jsonWriter, obj);
        }
    }
}
