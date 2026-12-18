package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum so2 extends mq2 {
    public so2() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        char consume = characterReader.consume();
        po2 po2Var = mq2.f9786;
        if (consume != 0) {
            if (consume == '-') {
                un2Var.m9504(consume);
                return;
            }
            if (consume == '<') {
                un2Var.m9504(consume);
                mq2Var = mq2.f9790;
            } else if (consume == '>') {
                un2Var.m9504(consume);
                mq2Var = mq2.f9751;
            } else if (consume != 65535) {
                un2Var.m9504(consume);
            } else {
                un2Var.m9502(this);
                mq2Var = mq2.f9753;
            }
            un2Var.m9501(mq2Var);
            return;
        }
        un2Var.m9503(this);
        un2Var.m9504((char) 65533);
        un2Var.m9501(po2Var);
    }
}
