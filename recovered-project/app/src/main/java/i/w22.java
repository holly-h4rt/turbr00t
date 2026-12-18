package i;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class w22 implements q63, e32 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ RecyclerView f15532;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m9769(int i2) {
        RecyclerView recyclerView = this.f15532;
        View childAt = recyclerView.getChildAt(i2);
        if (childAt != null) {
            recyclerView.dispatchChildDetached(childAt);
            childAt.clearAnimation();
        }
        recyclerView.removeViewAt(i2);
    }
}
