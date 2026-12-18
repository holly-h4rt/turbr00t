package i;

import android.window.BackEvent;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fc {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final int f5491;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final float f5492;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final float f5493;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final float f5494;

    public fc(BackEvent backEvent) {
        backEvent.getClass();
        j7 j7Var = j7.f7619;
        float m6197 = j7Var.m6197(backEvent);
        float m6196 = j7Var.m6196(backEvent);
        float m6198 = j7Var.m6198(backEvent);
        int m6200 = j7Var.m6200(backEvent);
        this.f5493 = m6197;
        this.f5492 = m6196;
        this.f5494 = m6198;
        this.f5491 = m6200;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BackEventCompat{touchX=");
        sb.append(this.f5493);
        sb.append(", touchY=");
        sb.append(this.f5492);
        sb.append(", progress=");
        sb.append(this.f5494);
        sb.append(", swipeEdge=");
        return f30.m5297(sb, this.f5491, '}');
    }
}
