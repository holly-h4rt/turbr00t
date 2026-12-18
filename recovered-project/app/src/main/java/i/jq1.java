package i;

import android.media.AudioAttributes;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class jq1 {
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static AudioAttributes.Builder m6345(AudioAttributes.Builder builder, int i2) {
        return builder.setUsage(i2);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static AudioAttributes.Builder m6346() {
        return new AudioAttributes.Builder();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static AudioAttributes m6347(AudioAttributes.Builder builder) {
        return builder.build();
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static AudioAttributes.Builder m6348(AudioAttributes.Builder builder, int i2) {
        return builder.setContentType(i2);
    }
}
