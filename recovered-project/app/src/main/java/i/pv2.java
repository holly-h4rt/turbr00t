package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pv2 extends ku2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final boolean f11864;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f11865;

    public /* synthetic */ pv2(boolean z, int i2) {
        this.f11865 = i2;
        this.f11864 = z;
    }

    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        if (this.f11865 != 0) {
            if (jsonReader.peek() != JsonToken.NULL) {
                return Float.valueOf((float) jsonReader.nextDouble());
            }
        } else if (jsonReader.peek() != JsonToken.NULL) {
            return Double.valueOf(jsonReader.nextDouble());
        }
        jsonReader.nextNull();
        return null;
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        int i2 = this.f11865;
        boolean z = this.f11864;
        Number number = (Number) obj;
        if (i2 != 0) {
            if (number != null) {
                float floatValue = number.floatValue();
                if (z) {
                    rv2.m8923(floatValue);
                }
                if (!(number instanceof Float)) {
                    number = Float.valueOf(floatValue);
                }
                jsonWriter.value(number);
                return;
            }
        } else if (number != null) {
            double doubleValue = number.doubleValue();
            if (z) {
                rv2.m8923(doubleValue);
            }
            jsonWriter.value(doubleValue);
            return;
        }
        jsonWriter.nullValue();
    }
}
