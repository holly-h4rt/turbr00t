package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum ep2 extends mq2 {
    public ep2() {
        super("SelfClosingStartTag", 41);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        char consume = characterReader.consume();
        fo2 fo2Var = mq2.f9753;
        if (consume == '>') {
            un2Var.f14762.f12973 = true;
            un2Var.m9508();
        } else {
            if (consume != 65535) {
                characterReader.m11125();
                un2Var.m9503(this);
                un2Var.m9501(mq2.f9789);
                return;
            }
            un2Var.m9502(this);
        }
        un2Var.m9501(fo2Var);
    }
}
