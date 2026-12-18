package acr.browser.lightning.fragment;

import acr.browser.lightning.activity.TabsManager;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.async.ImageDownloadTask;
import acr.browser.lightning.browser.BookmarksView;
import acr.browser.lightning.bus.BookmarkEvents;
import acr.browser.lightning.controller.UIController;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.dialog.LightningDialogBuilder;
import acr.browser.lightning.dialog.ReorderableSelectableDialog;
import acr.browser.lightning.fragment.BookmarksFragment;
import acr.browser.lightning.utils.ThemeUtils;
import acr.browser.lightning.view.BookmarkSort;
import acr.browser.lightning.view.LightningView;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.turbr00t.idm.R;
import i.bb1;
import i.c01;
import i.d43;
import i.e10;
import i.ei1;
import i.hr1;
import i.i63;
import i.ir1;
import i.mi1;
import i.ns1;
import i.ol;
import i.rf;
import i.tj2;
import i.u53;
import i.uj2;
import i.vb2;
import i.vs1;
import i.z1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BookmarksFragment extends MyFragment implements View.OnClickListener, View.OnLongClickListener, BookmarksView {
    private BookmarkViewAdapter mBookmarkAdapter;
    private ImageView mBookmarkImage;

    @Inject
    BookmarkManager mBookmarkManager;
    private ImageView mBookmarkTitleImage;

    @Inject
    LightningDialogBuilder mBookmarksDialogBuilder;
    private ListView mBookmarksListView;
    private boolean mBottomAddressBar;
    private boolean mDarkTheme;
    private ImageView mDesktopMode;

    @Inject
    ol mEventBus;
    private Bitmap mFolderBitmap;
    private int mIconColor;
    private boolean mIsIncognito;
    private Bitmap mJavaScriptIcon;
    private int mScrollIndex;
    private TabsManager mTabsManager;
    private UIController mUiController;
    private static final String TAG = "BookmarksFragment";
    public static final String INCOGNITO_MODE = vs1.m9737(TAG, ".INCOGNITO_MODE");
    public static final String IS_BOTTOM_ADDRESS_BAR = vs1.m9737(TAG, ".IS_BOTTOM_ADDRESS_BAR");
    private final List<BookMarkItem> mBookmarks = new ArrayList();
    private boolean setIconColor = true;
    private final AdapterView.OnItemClickListener mItemClickListener = new AdapterView.OnItemClickListener() { // from class: acr.browser.lightning.fragment.BookmarksFragment.2
        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i2, long j) {
            BookMarkItem bookMarkItem = (BookMarkItem) BookmarksFragment.this.mBookmarks.get(i2);
            boolean isFolder = bookMarkItem.isFolder();
            BookmarksFragment bookmarksFragment = BookmarksFragment.this;
            if (!isFolder) {
                bookmarksFragment.mUiController.bookmarkItemClicked(bookMarkItem);
                return;
            }
            bookmarksFragment.mScrollIndex = bookmarksFragment.mBookmarksListView.getFirstVisiblePosition();
            BookmarksFragment bookmarksFragment2 = BookmarksFragment.this;
            bookmarksFragment2.setBookmarkDataSet(bookmarksFragment2.mBookmarkManager.getBookmarksFromFolder(bookmarksFragment2.getActivity(), bookMarkItem.getTitle(), true), true);
        }
    };
    private final AdapterView.OnItemLongClickListener mItemLongClickListener = new AdapterView.OnItemLongClickListener() { // from class: acr.browser.lightning.fragment.BookmarksFragment.3
        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i2, long j) {
            BookmarksFragment.this.handleLongPress((BookMarkItem) BookmarksFragment.this.mBookmarks.get(i2));
            return true;
        }
    };

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.fragment.BookmarksFragment$4, reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass4 extends bb1 {
        public AnonymousClass4(c01 c01Var) {
            super(c01Var);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSuccess2$0(int i2, int i3, BookMarkItem bookMarkItem) {
            BookmarksFragment.this.mUiController.bookmarkItemClicked(bookMarkItem);
        }

        @Override // i.xg0
        public List<BookMarkItem> doInBackground() {
            BookmarksFragment bookmarksFragment = BookmarksFragment.this;
            List<BookMarkItem> allBookmarks = bookmarksFragment.mBookmarkManager.getAllBookmarks(bookmarksFragment.getActivity(), true);
            Iterator<BookMarkItem> it = allBookmarks.iterator();
            while (it.hasNext()) {
                it.next().getIconBitmap();
            }
            return allBookmarks;
        }

        @Override // i.bb1
        public void onSuccess2(List<BookMarkItem> list) {
            FragmentActivity activity = BookmarksFragment.this.getActivity();
            BookmarksFragment bookmarksFragment = BookmarksFragment.this;
            idm.internet.download.manager.a.m10888(activity, bookmarksFragment.getString(R.string.search_x, bookmarksFragment.getString(R.string.action_bookmarks)), true, list, new b(this, 0));
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class BookmarkViewAdapter extends ArrayAdapter<BookMarkItem> {
        final Context context;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class BookmarkViewHolder {
            ImageView favicon;
            TextView txtTitle;

            private BookmarkViewHolder() {
            }

            public /* synthetic */ BookmarkViewHolder(BookmarkViewAdapter bookmarkViewAdapter, int i2) {
                this();
            }
        }

        public BookmarkViewAdapter(Context context, List<BookMarkItem> list) {
            super(context, R.layout.bookmark_list_item, list);
            this.context = context;
        }

        @Override // android.widget.ArrayAdapter, android.widget.Adapter
        public View getView(int i2, View view, ViewGroup viewGroup) {
            BookmarkViewHolder bookmarkViewHolder;
            if (view == null) {
                view = LayoutInflater.from(this.context).inflate(R.layout.bookmark_list_item, viewGroup, false);
                bookmarkViewHolder = new BookmarkViewHolder(this, 0);
                bookmarkViewHolder.txtTitle = (TextView) view.findViewById(R.id.textBookmark);
                Integer m7854 = d43.m4567(BookmarksFragment.this.getActivity()).m7854(null);
                if (m7854 != null) {
                    bookmarkViewHolder.txtTitle.setTextColor(m7854.intValue());
                }
                bookmarkViewHolder.favicon = (ImageView) view.findViewById(R.id.faviconBookmark);
                view.setTag(bookmarkViewHolder);
            } else {
                bookmarkViewHolder = (BookmarkViewHolder) view.getTag();
            }
            u53 u53Var = i63.f7043;
            view.jumpDrawablesToCurrentState();
            BookMarkItem bookMarkItem = (BookMarkItem) BookmarksFragment.this.mBookmarks.get(i2);
            bookmarkViewHolder.txtTitle.setText(bookMarkItem.getTitle());
            if (bookMarkItem.isFolder()) {
                bookmarkViewHolder.favicon.setImageBitmap(BookmarksFragment.this.mFolderBitmap);
            } else {
                boolean isJavaScript = bookMarkItem.isJavaScript();
                ImageView imageView = bookmarkViewHolder.favicon;
                if (isJavaScript) {
                    imageView.setImageBitmap(BookmarksFragment.this.mJavaScriptIcon);
                } else {
                    imageView.setImageBitmap(bookMarkItem.getIconBitmap());
                    if (bookMarkItem.getBitmap() == null && !bookMarkItem.isFetchingIcon()) {
                        bookMarkItem.setFetchingIcon(true);
                        vb2 vb2Var = e10.f4795;
                        if (vb2Var == null) {
                            vb2Var = new vb2(1);
                            e10.f4795 = vb2Var;
                        }
                        vb2Var.execute(new ImageDownloadTask(this, bookMarkItem, null, BrowserApp.get(this.context), d43.m4567(BookmarksFragment.this.getActivity()).f11258));
                    }
                }
            }
            return view;
        }
    }

    private TabsManager getTabsManager() {
        TabsManager tabsManager = this.mTabsManager;
        if (tabsManager != null) {
            return tabsManager;
        }
        TabsManager tabModel = this.mUiController.getTabModel();
        this.mTabsManager = tabModel;
        return tabModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleLongPress(BookMarkItem bookMarkItem) {
        boolean isFolder = bookMarkItem.isFolder();
        LightningDialogBuilder lightningDialogBuilder = this.mBookmarksDialogBuilder;
        FragmentActivity activity = getActivity();
        if (isFolder) {
            lightningDialogBuilder.showBookmarkFolderLongPressedDialog(activity, bookMarkItem);
        } else {
            lightningDialogBuilder.showLongPressedDialogForBookmarkUrl(activity, bookMarkItem);
        }
    }

    private ir1 initBookmarkManager() {
        return new ir1(new z1() { // from class: acr.browser.lightning.fragment.BookmarksFragment.1
            @Override // i.z1
            public void onSubscribe(uj2 uj2Var) {
                Context context = BookmarksFragment.this.getContext();
                if (context != null) {
                    BookmarksFragment bookmarksFragment = BookmarksFragment.this;
                    BookmarksFragment bookmarksFragment2 = BookmarksFragment.this;
                    bookmarksFragment.mBookmarkAdapter = new BookmarkViewAdapter(context, bookmarksFragment2.mBookmarks);
                    BookmarksFragment bookmarksFragment3 = BookmarksFragment.this;
                    bookmarksFragment3.setBookmarkDataSet(bookmarksFragment3.mBookmarkManager.getBookmarksFromFolder(context, null, true), false);
                    ((hr1) uj2Var).m5924(BookmarksFragment.this.mBookmarkAdapter);
                }
                ((hr1) uj2Var).m5923();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$0(View view) {
        new AnonymousClass4((c01) getActivity()).execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreateView$1(View view) {
        BookmarkManager bookmarkManager = this.mBookmarkManager;
        if (bookmarkManager == null || bookmarkManager.isRootFolder()) {
            return;
        }
        setBookmarkDataSet(this.mBookmarkManager.getBookmarksFromFolder(getActivity(), null, true), true);
        this.mBookmarksListView.setSelection(this.mScrollIndex);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onCreateView$2(final int i2, mi1 mi1Var, View view, int i3, CharSequence charSequence) {
        d43.m4566(getActivity()).m7594(i3, "bookmark_sort_index");
        if (i3 == 4) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            ArrayList arrayList = new ArrayList(this.mBookmarks.size());
            for (BookMarkItem bookMarkItem : this.mBookmarks) {
                if (bookMarkItem.getOrderId() >= 0) {
                    atomicBoolean.set(true);
                }
                arrayList.add(bookMarkItem.copy());
            }
            if (atomicBoolean.get()) {
                BookmarkSort.sort(getActivity(), arrayList, i3);
            }
            new ReorderableSelectableDialog(getActivity(), arrayList, this.mDarkTheme, false, false, false, getString(R.string.reorder_bookmarks), new ReorderableSelectableDialog.Callback<BookMarkItem>() { // from class: acr.browser.lightning.fragment.BookmarksFragment.5
                @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
                public void onCancel() {
                    if (i2 == 4 || !atomicBoolean.get()) {
                        return;
                    }
                    BookmarksFragment bookmarksFragment = BookmarksFragment.this;
                    bookmarksFragment.setBookmarkDataSet(bookmarksFragment.mBookmarkManager.getBookmarksFromFolder(bookmarksFragment.getActivity(), BookmarksFragment.this.mBookmarkManager.getCurrentFolder(), true), true);
                    BookmarksFragment.this.mEventBus.m7683(new BookmarkEvents.BookmarkChanged(null, null));
                }

                @Override // acr.browser.lightning.dialog.ReorderableSelectableDialog.Callback
                public void onSave(List<BookMarkItem> list) {
                    BookmarksFragment.this.mBookmarkManager.updateOrder(list);
                    BookmarksFragment bookmarksFragment = BookmarksFragment.this;
                    bookmarksFragment.setBookmarkDataSet(bookmarksFragment.mBookmarkManager.getBookmarksFromFolder(bookmarksFragment.getActivity(), BookmarksFragment.this.mBookmarkManager.getCurrentFolder(), true), true);
                    BookmarksFragment.this.mEventBus.m7683(new BookmarkEvents.BookmarkChanged(null, null));
                }
            }).show();
        } else {
            setBookmarkDataSet(this.mBookmarkManager.getBookmarksFromFolder(getActivity(), this.mBookmarkManager.getCurrentFolder(), true), true);
            this.mEventBus.m7683(new BookmarkEvents.BookmarkChanged(null, null));
        }
        mi1Var.dismiss();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreateView$3(View view) {
        int m7600 = d43.m4566(getActivity()).m7600(0, "bookmark_sort_index");
        if (m7600 < 0 || m7600 > 4) {
            m7600 = 0;
        }
        new ei1(getActivity()).title(getString(R.string.sort)).positiveText(getString(R.string.action_cancel)).items(getString(R.string.name_asc), getString(R.string.name_desc), getString(R.string.date_desc), getString(R.string.date_asc), getString(R.string.folder_custom)).itemsCallbackSingleChoice(m7600, new rf(this, m7600)).alwaysCallSingleChoiceCallback().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBookmarkDataSet(List<BookMarkItem> list, boolean z) {
        try {
            this.mBookmarks.clear();
            this.mBookmarks.addAll(list);
            this.mBookmarkAdapter.notifyDataSetChanged();
            final int i2 = this.mBookmarkManager.isRootFolder() ? R.drawable.ic_action_star : R.drawable.ic_action_back;
            Animation animation = new Animation() { // from class: acr.browser.lightning.fragment.BookmarksFragment.7
                @Override // android.view.animation.Animation
                public void applyTransformation(float f, Transformation transformation) {
                    BookmarksFragment.this.mBookmarkTitleImage.setRotationY(f * 90.0f);
                }
            };
            final Animation animation2 = new Animation() { // from class: acr.browser.lightning.fragment.BookmarksFragment.8
                @Override // android.view.animation.Animation
                public void applyTransformation(float f, Transformation transformation) {
                    BookmarksFragment.this.mBookmarkTitleImage.setRotationY((f * 90.0f) - 90.0f);
                }
            };
            animation.setAnimationListener(new Animation.AnimationListener() { // from class: acr.browser.lightning.fragment.BookmarksFragment.9
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation3) {
                    BookmarksFragment.this.mBookmarkTitleImage.setImageResource(i2);
                    BookmarksFragment.this.mBookmarkTitleImage.startAnimation(animation2);
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation3) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation3) {
                }
            });
            animation.setInterpolator(new AccelerateInterpolator());
            animation2.setInterpolator(new DecelerateInterpolator());
            animation.setDuration(250L);
            animation2.setDuration(250L);
            ImageView imageView = this.mBookmarkTitleImage;
            if (z) {
                imageView.startAnimation(animation);
            } else {
                imageView.setImageResource(i2);
            }
        } catch (Exception unused) {
        }
    }

    private void setupNavigationButton(View view, int i2, int i3) {
        FrameLayout frameLayout = (FrameLayout) view.findViewById(i2);
        frameLayout.setOnClickListener(this);
        frameLayout.setOnLongClickListener(this);
        ImageView imageView = (ImageView) view.findViewById(i3);
        if (this.setIconColor) {
            imageView.setColorFilter(this.mIconColor, PorterDuff.Mode.SRC_IN);
        }
    }

    private void updateBookmarkIndicator(String str) {
        ImageView imageView;
        int accentColor;
        if (str != null) {
            boolean isBookmark = this.mBookmarkManager.isBookmark(str);
            ImageView imageView2 = this.mBookmarkImage;
            if (isBookmark) {
                imageView2.setImageResource(R.drawable.ic_bookmark);
                if (!this.setIconColor) {
                    return;
                }
                imageView = this.mBookmarkImage;
                accentColor = ThemeUtils.getAccentColor(getContext());
            } else {
                imageView2.setImageResource(R.drawable.ic_action_star);
                if (!this.setIconColor) {
                    return;
                }
                imageView = this.mBookmarkImage;
                accentColor = this.mIconColor;
            }
            imageView.setColorFilter(accentColor, PorterDuff.Mode.SRC_IN);
        }
    }

    @tj2
    public void bookmarkDeleted(BookmarkEvents.Deleted deleted) {
        this.mBookmarks.remove(deleted.item);
        if (deleted.item.isFolder()) {
            setBookmarkDataSet(this.mBookmarkManager.getBookmarksFromFolder(getActivity(), null, true), false);
        } else {
            this.mBookmarkAdapter.notifyDataSetChanged();
        }
    }

    @Override // acr.browser.lightning.browser.BookmarksView
    public void handleUpdatedUrl(String str) {
        if (str != null) {
            updateBookmarkIndicator(str);
            setBookmarkDataSet(this.mBookmarkManager.getBookmarksFromFolder(getActivity(), this.mBookmarkManager.getCurrentFolder(), true), false);
        }
    }

    @Override // acr.browser.lightning.browser.BookmarksView
    public void navigateBack() {
        if (this.mBookmarkManager.isRootFolder()) {
            this.mUiController.closeBookmarksDrawer();
        } else {
            setBookmarkDataSet(this.mBookmarkManager.getBookmarksFromFolder(getActivity(), null, true), true);
            this.mBookmarksListView.setSelection(this.mScrollIndex);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.action_add_bookmark /* 2131361853 */:
                this.mUiController.bookmarkButtonClicked();
                return;
            case R.id.action_open /* 2131362005 */:
                ArrayList arrayList = new ArrayList(this.mBookmarks.size());
                for (BookMarkItem bookMarkItem : this.mBookmarks) {
                    if (!bookMarkItem.isJavaScript()) {
                        arrayList.add(bookMarkItem.getUrl());
                    }
                }
                if (arrayList.size() > 0) {
                    this.mUiController.loadUrls(arrayList);
                    this.mUiController.closeBookmarksDrawer();
                    return;
                }
                return;
            case R.id.action_reading /* 2131362027 */:
                LightningView currentTab = getTabsManager().getCurrentTab();
                if (currentTab != null) {
                    this.mUiController.openReadingMode(currentTab, currentTab.getUrl());
                    return;
                }
                return;
            case R.id.action_toggle_desktop /* 2131362083 */:
                LightningView currentTab2 = getTabsManager().getCurrentTab();
                if (currentTab2 != null) {
                    this.mUiController.requestDesktopMode(currentTab2, currentTab2.getUrl(), !currentTab2.isDesktopMode(null, false));
                    return;
                }
                return;
            default:
                return;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        Bundle arguments = getArguments();
        Context context = getContext();
        UIController uIController = (UIController) context;
        this.mUiController = uIController;
        this.mTabsManager = uIController.getTabModel();
        this.mIsIncognito = arguments.getBoolean(INCOGNITO_MODE, false);
        this.mBottomAddressBar = arguments.getBoolean(IS_BOTTOM_ADDRESS_BAR, false);
        this.mDarkTheme = d43.m4567(getActivity()).m7921() || this.mIsIncognito;
        Integer m7861 = d43.m4567(getActivity()).m7861(null);
        this.mFolderBitmap = ThemeUtils.getThemedBitmap(context, R.drawable.ic_folder, this.mDarkTheme, m7861);
        this.mJavaScriptIcon = ThemeUtils.getThemedBitmap(context, R.drawable.ic_javascript, this.mDarkTheme, m7861);
        this.mIconColor = this.mDarkTheme ? ThemeUtils.getIconDarkThemeColor(context) : ThemeUtils.getIconLightThemeColor(context);
        this.setIconColor = d43.m4567(context).m7861(null) == null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        TextView textView;
        final int i2 = 0;
        View inflate = layoutInflater.inflate(R.layout.bookmark_drawer, viewGroup, false);
        ListView listView = (ListView) inflate.findViewById(R.id.right_drawer_list);
        this.mBookmarksListView = listView;
        listView.setOnItemClickListener(this.mItemClickListener);
        this.mBookmarksListView.setOnItemLongClickListener(this.mItemLongClickListener);
        this.mBookmarkTitleImage = (ImageView) inflate.findViewById(R.id.starIcon);
        this.mDesktopMode = (ImageView) inflate.findViewById(R.id.icon_desktop);
        Integer m7854 = d43.m4567(getActivity()).m7854(null);
        final int i3 = 1;
        this.mBookmarksListView.setStackFromBottom(this.mBottomAddressBar && d43.m4567(getContext()).f11379);
        if (m7854 != null && (textView = (TextView) inflate.findViewById(R.id.header)) != null) {
            textView.setTextColor(m7854.intValue());
        }
        if (this.setIconColor) {
            ImageView imageView = (ImageView) inflate.findViewById(R.id.sortIcon);
            ImageView imageView2 = (ImageView) inflate.findViewById(R.id.searchIcon);
            ImageView imageView3 = this.mBookmarkTitleImage;
            int i4 = this.mIconColor;
            PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
            imageView3.setColorFilter(i4, mode);
            imageView.setColorFilter(this.mIconColor, mode);
            imageView2.setColorFilter(this.mIconColor, mode);
        }
        this.mBookmarkImage = (ImageView) inflate.findViewById(R.id.icon_star);
        View findViewById = inflate.findViewById(R.id.bookmark_back_button);
        inflate.findViewById(R.id.bookmark_search).setOnClickListener(new View.OnClickListener(this) { // from class: i.di

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BookmarksFragment f4474;

            {
                this.f4474 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i2;
                BookmarksFragment bookmarksFragment = this.f4474;
                if (i5 == 0) {
                    bookmarksFragment.lambda$onCreateView$0(view);
                } else if (i5 != 1) {
                    bookmarksFragment.lambda$onCreateView$3(view);
                } else {
                    bookmarksFragment.lambda$onCreateView$1(view);
                }
            }
        });
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: i.di

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BookmarksFragment f4474;

            {
                this.f4474 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i5 = i3;
                BookmarksFragment bookmarksFragment = this.f4474;
                if (i5 == 0) {
                    bookmarksFragment.lambda$onCreateView$0(view);
                } else if (i5 != 1) {
                    bookmarksFragment.lambda$onCreateView$3(view);
                } else {
                    bookmarksFragment.lambda$onCreateView$1(view);
                }
            }
        });
        final int i5 = 2;
        inflate.findViewById(R.id.bookmark_sort).setOnClickListener(new View.OnClickListener(this) { // from class: i.di

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ BookmarksFragment f4474;

            {
                this.f4474 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i52 = i5;
                BookmarksFragment bookmarksFragment = this.f4474;
                if (i52 == 0) {
                    bookmarksFragment.lambda$onCreateView$0(view);
                } else if (i52 != 1) {
                    bookmarksFragment.lambda$onCreateView$3(view);
                } else {
                    bookmarksFragment.lambda$onCreateView$1(view);
                }
            }
        });
        Integer m7860 = d43.m4567(getActivity()).m7860(null);
        if (m7860 != null) {
            inflate.setBackgroundColor(m7860.intValue());
            inflate.findViewById(R.id.bookmark_title).setBackgroundColor(d43.m4418(1.1f, 0.1f, m7860.intValue()));
            inflate.findViewById(R.id.bookmark_bottom).setBackgroundColor(d43.m4418(1.1f, 0.1f, m7860.intValue()));
        }
        setupNavigationButton(inflate, R.id.action_add_bookmark, R.id.icon_star);
        setupNavigationButton(inflate, R.id.action_reading, R.id.icon_reading);
        setupNavigationButton(inflate, R.id.action_toggle_desktop, R.id.icon_desktop);
        setupNavigationButton(inflate, R.id.action_open, R.id.icon_open);
        ir1 initBookmarkManager = initBookmarkManager();
        initBookmarkManager.f7405 = e10.m5018();
        initBookmarkManager.f7407 = e10.m5045();
        initBookmarkManager.m6151(new ns1() { // from class: acr.browser.lightning.fragment.BookmarksFragment.6
            @Override // i.ns1
            public void onNext(BookmarkViewAdapter bookmarkViewAdapter) {
                BookmarksFragment.this.mBookmarksListView.setAdapter((ListAdapter) BookmarksFragment.this.mBookmarkAdapter);
            }
        });
        return inflate;
    }

    @Override // acr.browser.lightning.browser.BookmarksView
    public void onDrawerOpen() {
        LightningView currentTab;
        try {
            if (this.mDesktopMode == null || (currentTab = getTabsManager().getCurrentTab()) == null) {
                return;
            }
            int i2 = currentTab.isDesktopMode(null, false) ? R.drawable.ic_action_mobile : R.drawable.ic_action_desktop;
            if (i2 != d43.m4499(0, this.mDesktopMode.getTag())) {
                this.mDesktopMode.setImageResource(i2);
                this.mDesktopMode.setTag(Integer.valueOf(i2));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        if (view.getId() == R.id.action_open) {
            List<BookMarkItem> allBookmarksForOpeningInBrowser = this.mBookmarkManager.getAllBookmarksForOpeningInBrowser(getActivity(), this.mBookmarkManager.getCurrentFolder(), true);
            ArrayList arrayList = new ArrayList(allBookmarksForOpeningInBrowser.size());
            for (BookMarkItem bookMarkItem : allBookmarksForOpeningInBrowser) {
                if (!bookMarkItem.isJavaScript()) {
                    arrayList.add(bookMarkItem.getUrl());
                }
            }
            if (arrayList.size() > 0) {
                this.mUiController.loadUrls(arrayList);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        this.mEventBus.m7682(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.mEventBus.m7681(this);
    }

    public void reinitializePreferences() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            boolean z = d43.m4567(getActivity()).m7921() || this.mIsIncognito;
            Integer m7861 = d43.m4567(activity.getApplicationContext()).m7861(null);
            this.mFolderBitmap = ThemeUtils.getThemedBitmap(activity, R.drawable.ic_folder, z, m7861);
            this.mJavaScriptIcon = ThemeUtils.getThemedBitmap(activity, R.drawable.ic_javascript, z, m7861);
            this.mIconColor = z ? ThemeUtils.getIconDarkThemeColor(activity) : ThemeUtils.getIconLightThemeColor(activity);
            this.setIconColor = d43.m4567(activity.getApplicationContext()).m7861(null) == null;
        }
    }

    @Override // acr.browser.lightning.browser.BookmarksView
    public void toggleDesktopMode(boolean z) {
        try {
            ImageView imageView = this.mDesktopMode;
            if (imageView != null) {
                int i2 = z ? R.drawable.ic_action_mobile : R.drawable.ic_action_desktop;
                if (i2 != d43.m4499(0, imageView.getTag())) {
                    this.mDesktopMode.setImageResource(i2);
                    this.mDesktopMode.setTag(Integer.valueOf(i2));
                }
            }
        } catch (Throwable unused) {
        }
    }
}
