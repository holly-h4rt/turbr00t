package i;

import java.lang.reflect.InvocationTargetException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hz1 extends jz1 {

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public float f6937;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public ax1 f6938;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public hl0 f6939;

    @Override // i.jz1
    public final Object clone() {
        hz1 hz1Var = (hz1) super.clone();
        hz1Var.f6939 = (hl0) hz1Var.f8059;
        return hz1Var;
    }

    @Override // i.jz1
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void mo5959(Object obj) {
        Object[] objArr = this.f8066;
        ax1 ax1Var = this.f6938;
        if (ax1Var != null) {
            ax1Var.m3561(obj, this.f6937);
            return;
        }
        zy1 zy1Var = this.f8062;
        if (zy1Var != null) {
            zy1Var.mo3559(obj, Float.valueOf(this.f6937));
            return;
        }
        if (this.f8064 != null) {
            try {
                objArr[0] = Float.valueOf(this.f6937);
                this.f8064.invoke(obj, objArr);
            } catch (IllegalAccessException | InvocationTargetException e) {
                e.toString();
            }
        }
    }

    @Override // i.jz1
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void mo5960(float... fArr) {
        super.mo5960(fArr);
        this.f6939 = (hl0) this.f8059;
    }

    @Override // i.jz1
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void mo5961(Class cls) {
        if (this.f8062 == null) {
            super.mo5961(cls);
        }
    }

    @Override // i.jz1
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final jz1 clone() {
        hz1 hz1Var = (hz1) super.clone();
        hz1Var.f6939 = (hl0) hz1Var.f8059;
        return hz1Var;
    }

    @Override // i.jz1
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo5963(float f) {
        this.f6937 = this.f6939.m5854(f);
    }

    @Override // i.jz1
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object mo5964() {
        return Float.valueOf(this.f6937);
    }
}
