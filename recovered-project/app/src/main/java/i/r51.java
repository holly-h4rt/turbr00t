package i;

import com.google.gson.stream.JsonToken;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class r51 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ int[] f12754;

    static {
        int[] iArr = new int[JsonToken.values().length];
        f12754 = iArr;
        try {
            iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f12754[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f12754[JsonToken.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f12754[JsonToken.NUMBER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f12754[JsonToken.BOOLEAN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f12754[JsonToken.NULL.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
