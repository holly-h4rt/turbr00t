package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum dp2 extends mq2 {
    public dp2() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        char consume = characterReader.consume();
        vo2 vo2Var = mq2.f9789;
        if (consume != '\t' && consume != '\n' && consume != '\f' && consume != '\r' && consume != ' ') {
            if (consume == '/') {
                un2Var.m9501(mq2.f9778);
                return;
            }
            fo2 fo2Var = mq2.f9753;
            if (consume == 65535) {
                un2Var.m9502(this);
            } else if (consume == '>') {
                un2Var.m9508();
            } else {
                if (consume == '?' && (un2Var.f14762 instanceof sn2)) {
                    return;
                }
                characterReader.m11125();
                un2Var.m9503(this);
            }
            un2Var.m9501(fo2Var);
            return;
        }
        un2Var.m9501(vo2Var);
    }
}
