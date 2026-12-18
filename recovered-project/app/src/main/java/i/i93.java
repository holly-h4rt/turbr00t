package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class i93 extends kt0 {

    /* renamed from: ۦۚ۬, reason: contains not printable characters */
    public int f7116 = 0;

    /* renamed from: ۦۚۦ, reason: contains not printable characters */
    public int f7112 = 0;

    /* renamed from: ۦۚۧ, reason: contains not printable characters */
    public int f7113 = 0;

    /* renamed from: ۦۚۤ, reason: contains not printable characters */
    public int f7110 = 0;

    /* renamed from: ۦۚۥ, reason: contains not printable characters */
    public int f7111 = 0;

    /* renamed from: ۦۚ۫, reason: contains not printable characters */
    public int f7115 = 0;

    /* renamed from: ۦۚۨ, reason: contains not printable characters */
    public boolean f7114 = false;

    /* renamed from: ۦۚ۟, reason: contains not printable characters */
    public int f7107 = 0;

    /* renamed from: ۦۚۜ, reason: contains not printable characters */
    public int f7106 = 0;

    /* renamed from: ۦۚۢ, reason: contains not printable characters */
    public final rg f7109 = new Object();

    /* renamed from: ۦۚ۠, reason: contains not printable characters */
    public sg f7108 = null;

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public abstract void mo6079(int i2, int i3, int i4, int i5);

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public final void m6080(dw dwVar, cw cwVar, int i2, cw cwVar2, int i3) {
        sg sgVar;
        dw dwVar2;
        while (true) {
            sgVar = this.f7108;
            if (sgVar != null || (dwVar2 = this.f4672) == null) {
                break;
            } else {
                this.f7108 = ((ew) dwVar2).f5242;
            }
        }
        rg rgVar = this.f7109;
        rgVar.f12917 = cwVar;
        rgVar.f12916 = cwVar2;
        rgVar.f12918 = i2;
        rgVar.f12911 = i3;
        ((androidx.constraintlayout.widget.b) sgVar).m2206(dwVar, rgVar);
        dwVar.m4975(rgVar.f12909);
        dwVar.m4978(rgVar.f12910);
        dwVar.f4656 = rgVar.f12915;
        dwVar.m4958(rgVar.f12914);
    }

    @Override // i.kt0
    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public final void mo6081() {
        for (int i2 = 0; i2 < this.f8571; i2++) {
            dw dwVar = this.f8570[i2];
            if (dwVar != null) {
                dwVar.f4654 = true;
            }
        }
    }
}
