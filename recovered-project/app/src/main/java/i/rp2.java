package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum rp2 extends mq2 {
    public rp2() {
        super("DoctypeName", 53);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        if (characterReader.m11123()) {
            un2Var.f14760.f10322.m5370(characterReader.m11116());
            return;
        }
        char consume = characterReader.consume();
        if (consume == 0) {
            un2Var.m9503(this);
            un2Var.f14760.f10322.m5367((char) 65533);
            return;
        }
        if (consume != ' ') {
            fo2 fo2Var = mq2.f9753;
            if (consume != '>') {
                if (consume == 65535) {
                    un2Var.m9502(this);
                    un2Var.f14760.f10323 = true;
                } else if (consume != '\t' && consume != '\n' && consume != '\f' && consume != '\r') {
                    un2Var.f14760.f10322.m5367(consume);
                    return;
                }
            }
            un2Var.m9507();
            un2Var.m9501(fo2Var);
            return;
        }
        un2Var.m9501(mq2.f9803);
    }
}
