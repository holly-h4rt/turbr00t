package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum fp2 extends mq2 {
    public fp2() {
        super("BogusComment", 42);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mn2 mn2Var = un2Var.f14761;
        mn2Var.f9719.m5370(characterReader.consumeTo('>'));
        char current = characterReader.current();
        if (current == '>' || current == 65535) {
            characterReader.consume();
            un2Var.m9510();
            un2Var.m9501(mq2.f9753);
        }
    }
}
