package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum jq2 extends mq2 {
    public jq2() {
        super("PLAINTEXT", 6);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        char current = characterReader.current();
        if (current == 0) {
            un2Var.m9503(this);
            characterReader.advance();
            un2Var.m9504((char) 65533);
        } else if (current != 65535) {
            un2Var.m9509(characterReader.consumeTo((char) 0));
        } else {
            un2Var.m9505(new on2());
        }
    }
}
