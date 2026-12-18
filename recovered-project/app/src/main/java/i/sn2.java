package i;

import org.jsoup.nodes.Attributes;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sn2 extends rn2 {

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public boolean f13553;

    public final String toString() {
        String str;
        String str2;
        StringBuilder m10436;
        String m8849;
        if (this.f13553) {
            str = "<!";
            str2 = ">";
        } else {
            str = "<?";
            str2 = "?>";
        }
        Attributes attributes = this.f12974;
        if (attributes == null || attributes.size() <= 0) {
            m10436 = zw1.m10436(str);
            m8849 = m8849();
        } else {
            m10436 = zw1.m10436(str);
            m10436.append(m8849());
            m10436.append(" ");
            m8849 = this.f12974.toString();
        }
        m10436.append(m8849);
        m10436.append(str2);
        return m10436.toString();
    }

    @Override // i.rn2, i.u0
    /* renamed from: ۦۗۢ, reason: contains not printable characters and merged with bridge method [inline-methods] */
    public final void mo6777() {
        super.mo6777();
        this.f13553 = true;
    }

    @Override // i.rn2
    /* renamed from: ۦۗۤ */
    public final /* bridge */ /* synthetic */ rn2 mo6777() {
        mo6777();
        return this;
    }
}
