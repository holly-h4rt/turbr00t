package i;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class n73 implements i32 {
    @Override // i.i32
    /* renamed from: ۦۖۨ */
    public final void mo5983(View view) {
        RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view.getLayoutParams();
        if (((ViewGroup.MarginLayoutParams) layoutParams).width == -1 && ((ViewGroup.MarginLayoutParams) layoutParams).height == -1) {
            return;
        }
        jk.m6318("Pages must fill the whole ViewPager2 (use match_parent)");
    }

    @Override // i.i32
    /* renamed from: ۦۖ۫ */
    public final void mo5984(View view) {
    }
}
