package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum zo2 extends mq2 {
    public zo2() {
        super("AttributeValue_doubleQuoted", 37);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        mq2 mq2Var;
        int pos = characterReader.pos();
        String m11115 = characterReader.m11115((char) 0, '&', '\"');
        if (m11115.length() > 0) {
            rn2 rn2Var = un2Var.f14762;
            int pos2 = characterReader.pos();
            rn2Var.f12986.m5370(m11115);
            rn2Var.m8843(pos, pos2);
        } else {
            un2Var.f14762.f12980 = true;
        }
        int pos3 = characterReader.pos();
        char consume = characterReader.consume();
        if (consume == 0) {
            un2Var.m9503(this);
            un2Var.f14762.m8846(pos3, characterReader.pos(), (char) 65533);
            return;
        }
        if (consume == '\"') {
            mq2Var = mq2.f9777;
        } else {
            if (consume == '&') {
                int[] m9513 = un2Var.m9513('\"', true);
                rn2 rn2Var2 = un2Var.f14762;
                if (m9513 != null) {
                    rn2Var2.m8848(pos3, characterReader.pos(), m9513);
                    return;
                } else {
                    rn2Var2.m8846(pos3, characterReader.pos(), '&');
                    return;
                }
            }
            if (consume != 65535) {
                un2Var.f14762.m8846(pos3, characterReader.pos(), consume);
                return;
            } else {
                un2Var.m9502(this);
                mq2Var = mq2.f9753;
            }
        }
        un2Var.m9501(mq2Var);
    }
}
