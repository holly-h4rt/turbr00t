package i;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class m51 extends q51 implements Iterable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ArrayList f9405 = new ArrayList();

    public final boolean equals(Object obj) {
        return obj == this || ((obj instanceof m51) && ((m51) obj).f9405.equals(this.f9405));
    }

    public final int hashCode() {
        return this.f9405.hashCode();
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return this.f9405.iterator();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m7160(String str) {
        this.f9405.add(str == null ? a61.f2558 : new g61(str));
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final q51 m7161(int i2) {
        return (q51) this.f9405.get(i2);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void m7162(q51 q51Var) {
        this.f9405.add(q51Var);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final q51 m7163() {
        ArrayList arrayList = this.f9405;
        int size = arrayList.size();
        if (size == 1) {
            return (q51) arrayList.get(0);
        }
        jk.m6318(f30.m5276(size, "Array must have size 1, but has size "));
        return null;
    }

    @Override // i.q51
    /* renamed from: ۦۖ۫ */
    public final int mo5486() {
        return m7163().mo5486();
    }

    @Override // i.q51
    /* renamed from: ۦۖ۬ */
    public final String mo5487() {
        return m7163().mo5487();
    }
}
