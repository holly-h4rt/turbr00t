package i;

import org.xml.sax.SAXException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class j92 extends t82 {
    @Override // i.t82, i.u82
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void mo6206(y82 y82Var) {
        if (y82Var instanceof i92) {
            this.f13872.add(y82Var);
            return;
        }
        throw new SAXException("Text content elements cannot contain " + y82Var + " elements.");
    }
}
