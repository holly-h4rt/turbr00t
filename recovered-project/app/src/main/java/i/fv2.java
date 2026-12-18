package i;

import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.util.BitSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class fv2 extends ku2 {
    @Override // i.ku2
    /* renamed from: ۦۖۨ */
    public final Object mo3551(JsonReader jsonReader) {
        BitSet bitSet = new BitSet();
        jsonReader.beginArray();
        JsonToken peek = jsonReader.peek();
        int i2 = 0;
        while (peek != JsonToken.END_ARRAY) {
            int i3 = iv2.f7443[peek.ordinal()];
            boolean z = true;
            if (i3 == 1 || i3 == 2) {
                int nextInt = jsonReader.nextInt();
                if (nextInt == 0) {
                    z = false;
                } else if (nextInt != 1) {
                    StringBuilder m10439 = zw1.m10439(nextInt, "Invalid bitset value ", ", expected 0 or 1; at path ");
                    m10439.append(jsonReader.getPreviousPath());
                    throw new RuntimeException(m10439.toString());
                }
            } else {
                if (i3 != 3) {
                    StringBuilder sb = new StringBuilder("Invalid bitset value type: ");
                    sb.append(peek);
                    String path = jsonReader.getPath();
                    sb.append("; at path ");
                    sb.append(path);
                    throw new RuntimeException(sb.toString());
                }
                z = jsonReader.nextBoolean();
            }
            if (z) {
                bitSet.set(i2);
            }
            i2++;
            peek = jsonReader.peek();
        }
        jsonReader.endArray();
        return bitSet;
    }

    @Override // i.ku2
    /* renamed from: ۦۖ۬ */
    public final void mo3552(JsonWriter jsonWriter, Object obj) {
        BitSet bitSet = (BitSet) obj;
        jsonWriter.beginArray();
        int length = bitSet.length();
        for (int i2 = 0; i2 < length; i2++) {
            jsonWriter.value(bitSet.get(i2) ? 1L : 0L);
        }
        jsonWriter.endArray();
    }
}
