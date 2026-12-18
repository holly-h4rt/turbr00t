package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum aq2 extends mq2 {
    public aq2() {
        super("AfterDoctypeSystemKeyword", 61);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        char consume = characterReader.consume();
        if (consume == '\t' || consume == '\n' || consume == '\f' || consume == '\r' || consume == ' ') {
            mq2Var = mq2.f9821;
        } else if (consume == '\"') {
            un2Var.m9503(this);
            mq2Var = mq2.f9817;
        } else {
            if (consume != '\'') {
                fo2 fo2Var = mq2.f9753;
                if (consume == '>') {
                    un2Var.m9503(this);
                } else {
                    if (consume != 65535) {
                        un2Var.m9503(this);
                        un2Var.f14760.f10323 = true;
                        un2Var.m9507();
                        return;
                    }
                    un2Var.m9502(this);
                }
                un2Var.f14760.f10323 = true;
                un2Var.m9507();
                un2Var.m9501(fo2Var);
                return;
            }
            un2Var.m9503(this);
            mq2Var = mq2.f9818;
        }
        un2Var.m9501(mq2Var);
    }
}
