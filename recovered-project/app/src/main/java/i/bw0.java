package i;

import java.io.IOException;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class bw0 implements lq0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3440;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ hw0 f3441;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f3442;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ int f3443;

    public /* synthetic */ bw0(hw0 hw0Var, int i2, Object obj, int i3) {
        this.f3440 = i3;
        this.f3441 = hw0Var;
        this.f3443 = i2;
        this.f3442 = obj;
    }

    public /* synthetic */ bw0(hw0 hw0Var, int i2, List list, boolean z) {
        this.f3440 = 1;
        this.f3441 = hw0Var;
        this.f3443 = i2;
        this.f3442 = list;
    }

    @Override // i.lq0
    public final Object invoke() {
        int i2 = this.f3440;
        hw0 hw0Var = this.f3441;
        int i3 = this.f3443;
        if (i2 == 0) {
            hw0Var.f6886.getClass();
            hw0Var.f6885.m8714(i3, vg0.CANCEL);
            synchronized (hw0Var) {
                hw0Var.f6879.remove(Integer.valueOf(i3));
                return zw2.f17509;
            }
        }
        if (i2 == 1) {
            hw0Var.f6886.getClass();
            hw0Var.f6885.m8714(i3, vg0.CANCEL);
            synchronized (hw0Var) {
                hw0Var.f6879.remove(Integer.valueOf(i3));
            }
            return zw2.f17509;
        }
        try {
            hw0Var.f6885.m8714(i3, (vg0) this.f3442);
        } catch (IOException e) {
            vg0 vg0Var = vg0.PROTOCOL_ERROR;
            hw0Var.m5950(vg0Var, vg0Var, e);
        }
        return zw2.f17509;
    }
}
