package i;

import android.graphics.Path;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s92 implements j82 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public float f13403;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Path f13404 = new Path();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public float f13405;

    public s92(gg0 gg0Var) {
        if (gg0Var != null) {
            gg0Var.m5546(this);
        }
    }

    @Override // i.j82
    public final void close() {
        this.f13404.close();
    }

    @Override // i.j82
    /* renamed from: ۦۖ۠ */
    public final void mo5553(float f, float f2) {
        this.f13404.lineTo(f, f2);
        this.f13403 = f;
        this.f13405 = f2;
    }

    @Override // i.j82
    /* renamed from: ۦۖۢ */
    public final void mo5555(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5) {
        y92.m10060(this.f13403, this.f13405, f, f2, f3, z, z2, f4, f5, this);
        this.f13403 = f4;
        this.f13405 = f5;
    }

    @Override // i.j82
    /* renamed from: ۦۖۨ */
    public final void mo5560(float f, float f2) {
        this.f13404.moveTo(f, f2);
        this.f13403 = f;
        this.f13405 = f2;
    }

    @Override // i.j82
    /* renamed from: ۦۖ۫ */
    public final void mo5561(float f, float f2, float f3, float f4) {
        this.f13404.quadTo(f, f2, f3, f4);
        this.f13403 = f3;
        this.f13405 = f4;
    }

    @Override // i.j82
    /* renamed from: ۦۖ۬ */
    public final void mo5562(float f, float f2, float f3, float f4, float f5, float f6) {
        this.f13404.cubicTo(f, f2, f3, f4, f5, f6);
        this.f13403 = f5;
        this.f13405 = f6;
    }
}
