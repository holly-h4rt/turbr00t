package i;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.ListView;
import android.widget.PopupWindow;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class fl1 {
    private static final int TOUCH_EPICENTER_SIZE_DP = 48;
    private View mAnchorView;
    private final Context mContext;
    private boolean mForceShowIcon;
    private final tk1 mMenu;
    private PopupWindow.OnDismissListener mOnDismissListener;
    private final boolean mOverflowOnly;
    private dl1 mPopup;
    private final int mPopupStyleAttr;
    private final int mPopupStyleRes;
    private gl1 mPresenterCallback;
    private int mDropDownGravity = 8388611;
    private final PopupWindow.OnDismissListener mInternalOnDismissListener = new el1(this);

    public fl1(int i2, int i3, Context context, View view, tk1 tk1Var, boolean z) {
        this.mContext = context;
        this.mMenu = tk1Var;
        this.mAnchorView = view;
        this.mOverflowOnly = z;
        this.mPopupStyleAttr = i2;
        this.mPopupStyleRes = i3;
    }

    public void dismiss() {
        if (isShowing()) {
            this.mPopup.dismiss();
        }
    }

    public int getGravity() {
        return this.mDropDownGravity;
    }

    public ListView getListView() {
        return getPopup().getListView();
    }

    public dl1 getPopup() {
        dl1 lh2Var;
        dl1 dl1Var = this.mPopup;
        if (dl1Var != null) {
            return dl1Var;
        }
        Display defaultDisplay = ((WindowManager) this.mContext.getSystemService("window")).getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getRealSize(point);
        int min = Math.min(point.x, point.y);
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
        Context context = this.mContext;
        if (min >= dimensionPixelSize) {
            lh2Var = new ho(context, this.mAnchorView, this.mPopupStyleAttr, this.mPopupStyleRes, this.mOverflowOnly);
        } else {
            tk1 tk1Var = this.mMenu;
            lh2Var = new lh2(this.mPopupStyleAttr, this.mPopupStyleRes, context, this.mAnchorView, tk1Var, this.mOverflowOnly);
        }
        dl1 dl1Var2 = lh2Var;
        dl1Var2.mo4859(this.mMenu);
        dl1Var2.mo4857(this.mInternalOnDismissListener);
        dl1Var2.mo4860(this.mAnchorView);
        dl1Var2.setCallback(this.mPresenterCallback);
        dl1Var2.mo4855(this.mForceShowIcon);
        dl1Var2.mo4853(this.mDropDownGravity);
        this.mPopup = dl1Var2;
        return dl1Var2;
    }

    public boolean isShowing() {
        dl1 dl1Var = this.mPopup;
        return dl1Var != null && dl1Var.isShowing();
    }

    public void onDismiss() {
        this.mPopup = null;
        PopupWindow.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public void setAnchorView(View view) {
        this.mAnchorView = view;
    }

    public void setForceShowIcon(boolean z) {
        this.mForceShowIcon = z;
        dl1 dl1Var = this.mPopup;
        if (dl1Var != null) {
            dl1Var.mo4855(z);
        }
    }

    public void setGravity(int i2) {
        this.mDropDownGravity = i2;
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public void setPresenterCallback(gl1 gl1Var) {
        this.mPresenterCallback = gl1Var;
        dl1 dl1Var = this.mPopup;
        if (dl1Var != null) {
            dl1Var.setCallback(gl1Var);
        }
    }

    public void show() {
        if (tryShow()) {
            return;
        }
        jk.m6318("MenuPopupHelper cannot be used without an anchor");
    }

    public void show(int i2, int i3) {
        if (tryShow(i2, i3)) {
            return;
        }
        jk.m6318("MenuPopupHelper cannot be used without an anchor");
    }

    public boolean tryShow() {
        if (isShowing()) {
            return true;
        }
        if (this.mAnchorView == null) {
            return false;
        }
        m5398(0, 0, false, false);
        return true;
    }

    public boolean tryShow(int i2, int i3) {
        if (isShowing()) {
            return true;
        }
        if (this.mAnchorView == null) {
            return false;
        }
        m5398(i2, i3, true, true);
        return true;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5398(int i2, int i3, boolean z, boolean z2) {
        dl1 popup = getPopup();
        popup.mo4858(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.mDropDownGravity, this.mAnchorView.getLayoutDirection()) & 7) == 5) {
                i2 -= this.mAnchorView.getWidth();
            }
            popup.mo4854(i2);
            popup.mo4856(i3);
            int i4 = (int) ((this.mContext.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            popup.f4517 = new Rect(i2 - i4, i3 - i4, i2 + i4, i3 + i4);
        }
        popup.show();
    }
}
