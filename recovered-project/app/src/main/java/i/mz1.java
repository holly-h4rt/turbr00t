package i;

import android.view.View;
import android.view.animation.PathInterpolator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class mz1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public nz1 f9940;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public j21 f9941;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final lz1 f9942;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public j21 f9943;

    static {
        new PathInterpolator(0.0f, 0.0f, 0.0f, 1.0f);
        new PathInterpolator(0.6f, 0.0f, 1.0f, 1.0f);
        new PathInterpolator(0.0f, 0.0f, 0.2f, 1.0f);
        new PathInterpolator(0.4f, 0.0f, 1.0f, 1.0f);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.lz1, java.lang.Object] */
    public mz1() {
        ?? obj = new Object();
        obj.f9208 = -1;
        j21 j21Var = j21.f7521;
        obj.f9207 = j21Var;
        obj.f9209 = false;
        obj.f9204 = null;
        obj.f9202 = 0.0f;
        obj.f9203 = 0.0f;
        obj.f9205 = 1.0f;
        this.f9942 = obj;
        this.f9941 = j21Var;
        this.f9943 = j21Var;
        this.f9940 = null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m7455(float f) {
        lz1 lz1Var = this.f9942;
        float f2 = (1.0f - (f * 1.0f)) * lz1Var.f9208;
        if (lz1Var.f9203 != f2) {
            lz1Var.f9203 = f2;
            fd1 fd1Var = lz1Var.f9206;
            if (fd1Var != null) {
                ((View) fd1Var.f5531).setTranslationY(f2);
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7456(float f) {
        float f2 = f * 1.0f;
        lz1 lz1Var = this.f9942;
        if (lz1Var.f9205 != f2) {
            lz1Var.f9205 = f2;
            fd1 fd1Var = lz1Var.f9206;
            if (fd1Var != null) {
                ((View) fd1Var.f5531).setAlpha(f2);
            }
        }
    }
}
