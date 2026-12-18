package androidx.media;

import android.media.AudioAttributes;
import i.y43;
import i.z43;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(y43 y43Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.f1208 = (AudioAttributes) y43Var.m10040(audioAttributesImplApi21.f1208, 1);
        audioAttributesImplApi21.f1207 = y43Var.m10036(audioAttributesImplApi21.f1207, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, y43 y43Var) {
        y43Var.getClass();
        AudioAttributes audioAttributes = audioAttributesImplApi21.f1208;
        y43Var.mo10038(1);
        ((z43) y43Var).f17142.writeParcelable(audioAttributes, 0);
        y43Var.m10039(audioAttributesImplApi21.f1207, 2);
    }
}
