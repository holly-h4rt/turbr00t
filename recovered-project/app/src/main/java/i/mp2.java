package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum mp2 extends mq2 {
    public mp2() {
        super("CharacterReferenceInRcdata", 3);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        int[] m9513 = un2Var.m9513(null, false);
        if (m9513 == null) {
            un2Var.m9504('&');
        } else {
            un2Var.m9509(new String(m9513, 0, m9513.length));
        }
        un2Var.m9501(mq2.f9756);
    }
}
