package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum ko2 extends mq2 {
    public ko2() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        if (!characterReader.isEmpty()) {
            char consume = characterReader.consume();
            io2 io2Var = mq2.f9764;
            if (consume == 0) {
                un2Var.m9503(this);
                un2Var.m9504((char) 65533);
            } else if (consume == '-') {
                un2Var.m9504(consume);
                return;
            } else if (consume != '<') {
                un2Var.m9504(consume);
                if (consume == '>') {
                    mq2Var = mq2.f9751;
                }
            } else {
                mq2Var = mq2.f9759;
            }
            un2Var.m9501(io2Var);
            return;
        }
        un2Var.m9502(this);
        mq2Var = mq2.f9753;
        un2Var.m9501(mq2Var);
    }
}
