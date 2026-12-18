package i;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class z20 implements mq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17102;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Object f17103;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f17104;

    public /* synthetic */ z20(int i2, Object obj, Object obj2) {
        this.f17102 = i2;
        this.f17103 = obj;
        this.f17104 = obj2;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    @Override // i.mq0
    public final Object invoke(Object obj) {
        Object obj2;
        n72 n72Var;
        a30 a30Var;
        p72 mo6558;
        switch (this.f17102) {
            case 0:
                b30 b30Var = (b30) this.f17103;
                obj2 = (w20) this.f17104;
                n72Var = (n72) obj;
                n72Var.getClass();
                a30Var = b30Var.f2972;
                a30Var.m8600(n72Var, obj2);
                return zw2.f17509;
            case 1:
                n70 n70Var = (n70) this.f17103;
                qm qmVar = (qm) this.f17104;
                ((IOException) obj).getClass();
                synchronized (n70Var) {
                    qmVar.m8656();
                }
                return zw2.f17509;
            case 2:
                ((ts0) this.f17103).f14238.removeCallbacks((ja0) this.f17104);
                return zw2.f17509;
            case 3:
                ((jh2) this.f17103).mo3328(null);
                ((qy1) this.f17104).mo5659((kw) obj);
                return zw2.f17509;
            case 4:
                gx1 gx1Var = (gx1) this.f17103;
                obj2 = (fx1) this.f17104;
                n72Var = (n72) obj;
                n72Var.getClass();
                a30Var = gx1Var.f6379;
                a30Var.m8600(n72Var, obj2);
                return zw2.f17509;
            case 5:
                hl2 hl2Var = (hl2) this.f17103;
                obj2 = (fl2) this.f17104;
                n72Var = (n72) obj;
                n72Var.getClass();
                a30Var = hl2Var.f6723;
                a30Var.m8600(n72Var, obj2);
                return zw2.f17509;
            case 6:
                dd3 dd3Var = (dd3) this.f17103;
                obj2 = (cd3) this.f17104;
                n72Var = (n72) obj;
                n72Var.getClass();
                a30Var = dd3Var.f4370;
                a30Var.m8600(n72Var, obj2);
                return zw2.f17509;
            case 7:
                yc3 yc3Var = (yc3) this.f17103;
                String str = (String) this.f17104;
                n72 n72Var2 = (n72) obj;
                n72Var2.getClass();
                mo6558 = n72Var2.mo6558("UPDATE workspec SET state=? WHERE id=?");
                try {
                    mo6558.mo6373(1, uv2.m9591(yc3Var));
                    mo6558.mo6375(2, str);
                    mo6558.mo6376();
                    int m3757 = bd3.m3757(n72Var2);
                    mo6558.close();
                    return Integer.valueOf(m3757);
                } finally {
                }
            case 8:
                kz kzVar = (kz) this.f17103;
                String str2 = (String) this.f17104;
                n72 n72Var3 = (n72) obj;
                n72Var3.getClass();
                mo6558 = n72Var3.mo6558("UPDATE workspec SET output=? WHERE id=?");
                try {
                    kz kzVar2 = kz.f8713;
                    mo6558.mo6372(1, uv2.m9592(kzVar));
                    mo6558.mo6375(2, str2);
                    mo6558.mo6376();
                    return zw2.f17509;
                } finally {
                }
            case 9:
                nd3 nd3Var = (nd3) this.f17103;
                obj2 = (jd3) this.f17104;
                n72Var = (n72) obj;
                n72Var.getClass();
                a30Var = nd3Var.f10213;
                a30Var.m8600(n72Var, obj2);
                return zw2.f17509;
            default:
                pd3 pd3Var = (pd3) this.f17103;
                obj2 = (od3) this.f17104;
                n72Var = (n72) obj;
                n72Var.getClass();
                a30Var = pd3Var.f11654;
                a30Var.m8600(n72Var, obj2);
                return zw2.f17509;
        }
    }
}
