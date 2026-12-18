package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum np2 extends mq2 {
    public np2() {
        super("CommentEnd", 49);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mn2 mn2Var;
        char consume = characterReader.consume();
        kp2 kp2Var = mq2.f9806;
        if (consume != 0) {
            if (consume == '!') {
                un2Var.m9501(mq2.f9808);
                return;
            }
            if (consume == '-') {
                un2Var.f14761.m7304('-');
                return;
            }
            fo2 fo2Var = mq2.f9753;
            if (consume != '>') {
                if (consume != 65535) {
                    mn2Var = un2Var.f14761;
                    mn2Var.f9719.m5370("--");
                } else {
                    un2Var.m9502(this);
                }
            }
            un2Var.m9510();
            un2Var.m9501(fo2Var);
            return;
        }
        un2Var.m9503(this);
        mn2Var = un2Var.f14761;
        mn2Var.f9719.m5370("--");
        consume = 65533;
        mn2Var.m7304(consume);
        un2Var.m9501(kp2Var);
    }
}
