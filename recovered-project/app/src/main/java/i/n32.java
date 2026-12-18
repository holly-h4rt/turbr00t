package i;

import android.util.SparseArray;
import java.util.Iterator;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class n32 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f9978;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public SparseArray f9979;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public Set f9980;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final m32 m7458(int i2) {
        SparseArray sparseArray = this.f9979;
        m32 m32Var = (m32) sparseArray.get(i2);
        if (m32Var != null) {
            return m32Var;
        }
        m32 m32Var2 = new m32();
        sparseArray.put(i2, m32Var2);
        return m32Var2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7459() {
        SparseArray sparseArray = this.f9979;
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            m32 m32Var = (m32) sparseArray.valueAt(i2);
            Iterator it = m32Var.f9342.iterator();
            while (it.hasNext()) {
                qk0.m8559(((androidx.recyclerview.widget.y) it.next()).itemView);
            }
            m32Var.f9342.clear();
        }
    }
}
