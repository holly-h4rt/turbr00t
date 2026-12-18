package androidx.media;

import i.y43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(y43 y43Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.f1211 = y43Var.m10036(audioAttributesImplBase.f1211, 1);
        audioAttributesImplBase.f1210 = y43Var.m10036(audioAttributesImplBase.f1210, 2);
        audioAttributesImplBase.f1212 = y43Var.m10036(audioAttributesImplBase.f1212, 3);
        audioAttributesImplBase.f1209 = y43Var.m10036(audioAttributesImplBase.f1209, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, y43 y43Var) {
        y43Var.getClass();
        y43Var.m10039(audioAttributesImplBase.f1211, 1);
        y43Var.m10039(audioAttributesImplBase.f1210, 2);
        y43Var.m10039(audioAttributesImplBase.f1212, 3);
        y43Var.m10039(audioAttributesImplBase.f1209, 4);
    }
}
