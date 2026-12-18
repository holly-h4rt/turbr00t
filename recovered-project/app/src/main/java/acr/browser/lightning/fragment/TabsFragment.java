package acr.browser.lightning.fragment;

import acr.browser.lightning.activity.TabsManager;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.browser.TabsView;
import acr.browser.lightning.controller.UIController;
import acr.browser.lightning.fragment.anim.HorizontalItemAnimator;
import acr.browser.lightning.fragment.anim.VerticalItemAnimator;
import acr.browser.lightning.utils.Animate;
import acr.browser.lightning.utils.DrawableUtils;
import acr.browser.lightning.utils.ThemeUtils;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.BackgroundDrawable;
import acr.browser.lightning.view.ItemTouchHelperAdapter;
import acr.browser.lightning.view.ItemTouchHelperViewHolder;
import acr.browser.lightning.view.LightningView;
import acr.browser.lightning.view.SimpleItemTouchHelperCallback;
import acr.browser.lightning.view.SnackView;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.m;
import androidx.recyclerview.widget.y;
import com.rengwuxian.materialedittext.EImageView;
import com.turbr00t.idm.R;
import i.ay2;
import i.d43;
import i.ff2;
import i.i63;
import i.m31;
import i.n01;
import i.ol;
import i.q31;
import i.u53;
import i.vs1;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Pattern;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class TabsFragment extends MyFragment implements View.OnClickListener, View.OnLongClickListener, TabsView, SnackView.VisibilityCallback {
    private View mActionBack;
    private EImageView mActionBackIcon;
    private View mActionForward;
    private EImageView mActionForwardIcon;
    private boolean mBottomAddressBar;

    @Inject
    ol mBus;
    private boolean mDarkTheme;
    private int mDisableIconColor;
    private TextView mHeader;
    private int mIconColor;
    private boolean mIsIncognito;
    private SimpleDateFormat mPageLoadedDateTimeFormat;
    private SimpleDateFormat mPageLoadedTimeFormat;
    private Locale mPageLoadedTimeLocale;
    private TimeZone mPageLoadedTimeZone;
    private RecyclerView mRecyclerView;
    private ImageView mSearchTabsIcon;
    private boolean mShowInNavigationDrawer;
    private View mTabHeaderButton;
    private ImageView mTabHeaderIcon;
    private LightningViewAdapter mTabsAdapter;
    private TabsManager mTabsManager;
    private UIController mUiController;
    private SnackView tab_drawer_undo_view;
    private static final String TAG = "TabsFragment";
    public static final String VERTICAL_MODE = vs1.m9737(TAG, ".VERTICAL_MODE");
    public static final String IS_INCOGNITO = vs1.m9737(TAG, ".IS_INCOGNITO");
    public static final String IS_BOTTOM_ADDRESS_BAR = vs1.m9737(TAG, ".IS_BOTTOM_ADDRESS_BAR");
    private static final Object TAB_SELECTION_PAYLOAD = new Object();
    private boolean mColorMode = true;
    private final LinkedHashSet<Integer> selectedTabIds = new LinkedHashSet<>();
    private boolean setIconColor = true;
    private int mCurrentTabBackgroundColor = 0;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class LightningViewAdapter extends m implements ItemTouchHelperAdapter {
        private static final float DESATURATED = 0.5f;
        private final Drawable mBackgroundTabDrawable;
        private ColorMatrix mColorMatrix;
        private final int mDragTouchSlop;
        private final boolean mDrawerTabs;
        private ColorFilter mFilter;
        private final Bitmap mForegroundTabBitmap;
        private final int mLayoutResourceId;
        private Paint mPaint;
        private boolean pendingLongPressSelectionDragged;
        private Integer pendingLongPressSelectionTabId;
        private boolean settled = true;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class LightningViewHolder extends y implements View.OnClickListener, View.OnLongClickListener, ItemTouchHelperViewHolder {
            final ImageView exit;
            final FrameLayout exitButton;
            final ImageView favicon;
            final LinearLayout layout;
            final TextView positionTab;
            final TextView txtLoadedTime;
            final TextView txtTitle;

            public LightningViewHolder(View view) {
                super(view);
                TextView textView = (TextView) view.findViewById(R.id.positionTab);
                this.positionTab = textView;
                TextView textView2 = (TextView) view.findViewById(R.id.textTab);
                this.txtTitle = textView2;
                TextView textView3 = (TextView) view.findViewById(R.id.loadedTimeTab);
                this.txtLoadedTime = textView3;
                Integer m7854 = d43.m4567(TabsFragment.this.getActivity()).m7854(null);
                if (m7854 != null) {
                    textView2.setTextColor(m7854.intValue());
                    textView.setTextColor(m7854.intValue());
                    if (textView3 != null) {
                        textView3.setTextColor(m7854.intValue());
                    }
                }
                this.favicon = (ImageView) view.findViewById(R.id.faviconTab);
                ImageView imageView = (ImageView) view.findViewById(R.id.deleteButton);
                this.exit = imageView;
                LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.tab_item_background);
                this.layout = linearLayout;
                FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.deleteAction);
                this.exitButton = frameLayout;
                if (TabsFragment.this.setIconColor) {
                    imageView.setColorFilter(TabsFragment.this.mIconColor, PorterDuff.Mode.SRC_IN);
                }
                frameLayout.setOnClickListener(this);
                if (LightningViewAdapter.this.mDrawerTabs) {
                    frameLayout.setOnLongClickListener(this);
                }
                linearLayout.setOnClickListener(this);
                linearLayout.setOnLongClickListener(this);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int adapterPosition = getAdapterPosition();
                if (TabsFragment.this.isValidTabPosition(adapterPosition)) {
                    if (LightningViewAdapter.this.mDrawerTabs && TabsFragment.this.isTabSelectionMode()) {
                        TabsFragment.this.toggleTabSelection(adapterPosition);
                        return;
                    }
                    if (view == this.exitButton) {
                        TabsFragment.this.mUiController.tabCloseClicked(adapterPosition);
                    }
                    if (view == this.layout) {
                        TabsFragment.this.mUiController.tabClicked(adapterPosition, Animate.NONE);
                    }
                }
            }

            @Override // acr.browser.lightning.view.ItemTouchHelperViewHolder
            public void onItemClear() {
                if (this.layout.getBackground() instanceof BackgroundDrawable) {
                    ((BackgroundDrawable) this.layout.getBackground()).setBaseColor(0);
                }
            }

            @Override // acr.browser.lightning.view.ItemTouchHelperViewHolder
            public void onItemSelected() {
                if (LightningViewAdapter.this.mDrawerTabs && (this.layout.getBackground() instanceof BackgroundDrawable)) {
                    Integer m7860 = d43.m4567(TabsFragment.this.getActivity()).m7860(null);
                    ((BackgroundDrawable) this.layout.getBackground()).setBaseColor(m7860 != null ? m7860.intValue() : ThemeUtils.getColor(this.layout.getContext(), R.attr.drawerBackground));
                }
            }

            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                int adapterPosition = getAdapterPosition();
                if (TabsFragment.this.isValidTabPosition(adapterPosition)) {
                    boolean z = LightningViewAdapter.this.mDrawerTabs;
                    LightningViewAdapter lightningViewAdapter = LightningViewAdapter.this;
                    if (z) {
                        if (!TabsFragment.this.canStartTabReorder()) {
                            TabsFragment.this.selectTabRange(adapterPosition);
                        }
                    } else if (!d43.m4567(TabsFragment.this.getActivity()).f11384) {
                        TabsFragment.this.mUiController.showCloseDialog(adapterPosition, false, true);
                    }
                }
                return true;
            }
        }

        public LightningViewAdapter(boolean z) {
            this.mLayoutResourceId = z ? R.layout.tab_list_item : R.layout.tab_list_item_horizontal;
            this.mDrawerTabs = z;
            this.mDragTouchSlop = ViewConfiguration.get(TabsFragment.this.requireContext()).getScaledTouchSlop();
            if (z) {
                this.mBackgroundTabDrawable = null;
                this.mForegroundTabBitmap = null;
                return;
            }
            int mixTwoColors = Utils.mixTwoColors(ThemeUtils.getPrimaryColor(TabsFragment.this.getContext()), -16777216, 0.75f);
            int dpToPx = Utils.dpToPx(175.0f);
            int dpToPx2 = Utils.dpToPx(30.0f);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            Bitmap createBitmap = Bitmap.createBitmap(dpToPx, dpToPx2, config);
            Utils.drawTrapezoid(new Canvas(createBitmap), mixTwoColors, true);
            this.mBackgroundTabDrawable = new BitmapDrawable(TabsFragment.this.getResources(), createBitmap);
            int primaryColor = ThemeUtils.getPrimaryColor(TabsFragment.this.getContext());
            Bitmap createBitmap2 = Bitmap.createBitmap(Utils.dpToPx(175.0f), Utils.dpToPx(30.0f), config);
            this.mForegroundTabBitmap = createBitmap2;
            Utils.drawTrapezoid(new Canvas(createBitmap2), primaryColor, false);
        }

        private void clearPendingLongPressSelection() {
            this.pendingLongPressSelectionTabId = null;
            this.pendingLongPressSelectionDragged = false;
        }

        private void finishPendingLongPressSelection() {
            Integer num = this.pendingLongPressSelectionTabId;
            boolean z = (num == null || this.pendingLongPressSelectionDragged || TabsFragment.this.isTabSelectionMode()) ? false : true;
            clearPendingLongPressSelection();
            if (z) {
                int tabIndexById = TabsFragment.this.getTabsManager().getTabIndexById(num.intValue());
                if (TabsFragment.this.isValidTabPosition(tabIndexById)) {
                    TabsFragment.this.selectTabRange(tabIndexById);
                }
            }
        }

        private void updateTabLoadedTime(LightningViewHolder lightningViewHolder, LightningView lightningView) {
            int i2;
            if (!this.mDrawerTabs || lightningViewHolder.txtLoadedTime == null) {
                return;
            }
            long pageLoadedTime = lightningView.getPageLoadedTime();
            if (pageLoadedTime <= 0 || !d43.m4567(TabsFragment.this.getActivity()).f11362) {
                lightningViewHolder.txtLoadedTime.setText((CharSequence) null);
                i2 = 8;
            } else {
                lightningViewHolder.txtLoadedTime.setTextColor(lightningViewHolder.txtTitle.getCurrentTextColor());
                lightningViewHolder.txtLoadedTime.setText(TabsFragment.this.formatPageLoadedTime(pageLoadedTime));
                i2 = 0;
            }
            lightningViewHolder.txtLoadedTime.setVisibility(i2);
        }

        private void updateTabSelectionIndicator(LightningViewHolder lightningViewHolder, LightningView lightningView) {
            int i2;
            boolean isTabSelectionMode = TabsFragment.this.isTabSelectionMode();
            boolean z = isTabSelectionMode && TabsFragment.this.selectedTabIds.contains(Integer.valueOf(lightningView.getId()));
            ImageView imageView = lightningViewHolder.exit;
            if (isTabSelectionMode) {
                boolean z2 = TabsFragment.this.mDarkTheme;
                i2 = z ? z2 ? R.drawable.ic_action_ic_done_dark : R.drawable.ic_action_ic_done_light : z2 ? R.drawable.ic_action_selection_dark : R.drawable.ic_action_selection_light;
            } else {
                i2 = R.drawable.ic_action_delete;
            }
            imageView.setImageResource(i2);
            lightningViewHolder.exitButton.setContentDescription(TabsFragment.this.getString(isTabSelectionMode ? z ? R.string.deselect : R.string.select : R.string.action_delete));
            lightningViewHolder.exit.setContentDescription(lightningViewHolder.exitButton.getContentDescription());
            if (TabsFragment.this.setIconColor) {
                lightningViewHolder.exit.setColorFilter(TabsFragment.this.mIconColor, PorterDuff.Mode.SRC_IN);
            }
        }

        public Bitmap getDesaturatedBitmap(Bitmap bitmap) {
            try {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                Canvas canvas = new Canvas(createBitmap);
                if (this.mColorMatrix == null || this.mFilter == null || this.mPaint == null) {
                    this.mPaint = new Paint();
                    ColorMatrix colorMatrix = new ColorMatrix();
                    this.mColorMatrix = colorMatrix;
                    colorMatrix.setSaturation(DESATURATED);
                    ColorMatrixColorFilter colorMatrixColorFilter = new ColorMatrixColorFilter(this.mColorMatrix);
                    this.mFilter = colorMatrixColorFilter;
                    this.mPaint.setColorFilter(colorMatrixColorFilter);
                }
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, this.mPaint);
                return createBitmap;
            } catch (Throwable unused) {
                return bitmap;
            }
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return TabsFragment.this.getTabsManager().size();
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public boolean isItemViewSwipeEnabled() {
            return false;
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public boolean isLongPressDragEnabled() {
            return TabsFragment.this.canStartTabReorder();
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public boolean isMovable(int i2) {
            return !TabsFragment.this.isTabSelectionMode() && TabsFragment.this.getTabsManager().size() > 1;
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(LightningViewHolder lightningViewHolder, int i2) {
            ImageView imageView;
            lightningViewHolder.exitButton.setTag(Integer.valueOf(i2));
            FrameLayout frameLayout = lightningViewHolder.exitButton;
            u53 u53Var = i63.f7043;
            frameLayout.jumpDrawablesToCurrentState();
            LightningView tabAtPosition = TabsFragment.this.getTabsManager().getTabAtPosition(i2);
            if (tabAtPosition != null) {
                lightningViewHolder.positionTab.setText((i2 + 1) + ".");
                lightningViewHolder.txtTitle.setText(tabAtPosition.getTitle());
                Bitmap favicon = tabAtPosition.getFavicon();
                BitmapDrawable bitmapDrawable = null;
                if (tabAtPosition.hasFavicon()) {
                    lightningViewHolder.favicon.clearColorFilter();
                } else {
                    try {
                        Integer m7861 = d43.m4567(TabsFragment.this.getActivity()).m7861(null);
                        if (m7861 != null) {
                            lightningViewHolder.favicon.setColorFilter(m7861.intValue());
                        }
                    } catch (Throwable unused) {
                    }
                }
                if (tabAtPosition.isForegroundTab()) {
                    if (!this.mDrawerTabs) {
                        bitmapDrawable = new BitmapDrawable(TabsFragment.this.getResources(), this.mForegroundTabBitmap);
                        if (!TabsFragment.this.mIsIncognito && TabsFragment.this.mColorMode) {
                            bitmapDrawable.setColorFilter(TabsFragment.this.mUiController.getUiColor(), PorterDuff.Mode.SRC_IN);
                        }
                    }
                    if (!TabsFragment.this.mIsIncognito && TabsFragment.this.mColorMode) {
                        TabsFragment.this.mUiController.changeToolbarBackground(favicon, bitmapDrawable);
                    }
                    lightningViewHolder.txtTitle.setTextAppearance(R.style.selectedTab);
                    if (!this.mDrawerTabs) {
                        DrawableUtils.setBackground(lightningViewHolder.layout, bitmapDrawable);
                    }
                    imageView = lightningViewHolder.favicon;
                } else {
                    lightningViewHolder.txtTitle.setTextAppearance(R.style.normalTab);
                    if (!this.mDrawerTabs) {
                        DrawableUtils.setBackground(lightningViewHolder.layout, this.mBackgroundTabDrawable);
                    }
                    imageView = lightningViewHolder.favicon;
                    favicon = getDesaturatedBitmap(favicon);
                }
                imageView.setImageBitmap(favicon);
                if (this.mDrawerTabs) {
                    BackgroundDrawable backgroundDrawable = (BackgroundDrawable) lightningViewHolder.layout.getBackground();
                    backgroundDrawable.setCrossFadeEnabled(false);
                    if (tabAtPosition.isForegroundTab()) {
                        backgroundDrawable.startTransition(m31.DEFAULT_DRAG_ANIMATION_DURATION);
                    } else {
                        backgroundDrawable.resetTransition();
                    }
                    updateTabLoadedTime(lightningViewHolder, tabAtPosition);
                    updateTabSelectionIndicator(lightningViewHolder, tabAtPosition);
                }
            }
        }

        public void onBindViewHolder(LightningViewHolder lightningViewHolder, int i2, List<Object> list) {
            if (!this.mDrawerTabs || !list.contains(TabsFragment.TAB_SELECTION_PAYLOAD)) {
                onBindViewHolder(lightningViewHolder, i2);
                return;
            }
            LightningView tabAtPosition = TabsFragment.this.getTabsManager().getTabAtPosition(i2);
            if (tabAtPosition != null) {
                updateTabSelectionIndicator(lightningViewHolder, tabAtPosition);
            }
        }

        @Override // androidx.recyclerview.widget.m
        public /* bridge */ /* synthetic */ void onBindViewHolder(y yVar, int i2, List list) {
            onBindViewHolder((LightningViewHolder) yVar, i2, (List<Object>) list);
        }

        @Override // androidx.recyclerview.widget.m
        public LightningViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(this.mLayoutResourceId, viewGroup, false);
            if (this.mDrawerTabs) {
                DrawableUtils.setBackground(inflate, TabsFragment.this.mCurrentTabBackgroundColor != 0 ? new BackgroundDrawable(inflate.getContext(), Integer.valueOf(TabsFragment.this.mCurrentTabBackgroundColor), true) : new BackgroundDrawable(inflate.getContext(), d43.m4567(inflate.getContext()).m7860(null), false));
            }
            return new LightningViewHolder(inflate);
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public void onItemClear(int i2) {
            finishPendingLongPressSelection();
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public void onItemDismiss(int i2) {
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public void onItemDragMoved(int i2, float f, float f2) {
            if (this.pendingLongPressSelectionTabId != null) {
                if (Math.abs(f) > this.mDragTouchSlop || Math.abs(f2) > this.mDragTouchSlop) {
                    this.pendingLongPressSelectionDragged = true;
                }
            }
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public void onItemDragStarted(int i2) {
            LightningView tabAtPosition;
            if (!this.mDrawerTabs || !TabsFragment.this.canStartTabReorder() || !TabsFragment.this.isValidTabPosition(i2) || (tabAtPosition = TabsFragment.this.getTabsManager().getTabAtPosition(i2)) == null) {
                clearPendingLongPressSelection();
            } else {
                this.pendingLongPressSelectionTabId = Integer.valueOf(tabAtPosition.getId());
                this.pendingLongPressSelectionDragged = false;
            }
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public void onItemIdle() {
            if (this.settled) {
                return;
            }
            this.settled = true;
            TabsFragment.this.getTabsManager().saveTabOrder(TabsFragment.this.mIsIncognito);
            if (getItemCount() > 0) {
                notifyItemRangeChanged(0, getItemCount());
            }
        }

        @Override // acr.browser.lightning.view.ItemTouchHelperAdapter
        public boolean onItemMove(int i2, int i3) {
            if (TabsFragment.this.isTabSelectionMode()) {
                return false;
            }
            this.pendingLongPressSelectionDragged = true;
            this.settled = false;
            TabsFragment.this.getTabsManager().swap(i2, i3);
            notifyItemMoved(i2, i3);
            notifyItemChanged(i2);
            notifyItemChanged(i3);
            if (d43.m4567(TabsFragment.this.getActivity()).f11366) {
                TabsFragment.this.mUiController.updateTabNumber(TabsFragment.this.getTabsManager().size());
            }
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class TabHolder implements n01 {
        private boolean selected;
        private final LightningView tab;
        private final String title;
        private final String url;

        public TabHolder(LightningView lightningView) {
            this.tab = lightningView;
            this.title = lightningView.getTitle();
            String urlForDisplayOnly = lightningView.getUrlForDisplayOnly();
            this.url = (TextUtils.isEmpty(urlForDisplayOnly) || ay2.m3571(urlForDisplayOnly)) ? "" : urlForDisplayOnly;
        }

        @Override // i.n01
        public Bitmap getIconBitmap() {
            return this.tab.getFavicon();
        }

        @Override // i.n01
        public Drawable getIconDrawable() {
            return null;
        }

        @Override // i.n01
        public CharSequence getName() {
            return this.title;
        }

        @Override // i.n01
        public CharSequence getSubName() {
            return this.url;
        }

        @Override // i.n01
        public boolean isMatch(Pattern pattern) {
            if (pattern == null) {
                return true;
            }
            if (TextUtils.isEmpty(this.title) || !pattern.matcher(this.title).find()) {
                return !TextUtils.isEmpty(this.url) && pattern.matcher(this.url).find();
            }
            return true;
        }

        @Override // i.n01
        public boolean isSelected() {
            return this.selected;
        }

        @Override // i.n01
        public void setSelected(boolean z) {
            this.selected = z;
        }
    }

    public TabsFragment() {
        BrowserApp.getAppComponent().inject(this);
    }

    private void addSelectedTabIdAsLatest(int i2) {
        this.selectedTabIds.remove(Integer.valueOf(i2));
        this.selectedTabIds.add(Integer.valueOf(i2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean canStartTabReorder() {
        return !isTabSelectionMode() && getTabsManager().size() > 1 && d43.m4567(getActivity()).f11384;
    }

    private void clearTabSelection(boolean z) {
        if (this.selectedTabIds.isEmpty()) {
            updateTabSelectionModeViews();
            return;
        }
        this.selectedTabIds.clear();
        updateTabSelectionModeViews();
        if (!z || this.mTabsAdapter == null) {
            return;
        }
        notifyTabSelectionModeChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String formatPageLoadedTime(long j) {
        Locale locale = Locale.getDefault();
        TimeZone timeZone = TimeZone.getDefault();
        if (!locale.equals(this.mPageLoadedTimeLocale) || !timeZone.hasSameRules(this.mPageLoadedTimeZone) || !timeZone.getID().equals(this.mPageLoadedTimeZone.getID())) {
            this.mPageLoadedTimeFormat = new SimpleDateFormat("h:mm:ss a", locale);
            this.mPageLoadedDateTimeFormat = new SimpleDateFormat("MMM dd, yyyy h:mm a", locale);
            this.mPageLoadedTimeFormat.setTimeZone(timeZone);
            this.mPageLoadedDateTimeFormat.setTimeZone(timeZone);
            this.mPageLoadedTimeLocale = locale;
            this.mPageLoadedTimeZone = timeZone;
        }
        return (isBeforeToday(j, timeZone, locale) ? this.mPageLoadedDateTimeFormat : this.mPageLoadedTimeFormat).format(new Date(j));
    }

    private Integer getLatestSelectedTabId() {
        Iterator<Integer> it = this.selectedTabIds.iterator();
        Integer num = null;
        while (it.hasNext()) {
            num = it.next();
        }
        return num;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public TabsManager getTabsManager() {
        TabsManager tabsManager = this.mTabsManager;
        if (tabsManager != null) {
            return tabsManager;
        }
        TabsManager tabModel = this.mUiController.getTabModel();
        this.mTabsManager = tabModel;
        return tabModel;
    }

    private static boolean isBeforeToday(long j, TimeZone timeZone, Locale locale) {
        Calendar calendar = Calendar.getInstance(timeZone, locale);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        Calendar calendar2 = Calendar.getInstance(timeZone, locale);
        calendar2.setTimeInMillis(j);
        return calendar2.before(calendar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isTabSelectionMode() {
        return this.mShowInNavigationDrawer && !this.selectedTabIds.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isValidTabPosition(int i2) {
        return i2 != -1 && i2 >= 0 && i2 < getTabsManager().size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onClick$0(int i2, int i3, TabHolder tabHolder) {
        this.mUiController.tabClicked(i3, Animate.NONE);
        try {
            this.mRecyclerView.scrollToPosition(i3);
        } catch (Throwable unused) {
        }
    }

    private void notifyTabSelectionChanged(int i2) {
        if (this.mTabsAdapter == null || !isValidTabPosition(i2)) {
            return;
        }
        this.mTabsAdapter.notifyItemChanged(i2, TAB_SELECTION_PAYLOAD);
    }

    private void notifyTabSelectionModeChanged() {
        int itemCount;
        LightningViewAdapter lightningViewAdapter = this.mTabsAdapter;
        if (lightningViewAdapter == null || (itemCount = lightningViewAdapter.getItemCount()) <= 0) {
            return;
        }
        this.mTabsAdapter.notifyItemRangeChanged(0, itemCount, TAB_SELECTION_PAYLOAD);
    }

    private void notifyTabSelectionRangeChanged(int i2, int i3) {
        LightningViewAdapter lightningViewAdapter = this.mTabsAdapter;
        if (lightningViewAdapter == null || i3 <= 0) {
            return;
        }
        lightningViewAdapter.notifyItemRangeChanged(i2, i3, TAB_SELECTION_PAYLOAD);
    }

    private void refreshSelectedTabs() {
        if (this.selectedTabIds.isEmpty()) {
            return;
        }
        this.mUiController.refreshSelectedTabs(new ArrayList(this.selectedTabIds));
        clearTabSelection(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void selectTabRange(int i2) {
        LightningView tabAtPosition;
        if (!isValidTabPosition(i2) || (tabAtPosition = getTabsManager().getTabAtPosition(i2)) == null) {
            return;
        }
        int id = tabAtPosition.getId();
        if (!this.selectedTabIds.isEmpty()) {
            Integer latestSelectedTabId = getLatestSelectedTabId();
            if (latestSelectedTabId != null && getTabsManager().getTabById(latestSelectedTabId.intValue()) != null) {
                int tabIndexById = getTabsManager().getTabIndexById(latestSelectedTabId.intValue());
                if (tabIndexById == -1) {
                    addSelectedTabIdAsLatest(id);
                    updateTabSelectionModeViews();
                    notifyTabSelectionChanged(i2);
                    return;
                }
                int min = Math.min(tabIndexById, i2);
                int max = Math.max(tabIndexById, i2);
                for (int i3 = min; i3 <= max; i3++) {
                    LightningView tabAtPosition2 = getTabsManager().getTabAtPosition(i3);
                    if (tabAtPosition2 != null) {
                        this.selectedTabIds.add(Integer.valueOf(tabAtPosition2.getId()));
                    }
                }
                addSelectedTabIdAsLatest(id);
                updateTabSelectionModeViews();
                notifyTabSelectionRangeChanged(min, (max - min) + 1);
                return;
            }
            this.selectedTabIds.clear();
        }
        addSelectedTabIdAsLatest(id);
        updateTabSelectionModeViews();
        notifyTabSelectionModeChanged();
    }

    private void setupFrameLayoutButton(View view, int i2, int i3) {
        View findViewById = view.findViewById(i2);
        ImageView imageView = (ImageView) view.findViewById(i3);
        findViewById.setOnClickListener(this);
        findViewById.setOnLongClickListener(this);
        if (this.setIconColor) {
            imageView.setColorFilter(this.mIconColor, PorterDuff.Mode.SRC_IN);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void toggleTabSelection(int i2) {
        LightningView tabAtPosition;
        if (!isValidTabPosition(i2) || (tabAtPosition = getTabsManager().getTabAtPosition(i2)) == null) {
            return;
        }
        int id = tabAtPosition.getId();
        if (this.selectedTabIds.contains(Integer.valueOf(id))) {
            this.selectedTabIds.remove(Integer.valueOf(id));
        } else {
            addSelectedTabIdAsLatest(id);
        }
        updateTabSelectionModeViews();
        if (this.mTabsAdapter != null) {
            if (this.selectedTabIds.isEmpty()) {
                notifyTabSelectionModeChanged();
            } else {
                notifyTabSelectionChanged(i2);
            }
        }
    }

    private void updateTabSelectionModeViews() {
        if (this.mShowInNavigationDrawer) {
            boolean isTabSelectionMode = isTabSelectionMode();
            String string = getString(isTabSelectionMode ? R.string.action_cancel : R.string.action);
            TextView textView = this.mHeader;
            if (textView != null) {
                textView.setText(isTabSelectionMode ? getString(R.string.x_selected, Integer.valueOf(this.selectedTabIds.size())) : getString(R.string.tabs));
            }
            View view = this.mTabHeaderButton;
            if (view != null) {
                view.setContentDescription(string);
            }
            ImageView imageView = this.mTabHeaderIcon;
            if (imageView != null) {
                imageView.setImageResource(isTabSelectionMode ? this.mDarkTheme ? R.drawable.ic_action_close_dark : R.drawable.ic_action_close_light : R.drawable.ic_action_tabs);
                this.mTabHeaderIcon.setContentDescription(string);
                if (this.setIconColor) {
                    this.mTabHeaderIcon.setColorFilter(this.mIconColor, PorterDuff.Mode.SRC_IN);
                }
            }
            ImageView imageView2 = this.mSearchTabsIcon;
            if (imageView2 != null) {
                imageView2.setImageResource(isTabSelectionMode ? R.drawable.ic_action_refresh : R.drawable.ic_search);
                this.mSearchTabsIcon.setContentDescription(getString(isTabSelectionMode ? R.string.refresh : R.string.search_hint));
                if (this.setIconColor) {
                    this.mSearchTabsIcon.setColorFilter(this.mIconColor, PorterDuff.Mode.SRC_IN);
                }
            }
        }
    }

    @Override // acr.browser.lightning.browser.TabsView
    public void hideUndoView() {
        SnackView snackView = this.tab_drawer_undo_view;
        if (snackView != null) {
            snackView.hide(8);
        }
    }

    @Override // acr.browser.lightning.browser.TabsView
    public boolean isSnackViewShowing() {
        SnackView snackView = this.tab_drawer_undo_view;
        return snackView != null && snackView.isShowing();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i2 = 1;
        switch (view.getId()) {
            case R.id.action_back /* 2131361873 */:
                this.mUiController.onBackButtonPressed();
                return;
            case R.id.action_exit /* 2131361946 */:
                this.mUiController.onExitButtonPressed(false);
                return;
            case R.id.action_forward /* 2131361966 */:
                this.mUiController.onForwardButtonPressed();
                return;
            case R.id.action_home /* 2131361972 */:
                this.mUiController.onHomeButtonPressed();
                return;
            case R.id.new_tab_button /* 2131363045 */:
                this.mUiController.newTabButtonClicked();
                return;
            case R.id.searchTabs /* 2131363290 */:
                if (isTabSelectionMode()) {
                    refreshSelectedTabs();
                    return;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < getTabsManager().size(); i3++) {
                        arrayList.add(new TabHolder(getTabsManager().getTabAtPosition(i3)));
                    }
                    idm.internet.download.manager.a.m10888(getActivity(), getString(R.string.search_x, getString(R.string.tabs)), true, arrayList, new b(this, i2));
                    return;
                } catch (Throwable th) {
                    d43.m4243(getActivity(), th);
                    return;
                }
            case R.id.tab_header_button /* 2131363554 */:
                if (isTabSelectionMode()) {
                    clearTabSelection(true);
                    return;
                } else {
                    this.mUiController.showCloseDialog(getTabsManager().indexOfCurrentTab(), false, false);
                    return;
                }
            default:
                return;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        Context context = getContext();
        UIController uIController = (UIController) getActivity();
        this.mUiController = uIController;
        this.mTabsManager = uIController.getTabModel();
        this.mIsIncognito = arguments.getBoolean(IS_INCOGNITO, false);
        this.mBottomAddressBar = arguments.getBoolean(IS_BOTTOM_ADDRESS_BAR, false);
        this.mShowInNavigationDrawer = arguments.getBoolean(VERTICAL_MODE, true);
        this.mDarkTheme = d43.m4567(context).m7921() || this.mIsIncognito;
        boolean z = d43.m4567(context).f11224;
        boolean z2 = this.mDarkTheme;
        this.mColorMode = z & (!z2);
        this.mIconColor = z2 ? ThemeUtils.getIconDarkThemeColor(context) : ThemeUtils.getIconLightThemeColor(context);
        this.setIconColor = d43.m4567(context).m7861(null) == null;
        this.mDisableIconColor = d43.m4259(d43.m4567(context).m7877(null), d43.m4567(context).m7838(null), d43.m4567(context).f11018);
        Integer m7869 = d43.m4567(context).m7869(null);
        if (m7869 != null) {
            this.mCurrentTabBackgroundColor = m7869.intValue();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate;
        LinearLayoutManager linearLayoutManager;
        TextView textView;
        Integer m7860 = d43.m4567(getActivity()).m7860(null);
        if (this.mShowInNavigationDrawer) {
            inflate = layoutInflater.inflate(R.layout.tab_drawer, viewGroup, false);
            if (m7860 != null) {
                inflate.setBackgroundColor(m7860.intValue());
                inflate.findViewById(R.id.tab_top).setBackgroundColor(d43.m4418(1.1f, 0.1f, m7860.intValue()));
                inflate.findViewById(R.id.tab_bottom).setBackgroundColor(d43.m4418(1.1f, 0.1f, m7860.intValue()));
            }
            getContext();
            linearLayoutManager = new LinearLayoutManager(1, this.mBottomAddressBar && d43.m4567(getContext()).f11379);
            Integer m7854 = d43.m4567(getActivity()).m7854(null);
            this.mHeader = (TextView) inflate.findViewById(R.id.header);
            this.mTabHeaderButton = inflate.findViewById(R.id.tab_header_button);
            this.mTabHeaderIcon = (ImageView) inflate.findViewById(R.id.plusIcon);
            this.mSearchTabsIcon = (ImageView) inflate.findViewById(R.id.searchTabs);
            if (m7854 != null && (textView = this.mHeader) != null) {
                textView.setTextColor(m7854.intValue());
            }
            setupFrameLayoutButton(inflate, R.id.tab_header_button, R.id.plusIcon);
            setupFrameLayoutButton(inflate, R.id.searchTabs, R.id.searchTabs);
            setupFrameLayoutButton(inflate, R.id.action_exit, R.id.icon_exit);
            setupFrameLayoutButton(inflate, R.id.new_tab_button, R.id.icon_plus);
            setupFrameLayoutButton(inflate, R.id.action_back, R.id.icon_back);
            setupFrameLayoutButton(inflate, R.id.action_forward, R.id.icon_forward);
            setupFrameLayoutButton(inflate, R.id.action_home, R.id.icon_home);
            this.mActionBack = inflate.findViewById(R.id.action_back);
            this.mActionForward = inflate.findViewById(R.id.action_forward);
            this.mActionBackIcon = (EImageView) inflate.findViewById(R.id.icon_back);
            this.mActionForwardIcon = (EImageView) inflate.findViewById(R.id.icon_forward);
            updateTabSelectionModeViews();
        } else {
            inflate = layoutInflater.inflate(R.layout.tab_strip, viewGroup, false);
            if (m7860 != null) {
                inflate.setBackgroundColor(m7860.intValue());
            }
            getContext();
            linearLayoutManager = new LinearLayoutManager(0, false);
            ImageView imageView = (ImageView) inflate.findViewById(R.id.new_tab_button);
            if (this.setIconColor) {
                imageView.setColorFilter(ThemeUtils.getIconDarkThemeColor(getActivity()));
            }
            imageView.setOnClickListener(new View.OnClickListener() { // from class: acr.browser.lightning.fragment.TabsFragment.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    TabsFragment.this.mUiController.newTabButtonClicked();
                }
            });
        }
        this.mRecyclerView = (RecyclerView) inflate.findViewById(R.id.tabs_list);
        SnackView snackView = (SnackView) inflate.findViewById(R.id.tab_drawer_undo_view);
        this.tab_drawer_undo_view = snackView;
        snackView.setVisibilityCallback(this);
        ff2 verticalItemAnimator = this.mShowInNavigationDrawer ? new VerticalItemAnimator() : new HorizontalItemAnimator();
        verticalItemAnimator.setSupportsChangeAnimations(false);
        verticalItemAnimator.setAddDuration(200L);
        verticalItemAnimator.setChangeDuration(0L);
        verticalItemAnimator.setRemoveDuration(200L);
        verticalItemAnimator.setMoveDuration(200L);
        this.mRecyclerView.setItemAnimator(verticalItemAnimator);
        this.mRecyclerView.setLayoutManager(linearLayoutManager);
        LightningViewAdapter lightningViewAdapter = new LightningViewAdapter(this.mShowInNavigationDrawer);
        this.mTabsAdapter = lightningViewAdapter;
        this.mRecyclerView.setAdapter(lightningViewAdapter);
        this.mRecyclerView.setHasFixedSize(true);
        new q31(new SimpleItemTouchHelperCallback(this.mTabsAdapter)).m8345(this.mRecyclerView);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        clearTabSelection(false);
        this.mTabsAdapter = null;
        this.mHeader = null;
        this.mTabHeaderIcon = null;
        this.mSearchTabsIcon = null;
        this.mActionBack = null;
        this.mActionForward = null;
        this.mTabHeaderButton = null;
        this.mActionBackIcon = null;
        this.mActionForwardIcon = null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0020, code lost:
    
        return true;
     */
    @Override // android.view.View.OnLongClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onLongClick(View view) {
        switch (view.getId()) {
            case R.id.action_back /* 2131361873 */:
                this.mUiController.onBackButtonLongPressed(view);
                break;
            case R.id.action_exit /* 2131361946 */:
                this.mUiController.onExitButtonPressed(true);
                break;
            case R.id.action_forward /* 2131361966 */:
                this.mUiController.onForwardButtonLongPressed(view);
                break;
            case R.id.new_tab_button /* 2131363045 */:
                this.mUiController.newTabButtonLongClicked();
                break;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        LightningViewAdapter lightningViewAdapter = this.mTabsAdapter;
        if (lightningViewAdapter != null) {
            lightningViewAdapter.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.mBus.m7682(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.mBus.m7681(this);
    }

    @Override // acr.browser.lightning.view.SnackView.VisibilityCallback
    public void onVisibility(SnackView snackView, int i2) {
        int height = i2 == 8 ? 0 : snackView.getHeight() > 0 ? snackView.getHeight() : d43.m4435(50.0f);
        if (height != this.mRecyclerView.getPaddingBottom()) {
            this.mRecyclerView.setPaddingRelative(0, 0, 0, height);
        }
    }

    public void reinitializePreferences() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.mDarkTheme = d43.m4567(getActivity()).m7921() || this.mIsIncognito;
            boolean z = d43.m4567(getActivity()).f11224;
            boolean z2 = this.mDarkTheme;
            this.mColorMode = z & (!z2);
            this.mIconColor = z2 ? ThemeUtils.getIconDarkThemeColor(activity) : ThemeUtils.getIconLightThemeColor(activity);
            this.setIconColor = d43.m4567(activity.getApplicationContext()).m7861(null) == null;
            LightningViewAdapter lightningViewAdapter = this.mTabsAdapter;
            if (lightningViewAdapter != null) {
                lightningViewAdapter.notifyDataSetChanged();
            }
        }
    }

    @Override // acr.browser.lightning.browser.TabsView
    public void setNavigationButtonState(boolean z, boolean z2) {
        View view = this.mActionBack;
        if (view != null) {
            view.setEnabled(z);
        }
        EImageView eImageView = this.mActionBackIcon;
        if (eImageView != null) {
            eImageView.m3233(z, this.mDisableIconColor, this.setIconColor ? Integer.valueOf(this.mIconColor) : null);
        }
        View view2 = this.mActionForward;
        if (view2 != null) {
            view2.setEnabled(z2);
        }
        EImageView eImageView2 = this.mActionForwardIcon;
        if (eImageView2 != null) {
            eImageView2.m3233(z2, this.mDisableIconColor, this.setIconColor ? Integer.valueOf(this.mIconColor) : null);
        }
    }

    @Override // acr.browser.lightning.browser.TabsView
    public void showUndoView(CharSequence charSequence, CharSequence charSequence2, Runnable runnable, int i2) {
        SnackView snackView = this.tab_drawer_undo_view;
        if (snackView != null) {
            snackView.show(charSequence, charSequence2, runnable, i2, 8);
        }
    }

    @Override // acr.browser.lightning.browser.TabsView
    public void tabAdded(final int i2) {
        LightningViewAdapter lightningViewAdapter = this.mTabsAdapter;
        if (lightningViewAdapter != null) {
            lightningViewAdapter.notifyItemInserted(i2);
            if (i2 < this.mTabsAdapter.getItemCount() - 1) {
                this.mTabsAdapter.notifyItemRangeChanged(i2 + 1, (r0.getItemCount() - 1) - i2);
            }
            this.mRecyclerView.postDelayed(new Runnable() { // from class: acr.browser.lightning.fragment.TabsFragment.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        TabsFragment.this.mRecyclerView.smoothScrollToPosition(i2);
                    } catch (Throwable unused) {
                    }
                }
            }, 500L);
        }
    }

    @Override // acr.browser.lightning.browser.TabsView
    public void tabChanged(int i2, boolean z) {
        LightningViewAdapter lightningViewAdapter = this.mTabsAdapter;
        if (lightningViewAdapter != null) {
            lightningViewAdapter.notifyItemChanged(i2);
        }
    }

    @Override // acr.browser.lightning.browser.TabsView
    public void tabRemoved(int i2) {
        clearTabSelection(false);
        LightningViewAdapter lightningViewAdapter = this.mTabsAdapter;
        if (lightningViewAdapter != null) {
            lightningViewAdapter.notifyDataSetChanged();
        }
    }

    @Override // acr.browser.lightning.browser.TabsView
    public void tabsInitialized() {
        clearTabSelection(false);
        LightningViewAdapter lightningViewAdapter = this.mTabsAdapter;
        if (lightningViewAdapter != null) {
            lightningViewAdapter.notifyDataSetChanged();
            if (this.mTabsAdapter.getItemCount() > 1) {
                try {
                    this.mRecyclerView.scrollToPosition(this.mTabsAdapter.getItemCount() - 1);
                } catch (Throwable unused) {
                }
            }
        }
    }
}
