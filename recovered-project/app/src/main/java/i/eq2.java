package i;

import org.jsoup.nodes.Document;
import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum eq2 extends mq2 {
    public eq2() {
        super("AfterDoctypeSystemIdentifier", 65);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        char consume = characterReader.consume();
        if (consume == '\t' || consume == '\n' || consume == '\f' || consume == '\r' || consume == ' ') {
            return;
        }
        fo2 fo2Var = mq2.f9753;
        if (consume != '>') {
            fq2 fq2Var = mq2.f9816;
            if (consume != '[') {
                if (consume == 65535) {
                    un2Var.m9502(this);
                    un2Var.f14760.f10323 = true;
                }
            } else if (un2Var.f14772 == Document.OutputSettings.Syntax.xml) {
                un2Var.f14760.f10325 = true;
                un2Var.m9501(mq2.f9820);
                return;
            }
            un2Var.m9503(this);
            un2Var.m9501(fq2Var);
            return;
        }
        un2Var.m9507();
        un2Var.m9501(fo2Var);
    }
}
