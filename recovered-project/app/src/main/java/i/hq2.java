package i;

import org.jsoup.parser.CharacterReader;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public enum hq2 extends mq2 {
    public hq2() {
        super("CdataSection", 68);
    }

    @Override // i.mq2
    /* renamed from: ۦۖ۠ */
    public final void mo3541(un2 un2Var, CharacterReader characterReader) {
        un2Var.f14771.m5370(characterReader.consumeTo("]]>"));
        if (characterReader.m11122("]]>") || characterReader.isEmpty()) {
            String m5364 = un2Var.f14771.m5364();
            ln2 ln2Var = new ln2();
            fd1 fd1Var = ln2Var.f9061;
            fd1Var.m5363();
            fd1Var.f5530 = m5364;
            un2Var.m9505(ln2Var);
            un2Var.m9501(mq2.f9753);
        }
    }
}
