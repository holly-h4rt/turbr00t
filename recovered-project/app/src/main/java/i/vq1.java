package i;

import java.util.Calendar;
import java.util.GregorianCalendar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vq1 implements lu2 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15397;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ ku2 f15398;

    public /* synthetic */ vq1(ku2 ku2Var, int i2) {
        this.f15397 = i2;
        this.f15398 = ku2Var;
    }

    public String toString() {
        if (this.f15397 != 1) {
            return super.toString();
        }
        return "Factory[type=" + Calendar.class.getName() + "+" + GregorianCalendar.class.getName() + ",adapter=" + ((t41) this.f15398) + "]";
    }

    @Override // i.lu2
    /* renamed from: ۦۖ۫ */
    public final ku2 mo4791(y92 y92Var, yv2 yv2Var) {
        int i2 = this.f15397;
        ku2 ku2Var = this.f15398;
        if (i2 == 0) {
            if (yv2Var.getRawType() == Number.class) {
                return (xq1) ku2Var;
            }
            return null;
        }
        Class rawType = yv2Var.getRawType();
        if (rawType == Calendar.class || rawType == GregorianCalendar.class) {
            return (t41) ku2Var;
        }
        return null;
    }
}
