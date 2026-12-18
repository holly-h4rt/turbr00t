package i;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class d30 implements x20 {

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f4031;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final xa3 f4032;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f4035;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public xa3 f4038 = null;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f4037 = false;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean f4039 = false;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f4030 = 1;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f4036 = 1;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public e70 f4033 = null;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f4034 = false;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final ArrayList f4028 = new ArrayList();

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final ArrayList f4029 = new ArrayList();

    public d30(xa3 xa3Var) {
        this.f4032 = xa3Var;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f4032.f16169.f4699);
        sb.append(":");
        switch (this.f4030) {
            case 1:
                str = "UNKNOWN";
                break;
            case 2:
                str = "HORIZONTAL_DIMENSION";
                break;
            case 3:
                str = "VERTICAL_DIMENSION";
                break;
            case 4:
                str = "LEFT";
                break;
            case 5:
                str = "RIGHT";
                break;
            case 6:
                str = "TOP";
                break;
            case 7:
                str = "BOTTOM";
                break;
            case 8:
                str = "BASELINE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append("(");
        sb.append(this.f4034 ? Integer.valueOf(this.f4035) : "unresolved");
        sb.append(") <t=");
        sb.append(this.f4029.size());
        sb.append(":d=");
        sb.append(this.f4028.size());
        sb.append(">");
        return sb.toString();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void mo4196(int i2) {
        if (this.f4034) {
            return;
        }
        this.f4034 = true;
        this.f4035 = i2;
        Iterator it = this.f4028.iterator();
        while (it.hasNext()) {
            x20 x20Var = (x20) it.next();
            x20Var.mo3666(x20Var);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m4197(xa3 xa3Var) {
        this.f4028.add(xa3Var);
        if (this.f4034) {
            xa3Var.mo3666(xa3Var);
        }
    }

    @Override // i.x20
    /* renamed from: ۦۖ۫ */
    public final void mo3666(x20 x20Var) {
        xa3 xa3Var;
        ArrayList arrayList = this.f4029;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (!((d30) it.next()).f4034) {
                return;
            }
        }
        this.f4039 = true;
        xa3 xa3Var2 = this.f4038;
        if (xa3Var2 != null) {
            xa3Var2.mo3666(this);
        }
        if (this.f4037) {
            xa3Var = this.f4032;
        } else {
            Iterator it2 = arrayList.iterator();
            d30 d30Var = null;
            int i2 = 0;
            while (it2.hasNext()) {
                d30 d30Var2 = (d30) it2.next();
                if (!(d30Var2 instanceof e70)) {
                    i2++;
                    d30Var = d30Var2;
                }
            }
            if (d30Var != null && i2 == 1 && d30Var.f4034) {
                e70 e70Var = this.f4033;
                if (e70Var != null) {
                    if (!e70Var.f4034) {
                        return;
                    } else {
                        this.f4031 = this.f4036 * e70Var.f4035;
                    }
                }
                mo4196(d30Var.f4035 + this.f4031);
            }
            xa3Var = this.f4038;
            if (xa3Var == null) {
                return;
            }
        }
        xa3Var.mo3666(this);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m4198() {
        this.f4029.clear();
        this.f4028.clear();
        this.f4034 = false;
        this.f4035 = 0;
        this.f4039 = false;
        this.f4037 = false;
    }
}
