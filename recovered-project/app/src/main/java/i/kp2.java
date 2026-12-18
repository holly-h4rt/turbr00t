package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum kp2 extends mq2 {
    public kp2() {
        super("Comment", 47);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        char current = characterReader.current();
        if (current == 0) {
            un2Var.m9503(this);
            characterReader.advance();
            un2Var.f14761.m7304((char) 65533);
            return;
        }
        if (current == '-') {
            un2Var.m9512(mq2.f9804);
            return;
        }
        if (current == 65535) {
            un2Var.m9502(this);
            un2Var.m9510();
            un2Var.m9501(mq2.f9753);
            return;
        }
        mn2 mn2Var = un2Var.f14761;
        characterReader.m11118();
        int i2 = characterReader.f18579;
        int i3 = characterReader.f18574;
        char[] cArr = characterReader.f18580;
        int i4 = i2;
        while (i4 < i3) {
            char c = cArr[i4];
            if (c == '-' || c == 0) {
                break;
            } else {
                i4++;
            }
        }
        mn2Var.f9719.m5370(characterReader.m11117(i2, i4));
    }
}
