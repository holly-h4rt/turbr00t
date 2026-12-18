package i;

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kb3 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public jb3 f8329;

    public kb3(int i2, Interpolator interpolator, long j) {
        this.f8329 = Build.VERSION.SDK_INT >= 30 ? new ib3(gb3.m5519(i2, interpolator, j)) : new jb3(i2, interpolator, j);
    }
}
