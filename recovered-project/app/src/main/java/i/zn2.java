package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum zn2 extends mq2 {
    public zn2() {
        super("RawtextLessthanSign", 13);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        if (characterReader.m11119('/')) {
            un2Var.m9512(mq2.f9769);
        } else {
            un2Var.m9504('<');
            un2Var.m9501(mq2.f9750);
        }
    }
}
