package androidx.media;

import android.media.AudioAttributes;

/* compiled from: RBMods */
/* loaded from: classes.dex */
class AudioAttributesImplApi21 implements AudioAttributesImpl {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f1207 = -1;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public AudioAttributes f1208;

    public final boolean equals(Object obj) {
        if (obj instanceof AudioAttributesImplApi21) {
            return this.f1208.equals(((AudioAttributesImplApi21) obj).f1208);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1208.hashCode();
    }

    public final String toString() {
        return "AudioAttributesCompat: audioattributes=" + this.f1208;
    }
}
