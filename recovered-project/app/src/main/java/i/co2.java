package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum co2 extends mq2 {
    public co2() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        char consume = characterReader.consume();
        if (consume == '!') {
            un2Var.m9509("<!");
            mq2Var = mq2.f9760;
        } else if (consume != '/') {
            un2Var.m9504('<');
            if (consume != 65535) {
                characterReader.m11125();
                mq2Var = mq2.f9751;
            } else {
                un2Var.m9502(this);
                mq2Var = mq2.f9753;
            }
        } else {
            mq2Var = mq2.f9762;
        }
        un2Var.m9501(mq2Var);
    }
}
