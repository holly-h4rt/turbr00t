package androidx.media;

import i.a53;
import i.y43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(y43 y43Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        a53 a53Var = audioAttributesCompat.f1206;
        if (y43Var.mo10035(1)) {
            a53Var = y43Var.m10041();
        }
        audioAttributesCompat.f1206 = (AudioAttributesImpl) a53Var;
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, y43 y43Var) {
        y43Var.getClass();
        AudioAttributesImpl audioAttributesImpl = audioAttributesCompat.f1206;
        y43Var.mo10038(1);
        y43Var.m10034(audioAttributesImpl);
    }
}
