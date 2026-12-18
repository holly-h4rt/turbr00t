package i;

import org.jsoup.nodes.Attributes;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qn2 extends rn2 {
    public qn2(rt2 rt2Var) {
        super(Token$TokenType.StartTag, rt2Var);
    }

    public final String toString() {
        StringBuilder sb;
        String m8849;
        String str = this.f12973 ? "/>" : ">";
        Attributes attributes = this.f12974;
        if (attributes == null || attributes.size() <= 0) {
            sb = new StringBuilder("<");
            m8849 = m8849();
        } else {
            sb = new StringBuilder("<");
            sb.append(m8849());
            sb.append(" ");
            m8849 = this.f12974.toString();
        }
        sb.append(m8849);
        sb.append(str);
        return sb.toString();
    }

    @Override // i.rn2, i.u0
    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final rn2 mo6777() {
        super.mo6777();
        this.f12974 = null;
        return this;
    }
}
