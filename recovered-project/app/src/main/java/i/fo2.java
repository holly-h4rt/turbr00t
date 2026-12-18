package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum fo2 extends mq2 {
    public fo2() {
        super("Data", 0);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        char current = characterReader.current();
        if (current == 0) {
            un2Var.m9503(this);
            un2Var.m9504(characterReader.consume());
            return;
        }
        if (current == '&') {
            mq2Var = mq2.f9754;
        } else {
            if (current != '<') {
                if (current != 65535) {
                    un2Var.m9509(characterReader.m11115('&', '<', (char) 0));
                    return;
                } else {
                    un2Var.m9505(new on2());
                    return;
                }
            }
            mq2Var = mq2.f9773;
        }
        un2Var.m9512(mq2Var);
    }
}
