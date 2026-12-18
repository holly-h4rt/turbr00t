package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum fq2 extends mq2 {
    public fq2() {
        super("BogusDoctype", 66);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        char consume = characterReader.consume();
        fo2 fo2Var = mq2.f9753;
        if (consume == '>' || consume == 65535) {
            un2Var.m9507();
            un2Var.m9501(fo2Var);
        }
    }
}
