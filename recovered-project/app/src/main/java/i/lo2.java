package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum lo2 extends mq2 {
    public lo2() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        if (characterReader.m11123()) {
            un2Var.f14771.m5363();
            un2Var.f14771.m5367(characterReader.current());
            un2Var.m9504('<');
            un2Var.m9504(characterReader.current());
            mq2Var = mq2.f9791;
        } else {
            if (!characterReader.m11119('/')) {
                un2Var.m9504('<');
                un2Var.m9501(mq2.f9764);
                return;
            }
            mq2Var = mq2.f9757;
        }
        un2Var.m9512(mq2Var);
    }
}
