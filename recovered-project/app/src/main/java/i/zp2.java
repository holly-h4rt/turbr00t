package i;

import org.jsoup.nodes.Document;
import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum zp2 extends mq2 {
    public zp2() {
        super("BetweenDoctypePublicAndSystemIdentifiers", 60);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        char consume = characterReader.consume();
        if (consume == '\t' || consume == '\n' || consume == '\f' || consume == '\r' || consume == ' ') {
            return;
        }
        if (consume == '\"') {
            un2Var.m9503(this);
            mq2Var = mq2.f9817;
        } else {
            if (consume != '\'') {
                fo2 fo2Var = mq2.f9753;
                if (consume != '>') {
                    fq2 fq2Var = mq2.f9816;
                    if (consume == '[') {
                        Document.OutputSettings.Syntax syntax = un2Var.f14772;
                        nn2 nn2Var = un2Var.f14760;
                        if (syntax == Document.OutputSettings.Syntax.xml) {
                            nn2Var.f10325 = true;
                            mq2Var = mq2.f9820;
                        } else {
                            un2Var.m9503(this);
                            nn2Var.f10323 = true;
                        }
                    } else if (consume != 65535) {
                        un2Var.m9503(this);
                        un2Var.f14760.f10323 = true;
                    } else {
                        un2Var.m9502(this);
                        un2Var.f14760.f10323 = true;
                    }
                    un2Var.m9501(fq2Var);
                    return;
                }
                un2Var.m9507();
                un2Var.m9501(fo2Var);
                return;
            }
            un2Var.m9503(this);
            mq2Var = mq2.f9818;
        }
        un2Var.m9501(mq2Var);
    }
}
