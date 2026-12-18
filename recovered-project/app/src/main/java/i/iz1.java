package i;

import java.lang.reflect.InvocationTargetException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class iz1 extends jz1 {

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public int f7469;

    @Override // i.jz1
    public final Object clone() {
        iz1 iz1Var = (iz1) super.clone();
        return iz1Var;
    }

    @Override // i.jz1
    /* renamed from: ۦۖۡ */
    public final void mo5959(Object obj) {
        Object[] objArr = this.f8066;
        zy1 zy1Var = this.f8062;
        if (zy1Var != null) {
            zy1Var.mo3559(obj, Integer.valueOf(this.f7469));
            return;
        }
        if (this.f8064 != null) {
            try {
                objArr[0] = Integer.valueOf(this.f7469);
                this.f8064.invoke(obj, objArr);
            } catch (IllegalAccessException | InvocationTargetException e) {
                e.toString();
            }
        }
    }

    @Override // i.jz1
    /* renamed from: ۦۖۧ */
    public final void mo5961(Class cls) {
        if (this.f8062 == null) {
            super.mo5961(cls);
        }
    }

    @Override // i.jz1
    /* renamed from: ۦۖۨ */
    public final jz1 clone() {
        iz1 iz1Var = (iz1) super.clone();
        return iz1Var;
    }

    @Override // i.jz1
    /* renamed from: ۦۖ۫ */
    public final void mo5963(float f) {
        throw null;
    }

    @Override // i.jz1
    /* renamed from: ۦۖ۬ */
    public final Object mo5964() {
        return Integer.valueOf(this.f7469);
    }
}
