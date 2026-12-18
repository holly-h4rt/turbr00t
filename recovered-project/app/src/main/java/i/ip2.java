package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum ip2 extends mq2 {
    public ip2() {
        super("CommentStart", 45);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        char consume = characterReader.consume();
        kp2 kp2Var = mq2.f9806;
        if (consume != 0) {
            if (consume == '-') {
                un2Var.m9501(mq2.f9805);
                return;
            }
            fo2 fo2Var = mq2.f9753;
            if (consume == '>') {
                un2Var.m9503(this);
            } else if (consume != 65535) {
                characterReader.m11125();
            } else {
                un2Var.m9502(this);
            }
            un2Var.m9510();
            un2Var.m9501(fo2Var);
            return;
        }
        un2Var.m9503(this);
        un2Var.f14761.m7304((char) 65533);
        un2Var.m9501(kp2Var);
    }
}
