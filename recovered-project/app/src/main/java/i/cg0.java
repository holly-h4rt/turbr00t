package i;

import java.io.RandomAccessFile;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class cg0 implements ig0, fg0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ RandomAccessFile f3705;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int[] f3706;

    public /* synthetic */ cg0(mg0 mg0Var, RandomAccessFile randomAccessFile, int[] iArr) {
        this.f3705 = randomAccessFile;
        this.f3706 = iArr;
    }

    @Override // i.fg0
    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void mo3961(cy cyVar) {
        if (mg0.m7224(cyVar) == 0) {
            mg0.m7245(this.f3705, cyVar.m4146(), new z80(cyVar, 13));
            int[] iArr = this.f3706;
            iArr[0] = iArr[0] + 1;
        }
    }

    @Override // i.ig0
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public void mo3962(cp1 cp1Var) {
        if (cp1Var.mo3575()) {
            mg0.m7245(this.f3705, cp1Var.m4041(), new z80(cp1Var, 11));
            int[] iArr = this.f3706;
            iArr[0] = iArr[0] + 1;
        }
    }
}
