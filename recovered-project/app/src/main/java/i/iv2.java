package i;

import com.google.gson.stream.JsonToken;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class iv2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final /* synthetic */ int[] f7443;

    static {
        int[] iArr = new int[JsonToken.values().length];
        f7443 = iArr;
        try {
            iArr[JsonToken.NUMBER.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7443[JsonToken.STRING.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7443[JsonToken.BOOLEAN.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
