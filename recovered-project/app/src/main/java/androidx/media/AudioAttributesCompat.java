package androidx.media;

import android.util.SparseIntArray;
import i.a53;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AudioAttributesCompat implements a53 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final /* synthetic */ int f1205 = 0;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public AudioAttributesImpl f1206;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(5, 1);
        sparseIntArray.put(6, 2);
        sparseIntArray.put(7, 2);
        sparseIntArray.put(8, 1);
        sparseIntArray.put(9, 1);
        sparseIntArray.put(10, 1);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof AudioAttributesCompat)) {
            return false;
        }
        AudioAttributesImpl audioAttributesImpl = this.f1206;
        AudioAttributesImpl audioAttributesImpl2 = ((AudioAttributesCompat) obj).f1206;
        return audioAttributesImpl == null ? audioAttributesImpl2 == null : audioAttributesImpl.equals(audioAttributesImpl2);
    }

    public final int hashCode() {
        return this.f1206.hashCode();
    }

    public final String toString() {
        return this.f1206.toString();
    }
}
