package i;

import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.media3.ui.PlayerControlView;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.android.material.navigation.NavigationBarItemView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class co implements View.OnLayoutChangeListener {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ Object f3793;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f3794;

    public /* synthetic */ co(Object obj, int i2) {
        this.f3794 = i2;
        this.f3793 = obj;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        int height;
        int height2;
        int i10 = this.f3794;
        Object obj = this.f3793;
        if (i10 == 0) {
            CarouselLayoutManager.m2843((CarouselLayoutManager) obj, view, i2, i3, i4, i5, i6, i7, i8, i9);
            return;
        }
        if (i10 == 1) {
            NavigationBarItemView.m3031((NavigationBarItemView) obj, view, i2, i3, i4, i5, i6, i7, i8, i9);
            return;
        }
        if (i10 == 2) {
            PlayerControlView playerControlView = (PlayerControlView) obj;
            int i11 = playerControlView.f1322;
            PopupWindow popupWindow = playerControlView.f1321;
            int i12 = i5 - i3;
            int i13 = i9 - i7;
            if (!(i4 - i2 == i8 - i6 && i12 == i13) && popupWindow.isShowing()) {
                playerControlView.m2365();
                popupWindow.update(view, (playerControlView.getWidth() - popupWindow.getWidth()) - i11, (-popupWindow.getHeight()) - i11, -1, -1);
                return;
            }
            return;
        }
        bw1 bw1Var = (bw1) obj;
        PlayerControlView playerControlView2 = bw1Var.f3461;
        int width = (playerControlView2.getWidth() - playerControlView2.getPaddingLeft()) - playerControlView2.getPaddingRight();
        int height3 = (playerControlView2.getHeight() - playerControlView2.getPaddingBottom()) - playerControlView2.getPaddingTop();
        ViewGroup viewGroup = bw1Var.f3455;
        int m3858 = bw1.m3858(viewGroup) - (viewGroup != null ? viewGroup.getPaddingRight() + viewGroup.getPaddingLeft() : 0);
        if (viewGroup == null) {
            height = 0;
        } else {
            height = viewGroup.getHeight();
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                height += marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            }
        }
        int paddingBottom = height - (viewGroup != null ? viewGroup.getPaddingBottom() + viewGroup.getPaddingTop() : 0);
        int max = Math.max(m3858, bw1.m3858(bw1Var.f3450) + bw1.m3858(bw1Var.f3457));
        ViewGroup viewGroup2 = bw1Var.f3453;
        if (viewGroup2 == null) {
            height2 = 0;
        } else {
            height2 = viewGroup2.getHeight();
            ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                height2 += marginLayoutParams2.topMargin + marginLayoutParams2.bottomMargin;
            }
        }
        boolean z = width <= max || height3 <= (height2 << 1) + paddingBottom;
        if (bw1Var.O != z) {
            bw1Var.O = z;
            view.post(new xv1(bw1Var, 1));
        }
        boolean z2 = i4 - i2 != i8 - i6;
        if (bw1Var.O || !z2) {
            return;
        }
        view.post(new xv1(bw1Var, 2));
    }
}
