package i;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ws implements kx, Serializable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final kx f15890;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ix f15891;

    public ws(ix ixVar, kx kxVar) {
        kxVar.getClass();
        ixVar.getClass();
        this.f15890 = kxVar;
        this.f15891 = ixVar;
    }

    private final void readObject(ObjectInputStream objectInputStream) {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.Object, i.x32] */
    private final Object writeReplace() {
        int m9835 = m9835();
        final kx[] kxVarArr = new kx[m9835];
        final ?? obj = new Object();
        mo6005(zw2.f17509, new oq0() { // from class: i.ts
            @Override // i.oq0
            public final Object invoke(Object obj2, Object obj3) {
                ix ixVar = (ix) obj3;
                ((zw2) obj2).getClass();
                ixVar.getClass();
                x32 x32Var = obj;
                int i2 = x32Var.f16055;
                x32Var.f16055 = i2 + 1;
                kxVarArr[i2] = ixVar;
                return zw2.f17509;
            }
        });
        if (obj.f16055 == m9835) {
            return new vs(kxVarArr);
        }
        jk.m6318("Check failed.");
        return null;
    }

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (!(obj instanceof ws)) {
                return false;
            }
            ws wsVar = (ws) obj;
            if (wsVar.m9835() != m9835()) {
                return false;
            }
            while (true) {
                ix ixVar = this.f15891;
                if (!y21.m9980(wsVar.mo5993(ixVar.getKey()), ixVar)) {
                    z = false;
                    break;
                }
                kx kxVar = this.f15890;
                if (!(kxVar instanceof ws)) {
                    kxVar.getClass();
                    ix ixVar2 = (ix) kxVar;
                    z = y21.m9980(wsVar.mo5993(ixVar2.getKey()), ixVar2);
                    break;
                }
                this = (ws) kxVar;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.f15891.hashCode() + this.f15890.hashCode();
    }

    public final String toString() {
        return zw1.m10446(new StringBuilder("["), (String) mo6005("", new us(0)), ']');
    }

    @Override // i.kx
    /* renamed from: ۦۖۖ */
    public final kx mo5989(kx kxVar) {
        kxVar.getClass();
        return kxVar != vf0.f15229 ? (kx) kxVar.mo6005(this, new us(1)) : this;
    }

    @Override // i.kx
    /* renamed from: ۦۖ۟ */
    public final ix mo5993(jx jxVar) {
        jxVar.getClass();
        while (true) {
            ix mo5993 = this.f15891.mo5993(jxVar);
            if (mo5993 != null) {
                return mo5993;
            }
            kx kxVar = this.f15890;
            if (!(kxVar instanceof ws)) {
                return kxVar.mo5993(jxVar);
            }
            this = (ws) kxVar;
        }
    }

    @Override // i.kx
    /* renamed from: ۦۖ۠ */
    public final kx mo5994(jx jxVar) {
        jxVar.getClass();
        ix ixVar = this.f15891;
        ix mo5993 = ixVar.mo5993(jxVar);
        kx kxVar = this.f15890;
        if (mo5993 != null) {
            return kxVar;
        }
        kx mo5994 = kxVar.mo5994(jxVar);
        return mo5994 != kxVar ? mo5994 == vf0.f15229 ? ixVar : new ws(ixVar, mo5994) : this;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m9835() {
        int i2 = 2;
        while (true) {
            kx kxVar = this.f15890;
            this = kxVar instanceof ws ? (ws) kxVar : null;
            if (this == null) {
                return i2;
            }
            i2++;
        }
    }

    @Override // i.kx
    /* renamed from: ۦۗۦ */
    public final Object mo6005(Object obj, oq0 oq0Var) {
        return oq0Var.invoke(this.f15890.mo6005(obj, oq0Var), this.f15891);
    }
}
