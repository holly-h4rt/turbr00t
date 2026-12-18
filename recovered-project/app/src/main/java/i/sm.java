package i;

import android.view.View;
import java.util.Calendar;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sm implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13531;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ vm f13532;

    public /* synthetic */ sm(vm vmVar, int i2) {
        this.f13531 = i2;
        this.f13532 = vmVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        um umVar;
        int i2 = this.f13531;
        vm vmVar = this.f13532;
        if (i2 != 0) {
            vmVar.m9722();
            if (i2 != 1 && (umVar = vmVar.f15328) != null) {
                umVar.onReset(vmVar);
            }
        } else {
            Calendar calendar = vmVar.f15327;
            vmVar.m9722();
            um umVar2 = vmVar.f15328;
            if (umVar2 != null) {
                umVar2.onDateSet(vmVar, calendar.get(1), calendar.get(2), calendar.get(5));
            }
        }
        vmVar.dismiss();
    }
}
