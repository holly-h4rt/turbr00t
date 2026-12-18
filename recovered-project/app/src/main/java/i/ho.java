package i;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Parcelable;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.MenuPopupWindow;
import com.turbr00t.idm.R;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ho extends dl1 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final int f6772;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final boolean f6773;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final Handler f6774;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final Context f6775;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final int f6776;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int f6777;

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public PopupWindow.OnDismissListener f6778;

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public gl1 f6779;

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public ViewTreeObserver f6780;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public int f6781;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public int f6782;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public boolean f6783;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public boolean f6784;

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public boolean f6786;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public View f6790;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public int f6791;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public boolean f6796;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final ArrayList f6794 = new ArrayList();

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final ArrayList f6795 = new ArrayList();

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final yh1 f6789 = new yh1(this, 1);

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final eo f6787 = new eo(this, 0);

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final mz f6788 = new mz(this, 9);

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public int f6792 = 0;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public int f6793 = 0;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public boolean f6785 = false;

    public ho(Context context, View view, int i2, int i3, boolean z) {
        this.f6775 = context;
        this.f6790 = view;
        this.f6776 = i2;
        this.f6772 = i3;
        this.f6773 = z;
        this.f6791 = view.getLayoutDirection() == 1 ? 0 : 1;
        Resources resources = context.getResources();
        this.f6777 = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f6774 = new Handler();
    }

    @Override // i.ze2
    public final void dismiss() {
        ArrayList arrayList = this.f6795;
        int size = arrayList.size();
        if (size > 0) {
            go[] goVarArr = (go[]) arrayList.toArray(new go[size]);
            for (int i2 = size - 1; i2 >= 0; i2--) {
                go goVar = goVarArr[i2];
                if (goVar.f6260.isShowing()) {
                    goVar.f6260.dismiss();
                }
            }
        }
    }

    @Override // i.hl1
    public final boolean flagActionItems() {
        return false;
    }

    @Override // i.ze2
    public final ListView getListView() {
        ArrayList arrayList = this.f6795;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((go) vs1.m9742(1, arrayList)).f6260.getListView();
    }

    @Override // i.ze2
    public final boolean isShowing() {
        ArrayList arrayList = this.f6795;
        return arrayList.size() > 0 && ((go) arrayList.get(0)).f6260.isShowing();
    }

    @Override // i.hl1
    public final void onCloseMenu(tk1 tk1Var, boolean z) {
        ArrayList arrayList = this.f6795;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i2 = -1;
                break;
            } else if (tk1Var == ((go) arrayList.get(i2)).f6259) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 >= 0) {
            int i3 = i2 + 1;
            if (i3 < arrayList.size()) {
                ((go) arrayList.get(i3)).f6259.close(false);
            }
            go goVar = (go) arrayList.remove(i2);
            tk1 tk1Var2 = goVar.f6259;
            MenuPopupWindow menuPopupWindow = goVar.f6260;
            tk1Var2.removeMenuPresenter(this);
            if (this.f6796) {
                menuPopupWindow.setExitTransition(null);
                menuPopupWindow.setAnimationStyle(0);
            }
            menuPopupWindow.dismiss();
            int size2 = arrayList.size();
            this.f6791 = size2 > 0 ? ((go) arrayList.get(size2 - 1)).f6261 : this.f6790.getLayoutDirection() == 1 ? 0 : 1;
            if (size2 != 0) {
                if (z) {
                    ((go) arrayList.get(0)).f6259.close(false);
                    return;
                }
                return;
            }
            dismiss();
            gl1 gl1Var = this.f6779;
            if (gl1Var != null) {
                gl1Var.onCloseMenu(tk1Var, true);
            }
            ViewTreeObserver viewTreeObserver = this.f6780;
            if (viewTreeObserver != null) {
                if (viewTreeObserver.isAlive()) {
                    this.f6780.removeGlobalOnLayoutListener(this.f6789);
                }
                this.f6780 = null;
            }
            this.O.removeOnAttachStateChangeListener(this.f6787);
            this.f6778.onDismiss();
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        go goVar;
        ArrayList arrayList = this.f6795;
        int size = arrayList.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                goVar = null;
                break;
            }
            goVar = (go) arrayList.get(i2);
            if (!goVar.f6260.isShowing()) {
                break;
            } else {
                i2++;
            }
        }
        if (goVar != null) {
            goVar.f6259.close(false);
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
        Iterator it = this.f6795.iterator();
        while (it.hasNext()) {
            go goVar = (go) it.next();
            if (rj2Var == goVar.f6259) {
                goVar.f6260.getListView().requestFocus();
                return true;
            }
        }
        if (!rj2Var.hasVisibleItems()) {
            return false;
        }
        mo4859(rj2Var);
        gl1 gl1Var = this.f6779;
        if (gl1Var == null) {
            return true;
        }
        gl1Var.onOpenSubMenu(rj2Var);
        return true;
    }

    @Override // i.hl1
    public final void setCallback(gl1 gl1Var) {
        this.f6779 = gl1Var;
    }

    @Override // i.ze2
    public final void show() {
        if (isShowing()) {
            return;
        }
        ArrayList arrayList = this.f6794;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            m5871((tk1) it.next());
        }
        arrayList.clear();
        View view = this.f6790;
        this.O = view;
        if (view != null) {
            boolean z = this.f6780 == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f6780 = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f6789);
            }
            this.O.addOnAttachStateChangeListener(this.f6787);
        }
    }

    @Override // i.hl1
    public final void updateMenuView(boolean z) {
        Iterator it = this.f6795.iterator();
        while (it.hasNext()) {
            ListAdapter adapter = ((go) it.next()).f6260.getListView().getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((qk1) adapter).notifyDataSetChanged();
        }
    }

    @Override // i.dl1
    /* renamed from: ۦۖ۠ */
    public final void mo4853(int i2) {
        if (this.f6792 != i2) {
            this.f6792 = i2;
            this.f6793 = Gravity.getAbsoluteGravity(i2, this.f6790.getLayoutDirection());
        }
    }

    @Override // i.dl1
    /* renamed from: ۦۖۡ */
    public final void mo4854(int i2) {
        this.f6783 = true;
        this.f6781 = i2;
    }

    @Override // i.dl1
    /* renamed from: ۦۖۢ */
    public final void mo4855(boolean z) {
        this.f6785 = z;
    }

    @Override // i.dl1
    /* renamed from: ۦۖۤ */
    public final void mo4856(int i2) {
        this.f6784 = true;
        this.f6782 = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0130, code lost:
    
        if (((r6.getWidth() + r10[0]) + r5) > r11.right) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0138, code lost:
    
        r13 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x013a, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0136, code lost:
    
        if ((r10[0] - r5) < 0) goto L57;
     */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5871(tk1 tk1Var) {
        boolean z;
        View view;
        go goVar;
        int i2;
        MenuItem menuItem;
        qk1 qk1Var;
        int i3;
        int firstVisiblePosition;
        Context context = this.f6775;
        LayoutInflater from = LayoutInflater.from(context);
        qk1 qk1Var2 = new qk1(tk1Var, from, this.f6773, R.layout.abc_cascading_menu_item_layout);
        if (!isShowing() && this.f6785) {
            qk1Var2.f12363 = true;
        } else if (isShowing()) {
            int size = tk1Var.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = tk1Var.getItem(i4);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i4++;
            }
            qk1Var2.f12363 = z;
        }
        int m4852 = dl1.m4852(qk1Var2, context, this.f6777);
        MenuPopupWindow menuPopupWindow = new MenuPopupWindow(context, null, this.f6776, this.f6772);
        menuPopupWindow.setHoverListener(this.f6788);
        menuPopupWindow.setOnItemClickListener(this);
        menuPopupWindow.setOnDismissListener(this);
        menuPopupWindow.setAnchorView(this.f6790);
        menuPopupWindow.setDropDownGravity(this.f6793);
        menuPopupWindow.setModal(true);
        menuPopupWindow.setInputMethodMode(2);
        menuPopupWindow.setAdapter(qk1Var2);
        menuPopupWindow.setContentWidth(m4852);
        menuPopupWindow.setDropDownGravity(this.f6793);
        ArrayList arrayList = this.f6795;
        if (arrayList.size() > 0) {
            goVar = (go) vs1.m9742(1, arrayList);
            tk1 tk1Var2 = goVar.f6259;
            int size2 = tk1Var2.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = tk1Var2.getItem(i5);
                if (menuItem.hasSubMenu() && tk1Var == menuItem.getSubMenu()) {
                    break;
                } else {
                    i5++;
                }
            }
            if (menuItem == null) {
                view = null;
            } else {
                ListView listView = goVar.f6260.getListView();
                ListAdapter adapter = listView.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i3 = headerViewListAdapter.getHeadersCount();
                    qk1Var = (qk1) headerViewListAdapter.getWrappedAdapter();
                } else {
                    qk1Var = (qk1) adapter;
                    i3 = 0;
                }
                int count = qk1Var.getCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= count) {
                        i6 = -1;
                        break;
                    } else if (menuItem == qk1Var.getItem(i6)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                view = (i6 == -1 || (firstVisiblePosition = (i6 + i3) - listView.getFirstVisiblePosition()) < 0 || firstVisiblePosition >= listView.getChildCount()) ? null : listView.getChildAt(firstVisiblePosition);
            }
        } else {
            view = null;
            goVar = null;
        }
        if (view != null) {
            menuPopupWindow.setTouchModal(false);
            menuPopupWindow.setEnterTransition(null);
            ListView listView2 = ((go) arrayList.get(arrayList.size() - 1)).f6260.getListView();
            int[] iArr = new int[2];
            listView2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.O.getWindowVisibleDisplayFrame(rect);
            if (this.f6791 == 1) {
            }
            boolean z2 = i2 == 1;
            this.f6791 = i2;
            menuPopupWindow.setAnchorView(view);
            if ((this.f6793 & 5) != 5) {
                m4852 = z2 ? view.getWidth() : 0 - m4852;
            } else if (!z2) {
                m4852 = 0 - view.getWidth();
            }
            menuPopupWindow.setHorizontalOffset(m4852);
            menuPopupWindow.setOverlapAnchor(true);
            menuPopupWindow.setVerticalOffset(0);
        } else {
            if (this.f6783) {
                menuPopupWindow.setHorizontalOffset(this.f6781);
            }
            if (this.f6784) {
                menuPopupWindow.setVerticalOffset(this.f6782);
            }
            menuPopupWindow.setEpicenterBounds(this.f4517);
        }
        arrayList.add(new go(menuPopupWindow, tk1Var, this.f6791));
        menuPopupWindow.show();
        ListView listView3 = menuPopupWindow.getListView();
        listView3.setOnKeyListener(this);
        if (goVar == null && this.f6786 && tk1Var.getHeaderTitle() != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) listView3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(tk1Var.getHeaderTitle());
            listView3.addHeaderView(frameLayout, null, false);
            menuPopupWindow.show();
        }
    }

    @Override // i.dl1
    /* renamed from: ۦۖۦ */
    public final void mo4857(PopupWindow.OnDismissListener onDismissListener) {
        this.f6778 = onDismissListener;
    }

    @Override // i.dl1
    /* renamed from: ۦۖۧ */
    public final void mo4858(boolean z) {
        this.f6786 = z;
    }

    @Override // i.dl1
    /* renamed from: ۦۖ۫ */
    public final void mo4859(tk1 tk1Var) {
        tk1Var.addMenuPresenter(this, this.f6775);
        if (isShowing()) {
            m5871(tk1Var);
        } else {
            this.f6794.add(tk1Var);
        }
    }

    @Override // i.dl1
    /* renamed from: ۦۖ۬ */
    public final void mo4860(View view) {
        if (this.f6790 != view) {
            this.f6790 = view;
            this.f6793 = Gravity.getAbsoluteGravity(this.f6792, view.getLayoutDirection());
        }
    }
}
