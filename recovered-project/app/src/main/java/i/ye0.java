package i;

import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ye0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f16734 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f16735;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Object f16736;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f16737;

    public ye0(q31 q31Var, k31 k31Var, int i2) {
        this.f16736 = q31Var;
        this.f16737 = k31Var;
        this.f16735 = i2;
    }

    public ye0(List list, int i2, Throwable th) {
        lt2.m6865(list, "initCallbacks cannot be null");
        this.f16737 = new ArrayList(list);
        this.f16735 = i2;
        this.f16736 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f16734;
        int i3 = this.f16735;
        Object obj = this.f16736;
        Object obj2 = this.f16737;
        int i4 = 0;
        if (i2 == 0) {
            ArrayList arrayList = (ArrayList) obj2;
            int size = arrayList.size();
            if (i3 != 1) {
                while (i4 < size) {
                    ((xe0) arrayList.get(i4)).onFailed((Throwable) obj);
                    i4++;
                }
                return;
            } else {
                while (i4 < size) {
                    ((xe0) arrayList.get(i4)).onInitialized();
                    i4++;
                }
                return;
            }
        }
        k31 k31Var = (k31) obj2;
        androidx.recyclerview.widget.y yVar = k31Var.f8155;
        q31 q31Var = (q31) obj;
        RecyclerView recyclerView = q31Var.f11982;
        if (recyclerView == null || !recyclerView.isAttachedToWindow() || k31Var.f8151 || yVar.getAbsoluteAdapterPosition() == -1) {
            return;
        }
        androidx.recyclerview.widget.n itemAnimator = q31Var.f11982.getItemAnimator();
        if (itemAnimator == null || !itemAnimator.isRunning(null)) {
            ArrayList arrayList2 = q31Var.f11988;
            int size2 = arrayList2.size();
            while (i4 < size2) {
                if (((k31) arrayList2.get(i4)).f8152) {
                    i4++;
                }
            }
            q31Var.f11984.onSwiped(yVar, i3);
            return;
        }
        q31Var.f11982.post(this);
    }
}
