package i;

import android.content.Context;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.MenuPopupWindow;
import com.turbr00t.idm.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class lh2 extends dl1 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public ViewTreeObserver O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final boolean f8979;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final int f8980;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final int f8981;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Context f8982;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final qk1 f8983;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final tk1 f8984;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f8985 = 0;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public boolean f8986;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public boolean f8987;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public int f8988;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final eo f8989;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public PopupWindow.OnDismissListener f8990;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final yh1 f8991;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public gl1 f8992;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f8993;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public View f8994;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public View f8995;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final int f8996;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final MenuPopupWindow f8997;

    public lh2(int i2, int i3, Context context, View view, tk1 tk1Var, boolean z) {
        int i4 = 2;
        this.f8991 = new yh1(this, i4);
        this.f8989 = new eo(this, i4);
        this.f8982 = context;
        this.f8984 = tk1Var;
        this.f8979 = z;
        this.f8983 = new qk1(tk1Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.f8981 = i2;
        this.f8996 = i3;
        Resources resources = context.getResources();
        this.f8980 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f8994 = view;
        this.f8997 = new MenuPopupWindow(context, null, i2, i3);
        tk1Var.addMenuPresenter(this, context);
    }

    @Override // i.ze2
    public final void dismiss() {
        if (isShowing()) {
            this.f8997.dismiss();
        }
    }

    @Override // i.hl1
    public final boolean flagActionItems() {
        return false;
    }

    @Override // i.ze2
    public final ListView getListView() {
        return this.f8997.getListView();
    }

    @Override // i.ze2
    public final boolean isShowing() {
        return !this.f8993 && this.f8997.isShowing();
    }

    @Override // i.hl1
    public final void onCloseMenu(tk1 tk1Var, boolean z) {
        if (tk1Var == this.f8984) {
            dismiss();
            gl1 gl1Var = this.f8992;
            if (gl1Var != null) {
                gl1Var.onCloseMenu(tk1Var, z);
            }
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f8993 = true;
        this.f8984.close();
        ViewTreeObserver viewTreeObserver = this.O;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.O = this.f8995.getViewTreeObserver();
            }
            this.O.removeGlobalOnLayoutListener(this.f8991);
            this.O = null;
        }
        this.f8995.removeOnAttachStateChangeListener(this.f8989);
        PopupWindow.OnDismissListener onDismissListener = this.f8990;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i2, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i2 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // i.hl1
    public final void onRestoreInstanceState(Parcelable parcelable) {
    }

    @Override // i.hl1
    public final Parcelable onSaveInstanceState() {
        return null;
    }

    @Override // i.hl1
    public final boolean onSubMenuSelected(rj2 rj2Var) {
        boolean z;
        if (!rj2Var.hasVisibleItems()) {
            return false;
        }
        fl1 fl1Var = new fl1(this.f8981, this.f8996, this.f8982, this.f8995, rj2Var, this.f8979);
        fl1Var.setPresenterCallback(this.f8992);
        int size = rj2Var.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                z = false;
                break;
            }
            MenuItem item = rj2Var.getItem(i2);
            if (item.isVisible() && item.getIcon() != null) {
                z = true;
                break;
            }
            i2++;
        }
        fl1Var.setForceShowIcon(z);
        fl1Var.setOnDismissListener(this.f8990);
        this.f8990 = null;
        this.f8984.close(false);
        MenuPopupWindow menuPopupWindow = this.f8997;
        int horizontalOffset = menuPopupWindow.getHorizontalOffset();
        int verticalOffset = menuPopupWindow.getVerticalOffset();
        if ((Gravity.getAbsoluteGravity(this.f8985, this.f8994.getLayoutDirection()) & 7) == 5) {
            horizontalOffset += this.f8994.getWidth();
        }
        if (!fl1Var.tryShow(horizontalOffset, verticalOffset)) {
            return false;
        }
        gl1 gl1Var = this.f8992;
        if (gl1Var != null) {
            gl1Var.onOpenSubMenu(rj2Var);
        }
        return true;
    }

    @Override // i.hl1
    public final void setCallback(gl1 gl1Var) {
        this.f8992 = gl1Var;
    }

    @Override // i.ze2
    public final void show() {
        View view;
        if (isShowing()) {
            return;
        }
        if (this.f8993 || (view = this.f8994) == null) {
            jk.m6318("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.f8995 = view;
        MenuPopupWindow menuPopupWindow = this.f8997;
        menuPopupWindow.setOnDismissListener(this);
        menuPopupWindow.setOnItemClickListener(this);
        menuPopupWindow.setModal(true);
        View view2 = this.f8995;
        boolean z = this.O == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.O = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.f8991);
        }
        view2.addOnAttachStateChangeListener(this.f8989);
        menuPopupWindow.setAnchorView(view2);
        menuPopupWindow.setDropDownGravity(this.f8985);
        boolean z2 = this.f8987;
        Context context = this.f8982;
        qk1 qk1Var = this.f8983;
        if (!z2) {
            this.f8988 = dl1.m4852(qk1Var, context, this.f8980);
            this.f8987 = true;
        }
        menuPopupWindow.setContentWidth(this.f8988);
        menuPopupWindow.setInputMethodMode(2);
        menuPopupWindow.setEpicenterBounds(this.f4517);
        menuPopupWindow.show();
        ListView listView = menuPopupWindow.getListView();
        listView.setOnKeyListener(this);
        if (this.f8986) {
            tk1 tk1Var = this.f8984;
            if (tk1Var.getHeaderTitle() != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) listView, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(tk1Var.getHeaderTitle());
                }
                frameLayout.setEnabled(false);
                listView.addHeaderView(frameLayout, null, false);
            }
        }
        menuPopupWindow.setAdapter(qk1Var);
        menuPopupWindow.show();
    }

    @Override // i.hl1
    public final void updateMenuView(boolean z) {
        this.f8987 = false;
        qk1 qk1Var = this.f8983;
        if (qk1Var != null) {
            qk1Var.notifyDataSetChanged();
        }
    }

    @Override // i.dl1
    /* renamed from: ۦۖ۠ */
    public final void mo4853(int i2) {
        this.f8985 = i2;
    }

    @Override // i.dl1
    /* renamed from: ۦۖۡ */
    public final void mo4854(int i2) {
        this.f8997.setHorizontalOffset(i2);
    }

    @Override // i.dl1
    /* renamed from: ۦۖۢ */
    public final void mo4855(boolean z) {
        this.f8983.f12363 = z;
    }

    @Override // i.dl1
    /* renamed from: ۦۖۤ */
    public final void mo4856(int i2) {
        this.f8997.setVerticalOffset(i2);
    }

    @Override // i.dl1
    /* renamed from: ۦۖۦ */
    public final void mo4857(PopupWindow.OnDismissListener onDismissListener) {
        this.f8990 = onDismissListener;
    }

    @Override // i.dl1
    /* renamed from: ۦۖۧ */
    public final void mo4858(boolean z) {
        this.f8986 = z;
    }

    @Override // i.dl1
    /* renamed from: ۦۖ۫ */
    public final void mo4859(tk1 tk1Var) {
    }

    @Override // i.dl1
    /* renamed from: ۦۖ۬ */
    public final void mo4860(View view) {
        this.f8994 = view;
    }
}
