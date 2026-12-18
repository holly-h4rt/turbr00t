package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum pp2 extends mq2 {
    public pp2() {
        super("Doctype", 51);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        char consume = characterReader.consume();
        qp2 qp2Var = mq2.f9799;
        if (consume != '\t' && consume != '\n' && consume != '\f' && consume != '\r' && consume != ' ') {
            if (consume != '>') {
                if (consume != 65535) {
                    un2Var.m9503(this);
                } else {
                    un2Var.m9502(this);
                }
            }
            un2Var.m9503(this);
            nn2 nn2Var = un2Var.f14760;
            nn2Var.mo6777();
            nn2Var.f10323 = true;
            un2Var.m9507();
            un2Var.m9501(mq2.f9753);
            return;
        }
        un2Var.m9501(qp2Var);
    }
}
