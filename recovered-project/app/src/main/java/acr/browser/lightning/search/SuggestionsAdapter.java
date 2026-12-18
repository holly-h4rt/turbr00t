package acr.browser.lightning.search;

import acr.browser.lightning.activity.TabsManager;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.database.BookMarkItem;
import acr.browser.lightning.database.BookmarkManager;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.search.SuggestionsManager;
import acr.browser.lightning.utils.ThemeUtils;
import acr.browser.lightning.view.Barcode;
import acr.browser.lightning.view.SearchView;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Filter;
import android.widget.Filterable;
import android.widget.ImageView;
import android.widget.TextView;
import com.aspsine.multithreaddownload.core.Pair;
import com.turbr00t.idm.R;
import i.bk2;
import i.ck2;
import i.d43;
import i.e10;
import i.hr1;
import i.ir1;
import i.sb2;
import i.uj2;
import i.vb2;
import i.zh1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicLong;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class SuggestionsAdapter extends BaseAdapter implements Filterable {
    private static final sb2 FILTER_SCHEDULER = new vb2(0);
    private static final Pair<AtomicLong, String> clipboardItem = new Pair<>(new AtomicLong(0));
    private final Drawable mBookmarkDrawable;

    @Inject
    BookmarkManager mBookmarkManager;
    private final Drawable mClipboardDrawable;
    private final Activity mContext;
    private final boolean mDarkTheme;

    @Inject
    HistoryDatabase mDatabaseHandler;
    private final Drawable mHistoryDrawable;
    private final boolean mIsIncognito;
    private final Drawable mSearchDrawable;
    private final SearchView mSerachView;
    private final TabsManager mTabsManager;
    private final List<BookMarkItem> mFilteredList = new ArrayList(6);
    private final List<BookMarkItem> mHistory = new ArrayList(6);
    private final List<BookMarkItem> mBookmarks = new ArrayList(6);
    private final List<BookMarkItem> mSuggestions = new ArrayList(6);
    private final Comparator<BookMarkItem> mFilterComparator = new SuggestionsComparator(0);
    private final List<BookMarkItem> mAllBookmarks = new ArrayList(6);

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class SearchFilter extends Filter {
        private final SuggestionsAdapter mSuggestionsAdapter;

        public SearchFilter(SuggestionsAdapter suggestionsAdapter) {
            this.mSuggestionsAdapter = suggestionsAdapter;
        }

        @Override // android.widget.Filter
        public CharSequence convertResultToString(Object obj) {
            return ((BookMarkItem) obj).getUrl();
        }

        @Override // android.widget.Filter
        public Filter.FilterResults performFiltering(CharSequence charSequence) {
            Filter.FilterResults filterResults = new Filter.FilterResults();
            if (charSequence == null || charSequence.length() == 0) {
                this.mSuggestionsAdapter.clearSuggestions();
            } else {
                String trim = charSequence.toString().trim();
                SuggestionsAdapter.this.mHistory.clear();
                SuggestionsAdapter.this.mBookmarks.clear();
                SuggestionsAdapter.this.mSuggestions.clear();
                if (this.mSuggestionsAdapter.shouldRequestNetwork() && !SuggestionsManager.isRequestInProgress()) {
                    SuggestionsAdapter.this.mSuggestions.addAll(this.mSuggestionsAdapter.getSuggestionsForQuery(trim));
                }
                if (!d43.m4567(SuggestionsAdapter.this.mContext).f11347) {
                    SuggestionsAdapter.this.mBookmarks.addAll(this.mSuggestionsAdapter.getBookmarksForQuery(trim));
                }
                SuggestionsAdapter.this.mHistory.addAll(this.mSuggestionsAdapter.getHistoryForQuery(trim));
                filterResults.count = 1;
                filterResults.values = SuggestionsAdapter.this.combineResults();
            }
            return filterResults;
        }

        @Override // android.widget.Filter
        public void publishResults(CharSequence charSequence, Filter.FilterResults filterResults) {
            SuggestionsAdapter.this.publishResults((List) filterResults.values);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SuggestionHolder {
        final ImageView mImage;
        final ImageView mSelect;
        final TextView mTitle;
        final TextView mUrl;

        public SuggestionHolder(View view) {
            this.mTitle = (TextView) view.findViewById(R.id.title);
            this.mUrl = (TextView) view.findViewById(R.id.url);
            this.mImage = (ImageView) view.findViewById(R.id.suggestionIcon);
            this.mSelect = (ImageView) view.findViewById(R.id.select);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class SuggestionsComparator implements Comparator<BookMarkItem> {
        private SuggestionsComparator() {
        }

        public /* synthetic */ SuggestionsComparator(int i2) {
            this();
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x002b, code lost:
        
            if (r5.getImageId() != com.turbr00t.idm.R.drawable.ic_history) goto L17;
         */
        @Override // java.util.Comparator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public int compare(BookMarkItem bookMarkItem, BookMarkItem bookMarkItem2) {
            if (bookMarkItem == null && bookMarkItem2 == null) {
                return 0;
            }
            if (bookMarkItem != null) {
                if (bookMarkItem2 != null) {
                    if (bookMarkItem.getImageId() == bookMarkItem2.getImageId()) {
                        return 0;
                    }
                    if (bookMarkItem.getImageId() != R.drawable.ic_bookmark) {
                        if (bookMarkItem2.getImageId() != R.drawable.ic_bookmark) {
                        }
                    }
                }
                return 1;
            }
            return -1;
        }
    }

    public SuggestionsAdapter(Activity activity, TabsManager tabsManager, SearchView searchView, boolean z, boolean z2) {
        BrowserApp.getAppComponent().inject(this);
        this.mContext = activity;
        this.mTabsManager = tabsManager;
        this.mDarkTheme = z;
        this.mIsIncognito = z2;
        this.mSerachView = searchView;
        refreshBookmarks();
        Integer m7861 = d43.m4567(activity).m7861(null);
        this.mSearchDrawable = ThemeUtils.getThemedDrawable(activity, R.drawable.ic_search, z, m7861);
        this.mBookmarkDrawable = ThemeUtils.getThemedDrawable(activity, R.drawable.ic_bookmark, z, m7861);
        this.mHistoryDrawable = ThemeUtils.getThemedDrawable(activity, R.drawable.ic_history, z, m7861);
        this.mClipboardDrawable = ThemeUtils.getThemedDrawable(activity, R.drawable.ic_action_copy_dark, z, m7861);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearSuggestions() {
        ir1 ir1Var = new ir1(new bk2(this, 0));
        ir1Var.f7405 = FILTER_SCHEDULER;
        ir1Var.f7407 = e10.m5045();
        zh1 zh1Var = new zh1(ir1Var, 17);
        sb2 sb2Var = ir1Var.f7405;
        if (sb2Var != null) {
            sb2Var.execute(zh1Var);
        } else {
            ir1Var.f7404.execute(zh1Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BookMarkItem> combineResults() {
        ArrayList arrayList = new ArrayList(6);
        Iterator<BookMarkItem> it = this.mBookmarks.iterator();
        Iterator<BookMarkItem> it2 = this.mHistory.iterator();
        ListIterator<BookMarkItem> listIterator = this.mSuggestions.listIterator();
        while (arrayList.size() < 6 && (it.hasNext() || listIterator.hasNext() || it2.hasNext())) {
            if (it.hasNext()) {
                arrayList.add(it.next());
            }
            if (listIterator.hasNext() && arrayList.size() < 6) {
                arrayList.add(listIterator.next());
            }
            if (it2.hasNext() && arrayList.size() < 6) {
                arrayList.add(it2.next());
            }
        }
        Collections.sort(arrayList, this.mFilterComparator);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BookMarkItem> getBookmarksForQuery(String str) {
        ArrayList arrayList = new ArrayList(6);
        Locale locale = this.mContext.getResources().getConfiguration().locale;
        String lowerCase = str.toLowerCase(locale);
        String lowerCase2 = str.toLowerCase(Locale.ROOT);
        boolean z = d43.m4567(this.mContext).f11349;
        int i2 = 0;
        for (int i3 = 0; i3 < this.mAllBookmarks.size(); i3++) {
            BookMarkItem bookMarkItem = this.mAllBookmarks.get(i3);
            if (z || !bookMarkItem.isJavaScript()) {
                if (i2 >= 6) {
                    break;
                }
                if (bookMarkItem.getTitle().toLowerCase(locale).contains(lowerCase) || (!bookMarkItem.isJavaScript() && bookMarkItem.getUrl().toLowerCase(Locale.ROOT).contains(lowerCase2))) {
                    arrayList.add(bookMarkItem);
                    i2++;
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BookMarkItem> getHistoryForQuery(String str) {
        return this.mDatabaseHandler.findItemsContaining(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<BookMarkItem> getSuggestionsForQuery(String str) {
        SuggestionsManager.Source source;
        int m7909 = d43.m4567(this.mContext).m7909(this.mIsIncognito);
        Activity activity = this.mContext;
        if (m7909 == 1) {
            source = SuggestionsManager.Source.GOOGLE;
        } else {
            int m79092 = d43.m4567(activity).m7909(this.mIsIncognito);
            activity = this.mContext;
            if (m79092 == 2) {
                source = SuggestionsManager.Source.DUCK;
            } else {
                int m79093 = d43.m4567(activity).m7909(this.mIsIncognito);
                activity = this.mContext;
                if (m79093 == 3) {
                    source = SuggestionsManager.Source.BAIDU;
                } else {
                    int m79094 = d43.m4567(activity).m7909(this.mIsIncognito);
                    activity = this.mContext;
                    if (m79094 == 4) {
                        source = SuggestionsManager.Source.YAHOO;
                    } else {
                        int m79095 = d43.m4567(activity).m7909(this.mIsIncognito);
                        activity = this.mContext;
                        if (m79095 == 5) {
                            source = SuggestionsManager.Source.YAHOO_JAPAN;
                        } else {
                            int m79096 = d43.m4567(activity).m7909(this.mIsIncognito);
                            activity = this.mContext;
                            if (m79096 != 6) {
                                if (d43.m4567(activity).m7909(this.mIsIncognito) != 7) {
                                    return new ArrayList(0);
                                }
                                Activity activity2 = this.mContext;
                                return SuggestionsManager.getNetworkSuggestions(str, activity2, SuggestionsManager.Source.BRAVE, d43.m4567(activity2).f11258);
                            }
                            source = SuggestionsManager.Source.AOL;
                        }
                    }
                }
            }
        }
        return SuggestionsManager.getNetworkSuggestions(str, activity, source, d43.m4567(activity).f11258);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$clearSuggestions$2(uj2 uj2Var) {
        this.mBookmarks.clear();
        this.mHistory.clear();
        this.mSuggestions.clear();
        ((hr1) uj2Var).m5923();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getView$1(BookMarkItem bookMarkItem, View view) {
        SearchView searchView;
        String title;
        if (TextUtils.isEmpty(bookMarkItem.getUrl()) || bookMarkItem.getUrl().startsWith(this.mContext.getString(R.string.suggestion))) {
            searchView = this.mSerachView;
            if (TextUtils.isEmpty(bookMarkItem.getTitle())) {
                title = bookMarkItem.getTitle();
            } else {
                title = bookMarkItem.getTitle() + " ";
            }
        } else {
            searchView = this.mSerachView;
            title = bookMarkItem.getUrl();
        }
        searchView.setSafeText(title);
        SearchView searchView2 = this.mSerachView;
        searchView2.setSelection(searchView2.length());
        this.mSerachView.requestFocus();
        this.mSerachView.dismissDropDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$refreshBookmarks$0(uj2 uj2Var) {
        this.mAllBookmarks.clear();
        this.mAllBookmarks.addAll(this.mBookmarkManager.getAllBookmarks(this.mContext, true));
        ((hr1) uj2Var).m5923();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void publishResults(List<BookMarkItem> list) {
        List<BookMarkItem> list2;
        try {
            this.mFilteredList.clear();
            TabsManager tabsManager = this.mTabsManager;
            BookMarkItem bookMarkItem = null;
            String url = (tabsManager == null || tabsManager.getCurrentTab() == null) ? null : this.mTabsManager.getCurrentTab().getUrl();
            String m4667 = d43.m4667(this.mContext, clipboardItem);
            String m4687 = d43.m4277(m4667) ? d43.m4687(m4667, false, false) : null;
            SearchView searchView = this.mSerachView;
            String trim = searchView != null ? searchView.getSafeText().trim() : null;
            if (!TextUtils.isEmpty(m4687) && TextUtils.isEmpty(trim) && !d43.m4204(m4687, url)) {
                bookMarkItem = new BookMarkItem("", m4687, this.mContext.getString(R.string.link_you_copied), R.drawable.ic_action_copy_dark);
            } else if (TextUtils.isEmpty(trim) && !TextUtils.isEmpty(m4667)) {
                if (m4667.length() > 1024 && !d43.m4238("data:", m4667)) {
                    m4667 = m4667.substring(0, Barcode.UPC_E);
                }
                bookMarkItem = new BookMarkItem("", m4667, this.mContext.getString(R.string.text_you_copied), R.drawable.ic_action_copy_dark);
            }
            if (bookMarkItem != null) {
                this.mFilteredList.add(bookMarkItem);
            }
            if (list != null) {
                if (bookMarkItem == null || list.size() < 6) {
                    list2 = this.mFilteredList;
                } else {
                    list2 = this.mFilteredList;
                    list = list.subList(0, 5);
                }
                list2.addAll(list);
            }
        } catch (Throwable unused) {
        }
        notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean shouldRequestNetwork() {
        return d43.m4567(this.mContext).m7909(this.mIsIncognito) != 8;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mFilteredList.size();
    }

    @Override // android.widget.Filterable
    public Filter getFilter() {
        return new SearchFilter(this);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i2) {
        if (i2 > this.mFilteredList.size() || i2 < 0) {
            return null;
        }
        return this.mFilteredList.get(i2);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i2) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public View getView(int i2, View view, ViewGroup viewGroup) {
        SuggestionHolder suggestionHolder;
        int i3 = 0;
        if (view == null) {
            view = LayoutInflater.from(this.mContext).inflate(R.layout.two_line_autocomplete, viewGroup, false);
            suggestionHolder = new SuggestionHolder(view);
            if (this.mDarkTheme) {
                suggestionHolder.mTitle.setTextColor(-1);
                suggestionHolder.mUrl.setTextColor(d43.m4418(1.2f, 0.2f, -1));
            }
            Integer m7860 = d43.m4567(this.mContext).m7860(null);
            if (m7860 != null) {
                view.setBackgroundColor(m7860.intValue());
                Integer m7854 = d43.m4567(this.mContext).m7854(null);
                if (m7854 != null) {
                    suggestionHolder.mTitle.setTextColor(m7854.intValue());
                    suggestionHolder.mUrl.setTextColor(d43.m4723(0.7f, 0.2f, m7854.intValue()));
                }
            }
            view.setTag(suggestionHolder);
        } else {
            suggestionHolder = (SuggestionHolder) view.getTag();
        }
        BookMarkItem bookMarkItem = this.mFilteredList.get(i2);
        suggestionHolder.mTitle.setText(bookMarkItem.getTitle());
        suggestionHolder.mUrl.setText(bookMarkItem.getUrl());
        int imageId = bookMarkItem.getImageId();
        suggestionHolder.mImage.setImageDrawable(imageId != R.drawable.ic_action_copy_dark ? imageId != R.drawable.ic_bookmark ? imageId != R.drawable.ic_history ? this.mSearchDrawable : this.mHistoryDrawable : this.mBookmarkDrawable : this.mClipboardDrawable);
        suggestionHolder.mSelect.setOnClickListener(new ck2(i3, this, bookMarkItem));
        return view;
    }

    public void refreshBookmarks() {
        ir1 ir1Var = new ir1(new bk2(this, 1));
        sb2 m5018 = e10.m5018();
        ir1Var.f7405 = m5018;
        zh1 zh1Var = new zh1(ir1Var, 17);
        if (m5018 != null) {
            m5018.execute(zh1Var);
        } else {
            ir1Var.f7404.execute(zh1Var);
        }
    }
}
