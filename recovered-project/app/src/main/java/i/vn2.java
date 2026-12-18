package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum vn2 extends mq2 {
    public vn2() {
        super("TagName", 9);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        rn2 rn2Var;
        String str;
        mq2 mq2Var;
        char c;
        characterReader.m11118();
        int i2 = characterReader.f18579;
        int i3 = characterReader.f18574;
        char[] cArr = characterReader.f18580;
        int i4 = i2;
        while (i4 < i3 && (c = cArr[i4]) != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ' && c != '/' && c != '>') {
            i4++;
        }
        un2Var.f14762.m8847(characterReader.m11117(i2, i4));
        char consume = characterReader.consume();
        if (consume != 0) {
            if (consume != ' ') {
                if (consume == '/') {
                    mq2Var = mq2.f9778;
                    un2Var.m9501(mq2Var);
                    return;
                }
                fo2 fo2Var = mq2.f9753;
                if (consume == '>') {
                    un2Var.m9508();
                } else if (consume == 65535) {
                    un2Var.m9502(this);
                } else if (consume != '\t' && consume != '\n' && consume != '\f' && consume != '\r') {
                    rn2Var = un2Var.f14762;
                    rn2Var.getClass();
                    str = String.valueOf(consume);
                }
                un2Var.m9501(fo2Var);
                return;
            }
            mq2Var = mq2.f9789;
            un2Var.m9501(mq2Var);
            return;
        }
        rn2Var = un2Var.f14762;
        str = mq2.f9814;
        rn2Var.m8847(str);
    }
}
