package i;

import android.view.CollapsibleActionView;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bl1 extends FrameLayout implements ir {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final CollapsibleActionView f3319;

    /* JADX WARN: Multi-variable type inference failed */
    public bl1(View view) {
        super(view.getContext());
        this.f3319 = (CollapsibleActionView) view;
        addView(view);
    }

    @Override // i.ir
    public final void onActionViewCollapsed() {
        this.f3319.onActionViewCollapsed();
    }

    @Override // i.ir
    public final void onActionViewExpanded() {
        this.f3319.onActionViewExpanded();
    }
}
