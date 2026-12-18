package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum lq2 extends mq2 {
    public lq2() {
        super("EndTagOpen", 8);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        boolean isEmpty = characterReader.isEmpty();
        fo2 fo2Var = mq2.f9753;
        if (isEmpty) {
            un2Var.m9502(this);
            un2Var.m9509("</");
            un2Var.m9501(fo2Var);
            return;
        }
        if (characterReader.m11123()) {
            un2Var.m9506(false);
            mq2Var = mq2.f9768;
        } else {
            boolean m11119 = characterReader.m11119('>');
            un2Var.m9503(this);
            if (m11119) {
                un2Var.m9512(fo2Var);
                return;
            }
            mn2 mn2Var = un2Var.f14761;
            mn2Var.mo6777();
            mn2Var.m7304('/');
            mq2Var = mq2.f9775;
        }
        un2Var.m9501(mq2Var);
    }
}
