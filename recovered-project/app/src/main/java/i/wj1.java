package i;

import android.media.session.MediaSessionManager;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class wj1 implements uj1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final MediaSessionManager.RemoteUserInfo f15797;

    public wj1(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
        this.f15797 = remoteUserInfo;
    }

    public wj1(String str, int i2, int i3) {
        this.f15797 = vj1.m9704(i2, i3, str);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wj1) {
            return this.f15797.equals(((wj1) obj).f15797);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f15797);
    }
}
