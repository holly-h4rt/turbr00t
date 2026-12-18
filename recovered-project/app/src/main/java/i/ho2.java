package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum ho2 extends mq2 {
    public ho2() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        if (!characterReader.m11119('-')) {
            un2Var.m9501(mq2.f9751);
        } else {
            un2Var.m9504('-');
            un2Var.m9512(mq2.f9758);
        }
    }
}
