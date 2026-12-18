package i;

import org.jsoup.nodes.Document;
import org.jsoup.parser.CharacterReader;
import org.jsoup.parser.Parser;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum gp2 extends mq2 {
    public gp2() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        if (characterReader.m11122("--")) {
            un2Var.f14761.mo6777();
            mq2Var = mq2.f9810;
        } else if (characterReader.m11121("DOCTYPE")) {
            mq2Var = mq2.f9798;
        } else {
            boolean m11122 = characterReader.m11122("[CDATA[");
            fp2 fp2Var = mq2.f9775;
            if (m11122) {
                rt2 rt2Var = un2Var.f14775;
                mn2 mn2Var = un2Var.f14761;
                if (un2Var.f14772 != Document.OutputSettings.Syntax.xml && (!rt2Var.m8911() || Parser.NamespaceHtml.equals(rt2Var.m8910().tag().namespace()))) {
                    un2Var.m9503(this);
                    mn2Var.mo6777();
                    mn2Var.f9719.m5370("[CDATA[");
                    un2Var.m9501(fp2Var);
                    return;
                }
                un2Var.f14771.m5363();
                mq2Var = mq2.f9819;
            } else if (un2Var.f14772 != Document.OutputSettings.Syntax.xml || !characterReader.m11123()) {
                un2Var.m9503(this);
                un2Var.f14761.mo6777();
                un2Var.m9501(fp2Var);
                return;
            } else {
                sn2 sn2Var = un2Var.f14765;
                sn2Var.mo6777();
                sn2Var.f13553 = true;
                un2Var.f14762 = sn2Var;
                mq2Var = mq2.f9768;
            }
        }
        un2Var.m9501(mq2Var);
    }
}
