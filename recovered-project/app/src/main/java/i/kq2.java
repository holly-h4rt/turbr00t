package i;

import org.jsoup.nodes.Document;
import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum kq2 extends mq2 {
    public kq2() {
        super("TagOpen", 7);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        mq2 mq2Var2;
        char current = characterReader.current();
        if (current == '!') {
            mq2Var = mq2.f9776;
        } else {
            if (current != '/') {
                if (current != '?') {
                    if (characterReader.m11123()) {
                        un2Var.m9506(true);
                        mq2Var2 = mq2.f9768;
                    } else {
                        un2Var.m9503(this);
                        un2Var.m9504('<');
                        mq2Var2 = mq2.f9753;
                    }
                } else if (un2Var.f14772 == Document.OutputSettings.Syntax.xml) {
                    mq2Var = mq2.f9809;
                } else {
                    un2Var.f14761.mo6777();
                    mq2Var2 = mq2.f9775;
                }
                un2Var.m9501(mq2Var2);
                return;
            }
            mq2Var = mq2.f9774;
        }
        un2Var.m9512(mq2Var);
    }
}
