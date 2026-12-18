package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum qp2 extends mq2 {
    public qp2() {
        super("BeforeDoctypeName", 52);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        fd1 fd1Var;
        boolean m11123 = characterReader.m11123();
        rp2 rp2Var = mq2.f9802;
        if (m11123) {
            un2Var.f14760.mo6777();
        } else {
            char consume = characterReader.consume();
            if (consume == 0) {
                un2Var.m9503(this);
                nn2 nn2Var = un2Var.f14760;
                nn2Var.mo6777();
                fd1Var = nn2Var.f10322;
                consume = 65533;
            } else {
                if (consume == ' ') {
                    return;
                }
                if (consume == 65535) {
                    un2Var.m9502(this);
                    nn2 nn2Var2 = un2Var.f14760;
                    nn2Var2.mo6777();
                    nn2Var2.f10323 = true;
                    un2Var.m9507();
                    un2Var.m9501(mq2.f9753);
                    return;
                }
                if (consume == '\t' || consume == '\n' || consume == '\f' || consume == '\r') {
                    return;
                }
                un2Var.f14760.mo6777();
                fd1Var = un2Var.f14760.f10322;
            }
            fd1Var.m5367(consume);
        }
        un2Var.m9501(rp2Var);
    }
}
