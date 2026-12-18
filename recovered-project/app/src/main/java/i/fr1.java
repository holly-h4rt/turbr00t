package i;

import com.google.gson.stream.JsonToken;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class fr1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ int[] f5720;

    static {
        int[] iArr = new int[JsonToken.values().length];
        f5720 = iArr;
        try {
            iArr[JsonToken.BEGIN_ARRAY.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f5720[JsonToken.BEGIN_OBJECT.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f5720[JsonToken.STRING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f5720[JsonToken.NUMBER.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f5720[JsonToken.BOOLEAN.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f5720[JsonToken.NULL.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
    }
}
