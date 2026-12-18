package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum vp2 extends mq2 {
    public vp2() {
        super("DoctypePublicIdentifier_doubleQuoted", 57);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        char consume = characterReader.consume();
        if (consume == 0) {
            un2Var.m9503(this);
            un2Var.f14760.f10320.m5367((char) 65533);
            return;
        }
        if (consume == '\"') {
            un2Var.m9501(mq2.f9797);
            return;
        }
        fo2 fo2Var = mq2.f9753;
        if (consume == '>') {
            un2Var.m9503(this);
        } else {
            if (consume != 65535) {
                un2Var.f14760.f10320.m5367(consume);
                return;
            }
            un2Var.m9502(this);
        }
        un2Var.f14760.f10323 = true;
        un2Var.m9507();
        un2Var.m9501(fo2Var);
    }
}
