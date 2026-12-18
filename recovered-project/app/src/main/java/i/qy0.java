package i;

import acr.browser.lightning.view.SnackView;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import com.google.android.material.overflow.OverflowLinearLayout;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class qy0 implements View.OnClickListener {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12594;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f12595;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f12596;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ View f12597;

    public /* synthetic */ qy0(View view, int i2, Object obj, int i3) {
        this.f12594 = i3;
        this.f12597 = view;
        this.f12595 = i2;
        this.f12596 = obj;
    }

    public /* synthetic */ qy0(OverflowLinearLayout overflowLinearLayout, PopupMenu popupMenu, int i2) {
        this.f12594 = 1;
        this.f12597 = overflowLinearLayout;
        this.f12596 = popupMenu;
        this.f12595 = i2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i2 = this.f12594;
        Object obj = this.f12596;
        int i3 = this.f12595;
        View view2 = this.f12597;
        if (i2 != 0) {
            if (i2 != 1) {
                ((SnackView) view2).lambda$show$0(i3, (Runnable) obj, view);
                return;
            } else {
                ((OverflowLinearLayout) view2).lambda$new$0((PopupMenu) obj, i3, view);
                return;
            }
        }
        TextView textView = (TextView) view2;
        ImageView imageView = (ImageView) obj;
        boolean z = textView.getMaxLines() == 1;
        textView.setHorizontallyScrolling(!z);
        if (!z) {
            i3 = 1;
        }
        textView.setMaxLines(i3);
        imageView.setImageDrawable(qk0.m8595(imageView.getContext(), z ? R.attr.collapseIcon : R.attr.expandIcon));
    }
}
