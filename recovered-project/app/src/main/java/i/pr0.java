package i;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.turbr00t.idm.R;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class pr0 extends FrameLayout {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final /* synthetic */ int f11795 = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public ViewGroup f11796;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f11797;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m8239(View view, ArrayList arrayList) {
        Object parent = view.getParent();
        if (parent instanceof ViewGroup) {
            m8239((View) parent, arrayList);
        }
        arrayList.add(view);
    }

    @Override // android.view.ViewGroup
    public final void onViewAdded(View view) {
        if (this.f11797) {
            super.onViewAdded(view);
        } else {
            jk.m6318("This GhostViewHolder is detached!");
        }
    }

    @Override // android.view.ViewGroup
    public final void onViewRemoved(View view) {
        ViewGroup viewGroup = this.f11796;
        super.onViewRemoved(view);
        if ((getChildCount() == 1 && getChildAt(0) == view) || getChildCount() == 0) {
            viewGroup.setTag(R.id.ghost_view_holder, null);
            viewGroup.getOverlay().remove(this);
            this.f11797 = false;
        }
    }
}
