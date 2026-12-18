package i;

import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ph0 implements lu2, Cloneable {

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final ph0 f11695 = new ph0();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f11696;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final List f11697;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final List f11698;

    public ph0() {
        List list = Collections.EMPTY_LIST;
        this.f11697 = list;
        this.f11698 = list;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final ph0 clone() {
        try {
            return (ph0) super.clone();
        } catch (CloneNotSupportedException e) {
            jk.m6315(e);
            return null;
        }
    }

    @Override // i.lu2
    /* renamed from: ۦۖ۫ */
    public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
        Class rawType = yv2Var.getRawType();
        boolean m8213 = m8213(rawType, true);
        boolean m82132 = m8213(rawType, false);
        if (m8213 || m82132) {
            return new oh0(this, m82132, m8213, y92Var, yv2Var);
        }
        return null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m8213(Class cls, boolean z) {
        if (!z && !Enum.class.isAssignableFrom(cls)) {
            ji jiVar = e42.f4843;
            if (!Modifier.isStatic(cls.getModifiers()) && (cls.isAnonymousClass() || cls.isLocalClass())) {
                return true;
            }
        }
        Iterator it = (z ? this.f11697 : this.f11698).iterator();
        if (it.hasNext()) {
            it.next().getClass();
            mw.m7332();
        }
        return false;
    }
}
