package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum io2 extends mq2 {
    public io2() {
        super("ScriptDataEscaped", 21);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        if (characterReader.isEmpty()) {
            un2Var.m9502(this);
            un2Var.m9501(mq2.f9753);
            return;
        }
        char current = characterReader.current();
        if (current == 0) {
            un2Var.m9503(this);
            characterReader.advance();
            un2Var.m9504((char) 65533);
            return;
        }
        if (current == '-') {
            un2Var.m9504('-');
            mq2Var = mq2.f9765;
        } else {
            if (current != '<') {
                un2Var.m9509(characterReader.m11115('-', '<', (char) 0));
                return;
            }
            mq2Var = mq2.f9759;
        }
        un2Var.m9512(mq2Var);
    }
}
