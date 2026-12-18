package i;

import java.util.Collections;
import java.util.List;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class w91 extends y21 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final KClass f15639;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Object f15640;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final y21 f15641;

    public w91(KClass kClass, Object obj, y21 y21Var) {
        obj.getClass();
        y21Var.getClass();
        this.f15639 = kClass;
        this.f15640 = obj;
        this.f15641 = y21Var;
    }

    public final String toString() {
        List m6854;
        List m5121 = ed2.m5121(ed2.m5114(this, new lx(2)));
        if (m5121.size() <= 1) {
            m6854 = lr.m6836(m5121);
        } else {
            m6854 = lr.m6854(m5121);
            Collections.reverse(m6854);
        }
        return lr.m6817(m6854, null, "{", "}", new lx(3), 25);
    }

    @Override // i.y21
    /* renamed from: ۦۗۚ */
    public final Object mo3785(KClass kClass) {
        return kClass.equals(this.f15639) ? gi.m5602(kClass).cast(this.f15640) : this.f15641.mo3785(kClass);
    }

    @Override // i.y21
    /* renamed from: ۦۘۧ */
    public final y21 mo3786(KClass kClass, Object obj) {
        KClass kClass2 = this.f15639;
        boolean equals = kClass.equals(kClass2);
        y21 y21Var = this.f15641;
        if (!equals) {
            y21 mo3786 = y21Var.mo3786(kClass, null);
            if (mo3786 != y21Var) {
                this = new w91(kClass2, this.f15640, mo3786);
            }
            y21Var = this;
        }
        return obj != null ? new w91(kClass, obj, y21Var) : y21Var;
    }
}
