package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum lp2 extends mq2 {
    public lp2() {
        super("CommentEndDash", 48);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mn2 mn2Var;
        mq2 mq2Var;
        char consume = characterReader.consume();
        kp2 kp2Var = mq2.f9806;
        if (consume != 0) {
            if (consume == '-') {
                mq2Var = mq2.f9807;
            } else if (consume != 65535) {
                mn2Var = un2Var.f14761;
                mn2Var.f9719.m5367('-');
            } else {
                un2Var.m9502(this);
                un2Var.m9510();
                mq2Var = mq2.f9753;
            }
            un2Var.m9501(mq2Var);
            return;
        }
        un2Var.m9503(this);
        mn2Var = un2Var.f14761;
        mn2Var.f9719.m5367('-');
        consume = 65533;
        mn2Var.m7304(consume);
        un2Var.m9501(kp2Var);
    }
}
