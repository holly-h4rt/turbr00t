package i;

import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.core.content.ContextCompat;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class tk1 implements Menu {
    private static final String ACTION_VIEW_STATES_KEY = "android:menu:actionviewstates";
    private static final String EXPANDED_ACTION_VIEW_ID = "android:menu:expandedactionview";
    private static final String PRESENTER_KEY = "android:menu:presenters";
    private static final String TAG = "MenuBuilder";
    private static final int[] sCategoryToOrder = {1, 4, 5, 3, 2, 0};
    private rk1 mCallback;
    private final Context mContext;
    private ContextMenu.ContextMenuInfo mCurrentMenuInfo;
    private zk1 mExpandedItem;
    Drawable mHeaderIcon;
    CharSequence mHeaderTitle;
    View mHeaderView;
    private boolean mOverrideVisibleItems;
    private boolean mQwertyMode;
    private final Resources mResources;
    private boolean mShortcutsVisible;
    private int mDefaultShowAsAction = 0;
    private boolean mPreventDispatchingItemsChanged = false;
    private boolean mItemsChangedWhileDispatchPrevented = false;
    private boolean mStructureChangedWhileDispatchPrevented = false;
    private boolean mOptionalIconsVisible = false;
    private boolean mIsClosing = false;
    private ArrayList<zk1> mTempShortcutItemList = new ArrayList<>();
    private CopyOnWriteArrayList<WeakReference<hl1>> mPresenters = new CopyOnWriteArrayList<>();
    private boolean mGroupDividerEnabled = false;
    private ArrayList<zk1> mItems = new ArrayList<>();
    private ArrayList<zk1> mVisibleItems = new ArrayList<>();
    private boolean mIsVisibleItemsStale = true;
    private ArrayList<zk1> mActionItems = new ArrayList<>();
    private ArrayList<zk1> mNonActionItems = new ArrayList<>();
    private boolean mIsActionItemsStale = true;

    public tk1(Context context) {
        this.mContext = context;
        this.mResources = context.getResources();
        m9342(true);
    }

    @Override // android.view.Menu
    public MenuItem add(int i2) {
        return addInternal(0, 0, 0, this.mResources.getString(i2));
    }

    @Override // android.view.Menu
    public MenuItem add(int i2, int i3, int i4, int i5) {
        return addInternal(i2, i3, i4, this.mResources.getString(i5));
    }

    @Override // android.view.Menu
    public MenuItem add(int i2, int i3, int i4, CharSequence charSequence) {
        return addInternal(i2, i3, i4, charSequence);
    }

    @Override // android.view.Menu
    public MenuItem add(CharSequence charSequence) {
        return addInternal(0, 0, 0, charSequence);
    }

    @Override // android.view.Menu
    public int addIntentOptions(int i2, int i3, int i4, ComponentName componentName, Intent[] intentArr, Intent intent, int i5, MenuItem[] menuItemArr) {
        int i6;
        PackageManager packageManager = this.mContext.getPackageManager();
        List<ResolveInfo> queryIntentActivityOptions = packageManager.queryIntentActivityOptions(componentName, intentArr, intent, 0);
        int size = queryIntentActivityOptions != null ? queryIntentActivityOptions.size() : 0;
        if ((i5 & 1) == 0) {
            removeGroup(i2);
        }
        for (int i7 = 0; i7 < size; i7++) {
            ResolveInfo resolveInfo = queryIntentActivityOptions.get(i7);
            int i8 = resolveInfo.specificIndex;
            Intent intent2 = new Intent(i8 < 0 ? intent : intentArr[i8]);
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            intent2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            MenuItem intent3 = add(i2, i3, i4, resolveInfo.loadLabel(packageManager)).setIcon(resolveInfo.loadIcon(packageManager)).setIntent(intent2);
            if (menuItemArr != null && (i6 = resolveInfo.specificIndex) >= 0) {
                menuItemArr[i6] = intent3;
            }
        }
        return size;
    }

    public MenuItem addInternal(int i2, int i3, int i4, CharSequence charSequence) {
        int i5;
        int i6 = ((-65536) & i4) >> 16;
        if (i6 >= 0) {
            int[] iArr = sCategoryToOrder;
            if (i6 < iArr.length) {
                int i7 = (iArr[i6] << 16) | (65535 & i4);
                zk1 zk1Var = new zk1(this, i2, i3, i4, i7, charSequence, this.mDefaultShowAsAction);
                ContextMenu.ContextMenuInfo contextMenuInfo = this.mCurrentMenuInfo;
                if (contextMenuInfo != null) {
                    zk1Var.f17378 = contextMenuInfo;
                }
                ArrayList<zk1> arrayList = this.mItems;
                int size = arrayList.size() - 1;
                while (true) {
                    if (size < 0) {
                        i5 = 0;
                        break;
                    }
                    if (arrayList.get(size).f17370 <= i7) {
                        i5 = size + 1;
                        break;
                    }
                    size--;
                }
                arrayList.add(i5, zk1Var);
                onItemsChanged(true);
                return zk1Var;
            }
        }
        jk.m6316("order does not contain a valid category.");
        return null;
    }

    public void addMenuPresenter(hl1 hl1Var) {
        addMenuPresenter(hl1Var, this.mContext);
    }

    public void addMenuPresenter(hl1 hl1Var, Context context) {
        this.mPresenters.add(new WeakReference<>(hl1Var));
        hl1Var.initForMenu(context, this);
        this.mIsActionItemsStale = true;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i2) {
        return addSubMenu(0, 0, 0, this.mResources.getString(i2));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i2, int i3, int i4, int i5) {
        return addSubMenu(i2, i3, i4, this.mResources.getString(i5));
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(int i2, int i3, int i4, CharSequence charSequence) {
        zk1 zk1Var = (zk1) addInternal(i2, i3, i4, charSequence);
        rj2 rj2Var = new rj2(this.mContext, this, zk1Var);
        zk1Var.f17367 = rj2Var;
        rj2Var.setHeaderTitle(zk1Var.f17368);
        return rj2Var;
    }

    @Override // android.view.Menu
    public SubMenu addSubMenu(CharSequence charSequence) {
        return addSubMenu(0, 0, 0, charSequence);
    }

    public void changeMenuMode() {
        rk1 rk1Var = this.mCallback;
        if (rk1Var != null) {
            rk1Var.onMenuModeChange(this);
        }
    }

    @Override // android.view.Menu
    public void clear() {
        zk1 zk1Var = this.mExpandedItem;
        if (zk1Var != null) {
            collapseItemActionView(zk1Var);
        }
        this.mItems.clear();
        onItemsChanged(true);
    }

    public void clearAll() {
        this.mPreventDispatchingItemsChanged = true;
        clear();
        clearHeader();
        this.mPresenters.clear();
        this.mPreventDispatchingItemsChanged = false;
        this.mItemsChangedWhileDispatchPrevented = false;
        this.mStructureChangedWhileDispatchPrevented = false;
        onItemsChanged(true);
    }

    public void clearHeader() {
        this.mHeaderIcon = null;
        this.mHeaderTitle = null;
        this.mHeaderView = null;
        onItemsChanged(false);
    }

    @Override // android.view.Menu
    public void close() {
        close(true);
    }

    public final void close(boolean z) {
        if (this.mIsClosing) {
            return;
        }
        this.mIsClosing = true;
        Iterator<WeakReference<hl1>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference<hl1> next = it.next();
            hl1 hl1Var = next.get();
            if (hl1Var == null) {
                this.mPresenters.remove(next);
            } else {
                hl1Var.onCloseMenu(this, z);
            }
        }
        this.mIsClosing = false;
    }

    public boolean collapseItemActionView(zk1 zk1Var) {
        boolean z = false;
        if (!this.mPresenters.isEmpty() && this.mExpandedItem == zk1Var) {
            stopDispatchingItemsChanged();
            Iterator<WeakReference<hl1>> it = this.mPresenters.iterator();
            while (it.hasNext()) {
                WeakReference<hl1> next = it.next();
                hl1 hl1Var = next.get();
                if (hl1Var != null) {
                    z = hl1Var.collapseItemActionView(this, zk1Var);
                    if (z) {
                        break;
                    }
                } else {
                    this.mPresenters.remove(next);
                }
            }
            startDispatchingItemsChanged();
            if (z) {
                this.mExpandedItem = null;
            }
        }
        return z;
    }

    public boolean dispatchMenuItemSelected(tk1 tk1Var, MenuItem menuItem) {
        rk1 rk1Var = this.mCallback;
        return rk1Var != null && rk1Var.onMenuItemSelected(tk1Var, menuItem);
    }

    public boolean expandItemActionView(zk1 zk1Var) {
        boolean z = false;
        if (!this.mPresenters.isEmpty()) {
            stopDispatchingItemsChanged();
            Iterator<WeakReference<hl1>> it = this.mPresenters.iterator();
            while (it.hasNext()) {
                WeakReference<hl1> next = it.next();
                hl1 hl1Var = next.get();
                if (hl1Var != null) {
                    z = hl1Var.expandItemActionView(this, zk1Var);
                    if (z) {
                        break;
                    }
                } else {
                    this.mPresenters.remove(next);
                }
            }
            startDispatchingItemsChanged();
            if (z) {
                this.mExpandedItem = zk1Var;
            }
        }
        return z;
    }

    public int findGroupIndex(int i2) {
        return findGroupIndex(i2, 0);
    }

    public int findGroupIndex(int i2, int i3) {
        int size = size();
        if (i3 < 0) {
            i3 = 0;
        }
        while (i3 < size) {
            if (this.mItems.get(i3).f17375 == i2) {
                return i3;
            }
            i3++;
        }
        return -1;
    }

    @Override // android.view.Menu
    public MenuItem findItem(int i2) {
        MenuItem findItem;
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            zk1 zk1Var = this.mItems.get(i3);
            if (zk1Var.f17376 == i2) {
                return zk1Var;
            }
            if (zk1Var.hasSubMenu() && (findItem = zk1Var.f17367.findItem(i2)) != null) {
                return findItem;
            }
        }
        return null;
    }

    public int findItemIndex(int i2) {
        int size = size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.mItems.get(i3).f17376 == i2) {
                return i3;
            }
        }
        return -1;
    }

    public zk1 findItemWithShortcutForKey(int i2, KeyEvent keyEvent) {
        ArrayList<zk1> arrayList = this.mTempShortcutItemList;
        arrayList.clear();
        findItemsWithShortcutForKey(arrayList, i2, keyEvent);
        if (arrayList.isEmpty()) {
            return null;
        }
        int metaState = keyEvent.getMetaState();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        keyEvent.getKeyData(keyData);
        int size = arrayList.size();
        if (size == 1) {
            return arrayList.get(0);
        }
        boolean isQwertyMode = isQwertyMode();
        for (int i3 = 0; i3 < size; i3++) {
            zk1 zk1Var = arrayList.get(i3);
            char c = isQwertyMode ? zk1Var.f17372 : zk1Var.f17374;
            char[] cArr = keyData.meta;
            if ((c == cArr[0] && (metaState & 2) == 0) || ((c == cArr[2] && (metaState & 2) != 0) || (isQwertyMode && c == '\b' && i2 == 67))) {
                return zk1Var;
            }
        }
        return null;
    }

    public void findItemsWithShortcutForKey(List<zk1> list, int i2, KeyEvent keyEvent) {
        char c;
        int i3;
        boolean isQwertyMode = isQwertyMode();
        int modifiers = keyEvent.getModifiers();
        KeyCharacterMap.KeyData keyData = new KeyCharacterMap.KeyData();
        if (keyEvent.getKeyData(keyData) || i2 == 67) {
            int size = this.mItems.size();
            for (int i4 = 0; i4 < size; i4++) {
                zk1 zk1Var = this.mItems.get(i4);
                if (zk1Var.hasSubMenu()) {
                    zk1Var.f17367.findItemsWithShortcutForKey(list, i2, keyEvent);
                }
                if (isQwertyMode) {
                    c = zk1Var.f17372;
                    i3 = zk1Var.f17364;
                } else {
                    c = zk1Var.f17374;
                    i3 = zk1Var.f17371;
                }
                if ((modifiers & 69647) == (i3 & 69647) && c != 0) {
                    char[] cArr = keyData.meta;
                    if ((c == cArr[0] || c == cArr[2] || (isQwertyMode && c == '\b' && i2 == 67)) && zk1Var.isEnabled()) {
                        list.add(zk1Var);
                    }
                }
            }
        }
    }

    public void flagActionItems() {
        ArrayList<zk1> visibleItems = getVisibleItems();
        if (this.mIsActionItemsStale) {
            Iterator<WeakReference<hl1>> it = this.mPresenters.iterator();
            boolean z = false;
            while (it.hasNext()) {
                WeakReference<hl1> next = it.next();
                hl1 hl1Var = next.get();
                if (hl1Var == null) {
                    this.mPresenters.remove(next);
                } else {
                    z |= hl1Var.flagActionItems();
                }
            }
            this.mActionItems.clear();
            this.mNonActionItems.clear();
            if (z) {
                int size = visibleItems.size();
                for (int i2 = 0; i2 < size; i2++) {
                    zk1 zk1Var = visibleItems.get(i2);
                    ((zk1Var.f17380 & 32) == 32 ? this.mActionItems : this.mNonActionItems).add(zk1Var);
                }
            } else {
                this.mNonActionItems.addAll(getVisibleItems());
            }
            this.mIsActionItemsStale = false;
        }
    }

    public ArrayList<zk1> getActionItems() {
        flagActionItems();
        return this.mActionItems;
    }

    public String getActionViewStatesKey() {
        return ACTION_VIEW_STATES_KEY;
    }

    public Context getContext() {
        return this.mContext;
    }

    public zk1 getExpandedItem() {
        return this.mExpandedItem;
    }

    public Drawable getHeaderIcon() {
        return this.mHeaderIcon;
    }

    public CharSequence getHeaderTitle() {
        return this.mHeaderTitle;
    }

    public View getHeaderView() {
        return this.mHeaderView;
    }

    @Override // android.view.Menu
    public MenuItem getItem(int i2) {
        return this.mItems.get(i2);
    }

    public ArrayList<zk1> getNonActionItems() {
        flagActionItems();
        return this.mNonActionItems;
    }

    public boolean getOptionalIconsVisible() {
        return this.mOptionalIconsVisible;
    }

    public Resources getResources() {
        return this.mResources;
    }

    public tk1 getRootMenu() {
        return this;
    }

    public ArrayList<zk1> getVisibleItems() {
        boolean z = this.mIsVisibleItemsStale;
        ArrayList<zk1> arrayList = this.mVisibleItems;
        if (!z) {
            return arrayList;
        }
        arrayList.clear();
        int size = this.mItems.size();
        for (int i2 = 0; i2 < size; i2++) {
            zk1 zk1Var = this.mItems.get(i2);
            if (zk1Var.isVisible()) {
                this.mVisibleItems.add(zk1Var);
            }
        }
        this.mIsVisibleItemsStale = false;
        this.mIsActionItemsStale = true;
        return this.mVisibleItems;
    }

    @Override // android.view.Menu
    public boolean hasVisibleItems() {
        if (this.mOverrideVisibleItems) {
            return true;
        }
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            if (this.mItems.get(i2).isVisible()) {
                return true;
            }
        }
        return false;
    }

    public boolean isDispatchingItemsChanged() {
        return !this.mPreventDispatchingItemsChanged;
    }

    public boolean isGroupDividerEnabled() {
        return this.mGroupDividerEnabled;
    }

    public boolean isQwertyMode() {
        return this.mQwertyMode;
    }

    @Override // android.view.Menu
    public boolean isShortcutKey(int i2, KeyEvent keyEvent) {
        return findItemWithShortcutForKey(i2, keyEvent) != null;
    }

    public boolean isShortcutsVisible() {
        return this.mShortcutsVisible;
    }

    public void onItemActionRequestChanged(zk1 zk1Var) {
        this.mIsActionItemsStale = true;
        onItemsChanged(true);
    }

    public void onItemVisibleChanged(zk1 zk1Var) {
        this.mIsVisibleItemsStale = true;
        onItemsChanged(true);
    }

    public void onItemsChanged(boolean z) {
        if (this.mPreventDispatchingItemsChanged) {
            this.mItemsChangedWhileDispatchPrevented = true;
            if (z) {
                this.mStructureChangedWhileDispatchPrevented = true;
                return;
            }
            return;
        }
        if (z) {
            this.mIsVisibleItemsStale = true;
            this.mIsActionItemsStale = true;
        }
        if (this.mPresenters.isEmpty()) {
            return;
        }
        stopDispatchingItemsChanged();
        Iterator<WeakReference<hl1>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference<hl1> next = it.next();
            hl1 hl1Var = next.get();
            if (hl1Var == null) {
                this.mPresenters.remove(next);
            } else {
                hl1Var.updateMenuView(z);
            }
        }
        startDispatchingItemsChanged();
    }

    @Override // android.view.Menu
    public boolean performIdentifierAction(int i2, int i3) {
        return performItemAction(findItem(i2), i3);
    }

    public boolean performItemAction(MenuItem menuItem, int i2) {
        return performItemAction(menuItem, null, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0051, code lost:
    
        if (r1 != false) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00bc, code lost:
    
        close(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005d, code lost:
    
        if ((r9 & 1) == 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00ba, code lost:
    
        if (r1 == false) goto L63;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean performItemAction(MenuItem menuItem, hl1 hl1Var, int i2) {
        boolean z;
        zk1 zk1Var = (zk1) menuItem;
        if (zk1Var == null || !zk1Var.isEnabled()) {
            return false;
        }
        tk1 tk1Var = zk1Var.f17363;
        MenuItem.OnMenuItemClickListener onMenuItemClickListener = zk1Var.f17366;
        if ((onMenuItemClickListener == null || !onMenuItemClickListener.onMenuItemClick(zk1Var)) && !tk1Var.dispatchMenuItemSelected(tk1Var, zk1Var)) {
            if (zk1Var.f17373 != null) {
                try {
                    tk1Var.getContext().startActivity(zk1Var.f17373);
                } catch (ActivityNotFoundException unused) {
                }
            }
            m2 m2Var = zk1Var.f17382;
            if (m2Var == null || !m2Var.onPerformDefaultAction()) {
                z = false;
                m2 m2Var2 = zk1Var.f17382;
                boolean z2 = m2Var2 == null && m2Var2.hasSubMenu();
                if (!zk1Var.m10417()) {
                    z |= zk1Var.expandActionView();
                } else if (zk1Var.hasSubMenu() || z2) {
                    if ((i2 & 4) == 0) {
                        close(false);
                    }
                    if (!zk1Var.hasSubMenu()) {
                        rj2 rj2Var = new rj2(getContext(), this, zk1Var);
                        zk1Var.f17367 = rj2Var;
                        rj2Var.setHeaderTitle(zk1Var.f17368);
                    }
                    rj2 rj2Var2 = zk1Var.f17367;
                    if (z2) {
                        m2Var2.onPrepareSubMenu(rj2Var2);
                    }
                    if (!this.mPresenters.isEmpty()) {
                        r0 = hl1Var != null ? hl1Var.onSubMenuSelected(rj2Var2) : false;
                        Iterator<WeakReference<hl1>> it = this.mPresenters.iterator();
                        while (it.hasNext()) {
                            WeakReference<hl1> next = it.next();
                            hl1 hl1Var2 = next.get();
                            if (hl1Var2 == null) {
                                this.mPresenters.remove(next);
                            } else if (!r0) {
                                r0 = hl1Var2.onSubMenuSelected(rj2Var2);
                            }
                        }
                    }
                    z |= r0;
                }
                return z;
            }
        }
        z = true;
        m2 m2Var22 = zk1Var.f17382;
        if (m2Var22 == null) {
        }
        if (!zk1Var.m10417()) {
        }
        return z;
    }

    @Override // android.view.Menu
    public boolean performShortcut(int i2, KeyEvent keyEvent, int i3) {
        zk1 findItemWithShortcutForKey = findItemWithShortcutForKey(i2, keyEvent);
        boolean performItemAction = findItemWithShortcutForKey != null ? performItemAction(findItemWithShortcutForKey, i3) : false;
        if ((i3 & 2) != 0) {
            close(true);
        }
        return performItemAction;
    }

    @Override // android.view.Menu
    public void removeGroup(int i2) {
        int findGroupIndex = findGroupIndex(i2);
        if (findGroupIndex >= 0) {
            int size = this.mItems.size() - findGroupIndex;
            int i3 = 0;
            while (true) {
                int i4 = i3 + 1;
                if (i3 >= size || this.mItems.get(findGroupIndex).f17375 != i2) {
                    break;
                }
                m9341(findGroupIndex, false);
                i3 = i4;
            }
            onItemsChanged(true);
        }
    }

    @Override // android.view.Menu
    public void removeItem(int i2) {
        m9341(findItemIndex(i2), true);
    }

    public void removeItemAt(int i2) {
        m9341(i2, true);
    }

    public void removeMenuPresenter(hl1 hl1Var) {
        Iterator<WeakReference<hl1>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference<hl1> next = it.next();
            hl1 hl1Var2 = next.get();
            if (hl1Var2 == null || hl1Var2 == hl1Var) {
                this.mPresenters.remove(next);
            }
        }
    }

    public void restoreActionViewStates(Bundle bundle) {
        MenuItem findItem;
        if (bundle != null) {
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray(getActionViewStatesKey());
            int size = size();
            for (int i2 = 0; i2 < size; i2++) {
                MenuItem item = getItem(i2);
                View actionView = item.getActionView();
                if (actionView != null && actionView.getId() != -1) {
                    actionView.restoreHierarchyState(sparseParcelableArray);
                }
                if (item.hasSubMenu()) {
                    ((rj2) item.getSubMenu()).restoreActionViewStates(bundle);
                }
            }
            int i3 = bundle.getInt(EXPANDED_ACTION_VIEW_ID);
            if (i3 <= 0 || (findItem = findItem(i3)) == null) {
                return;
            }
            findItem.expandActionView();
        }
    }

    public void restorePresenterStates(Bundle bundle) {
        Parcelable parcelable;
        SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(PRESENTER_KEY);
        if (sparseParcelableArray == null || this.mPresenters.isEmpty()) {
            return;
        }
        Iterator<WeakReference<hl1>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference<hl1> next = it.next();
            hl1 hl1Var = next.get();
            if (hl1Var == null) {
                this.mPresenters.remove(next);
            } else {
                int id = hl1Var.getId();
                if (id > 0 && (parcelable = (Parcelable) sparseParcelableArray.get(id)) != null) {
                    hl1Var.onRestoreInstanceState(parcelable);
                }
            }
        }
    }

    public void saveActionViewStates(Bundle bundle) {
        int size = size();
        SparseArray<? extends Parcelable> sparseArray = null;
        for (int i2 = 0; i2 < size; i2++) {
            MenuItem item = getItem(i2);
            View actionView = item.getActionView();
            if (actionView != null && actionView.getId() != -1) {
                if (sparseArray == null) {
                    sparseArray = new SparseArray<>();
                }
                actionView.saveHierarchyState(sparseArray);
                if (item.isActionViewExpanded()) {
                    bundle.putInt(EXPANDED_ACTION_VIEW_ID, item.getItemId());
                }
            }
            if (item.hasSubMenu()) {
                ((rj2) item.getSubMenu()).saveActionViewStates(bundle);
            }
        }
        if (sparseArray != null) {
            bundle.putSparseParcelableArray(getActionViewStatesKey(), sparseArray);
        }
    }

    public void savePresenterStates(Bundle bundle) {
        Parcelable onSaveInstanceState;
        if (this.mPresenters.isEmpty()) {
            return;
        }
        SparseArray<? extends Parcelable> sparseArray = new SparseArray<>();
        Iterator<WeakReference<hl1>> it = this.mPresenters.iterator();
        while (it.hasNext()) {
            WeakReference<hl1> next = it.next();
            hl1 hl1Var = next.get();
            if (hl1Var == null) {
                this.mPresenters.remove(next);
            } else {
                int id = hl1Var.getId();
                if (id > 0 && (onSaveInstanceState = hl1Var.onSaveInstanceState()) != null) {
                    sparseArray.put(id, onSaveInstanceState);
                }
            }
        }
        bundle.putSparseParcelableArray(PRESENTER_KEY, sparseArray);
    }

    public void setCallback(rk1 rk1Var) {
        this.mCallback = rk1Var;
    }

    public void setCurrentMenuInfo(ContextMenu.ContextMenuInfo contextMenuInfo) {
        this.mCurrentMenuInfo = contextMenuInfo;
    }

    public tk1 setDefaultShowAsAction(int i2) {
        this.mDefaultShowAsAction = i2;
        return this;
    }

    public void setExclusiveItemChecked(MenuItem menuItem) {
        int groupId = menuItem.getGroupId();
        int size = this.mItems.size();
        stopDispatchingItemsChanged();
        for (int i2 = 0; i2 < size; i2++) {
            zk1 zk1Var = this.mItems.get(i2);
            if (zk1Var.f17375 == groupId && (zk1Var.f17380 & 4) != 0 && zk1Var.isCheckable()) {
                boolean z = zk1Var == menuItem;
                int i3 = zk1Var.f17380;
                int i4 = (z ? 2 : 0) | (i3 & (-3));
                zk1Var.f17380 = i4;
                if (i3 != i4) {
                    zk1Var.f17363.onItemsChanged(false);
                }
            }
        }
        startDispatchingItemsChanged();
    }

    @Override // android.view.Menu
    public void setGroupCheckable(int i2, boolean z, boolean z2) {
        int size = this.mItems.size();
        for (int i3 = 0; i3 < size; i3++) {
            zk1 zk1Var = this.mItems.get(i3);
            if (zk1Var.f17375 == i2) {
                zk1Var.m10418(z2);
                zk1Var.setCheckable(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupDividerEnabled(boolean z) {
        this.mGroupDividerEnabled = z;
    }

    @Override // android.view.Menu
    public void setGroupEnabled(int i2, boolean z) {
        int size = this.mItems.size();
        for (int i3 = 0; i3 < size; i3++) {
            zk1 zk1Var = this.mItems.get(i3);
            if (zk1Var.f17375 == i2) {
                zk1Var.setEnabled(z);
            }
        }
    }

    @Override // android.view.Menu
    public void setGroupVisible(int i2, boolean z) {
        int size = this.mItems.size();
        boolean z2 = false;
        for (int i3 = 0; i3 < size; i3++) {
            zk1 zk1Var = this.mItems.get(i3);
            if (zk1Var.f17375 == i2) {
                int i4 = zk1Var.f17380;
                int i5 = (i4 & (-9)) | (z ? 0 : 8);
                zk1Var.f17380 = i5;
                if (i4 != i5) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            onItemsChanged(true);
        }
    }

    public tk1 setHeaderIconInt(int i2) {
        m9340(0, null, i2, null, null);
        return this;
    }

    public tk1 setHeaderIconInt(Drawable drawable) {
        m9340(0, null, 0, drawable, null);
        return this;
    }

    public tk1 setHeaderTitleInt(int i2) {
        m9340(i2, null, 0, null, null);
        return this;
    }

    public tk1 setHeaderTitleInt(CharSequence charSequence) {
        m9340(0, charSequence, 0, null, null);
        return this;
    }

    public tk1 setHeaderViewInt(View view) {
        m9340(0, null, 0, null, view);
        return this;
    }

    public void setOptionalIconsVisible(boolean z) {
        this.mOptionalIconsVisible = z;
    }

    public void setOverrideVisibleItems(boolean z) {
        this.mOverrideVisibleItems = z;
    }

    @Override // android.view.Menu
    public void setQwertyMode(boolean z) {
        this.mQwertyMode = z;
        onItemsChanged(false);
    }

    public void setShortcutsVisible(boolean z) {
        if (this.mShortcutsVisible != z) {
            m9342(z);
            onItemsChanged(false);
        }
    }

    @Override // android.view.Menu
    public int size() {
        return this.mItems.size();
    }

    public void startDispatchingItemsChanged() {
        this.mPreventDispatchingItemsChanged = false;
        if (this.mItemsChangedWhileDispatchPrevented) {
            this.mItemsChangedWhileDispatchPrevented = false;
            onItemsChanged(this.mStructureChangedWhileDispatchPrevented);
        }
    }

    public void stopDispatchingItemsChanged() {
        if (this.mPreventDispatchingItemsChanged) {
            return;
        }
        this.mPreventDispatchingItemsChanged = true;
        this.mItemsChangedWhileDispatchPrevented = false;
        this.mStructureChangedWhileDispatchPrevented = false;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m9340(int i2, CharSequence charSequence, int i3, Drawable drawable, View view) {
        Resources resources = getResources();
        if (view != null) {
            this.mHeaderView = view;
            this.mHeaderTitle = null;
            this.mHeaderIcon = null;
        } else {
            if (i2 > 0) {
                this.mHeaderTitle = resources.getText(i2);
            } else if (charSequence != null) {
                this.mHeaderTitle = charSequence;
            }
            if (i3 > 0) {
                this.mHeaderIcon = ContextCompat.getDrawable(getContext(), i3);
            } else if (drawable != null) {
                this.mHeaderIcon = drawable;
            }
            this.mHeaderView = null;
        }
        onItemsChanged(false);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m9341(int i2, boolean z) {
        if (i2 < 0 || i2 >= this.mItems.size()) {
            return;
        }
        this.mItems.remove(i2);
        if (z) {
            onItemsChanged(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x0017, code lost:
    
        if (i.i7.m6060(android.view.ViewConfiguration.get(r1.mContext)) != false) goto L8;
     */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m9342(boolean z) {
        boolean z2;
        if (z) {
            z2 = true;
            if (this.mResources.getConfiguration().keyboard != 1) {
            }
        }
        z2 = false;
        this.mShortcutsVisible = z2;
    }
}
