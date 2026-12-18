package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum hp2 extends mq2 {
    public hp2() {
        super("MarkupProcessingOpen", 44);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        if (characterReader.m11123()) {
            sn2 sn2Var = un2Var.f14765;
            sn2Var.mo6777();
            sn2Var.f13553 = false;
            un2Var.f14762 = sn2Var;
            mq2Var = mq2.f9768;
        } else {
            un2Var.m9503(this);
            mn2 mn2Var = un2Var.f14761;
            mn2Var.mo6777();
            mn2Var.m7304('?');
            mq2Var = mq2.f9775;
        }
        un2Var.m9501(mq2Var);
    }
}
