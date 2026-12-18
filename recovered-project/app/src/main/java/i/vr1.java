package i;

import java.util.ListIterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class vr1 extends p71 implements mq0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f15411;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ ds1 f15412;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vr1(ds1 ds1Var, int i2) {
        super(1);
        this.f15411 = i2;
        this.f15412 = ds1Var;
    }

    @Override // i.mq0
    public final Object invoke(Object obj) {
        int i2 = this.f15411;
        zw2 zw2Var = zw2.f17509;
        ds1 ds1Var = this.f15412;
        ((fc) obj).getClass();
        Object obj2 = null;
        if (i2 == 0) {
            t9 t9Var = ds1Var.f4593;
            ListIterator listIterator = t9Var.listIterator(t9Var.mo3951());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    break;
                }
                Object previous = listIterator.previous();
                if (((ur1) previous).f14830) {
                    obj2 = previous;
                    break;
                }
            }
            ur1 ur1Var = (ur1) obj2;
            if (ds1Var.f4595 != null) {
                ds1Var.m4912();
            }
            ds1Var.f4595 = ur1Var;
        } else if (ds1Var.f4595 == null) {
            t9 t9Var2 = ds1Var.f4593;
            ListIterator listIterator2 = t9Var2.listIterator(t9Var2.mo3951());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                Object previous2 = listIterator2.previous();
                if (((ur1) previous2).f14830) {
                    obj2 = previous2;
                    break;
                }
            }
        }
        return zw2Var;
    }
}
