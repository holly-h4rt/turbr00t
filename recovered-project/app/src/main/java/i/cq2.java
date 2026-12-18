package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum cq2 extends mq2 {
    public cq2() {
        super("DoctypeSystemIdentifier_doubleQuoted", 63);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        char consume = characterReader.consume();
        if (consume == 0) {
            un2Var.m9503(this);
            un2Var.f14760.f10321.m5367((char) 65533);
            return;
        }
        if (consume == '\"') {
            un2Var.m9501(mq2.f9815);
            return;
        }
        fo2 fo2Var = mq2.f9753;
        if (consume == '>') {
            un2Var.m9503(this);
        } else {
            if (consume != 65535) {
                un2Var.f14760.f10321.m5367(consume);
                return;
            }
            un2Var.m9502(this);
        }
        un2Var.f14760.f10323 = true;
        un2Var.m9507();
        un2Var.m9501(fo2Var);
    }
}
