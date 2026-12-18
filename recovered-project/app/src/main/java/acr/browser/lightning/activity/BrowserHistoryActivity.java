package acr.browser.lightning.activity;

import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.bus.BrowserEvents;
import acr.browser.lightning.constant.StartPageSettingsStore;
import acr.browser.lightning.database.HistoryDatabase;
import acr.browser.lightning.database.HistoryRecord;
import acr.browser.lightning.utils.WebUtils;
import acr.browser.lightning.view.ESearchView;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.RadioButton;
import com.aspsine.multithreaddownload.StringPair;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.aspsine.multithreaddownload.util.HomeTabInfo;
import com.rengwuxian.materialedittext.EImageView;
import com.rengwuxian.materialedittext.ETextView;
import com.rengwuxian.materialedittext.LTextView;
import com.turbr00t.idm.R;
import i.ab2;
import i.bb1;
import i.c01;
import i.c4;
import i.d43;
import i.ei1;
import i.he0;
import i.jk;
import i.km2;
import i.li1;
import i.m30;
import i.mi1;
import i.n1;
import i.n2;
import i.o7;
import i.ol;
import i.ox0;
import i.rz0;
import i.s3;
import i.s4;
import i.sk;
import i.um;
import i.vj;
import i.vk;
import i.vm;
import i.vs1;
import i.xg0;
import i.xk;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class BrowserHistoryActivity extends MyAppCompatActivity {
    private static final int INTENT_SHARE_TEXT = 1;
    private HistoryAdapter adapter;
    private Drawable defaultIcon;
    private int historyCount = 0;
    private final Map<String, Drawable> iconCache = new HashMap(40);
    private long lastEndDate;
    private int lastLimit;
    private String lastSearchString;
    private int lastSort;
    private long lastStartDate;
    private RecyclerView list;
    private View loading;

    @Inject
    ol mEventBus;

    @Inject
    HistoryDatabase mHistoryDatabase;
    private Drawable normalDrawable;
    private LinkedHashMap<Long, HistoryRecord> originalValues;
    private TextView record_count;
    private Drawable selectedDrawable;
    private LoadDataTask task;
    private Toolbar toolbar;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.BrowserHistoryActivity$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements SearchView.OnQueryTextListener {
        final /* synthetic */ ESearchView val$searchView;

        public AnonymousClass1(ESearchView eSearchView) {
            r2 = eSearchView;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            if (!r2.isProgrammaticCollapse() && !d43.m4681(str, BrowserHistoryActivity.this.lastSearchString)) {
                BrowserHistoryActivity.this.lastSearchString = str;
                BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                browserHistoryActivity.initiateLoad(browserHistoryActivity.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            if (!r2.isProgrammaticCollapse() && !d43.m4681(str, BrowserHistoryActivity.this.lastSearchString)) {
                BrowserHistoryActivity.this.lastSearchString = str;
                BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                browserHistoryActivity.initiateLoad(browserHistoryActivity.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
            }
            return true;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.BrowserHistoryActivity$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements MenuItem.OnActionExpandListener {
        final /* synthetic */ ESearchView val$searchView;

        public AnonymousClass2(ESearchView eSearchView) {
            r2 = eSearchView;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(BrowserHistoryActivity.this.lastSearchString)) {
                BrowserHistoryActivity.this.lastSearchString = "";
                BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                browserHistoryActivity.initiateLoad(browserHistoryActivity.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
            }
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(BrowserHistoryActivity.this.lastSearchString)) {
                BrowserHistoryActivity.this.lastSearchString = "";
                BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                browserHistoryActivity.initiateLoad(browserHistoryActivity.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
            }
            return true;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.BrowserHistoryActivity$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements um {
        final /* synthetic */ AtomicInteger val$startDayRef;
        final /* synthetic */ AtomicInteger val$startMonthRef;
        final /* synthetic */ AtomicInteger val$startYearRef;
        final /* synthetic */ TextView val$start_date;

        public AnonymousClass3(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, TextView textView) {
            r2 = atomicInteger;
            r3 = atomicInteger2;
            r4 = atomicInteger3;
            r5 = textView;
        }

        @Override // i.um
        public void onDateSet(vm vmVar, int i2, int i3, int i4) {
            r2.set(i2);
            r3.set(i3);
            r4.set(i4);
            BrowserHistoryActivity.this.setDateText(r5, R.string.start_date_x, d43.m4489(i2, i3, i4));
        }

        @Override // i.um
        public void onReset(vm vmVar) {
            r2.set(0);
            r3.set(0);
            r4.set(0);
            BrowserHistoryActivity.this.setDateText(r5, R.string.start_date_x, null);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.BrowserHistoryActivity$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 implements um {
        final /* synthetic */ AtomicInteger val$endDayRef;
        final /* synthetic */ AtomicInteger val$endMonthRef;
        final /* synthetic */ AtomicInteger val$endYearRef;
        final /* synthetic */ TextView val$end_date;

        public AnonymousClass4(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, TextView textView) {
            r2 = atomicInteger;
            r3 = atomicInteger2;
            r4 = atomicInteger3;
            r5 = textView;
        }

        @Override // i.um
        public void onDateSet(vm vmVar, int i2, int i3, int i4) {
            r2.set(i2);
            r3.set(i3);
            r4.set(i4);
            BrowserHistoryActivity.this.setDateText(r5, R.string.end_date_x, d43.m4489(i2, i3, i4));
        }

        @Override // i.um
        public void onReset(vm vmVar) {
            r2.set(0);
            r3.set(0);
            r4.set(0);
            BrowserHistoryActivity.this.setDateText(r5, R.string.end_date_x, null);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.BrowserHistoryActivity$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 implements um {
        final /* synthetic */ AtomicInteger val$startDayRef;
        final /* synthetic */ AtomicInteger val$startMonthRef;
        final /* synthetic */ AtomicInteger val$startYearRef;
        final /* synthetic */ TextView val$start_date;

        public AnonymousClass5(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, TextView textView) {
            r2 = atomicInteger;
            r3 = atomicInteger2;
            r4 = atomicInteger3;
            r5 = textView;
        }

        @Override // i.um
        public void onDateSet(vm vmVar, int i2, int i3, int i4) {
            r2.set(i2);
            r3.set(i3);
            r4.set(i4);
            BrowserHistoryActivity.this.setDateText(r5, R.string.start_date_x, d43.m4489(i2, i3, i4));
        }

        @Override // i.um
        public void onReset(vm vmVar) {
            r2.set(0);
            r3.set(0);
            r4.set(0);
            BrowserHistoryActivity.this.setDateText(r5, R.string.start_date_x, null);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.BrowserHistoryActivity$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 implements um {
        final /* synthetic */ AtomicInteger val$endDayRef;
        final /* synthetic */ AtomicInteger val$endMonthRef;
        final /* synthetic */ AtomicInteger val$endYearRef;
        final /* synthetic */ TextView val$end_date;

        public AnonymousClass6(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, TextView textView) {
            r2 = atomicInteger;
            r3 = atomicInteger2;
            r4 = atomicInteger3;
            r5 = textView;
        }

        @Override // i.um
        public void onDateSet(vm vmVar, int i2, int i3, int i4) {
            r2.set(i2);
            r3.set(i3);
            r4.set(i4);
            BrowserHistoryActivity.this.setDateText(r5, R.string.end_date_x, d43.m4489(i2, i3, i4));
        }

        @Override // i.um
        public void onReset(vm vmVar) {
            r2.set(0);
            r3.set(0);
            r4.set(0);
            BrowserHistoryActivity.this.setDateText(r5, R.string.end_date_x, null);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.BrowserHistoryActivity$7 */
    /* loaded from: classes.dex */
    public class AnonymousClass7 extends bb1 {
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ long val$endDate;
        final /* synthetic */ long val$startDate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(c01 c01Var, long j, long j2, mi1 mi1Var) {
            super(c01Var);
            r3 = j;
            r5 = j2;
            r7 = mi1Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
            WebUtils.clearHistory(browserHistoryActivity, browserHistoryActivity.mHistoryDatabase, r3, r5);
            BrowserHistoryActivity.this.originalValues = null;
            BrowserHistoryActivity.this.historyCount = 0;
            return null;
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            super.onError2(th);
            BrowserHistoryActivity.this.originalValues = null;
            BrowserHistoryActivity.this.historyCount = 0;
            BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
            browserHistoryActivity.initiateLoad(browserHistoryActivity.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
            r7.dismiss();
        }

        @Override // i.bb1
        public void onSuccess2(Void r9) {
            BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
            d43.m4244(browserHistoryActivity, browserHistoryActivity.getString(R.string.success_action), 1);
            BrowserHistoryActivity browserHistoryActivity2 = BrowserHistoryActivity.this;
            browserHistoryActivity2.initiateLoad(browserHistoryActivity2.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
            r7.dismiss();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.BrowserHistoryActivity$8 */
    /* loaded from: classes.dex */
    public class AnonymousClass8 extends bb1 {
        final /* synthetic */ boolean val$multi;
        final /* synthetic */ Collection val$records;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(c01 c01Var, Collection collection, boolean z) {
            super(c01Var);
            r3 = collection;
            r4 = z;
        }

        @Override // i.xg0
        public Void doInBackground() {
            HashSet hashSet = new HashSet(r3.size());
            Iterator it = r3.iterator();
            while (it.hasNext()) {
                hashSet.add(String.valueOf(((HistoryRecord) ((Pair) it.next()).getValue()).getId()));
                if (hashSet.size() > 99) {
                    BrowserHistoryActivity.this.mHistoryDatabase.deleteHistoryItems(hashSet);
                    hashSet.clear();
                }
            }
            BrowserHistoryActivity.this.mHistoryDatabase.deleteHistoryItems(hashSet);
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
            d43.m4244(browserHistoryActivity, browserHistoryActivity.getString(R.string.success_action), 1);
            BrowserHistoryActivity.this.historyCount -= r3.size();
            BrowserHistoryActivity.this.adapter.remove(r3, r4);
            BrowserHistoryActivity.this.updateRecordText();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class HistoryAdapter extends androidx.recyclerview.widget.m {
        private final Map<Long, Pair<Integer, HistoryRecord>> selection = new LinkedHashMap();
        private final List<HistoryRecord> values;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class ViewHolder extends androidx.recyclerview.widget.y {
            public EImageView action;
            public ETextView header;
            public ImageView icon;
            public View icon_layout;
            public ETextView time;
            public ETextView title;
            public LTextView url;

            public ViewHolder(View view) {
                super(view);
                View findViewById = view.findViewById(R.id.item_layout);
                this.header = (ETextView) view.findViewById(R.id.header);
                this.icon_layout = view.findViewById(R.id.icon_layout);
                this.icon = (ImageView) view.findViewById(R.id.icon);
                this.title = (ETextView) view.findViewById(R.id.title);
                this.url = (LTextView) view.findViewById(R.id.url);
                this.time = (ETextView) view.findViewById(R.id.time);
                EImageView eImageView = (EImageView) view.findViewById(R.id.action);
                this.action = eImageView;
                final int i2 = 0;
                eImageView.setOnClickListener(new View.OnClickListener(this) { // from class: i.wk

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BrowserHistoryActivity.HistoryAdapter.ViewHolder f15799;

                    {
                        this.f15799 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i3 = i2;
                        BrowserHistoryActivity.HistoryAdapter.ViewHolder viewHolder = this.f15799;
                        if (i3 != 0) {
                            viewHolder.lambda$new$2(view2);
                        } else {
                            viewHolder.lambda$new$1(view2);
                        }
                    }
                });
                final int i3 = 1;
                findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: i.wk

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BrowserHistoryActivity.HistoryAdapter.ViewHolder f15799;

                    {
                        this.f15799 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i32 = i3;
                        BrowserHistoryActivity.HistoryAdapter.ViewHolder viewHolder = this.f15799;
                        if (i32 != 0) {
                            viewHolder.lambda$new$2(view2);
                        } else {
                            viewHolder.lambda$new$1(view2);
                        }
                    }
                });
                findViewById.setOnLongClickListener(new c4(this, 4));
            }

            public /* synthetic */ boolean lambda$new$0(List list, MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.action_new_tab) {
                    BrowserHistoryActivity.this.openHistoryNewTab(list, false);
                } else if (menuItem.getItemId() == R.id.action_background_tab) {
                    BrowserHistoryActivity.this.openHistoryNewTab(list, true);
                } else if (menuItem.getItemId() == R.id.action_new_incognito_tab) {
                    BrowserHistoryActivity.this.openHistoryIncognitoTab(list);
                } else if (menuItem.getItemId() == R.id.action_copy) {
                    BrowserHistoryActivity.this.copyHistoryLink(list);
                } else if (menuItem.getItemId() == R.id.action_share) {
                    BrowserHistoryActivity.this.shareHistory(list);
                } else if (menuItem.getItemId() == R.id.action_delete) {
                    BrowserHistoryActivity.this.deleteHistory(list, false);
                }
                return true;
            }

            public void lambda$new$1(View view) {
                int adapterPosition = getAdapterPosition();
                List singletonList = Collections.singletonList(new Pair(Integer.valueOf(adapterPosition), (HistoryRecord) HistoryAdapter.this.values.get(adapterPosition)));
                PopupMenu popupMenu = new PopupMenu(BrowserHistoryActivity.this, view);
                BrowserHistoryActivity.this.getMenuInflater().inflate(R.menu.menu_history_row, popupMenu.getMenu());
                rz0.m9063(popupMenu.getMenu());
                if (d43.m4567(BrowserHistoryActivity.this.getApplicationContext()).m7856(null) == null && !BrowserHistoryActivity.this.isDarkTheme()) {
                    rz0.m9062(popupMenu.getMenu().findItem(R.id.action_new_tab), -1979711488);
                    rz0.m9062(popupMenu.getMenu().findItem(R.id.action_background_tab), -1979711488);
                    rz0.m9062(popupMenu.getMenu().findItem(R.id.action_new_incognito_tab), -1979711488);
                    rz0.m9062(popupMenu.getMenu().findItem(R.id.action_copy), -1979711488);
                    rz0.m9062(popupMenu.getMenu().findItem(R.id.action_share), -1979711488);
                    rz0.m9062(popupMenu.getMenu().findItem(R.id.action_delete), -1979711488);
                }
                popupMenu.setOnMenuItemClickListener(new s4(9, this, singletonList));
                popupMenu.show();
            }

            public /* synthetic */ void lambda$new$2(View view) {
                int adapterPosition = getAdapterPosition();
                HistoryRecord historyRecord = (HistoryRecord) HistoryAdapter.this.values.get(adapterPosition);
                int size = HistoryAdapter.this.selection.size();
                HistoryAdapter historyAdapter = HistoryAdapter.this;
                if (size <= 0) {
                    BrowserHistoryActivity.this.openHistoryNewTab(Collections.singletonList(new Pair(Integer.valueOf(adapterPosition), historyRecord)), false);
                    return;
                }
                boolean containsKey = historyAdapter.selection.containsKey(Long.valueOf(historyRecord.getId()));
                HistoryAdapter historyAdapter2 = HistoryAdapter.this;
                if (containsKey) {
                    historyAdapter2.selection.remove(Long.valueOf(historyRecord.getId()));
                } else {
                    historyAdapter2.selection.put(Long.valueOf(historyRecord.getId()), new Pair(Integer.valueOf(adapterPosition), historyRecord));
                }
                int size2 = HistoryAdapter.this.selection.size();
                HistoryAdapter historyAdapter3 = HistoryAdapter.this;
                if (size2 > 0) {
                    historyAdapter3.notifyItemChanged(adapterPosition);
                } else {
                    historyAdapter3.notifyDataSetChanged();
                }
                BrowserHistoryActivity.this.toggleMultiSelect();
            }

            public /* synthetic */ boolean lambda$new$3(View view) {
                int i2;
                HistoryAdapter historyAdapter;
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1 && adapterPosition < HistoryAdapter.this.getItemCount()) {
                    int size = HistoryAdapter.this.selection.size();
                    HistoryAdapter historyAdapter2 = HistoryAdapter.this;
                    if (size > 0) {
                        long latestSelectedId = historyAdapter2.getLatestSelectedId();
                        int i3 = adapterPosition - 1;
                        while (true) {
                            if (i3 < 0) {
                                i3 = -1;
                                i2 = -1;
                                break;
                            }
                            if (latestSelectedId == HistoryAdapter.this.getItem(i3).getId()) {
                                i2 = adapterPosition;
                                break;
                            }
                            i3--;
                        }
                        if (i3 == -1) {
                            int i4 = adapterPosition + 1;
                            while (true) {
                                if (i4 >= HistoryAdapter.this.getItemCount()) {
                                    break;
                                }
                                if (latestSelectedId == HistoryAdapter.this.getItem(i4).getId()) {
                                    i3 = adapterPosition;
                                    i2 = i4;
                                    break;
                                }
                                i4++;
                            }
                        }
                        if (i3 != -1 && i2 != -1) {
                            int i5 = i3;
                            while (true) {
                                historyAdapter = HistoryAdapter.this;
                                if (i5 > i2) {
                                    break;
                                }
                                HistoryRecord item = historyAdapter.getItem(i5);
                                HistoryAdapter.this.selection.put(Long.valueOf(item.getId()), new Pair(Integer.valueOf(i5), item));
                                i5++;
                            }
                            HistoryRecord historyRecord = (HistoryRecord) historyAdapter.values.get(adapterPosition);
                            HistoryAdapter.this.selection.put(Long.valueOf(historyRecord.getId()), new Pair(Integer.valueOf(adapterPosition), historyRecord));
                            HistoryAdapter.this.notifyItemRangeChanged(i3, (i2 - i3) + 1);
                        }
                    } else {
                        HistoryRecord historyRecord2 = (HistoryRecord) historyAdapter2.values.get(adapterPosition);
                        HistoryAdapter.this.selection.put(Long.valueOf(historyRecord2.getId()), new Pair(Integer.valueOf(adapterPosition), historyRecord2));
                        HistoryAdapter.this.notifyDataSetChanged();
                    }
                    BrowserHistoryActivity.this.toggleMultiSelect();
                }
                return true;
            }
        }

        public HistoryAdapter(List<HistoryRecord> list) {
            this.values = list;
        }

        public static /* synthetic */ int lambda$remove$0(Integer num, Integer num2) {
            return num2.compareTo(num);
        }

        public void clearSelection() {
            clearSelection(0);
        }

        public void clearSelection(int i2) {
            if (this.selection.size() > 0) {
                this.selection.clear();
                if (i2 > 0) {
                    BrowserHistoryActivity.this.toolbar.postDelayed(new n1(this, 6), i2);
                } else {
                    notifyDataSetChanged();
                }
                BrowserHistoryActivity.this.toggleMultiSelect();
            }
        }

        public HistoryRecord getItem(int i2) {
            return this.values.get(i2);
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.values.size();
        }

        public long getLatestSelectedId() {
            Iterator<Long> it = this.selection.keySet().iterator();
            long j = -1;
            while (it.hasNext()) {
                j = it.next().longValue();
            }
            return j;
        }

        public Collection<Pair<Integer, HistoryRecord>> getSelected() {
            return this.selection.values();
        }

        public int getSelectedCount() {
            return this.selection.size();
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(ViewHolder viewHolder, int i2) {
            HistoryRecord historyRecord = this.values.get(i2);
            if (TextUtils.isEmpty(historyRecord.getHeader())) {
                MyAppCompatActivity.setVisibility(viewHolder.header, 8);
            } else {
                MyAppCompatActivity.setText(viewHolder.header, historyRecord.getHeader());
                MyAppCompatActivity.setVisibility(viewHolder.header, 0);
            }
            MyAppCompatActivity.setText(viewHolder.title, d43.m4429(historyRecord.getTitle(), historyRecord.getUrl()));
            MyAppCompatActivity.setText(viewHolder.url, historyRecord.getUrl());
            MyAppCompatActivity.setText(viewHolder.time, historyRecord.getTime());
            boolean containsKey = this.selection.containsKey(Long.valueOf(historyRecord.getId()));
            View view = viewHolder.icon_layout;
            BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
            if (containsKey) {
                view.setBackgroundDrawable(browserHistoryActivity.selectedDrawable);
                viewHolder.icon.setBackgroundDrawable(ContextCompat.getDrawable(BrowserHistoryActivity.this, R.drawable.ic_action_done));
            } else {
                view.setBackgroundDrawable(browserHistoryActivity.normalDrawable);
                viewHolder.icon.setBackgroundDrawable(BrowserHistoryActivity.this.getIcon(historyRecord.getDomain()));
            }
            MyAppCompatActivity.setVisibility(viewHolder.action, this.selection.size() > 0 ? 4 : 0);
        }

        @Override // androidx.recyclerview.widget.m
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            return new ViewHolder(BrowserHistoryActivity.this.getLayoutInflater().inflate(R.layout.history_row, viewGroup, false));
        }

        public void remove(Collection<Pair<Integer, HistoryRecord>> collection, boolean z) {
            ArrayList arrayList = new ArrayList(collection.size());
            Iterator<Pair<Integer, HistoryRecord>> it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Pair<Integer, HistoryRecord> next = it.next();
                if (this.values.get(next.getKey().intValue()).getId() == next.getValue().getId()) {
                    arrayList.add(next.getKey());
                } else {
                    for (int i2 = 0; i2 < this.values.size(); i2++) {
                        HistoryRecord historyRecord = this.values.get(i2);
                        Iterator<Pair<Integer, HistoryRecord>> it2 = collection.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (it2.next().getValue().getId() == historyRecord.getId()) {
                                    arrayList.add(Integer.valueOf(i2));
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                    }
                }
            }
            Collections.sort(arrayList, new i.k1(12));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Integer num = (Integer) it3.next();
                HistoryRecord historyRecord2 = num.intValue() < this.values.size() + (-1) ? this.values.get(num.intValue() + 1) : null;
                HistoryRecord remove = this.values.remove(num.intValue());
                if (BrowserHistoryActivity.this.originalValues != null) {
                    BrowserHistoryActivity.this.originalValues.remove(Long.valueOf(remove.getId()));
                }
                notifyItemRemoved(num.intValue());
                if (historyRecord2 != null && !TextUtils.isEmpty(remove.getHeader()) && TextUtils.isEmpty(historyRecord2.getHeader())) {
                    Calendar calendar = Calendar.getInstance();
                    Calendar calendar2 = (Calendar) calendar.clone();
                    calendar2.setTimeInMillis(historyRecord2.getModifiedDate());
                    historyRecord2.setHeader(rz0.m8980(BrowserHistoryActivity.this, calendar2, calendar));
                    notifyItemChanged(num.intValue());
                }
            }
            if (z) {
                clearSelection(500);
            }
        }

        public void replace(Collection<HistoryRecord> collection, boolean z) {
            this.values.clear();
            if (collection != null && collection.size() > 0) {
                this.values.addAll(collection);
            }
            notifyDataSetChanged();
            if (z && this.values.size() > 0) {
                BrowserHistoryActivity.this.list.scrollToPosition(0);
            }
            BrowserHistoryActivity.this.updateRecordText();
        }

        public void selectAll() {
            this.selection.clear();
            for (int i2 = 0; i2 < this.values.size(); i2++) {
                HistoryRecord historyRecord = this.values.get(i2);
                this.selection.put(Long.valueOf(historyRecord.getId()), new Pair<>(Integer.valueOf(i2), historyRecord));
            }
            notifyDataSetChanged();
            BrowserHistoryActivity.this.toggleMultiSelect();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class LoadDataTask extends xg0 {
        private final WeakReference<BrowserHistoryActivity> callBack;
        private List<HistoryRecord> data;
        private long endDate;
        private int limit;
        private String query;
        private boolean scroll2Top;
        private int sort;
        private long startDate;

        public LoadDataTask(BrowserHistoryActivity browserHistoryActivity, String str, long j, long j2, int i2, int i3, boolean z) {
            this.callBack = new WeakReference<>(browserHistoryActivity);
            this.query = str == null ? "" : str.toUpperCase(Locale.ROOT);
            this.startDate = j;
            this.endDate = j2;
            this.limit = i3;
            this.sort = i2;
            this.scroll2Top = z;
        }

        public /* synthetic */ int lambda$doInBackground$0(AlphanumComparator alphanumComparator, HistoryRecord historyRecord, HistoryRecord historyRecord2) {
            long modifiedDate;
            long modifiedDate2;
            String title;
            String title2;
            int i2 = this.sort;
            if (i2 != 1) {
                if (i2 == 2) {
                    title = historyRecord2.getTitle();
                    title2 = historyRecord.getTitle();
                } else if (i2 != 3) {
                    modifiedDate = historyRecord2.getModifiedDate();
                    modifiedDate2 = historyRecord.getModifiedDate();
                } else {
                    title = historyRecord.getTitle();
                    title2 = historyRecord2.getTitle();
                }
                return alphanumComparator.compare(title, title2);
            }
            modifiedDate = historyRecord.getModifiedDate();
            modifiedDate2 = historyRecord2.getModifiedDate();
            return Long.compare(modifiedDate, modifiedDate2);
        }

        @Override // i.xg0
        public Void doInBackground() {
            LoadDataTask loadDataTask;
            if (this.callBack.get() != null) {
                boolean z = this.callBack.get().originalValues == null;
                if (z) {
                    loadDataTask = this;
                    this.callBack.get().originalValues = this.callBack.get().mHistoryDatabase.getAllHistoryRecordMap(this.callBack.get(), this.query, this.startDate, this.endDate, this.sort, this.limit, loadDataTask);
                } else {
                    loadDataTask = this;
                }
                loadDataTask.callBack.get().loadIconCacheIfEmpty();
                if (loadDataTask.callBack.get().historyCount < loadDataTask.callBack.get().originalValues.size()) {
                    loadDataTask.callBack.get().historyCount = loadDataTask.callBack.get().mHistoryDatabase.getHistoryItemsCount();
                }
                if (loadDataTask.callBack.get().historyCount <= 0 || loadDataTask.callBack.get().historyCount != loadDataTask.callBack.get().originalValues.size()) {
                    loadDataTask.data = z ? new ArrayList<>(loadDataTask.callBack.get().originalValues.values()) : loadDataTask.callBack.get().mHistoryDatabase.getAllHistoryRecords(loadDataTask.callBack.get(), loadDataTask.query, loadDataTask.startDate, loadDataTask.endDate, loadDataTask.sort, loadDataTask.limit, loadDataTask);
                } else {
                    boolean isEmpty = TextUtils.isEmpty(loadDataTask.query);
                    if (loadDataTask.startDate > 0 || loadDataTask.endDate > 0 || !isEmpty) {
                        loadDataTask.data = new ArrayList(loadDataTask.callBack.get().originalValues.size());
                        for (HistoryRecord historyRecord : loadDataTask.callBack.get().originalValues.values()) {
                            if (loadDataTask.startDate <= 0 || historyRecord.getModifiedDate() >= loadDataTask.startDate) {
                                if (loadDataTask.endDate <= 0 || historyRecord.getModifiedDate() <= loadDataTask.endDate) {
                                    if (!isEmpty) {
                                        String title = historyRecord.getTitle();
                                        Locale locale = Locale.ROOT;
                                        if (!title.toUpperCase(locale).contains(loadDataTask.query) && !historyRecord.getUrl().toUpperCase(locale).contains(loadDataTask.query)) {
                                        }
                                    }
                                    loadDataTask.data.add(historyRecord);
                                }
                            }
                        }
                    } else {
                        loadDataTask.data = new ArrayList(loadDataTask.callBack.get().originalValues.values());
                    }
                    Collections.sort(loadDataTask.data, new xk(loadDataTask, new AlphanumComparator(), 0));
                    int i2 = loadDataTask.limit;
                    if (i2 > 0 && i2 < loadDataTask.data.size()) {
                        loadDataTask.data = loadDataTask.data.subList(0, loadDataTask.limit);
                    }
                    Calendar calendar = Calendar.getInstance();
                    int i3 = loadDataTask.sort;
                    if (i3 == 3 || i3 == 2) {
                        Calendar calendar2 = (Calendar) calendar.clone();
                        for (HistoryRecord historyRecord2 : loadDataTask.data) {
                            historyRecord2.setHeader(null);
                            calendar2.setTimeInMillis(historyRecord2.getModifiedDate());
                            historyRecord2.setTime(rz0.m8985(loadDataTask.callBack.get(), calendar2));
                        }
                    } else {
                        BrowserHistoryActivity browserHistoryActivity = loadDataTask.callBack.get();
                        Calendar calendar3 = null;
                        for (HistoryRecord historyRecord3 : loadDataTask.data) {
                            Calendar calendar4 = (Calendar) calendar.clone();
                            calendar4.setTimeInMillis(historyRecord3.getModifiedDate());
                            if (calendar3 != null && calendar3.get(6) == calendar4.get(6) && calendar3.get(1) == calendar4.get(1)) {
                                historyRecord3.setHeader(null);
                            } else {
                                historyRecord3.setHeader(rz0.m8980(browserHistoryActivity, calendar4, calendar));
                            }
                            historyRecord3.setTime(rz0.m8996(loadDataTask.callBack.get(), calendar4));
                            calendar3 = calendar4;
                        }
                    }
                }
            }
            return null;
        }

        @Override // i.xg0
        public void onCancelled(Void r1, Throwable th) {
            this.callBack.clear();
        }

        @Override // i.xg0
        public void onError(Throwable th) {
            if (this.callBack.get() != null) {
                if (!isCancelled()) {
                    d43.m4315(this.callBack.get(), th.getMessage(), 1);
                }
                this.callBack.get().onDataLoaded(this.data, this.scroll2Top);
            }
        }

        @Override // i.xg0
        public void onPostExecute(Void r2) {
            if (this.callBack.get() != null) {
                this.callBack.get().onDataLoaded(this.data, this.scroll2Top);
            }
        }

        @Override // i.xg0
        public void onPreExecute() {
            if (this.callBack.get() == null || this.callBack.get().originalValues != null) {
                return;
            }
            MyAppCompatActivity.setVisibility(this.callBack.get().loading, 0);
            MyAppCompatActivity.setVisibility(this.callBack.get().record_count, 8);
        }
    }

    private void addDomainIconsToCache(String str, String str2, Drawable drawable) {
        this.iconCache.put(str, drawable);
        this.iconCache.put("m." + str, drawable);
        this.iconCache.put("in." + str, drawable);
        this.iconCache.put("mobile." + str, drawable);
        this.iconCache.put("amp." + str, drawable);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.iconCache.put(str2 + ".co.", drawable);
        this.iconCache.put("m." + str2 + ".co.", drawable);
        this.iconCache.put("mobile." + str2 + ".co.", drawable);
        this.iconCache.put("amp." + str2 + ".co.", drawable);
        this.iconCache.put(str2 + ".com.", drawable);
        this.iconCache.put("m." + str2 + ".com.", drawable);
        this.iconCache.put("mobile." + str2 + ".com.", drawable);
        this.iconCache.put("amp." + str2 + ".com.", drawable);
    }

    public void copyHistoryLink(Collection<Pair<Integer, HistoryRecord>> collection) {
        StringBuilder sb = new StringBuilder();
        for (Pair<Integer, HistoryRecord> pair : collection) {
            if (sb.length() > 0) {
                sb.append("\n");
            }
            sb.append(pair.getValue().getUrl());
        }
        if (!d43.m4371(this, sb, false)) {
            d43.m4315(this, getString(R.string.unable_to_copy_text), 1);
        } else {
            d43.m4244(this, getString(R.string.message_link_copied), 1);
            this.adapter.clearSelection();
        }
    }

    public void deleteHistory(Collection<Pair<Integer, HistoryRecord>> collection, boolean z) {
        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(z ? R.string.q_delete_selected_records : R.string.q_delete_this_record).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new s3(this, collection, z, 1)).show();
    }

    public Drawable getIcon(String str) {
        Drawable drawable;
        if (!TextUtils.isEmpty(str)) {
            Drawable drawable2 = this.iconCache.get(str);
            if (drawable2 != null) {
                return drawable2;
            }
            int lastIndexOf = str.lastIndexOf(46);
            if (lastIndexOf != -1) {
                String substring = str.substring(0, lastIndexOf + 1);
                if ((substring.endsWith(".co.") || substring.endsWith(".com.")) && (drawable = this.iconCache.get(substring)) != null) {
                    return drawable;
                }
            }
            Drawable drawable3 = this.iconCache.get(String.valueOf(str.charAt(0)).toLowerCase(Locale.ROOT));
            if (drawable3 != null) {
                return drawable3;
            }
        }
        return this.defaultIcon;
    }

    public void initiateLoad(String str, long j, long j2, int i2, int i3, boolean z) {
        LoadDataTask loadDataTask = this.task;
        if (loadDataTask != null) {
            loadDataTask.cancel();
        }
        LoadDataTask loadDataTask2 = new LoadDataTask(this, str, j, j2, i2, i3, z);
        this.task = loadDataTask2;
        loadDataTask2.execute();
    }

    public /* synthetic */ void lambda$deleteHistory$14(Collection collection, boolean z, mi1 mi1Var, m30 m30Var) {
        new bb1(this) { // from class: acr.browser.lightning.activity.BrowserHistoryActivity.8
            final /* synthetic */ boolean val$multi;
            final /* synthetic */ Collection val$records;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(c01 this, Collection collection2, boolean z2) {
                super(this);
                r3 = collection2;
                r4 = z2;
            }

            @Override // i.xg0
            public Void doInBackground() {
                HashSet hashSet = new HashSet(r3.size());
                Iterator it = r3.iterator();
                while (it.hasNext()) {
                    hashSet.add(String.valueOf(((HistoryRecord) ((Pair) it.next()).getValue()).getId()));
                    if (hashSet.size() > 99) {
                        BrowserHistoryActivity.this.mHistoryDatabase.deleteHistoryItems(hashSet);
                        hashSet.clear();
                    }
                }
                BrowserHistoryActivity.this.mHistoryDatabase.deleteHistoryItems(hashSet);
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                d43.m4244(browserHistoryActivity, browserHistoryActivity.getString(R.string.success_action), 1);
                BrowserHistoryActivity.this.historyCount -= r3.size();
                BrowserHistoryActivity.this.adapter.remove(r3, r4);
                BrowserHistoryActivity.this.updateRecordText();
            }
        }.execute();
    }

    public void lambda$onCreate$0(View view) {
        try {
            if (this.adapter.getSelectedCount() > 0) {
                this.adapter.clearSelection();
            } else {
                finish();
            }
        } catch (Exception e) {
            d43.m4244(this, e.getMessage(), 1);
        }
    }

    public void lambda$onOptionsItemSelected$10(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, TextView textView, View view) {
        vm vmVar = new vm();
        vmVar.f15349 = getString(R.string.reset);
        vmVar.f15350 = true;
        vmVar.f15328 = new um() { // from class: acr.browser.lightning.activity.BrowserHistoryActivity.6
            final /* synthetic */ AtomicInteger val$endDayRef;
            final /* synthetic */ AtomicInteger val$endMonthRef;
            final /* synthetic */ AtomicInteger val$endYearRef;
            final /* synthetic */ TextView val$end_date;

            public AnonymousClass6(AtomicInteger atomicInteger4, AtomicInteger atomicInteger22, AtomicInteger atomicInteger32, TextView textView2) {
                r2 = atomicInteger4;
                r3 = atomicInteger22;
                r4 = atomicInteger32;
                r5 = textView2;
            }

            @Override // i.um
            public void onDateSet(vm vmVar2, int i2, int i3, int i4) {
                r2.set(i2);
                r3.set(i3);
                r4.set(i4);
                BrowserHistoryActivity.this.setDateText(r5, R.string.end_date_x, d43.m4489(i2, i3, i4));
            }

            @Override // i.um
            public void onReset(vm vmVar2) {
                r2.set(0);
                r3.set(0);
                r4.set(0);
                BrowserHistoryActivity.this.setDateText(r5, R.string.end_date_x, null);
            }
        };
        if (atomicInteger4.get() > 0) {
            vmVar.m9721(atomicInteger4.get(), atomicInteger22.get(), atomicInteger32.get());
        }
        vmVar.show(getSupportFragmentManager(), UUID.randomUUID().toString());
    }

    public /* synthetic */ void lambda$onOptionsItemSelected$12(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, AtomicInteger atomicInteger4, AtomicInteger atomicInteger5, AtomicInteger atomicInteger6, TextView textView, TextView textView2, mi1 mi1Var, m30 m30Var) {
        atomicInteger.set(0);
        atomicInteger2.set(0);
        atomicInteger3.set(0);
        atomicInteger4.set(0);
        atomicInteger5.set(0);
        atomicInteger6.set(0);
        setDateText(textView, R.string.start_date_x, null);
        setDateText(textView2, R.string.end_date_x, null);
    }

    public void lambda$onOptionsItemSelected$13(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, AtomicInteger atomicInteger4, AtomicInteger atomicInteger5, AtomicInteger atomicInteger6, mi1 mi1Var, m30 m30Var) {
        long timeInMillis = atomicInteger.get() > 0 ? d43.m4489(atomicInteger.get(), atomicInteger2.get(), atomicInteger3.get()).getTimeInMillis() : 0L;
        long m4498 = atomicInteger4.get() > 0 ? d43.m4498(d43.m4489(atomicInteger4.get(), atomicInteger5.get(), atomicInteger6.get())) : 0L;
        if (m4498 <= 0 || timeInMillis <= m4498) {
            new bb1(mi1Var) { // from class: acr.browser.lightning.activity.BrowserHistoryActivity.7
                final /* synthetic */ mi1 val$dialog;
                final /* synthetic */ long val$endDate;
                final /* synthetic */ long val$startDate;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(mi1 mi1Var2, long timeInMillis2, long m44982, mi1 mi1Var22) {
                    super(mi1Var22);
                    r3 = timeInMillis2;
                    r5 = m44982;
                    r7 = mi1Var22;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                    WebUtils.clearHistory(browserHistoryActivity, browserHistoryActivity.mHistoryDatabase, r3, r5);
                    BrowserHistoryActivity.this.originalValues = null;
                    BrowserHistoryActivity.this.historyCount = 0;
                    return null;
                }

                @Override // i.bb1
                public void onError2(Throwable th) {
                    super.onError2(th);
                    BrowserHistoryActivity.this.originalValues = null;
                    BrowserHistoryActivity.this.historyCount = 0;
                    BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                    browserHistoryActivity.initiateLoad(browserHistoryActivity.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
                    r7.dismiss();
                }

                @Override // i.bb1
                public void onSuccess2(Void r9) {
                    BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                    d43.m4244(browserHistoryActivity, browserHistoryActivity.getString(R.string.success_action), 1);
                    BrowserHistoryActivity browserHistoryActivity2 = BrowserHistoryActivity.this;
                    browserHistoryActivity2.initiateLoad(browserHistoryActivity2.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
                    r7.dismiss();
                }
            }.execute();
        } else {
            he0.m5796(mi1Var22.f9645, getString(R.string.err_start_date_greater_than_end_date), -1).show();
        }
    }

    public void lambda$onOptionsItemSelected$3(RadioButton radioButton, EditText editText, RadioButton radioButton2, RadioButton radioButton3, RadioButton radioButton4, RadioButton radioButton5, RadioButton radioButton6, RadioButton radioButton7, mi1 mi1Var, m30 m30Var) {
        if (radioButton.isChecked() && editText.getText().length() == 0) {
            editText.setError(getString(R.string.please_enter_valid_x, getString(R.string.limit)));
            return;
        }
        int m4499 = radioButton2.isChecked() ? 100 : radioButton3.isChecked() ? 500 : radioButton4.isChecked() ? 1000 : radioButton5.isChecked() ? 5000 : radioButton6.isChecked() ? 10000 : radioButton7.isChecked() ? 0 : radioButton.isChecked() ? d43.m4499(0, editText.getText().toString()) : this.lastLimit;
        if (m4499 != this.lastLimit) {
            this.lastLimit = m4499;
            ox0 m4567 = d43.m4567(this);
            int i2 = this.lastLimit;
            m4567.f11276 = i2;
            d43.m4566(d43.f4112).m7594(i2, "br_his_limit");
            initiateLoad(this.lastSearchString, this.lastStartDate, this.lastEndDate, this.lastSort, this.lastLimit, false);
        }
        mi1Var.dismiss();
    }

    public void lambda$onOptionsItemSelected$4(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, TextView textView, View view) {
        vm vmVar = new vm();
        vmVar.f15349 = getString(R.string.reset);
        vmVar.f15350 = true;
        vmVar.f15328 = new um() { // from class: acr.browser.lightning.activity.BrowserHistoryActivity.3
            final /* synthetic */ AtomicInteger val$startDayRef;
            final /* synthetic */ AtomicInteger val$startMonthRef;
            final /* synthetic */ AtomicInteger val$startYearRef;
            final /* synthetic */ TextView val$start_date;

            public AnonymousClass3(AtomicInteger atomicInteger4, AtomicInteger atomicInteger22, AtomicInteger atomicInteger32, TextView textView2) {
                r2 = atomicInteger4;
                r3 = atomicInteger22;
                r4 = atomicInteger32;
                r5 = textView2;
            }

            @Override // i.um
            public void onDateSet(vm vmVar2, int i2, int i3, int i4) {
                r2.set(i2);
                r3.set(i3);
                r4.set(i4);
                BrowserHistoryActivity.this.setDateText(r5, R.string.start_date_x, d43.m4489(i2, i3, i4));
            }

            @Override // i.um
            public void onReset(vm vmVar2) {
                r2.set(0);
                r3.set(0);
                r4.set(0);
                BrowserHistoryActivity.this.setDateText(r5, R.string.start_date_x, null);
            }
        };
        if (atomicInteger4.get() > 0) {
            vmVar.m9721(atomicInteger4.get(), atomicInteger22.get(), atomicInteger32.get());
        } else {
            Calendar calendar = Calendar.getInstance();
            calendar.add(2, -1);
            vmVar.m9721(calendar.get(1), calendar.get(2), calendar.get(5));
        }
        vmVar.show(getSupportFragmentManager(), UUID.randomUUID().toString());
    }

    public void lambda$onOptionsItemSelected$5(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, TextView textView, View view) {
        vm vmVar = new vm();
        vmVar.f15349 = getString(R.string.reset);
        vmVar.f15350 = true;
        vmVar.f15328 = new um() { // from class: acr.browser.lightning.activity.BrowserHistoryActivity.4
            final /* synthetic */ AtomicInteger val$endDayRef;
            final /* synthetic */ AtomicInteger val$endMonthRef;
            final /* synthetic */ AtomicInteger val$endYearRef;
            final /* synthetic */ TextView val$end_date;

            public AnonymousClass4(AtomicInteger atomicInteger4, AtomicInteger atomicInteger22, AtomicInteger atomicInteger32, TextView textView2) {
                r2 = atomicInteger4;
                r3 = atomicInteger22;
                r4 = atomicInteger32;
                r5 = textView2;
            }

            @Override // i.um
            public void onDateSet(vm vmVar2, int i2, int i3, int i4) {
                r2.set(i2);
                r3.set(i3);
                r4.set(i4);
                BrowserHistoryActivity.this.setDateText(r5, R.string.end_date_x, d43.m4489(i2, i3, i4));
            }

            @Override // i.um
            public void onReset(vm vmVar2) {
                r2.set(0);
                r3.set(0);
                r4.set(0);
                BrowserHistoryActivity.this.setDateText(r5, R.string.end_date_x, null);
            }
        };
        if (atomicInteger4.get() > 0) {
            vmVar.m9721(atomicInteger4.get(), atomicInteger22.get(), atomicInteger32.get());
        }
        vmVar.show(getSupportFragmentManager(), UUID.randomUUID().toString());
    }

    public /* synthetic */ void lambda$onOptionsItemSelected$7(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, AtomicInteger atomicInteger4, AtomicInteger atomicInteger5, AtomicInteger atomicInteger6, TextView textView, TextView textView2, mi1 mi1Var, m30 m30Var) {
        atomicInteger.set(0);
        atomicInteger2.set(0);
        atomicInteger3.set(0);
        atomicInteger4.set(0);
        atomicInteger5.set(0);
        atomicInteger6.set(0);
        setDateText(textView, R.string.start_date_x, null);
        setDateText(textView2, R.string.end_date_x, null);
    }

    public void lambda$onOptionsItemSelected$8(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, AtomicInteger atomicInteger4, AtomicInteger atomicInteger5, AtomicInteger atomicInteger6, mi1 mi1Var, m30 m30Var) {
        long timeInMillis = atomicInteger.get() > 0 ? d43.m4489(atomicInteger.get(), atomicInteger2.get(), atomicInteger3.get()).getTimeInMillis() : 0L;
        long m4498 = atomicInteger4.get() > 0 ? d43.m4498(d43.m4489(atomicInteger4.get(), atomicInteger5.get(), atomicInteger6.get())) : 0L;
        if (m4498 > 0 && timeInMillis > m4498) {
            he0.m5796(mi1Var.f9645, getString(R.string.err_start_date_greater_than_end_date), -1).show();
            return;
        }
        if (timeInMillis != this.lastStartDate || m4498 != this.lastEndDate) {
            this.lastStartDate = timeInMillis;
            this.lastEndDate = m4498;
            initiateLoad(this.lastSearchString, timeInMillis, m4498, this.lastSort, this.lastLimit, false);
        }
        mi1Var.dismiss();
    }

    public void lambda$onOptionsItemSelected$9(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, AtomicInteger atomicInteger3, TextView textView, View view) {
        vm vmVar = new vm();
        vmVar.f15349 = getString(R.string.reset);
        vmVar.f15350 = true;
        vmVar.f15328 = new um() { // from class: acr.browser.lightning.activity.BrowserHistoryActivity.5
            final /* synthetic */ AtomicInteger val$startDayRef;
            final /* synthetic */ AtomicInteger val$startMonthRef;
            final /* synthetic */ AtomicInteger val$startYearRef;
            final /* synthetic */ TextView val$start_date;

            public AnonymousClass5(AtomicInteger atomicInteger4, AtomicInteger atomicInteger22, AtomicInteger atomicInteger32, TextView textView2) {
                r2 = atomicInteger4;
                r3 = atomicInteger22;
                r4 = atomicInteger32;
                r5 = textView2;
            }

            @Override // i.um
            public void onDateSet(vm vmVar2, int i2, int i3, int i4) {
                r2.set(i2);
                r3.set(i3);
                r4.set(i4);
                BrowserHistoryActivity.this.setDateText(r5, R.string.start_date_x, d43.m4489(i2, i3, i4));
            }

            @Override // i.um
            public void onReset(vm vmVar2) {
                r2.set(0);
                r3.set(0);
                r4.set(0);
                BrowserHistoryActivity.this.setDateText(r5, R.string.start_date_x, null);
            }
        };
        if (atomicInteger4.get() > 0) {
            vmVar.m9721(atomicInteger4.get(), atomicInteger22.get(), atomicInteger32.get());
        } else {
            Calendar calendar = Calendar.getInstance();
            calendar.add(2, -1);
            vmVar.m9721(calendar.get(1), calendar.get(2), calendar.get(5));
        }
        vmVar.show(getSupportFragmentManager(), UUID.randomUUID().toString());
    }

    public /* synthetic */ void lambda$toggleMultiSelect$15(ESearchView eSearchView, MenuItem menuItem) {
        eSearchView.setProgrammaticCollapse(true);
        if (menuItem.expandActionView()) {
            eSearchView.setQuery(this.lastSearchString, false);
            eSearchView.clearFocus();
        }
        eSearchView.setProgrammaticCollapse(false);
    }

    public void loadIconCacheIfEmpty() {
        Bitmap decodeFile;
        int hashCode;
        if (this.iconCache.size() == 0) {
            float m4435 = d43.m4435(20.0f);
            this.defaultIcon = new km2("--", -16777216, m4435);
            addDomainIconsToCache("google.com", StartPageSettingsStore.NEWS_PROVIDER_GOOGLE, ContextCompat.getDrawable(this, R.drawable.favicon_google));
            addDomainIconsToCache("accounts.google.com", null, ContextCompat.getDrawable(this, R.drawable.favicon_google));
            addDomainIconsToCache("play.google.com", null, ContextCompat.getDrawable(this, R.drawable.favicon_google_play));
            addDomainIconsToCache("appgallery.huawei.com", null, ContextCompat.getDrawable(this, R.drawable.favicon_appgallery_huawei));
            addDomainIconsToCache("drive.google.com", null, ContextCompat.getDrawable(this, R.drawable.favicon_google_drive));
            addDomainIconsToCache("youtube.com", "youtube", ContextCompat.getDrawable(this, R.drawable.favicon_youtube));
            addDomainIconsToCache("accounts.youtube.com", null, ContextCompat.getDrawable(this, R.drawable.favicon_youtube));
            addDomainIconsToCache("baidu.com", "baidu", ContextCompat.getDrawable(this, R.drawable.favicon_baidu));
            addDomainIconsToCache("facebook.com", "facebook", ContextCompat.getDrawable(this, R.drawable.favicon_facebook));
            addDomainIconsToCache("yahoo.com", "yahoo", ContextCompat.getDrawable(this, R.drawable.favicon_yahoo));
            addDomainIconsToCache("search.yahoo.com", "yahoo", ContextCompat.getDrawable(this, R.drawable.favicon_yahoo));
            addDomainIconsToCache("yahoo.co.jp", "yahoo", ContextCompat.getDrawable(this, R.drawable.favicon_yahoo_jp));
            addDomainIconsToCache("search.yahoo.co.jp", "yahoo", ContextCompat.getDrawable(this, R.drawable.favicon_yahoo_jp));
            addDomainIconsToCache("wikipedia.org", "wikipedia", ContextCompat.getDrawable(this, R.drawable.favicon_wikipedia));
            addDomainIconsToCache("weibo.com", null, ContextCompat.getDrawable(this, R.drawable.favicon_weibo));
            addDomainIconsToCache("weibo.cn", null, ContextCompat.getDrawable(this, R.drawable.favicon_weibo));
            addDomainIconsToCache("reddit.com", "reddit", ContextCompat.getDrawable(this, R.drawable.favicon_reddit));
            addDomainIconsToCache("microsoft.com", "microsoft", ContextCompat.getDrawable(this, R.drawable.favicon_microsoft));
            addDomainIconsToCache("apple.com", "apple", ContextCompat.getDrawable(this, R.drawable.favicon_apple));
            addDomainIconsToCache("vk.com", "vk", ContextCompat.getDrawable(this, R.drawable.favicon_vk));
            addDomainIconsToCache("instagram.com", "instagram", ContextCompat.getDrawable(this, R.drawable.favicon_instagram));
            addDomainIconsToCache("twitch.tv", "twitch", ContextCompat.getDrawable(this, R.drawable.favicon_twitch));
            addDomainIconsToCache("bing.com", StartPageSettingsStore.NEWS_PROVIDER_BING, ContextCompat.getDrawable(this, R.drawable.favicon_bing));
            addDomainIconsToCache("twitter.com", "twitter", ContextCompat.getDrawable(this, R.drawable.favicon_twitter));
            addDomainIconsToCache("pinterest.com", "pinterest", ContextCompat.getDrawable(this, R.drawable.favicon_pinterest));
            addDomainIconsToCache("flipkart.com", "flipkart", ContextCompat.getDrawable(this, R.drawable.favicon_flipkart));
            addDomainIconsToCache("amazon.com", null, ContextCompat.getDrawable(this, R.drawable.favicon_amazon));
            addDomainIconsToCache("amazon.in", null, ContextCompat.getDrawable(this, R.drawable.favicon_amazon));
            addDomainIconsToCache("ask.com", "ask", ContextCompat.getDrawable(this, R.drawable.favicon_ask));
            addDomainIconsToCache("duckduckgo.com", "duckduckgo", ContextCompat.getDrawable(this, R.drawable.favicon_duckduckgo));
            addDomainIconsToCache("yandex.ru", null, ContextCompat.getDrawable(this, R.drawable.favicon_yandex_ru));
            addDomainIconsToCache("yandex.com", null, ContextCompat.getDrawable(this, R.drawable.favicon_yandex));
            ab2.AnonymousClass0.m("A", -11751600, m4435, this.iconCache, "a");
            ab2.AnonymousClass0.m(DataUsageInfo.BOTH, -1499549, m4435, this.iconCache, "b");
            ab2.AnonymousClass0.m("C", -6543440, m4435, this.iconCache, "c");
            ab2.AnonymousClass0.m(DataUsageInfo.DAY, -10011977, m4435, this.iconCache, "d");
            ab2.AnonymousClass0.m("E", -12627531, m4435, this.iconCache, "e");
            ab2.AnonymousClass0.m("F", -16738680, m4435, this.iconCache, "f");
            ab2.AnonymousClass0.m("G", -8825528, m4435, this.iconCache, "g");
            ab2.AnonymousClass0.m(DataUsageInfo.HOUR, -11751600, m4435, this.iconCache, "h");
            ab2.AnonymousClass0.m("I", -1499549, m4435, this.iconCache, "i");
            ab2.AnonymousClass0.m("J", -6543440, m4435, this.iconCache, "j");
            ab2.AnonymousClass0.m("K", -10011977, m4435, this.iconCache, "k");
            ab2.AnonymousClass0.m("L", -12627531, m4435, this.iconCache, "l");
            ab2.AnonymousClass0.m(DataUsageInfo.MOBILE, -16738680, m4435, this.iconCache, "m");
            ab2.AnonymousClass0.m("N", -8825528, m4435, this.iconCache, "n");
            ab2.AnonymousClass0.m("O", -11751600, m4435, this.iconCache, "o");
            ab2.AnonymousClass0.m("P", -1499549, m4435, this.iconCache, "p");
            ab2.AnonymousClass0.m("Q", -6543440, m4435, this.iconCache, "q");
            ab2.AnonymousClass0.m("R", -10011977, m4435, this.iconCache, "r");
            ab2.AnonymousClass0.m("S", -12627531, m4435, this.iconCache, "s");
            ab2.AnonymousClass0.m("T", -16738680, m4435, this.iconCache, "t");
            ab2.AnonymousClass0.m("U", -8825528, m4435, this.iconCache, "u");
            ab2.AnonymousClass0.m("V", -11751600, m4435, this.iconCache, "v");
            ab2.AnonymousClass0.m("W", -1499549, m4435, this.iconCache, "w");
            ab2.AnonymousClass0.m("X", -6543440, m4435, this.iconCache, "x");
            ab2.AnonymousClass0.m("Y", -10011977, m4435, this.iconCache, "y");
            ab2.AnonymousClass0.m("Z", -12627531, m4435, this.iconCache, "z");
            ab2.AnonymousClass0.m("0", -16738680, m4435, this.iconCache, "0");
            ab2.AnonymousClass0.m(HomeTabInfo.ALL_FRAG_POS, -8825528, m4435, this.iconCache, HomeTabInfo.ALL_FRAG_POS);
            ab2.AnonymousClass0.m(HomeTabInfo.DOWNLOADING_FRAG_POS, -11751600, m4435, this.iconCache, HomeTabInfo.DOWNLOADING_FRAG_POS);
            ab2.AnonymousClass0.m(HomeTabInfo.ACTIVE_FRAG_POS, -1499549, m4435, this.iconCache, HomeTabInfo.ACTIVE_FRAG_POS);
            ab2.AnonymousClass0.m(HomeTabInfo.INACTIVE_FRAG_POS, -6543440, m4435, this.iconCache, HomeTabInfo.INACTIVE_FRAG_POS);
            ab2.AnonymousClass0.m(HomeTabInfo.UNFINISHED_FRAG_POS, -10011977, m4435, this.iconCache, HomeTabInfo.UNFINISHED_FRAG_POS);
            ab2.AnonymousClass0.m(HomeTabInfo.FINISHED_FRAG_POS, -12627531, m4435, this.iconCache, HomeTabInfo.FINISHED_FRAG_POS);
            ab2.AnonymousClass0.m(HomeTabInfo.ERROR_FRAG_POS, -16738680, m4435, this.iconCache, HomeTabInfo.ERROR_FRAG_POS);
            ab2.AnonymousClass0.m(HomeTabInfo.MISSING_FILES_FRAG_POS, -8825528, m4435, this.iconCache, HomeTabInfo.MISSING_FILES_FRAG_POS);
            ab2.AnonymousClass0.m(HomeTabInfo.SCHEDULED_FILES_FRAG_POS, -8825528, m4435, this.iconCache, HomeTabInfo.SCHEDULED_FILES_FRAG_POS);
            if (this.originalValues != null) {
                File cacheDir = getCacheDir();
                for (HistoryRecord historyRecord : this.originalValues.values()) {
                    try {
                        if (!TextUtils.isEmpty(historyRecord.getDomain()) && !this.iconCache.containsKey(historyRecord.getDomain())) {
                            Uri parse = Uri.parse(historyRecord.getUrl());
                            if (parse.getHost() != null) {
                                int hashCode2 = parse.getHost().hashCode();
                                File file = new File(cacheDir, hashCode2 + ".png");
                                if (!file.exists() && (hashCode = historyRecord.getDomain().hashCode()) != hashCode2) {
                                    file = new File(cacheDir, hashCode + ".png");
                                }
                                if (file.exists() && (decodeFile = BitmapFactory.decodeFile(file.getPath())) != null) {
                                    addDomainIconsToCache(historyRecord.getDomain(), null, new BitmapDrawable(decodeFile));
                                }
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
            }
        }
    }

    public void openHistoryIncognitoTab(Collection<Pair<Integer, HistoryRecord>> collection) {
        openTab(collection, BrowserEvents.OpenUrlInNewTab.Location.INCOGNITO, false);
    }

    public void openHistoryNewTab(Collection<Pair<Integer, HistoryRecord>> collection, boolean z) {
        openTab(collection, BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB, z);
    }

    private void openTab(Collection<Pair<Integer, HistoryRecord>> collection, BrowserEvents.OpenUrlInNewTab.Location location, boolean z) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Pair<Integer, HistoryRecord> pair : collection) {
            arrayList.add(new StringPair(pair.getValue().getUrl(), pair.getValue().getTitle()));
        }
        this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab((ArrayList<StringPair>) arrayList, location).setFromHistory(true).setOpenInBackgroundTab(z));
        finish();
    }

    public void setDateText(TextView textView, int i2, Calendar calendar) {
        textView.setText(calendar != null ? getBoldString(i2, rz0.m8980(this, calendar, null)) : getBoldString(i2, "N/A"));
    }

    public void shareHistory(Collection<Pair<Integer, HistoryRecord>> collection) {
        StringBuilder sb = new StringBuilder();
        for (Pair<Integer, HistoryRecord> pair : collection) {
            if (sb.length() > 0) {
                sb.append("\n");
            }
            sb.append(pair.getValue().getUrl());
        }
        shareText(sb.toString());
    }

    public void toggleMultiSelect() {
        boolean z = this.adapter.getSelectedCount() > 0;
        Menu menu = this.toolbar.getMenu();
        MenuItem findItem = menu.findItem(R.id.action_search);
        MenuItem findItem2 = menu.findItem(R.id.action_filter);
        MenuItem findItem3 = menu.findItem(R.id.action_sort);
        MenuItem findItem4 = menu.findItem(R.id.action_limit);
        MenuItem findItem5 = menu.findItem(R.id.action_new_tab);
        MenuItem findItem6 = menu.findItem(R.id.action_background_tab);
        MenuItem findItem7 = menu.findItem(R.id.action_new_incognito_tab);
        MenuItem findItem8 = menu.findItem(R.id.action_copy);
        MenuItem findItem9 = menu.findItem(R.id.action_select_all);
        MenuItem findItem10 = menu.findItem(R.id.action_share);
        MenuItem findItem11 = menu.findItem(R.id.action_delete);
        MenuItem findItem12 = menu.findItem(R.id.action_delete_all);
        boolean z2 = !z;
        findItem.setVisible(z2);
        findItem2.setVisible(z2);
        findItem3.setVisible(z2);
        findItem4.setVisible(z2);
        findItem12.setVisible(z2);
        findItem5.setVisible(z);
        findItem6.setVisible(z);
        findItem7.setVisible(z);
        findItem8.setVisible(z);
        findItem9.setVisible(z);
        findItem10.setVisible(z);
        findItem11.setVisible(z);
        ESearchView eSearchView = (ESearchView) findItem.getActionView();
        if (!z) {
            if (!TextUtils.isEmpty(this.lastSearchString) && !findItem.isActionViewExpanded()) {
                d43.m4400(eSearchView, new o7(this, eSearchView, findItem, 15));
            }
            this.toolbar.setTitle(R.string.action_history);
            return;
        }
        if (findItem.isActionViewExpanded()) {
            eSearchView.setProgrammaticCollapse(true);
            findItem.collapseActionView();
            eSearchView.setProgrammaticCollapse(false);
        }
        this.toolbar.setTitle(getString(R.string.x_selected, Integer.valueOf(this.adapter.getSelectedCount())));
    }

    public void updateRecordText() {
        TextView textView;
        CharSequence concat;
        String valueOf = String.valueOf(this.adapter.getItemCount());
        int i2 = this.historyCount;
        if (i2 > 0) {
            if (this.lastStartDate > 0 || this.lastEndDate > 0) {
                this.record_count.setText(TextUtils.concat(getBoldString(R.string.showing_x_of_y_records, valueOf, String.valueOf(i2)), "\n", d43.m4317(getBoldString(R.string.date_range_x_y, rz0.m8980(this, d43.m4493(this.lastStartDate), null), rz0.m8980(this, d43.m4493(this.lastEndDate), null)))));
            } else {
                this.record_count.setText(d43.m4317(getBoldString(R.string.showing_x_of_y_records, valueOf, String.valueOf(i2))));
            }
        } else if (this.adapter.getItemCount() > 0) {
            if (this.lastStartDate > 0 || this.lastEndDate > 0) {
                textView = this.record_count;
                concat = TextUtils.concat(getBoldString(R.string.showing_x_of_y_records, valueOf, valueOf), "\n", d43.m4317(getBoldString(R.string.date_range_x_y, rz0.m8980(this, d43.m4493(this.lastStartDate), null), rz0.m8980(this, d43.m4493(this.lastEndDate), null))));
            } else {
                textView = this.record_count;
                concat = d43.m4317(getBoldString(R.string.showing_x_of_y_records, valueOf, valueOf));
            }
            textView.setText(concat);
        } else {
            this.record_count.setText(d43.m4384(d43.m4483(getApplicationContext()), getString(R.string.no_records_found)));
        }
        MyAppCompatActivity.setVisibility(this.record_count, 0);
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity
    public EditText getEditTextForHidingKeyBoard() {
        try {
            MenuItem findItem = this.toolbar.getMenu().findItem(R.id.action_search);
            if (findItem != null) {
                return (EditText) findItem.getActionView().findViewById(R.id.search_src_text);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        if (i2 == 1 && i3 == -1) {
            this.adapter.clearSelection();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, android.app.Activity
    public void onBackPressed() {
        if (this.adapter.getSelectedCount() > 0) {
            this.adapter.clearSelection();
        } else {
            super.onBackPressed();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        setContentView(R.layout.activity_browser_history);
        this.toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.list = (RecyclerView) findViewById(R.id.list);
        this.record_count = (TextView) findViewById(R.id.record_count);
        this.loading = findViewById(R.id.progressWheel);
        this.toolbar.setTitle(getString(R.string.action_history));
        try {
            setSupportActionBar(this.toolbar);
        } catch (Exception unused) {
        }
        this.toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        this.toolbar.setNavigationOnClickListener(new n2(this, 5));
        this.adapter = new HistoryAdapter(new ArrayList());
        this.list.setLayoutManager(new LinearLayoutManager());
        this.list.setAdapter(this.adapter);
        this.lastSort = d43.m4567(this).f11285;
        this.lastLimit = d43.m4567(this).f11276;
        this.normalDrawable = ContextCompat.getDrawable(this, R.drawable.selected_circle_light);
        this.selectedDrawable = ContextCompat.getDrawable(this, R.drawable.selected_circle_selection);
        initiateLoad(this.lastSearchString, this.lastStartDate, this.lastEndDate, this.lastSort, this.lastLimit, false);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_browser_history, menu);
        rz0.m9063(menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, vs1.m9741(m7873, vs1.m9741(m7873, menu.findItem(R.id.action_search), menu, R.id.action_select_all), menu, R.id.action_share), menu, R.id.action_delete), m7873.intValue());
        }
        if (d43.m4567(getApplicationContext()).m7856(null) == null && !isDarkTheme()) {
            rz0.m9062(menu.findItem(R.id.action_filter), -1979711488);
            rz0.m9062(menu.findItem(R.id.action_sort), -1979711488);
            rz0.m9062(menu.findItem(R.id.action_limit), -1979711488);
            rz0.m9062(menu.findItem(R.id.action_new_tab), -1979711488);
            rz0.m9062(menu.findItem(R.id.action_background_tab), -1979711488);
            rz0.m9062(menu.findItem(R.id.action_new_incognito_tab), -1979711488);
            rz0.m9062(menu.findItem(R.id.action_copy), -1979711488);
            rz0.m9062(menu.findItem(R.id.action_delete_all), -1979711488);
        }
        int i2 = this.lastSort;
        menu.findItem(i2 == 2 ? R.id.name_desc : i2 == 3 ? R.id.name_asc : i2 == 1 ? R.id.date_asc : R.id.date_desc).setChecked(true);
        Integer m78732 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        ESearchView eSearchView = (ESearchView) findItem.getActionView();
        EditText editText = (EditText) eSearchView.findViewById(R.id.search_src_text);
        Integer m7844 = d43.m4567(getApplicationContext()).m7844(null);
        if (m7844 != null) {
            d43.m4226(editText, m7844.intValue());
        }
        if (m78732 != null) {
            try {
                ImageView imageView = (ImageView) eSearchView.findViewById(R.id.search_close_btn);
                if (imageView != null) {
                    imageView.setColorFilter(m78732.intValue());
                }
                if (editText != null) {
                    editText.setTextColor(m78732.intValue());
                    editText.setHintTextColor(m78732.intValue() & (-2130706433));
                }
            } catch (Throwable unused) {
            }
        }
        if (editText != null) {
            editText.setHint(R.string.hint_search);
            if (m78732 == null) {
                editText.setHintTextColor(editText.getCurrentTextColor() & (-2130706433));
            }
        } else {
            eSearchView.setQueryHint(getString(R.string.search_hint));
        }
        eSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: acr.browser.lightning.activity.BrowserHistoryActivity.1
            final /* synthetic */ ESearchView val$searchView;

            public AnonymousClass1(ESearchView eSearchView2) {
                r2 = eSearchView2;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String str) {
                if (!r2.isProgrammaticCollapse() && !d43.m4681(str, BrowserHistoryActivity.this.lastSearchString)) {
                    BrowserHistoryActivity.this.lastSearchString = str;
                    BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                    browserHistoryActivity.initiateLoad(browserHistoryActivity.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
                }
                return true;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String str) {
                if (!r2.isProgrammaticCollapse() && !d43.m4681(str, BrowserHistoryActivity.this.lastSearchString)) {
                    BrowserHistoryActivity.this.lastSearchString = str;
                    BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                    browserHistoryActivity.initiateLoad(browserHistoryActivity.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
                }
                return true;
            }
        });
        findItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: acr.browser.lightning.activity.BrowserHistoryActivity.2
            final /* synthetic */ ESearchView val$searchView;

            public AnonymousClass2(ESearchView eSearchView2) {
                r2 = eSearchView2;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem) {
                if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(BrowserHistoryActivity.this.lastSearchString)) {
                    BrowserHistoryActivity.this.lastSearchString = "";
                    BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                    browserHistoryActivity.initiateLoad(browserHistoryActivity.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
                }
                return true;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem) {
                if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(BrowserHistoryActivity.this.lastSearchString)) {
                    BrowserHistoryActivity.this.lastSearchString = "";
                    BrowserHistoryActivity browserHistoryActivity = BrowserHistoryActivity.this;
                    browserHistoryActivity.initiateLoad(browserHistoryActivity.lastSearchString, BrowserHistoryActivity.this.lastStartDate, BrowserHistoryActivity.this.lastEndDate, BrowserHistoryActivity.this.lastSort, BrowserHistoryActivity.this.lastLimit, false);
                }
                return true;
            }
        });
        return true;
    }

    public void onDataLoaded(Collection<HistoryRecord> collection, boolean z) {
        MyAppCompatActivity.setVisibility(this.loading, 8);
        this.adapter.replace(collection, z);
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        LoadDataTask loadDataTask = this.task;
        if (loadDataTask != null) {
            loadDataTask.cancel();
        }
        this.iconCache.clear();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        Calendar calendar;
        ei1 onPositive;
        if (menuItem.getGroupId() == R.id.action_sort_group) {
            int i2 = menuItem.getItemId() == R.id.date_asc ? 1 : menuItem.getItemId() == R.id.name_desc ? 2 : menuItem.getItemId() == R.id.name_asc ? 3 : 0;
            menuItem.setChecked(!menuItem.isChecked());
            if (i2 != this.lastSort) {
                this.lastSort = i2;
                ox0 m4567 = d43.m4567(this);
                int i3 = this.lastSort;
                m4567.f11285 = i3;
                d43.m4566(d43.f4112).m7594(i3, "br_his_sort");
                initiateLoad(this.lastSearchString, this.lastStartDate, this.lastEndDate, this.lastSort, this.lastLimit, true);
            }
        } else {
            Calendar calendar2 = null;
            if (menuItem.getItemId() == R.id.action_limit) {
                View inflate = getLayoutInflater().inflate(R.layout.dialog_browser_history_limit, (ViewGroup) null);
                RadioButton radioButton = (RadioButton) inflate.findViewById(R.id.rb100);
                RadioButton radioButton2 = (RadioButton) inflate.findViewById(R.id.rb500);
                RadioButton radioButton3 = (RadioButton) inflate.findViewById(R.id.rb1000);
                RadioButton radioButton4 = (RadioButton) inflate.findViewById(R.id.rb5000);
                RadioButton radioButton5 = (RadioButton) inflate.findViewById(R.id.rb10000);
                RadioButton radioButton6 = (RadioButton) inflate.findViewById(R.id.rbAll);
                RadioButton radioButton7 = (RadioButton) inflate.findViewById(R.id.rbCustom);
                EditText editText = (EditText) inflate.findViewById(R.id.edCount);
                int i4 = this.lastLimit;
                if (i4 == 100) {
                    radioButton.setChecked(true);
                } else if (i4 == 500) {
                    radioButton2.setChecked(true);
                } else if (i4 == 1000) {
                    radioButton3.setChecked(true);
                } else if (i4 == 5000) {
                    radioButton4.setChecked(true);
                } else if (i4 == 10000) {
                    radioButton5.setChecked(true);
                } else if (i4 <= 0) {
                    radioButton6.setChecked(true);
                } else {
                    radioButton7.setChecked(true);
                }
                if (radioButton7.isChecked()) {
                    editText.setText(String.valueOf(this.lastLimit));
                    editText.setEnabled(true);
                }
                radioButton7.setOnCheckedChangeListener(new vj(editText, 1));
                onPositive = new ei1(this).autoDismiss(false).canceledOnTouchOutside(false).title(menuItem.getTitle()).customView(inflate, true).positiveText(getString(R.string.action_ok)).negativeText(getString(R.string.action_cancel)).onNegative(new jk(3)).onPositive(new vk(this, radioButton7, editText, radioButton, radioButton2, radioButton3, radioButton4, radioButton5, radioButton6));
            } else if (menuItem.getItemId() == R.id.action_filter) {
                View inflate2 = getLayoutInflater().inflate(R.layout.dialog_browser_history_filter, (ViewGroup) null);
                final TextView textView = (TextView) inflate2.findViewById(R.id.start_date);
                final TextView textView2 = (TextView) inflate2.findViewById(R.id.end_date);
                if (this.lastStartDate > 0) {
                    calendar = Calendar.getInstance();
                    calendar.setTimeInMillis(this.lastStartDate);
                } else {
                    calendar = null;
                }
                if (this.lastEndDate > 0) {
                    calendar2 = Calendar.getInstance();
                    calendar2.setTimeInMillis(this.lastEndDate);
                }
                setDateText(textView, R.string.start_date_x, calendar);
                setDateText(textView2, R.string.end_date_x, calendar2);
                final AtomicInteger atomicInteger = new AtomicInteger(calendar != null ? calendar.get(1) : 0);
                final AtomicInteger atomicInteger2 = new AtomicInteger(calendar != null ? calendar.get(2) : 0);
                final AtomicInteger atomicInteger3 = new AtomicInteger(calendar != null ? calendar.get(5) : 0);
                final AtomicInteger atomicInteger4 = new AtomicInteger(calendar2 != null ? calendar2.get(1) : 0);
                final AtomicInteger atomicInteger5 = new AtomicInteger(calendar2 != null ? calendar2.get(2) : 0);
                final AtomicInteger atomicInteger6 = new AtomicInteger(calendar2 != null ? calendar2.get(5) : 0);
                final int i5 = 2;
                inflate2.findViewById(R.id.select_start_date).setOnClickListener(new View.OnClickListener(this) { // from class: i.tk

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BrowserHistoryActivity f14136;

                    {
                        this.f14136 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i6 = i5;
                        AtomicInteger atomicInteger7 = atomicInteger3;
                        if (i6 == 0) {
                            this.f14136.lambda$onOptionsItemSelected$9(atomicInteger, atomicInteger2, atomicInteger7, textView, view);
                            return;
                        }
                        TextView textView3 = textView;
                        if (i6 == 1) {
                            this.f14136.lambda$onOptionsItemSelected$10(atomicInteger, atomicInteger2, atomicInteger7, textView3, view);
                            return;
                        }
                        BrowserHistoryActivity browserHistoryActivity = this.f14136;
                        if (i6 != 2) {
                            browserHistoryActivity.lambda$onOptionsItemSelected$5(atomicInteger, atomicInteger2, atomicInteger7, textView3, view);
                        } else {
                            browserHistoryActivity.lambda$onOptionsItemSelected$4(atomicInteger, atomicInteger2, atomicInteger7, textView3, view);
                        }
                    }
                });
                final int i6 = 3;
                inflate2.findViewById(R.id.select_end_date).setOnClickListener(new View.OnClickListener(this) { // from class: i.tk

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BrowserHistoryActivity f14136;

                    {
                        this.f14136 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        int i62 = i6;
                        AtomicInteger atomicInteger7 = atomicInteger6;
                        if (i62 == 0) {
                            this.f14136.lambda$onOptionsItemSelected$9(atomicInteger4, atomicInteger5, atomicInteger7, textView2, view);
                            return;
                        }
                        TextView textView3 = textView2;
                        if (i62 == 1) {
                            this.f14136.lambda$onOptionsItemSelected$10(atomicInteger4, atomicInteger5, atomicInteger7, textView3, view);
                            return;
                        }
                        BrowserHistoryActivity browserHistoryActivity = this.f14136;
                        if (i62 != 2) {
                            browserHistoryActivity.lambda$onOptionsItemSelected$5(atomicInteger4, atomicInteger5, atomicInteger7, textView3, view);
                        } else {
                            browserHistoryActivity.lambda$onOptionsItemSelected$4(atomicInteger4, atomicInteger5, atomicInteger7, textView3, view);
                        }
                    }
                });
                final int i7 = 1;
                onPositive = new ei1(this).canceledOnTouchOutside(false).autoDismiss(false).title(menuItem.getTitle()).customView(inflate2, false).neutralText(R.string.reset).positiveText(getString(R.string.action_ok)).negativeText(getString(R.string.action_cancel)).onNegative(new jk(4)).onNeutral(new li1(this) { // from class: i.uk

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ BrowserHistoryActivity f14732;

                    {
                        this.f14732 = this;
                    }

                    @Override // i.li1
                    public final void onClick(mi1 mi1Var, m30 m30Var) {
                        int i8 = i7;
                        TextView textView3 = textView;
                        TextView textView4 = textView2;
                        BrowserHistoryActivity browserHistoryActivity = this.f14732;
                        if (i8 != 0) {
                            browserHistoryActivity.lambda$onOptionsItemSelected$7(atomicInteger, atomicInteger2, atomicInteger3, atomicInteger4, atomicInteger5, atomicInteger6, textView3, textView4, mi1Var, m30Var);
                        } else {
                            browserHistoryActivity.lambda$onOptionsItemSelected$12(atomicInteger, atomicInteger2, atomicInteger3, atomicInteger4, atomicInteger5, atomicInteger6, textView3, textView4, mi1Var, m30Var);
                        }
                    }
                }).onPositive(new sk(this, atomicInteger, atomicInteger2, atomicInteger3, atomicInteger4, atomicInteger5, atomicInteger6, 0));
            } else if (menuItem.getItemId() == R.id.action_select_all) {
                this.adapter.selectAll();
            } else if (menuItem.getItemId() == R.id.action_share) {
                shareHistory(this.adapter.getSelected());
            } else if (menuItem.getItemId() == R.id.action_delete) {
                deleteHistory(this.adapter.getSelected(), true);
            } else if (menuItem.getItemId() == R.id.action_new_tab) {
                openHistoryNewTab(this.adapter.getSelected(), false);
            } else if (menuItem.getItemId() == R.id.action_background_tab) {
                openHistoryNewTab(this.adapter.getSelected(), true);
            } else if (menuItem.getItemId() == R.id.action_new_incognito_tab) {
                openHistoryIncognitoTab(this.adapter.getSelected());
            } else if (menuItem.getItemId() == R.id.action_copy) {
                copyHistoryLink(this.adapter.getSelected());
            } else if (menuItem.getItemId() == R.id.action_delete_all) {
                if (this.adapter.getItemCount() != 0 || this.historyCount > 0 || this.originalValues == null) {
                    View inflate3 = getLayoutInflater().inflate(R.layout.dialog_browser_history_delete, (ViewGroup) null);
                    final TextView textView3 = (TextView) inflate3.findViewById(R.id.start_date);
                    final TextView textView4 = (TextView) inflate3.findViewById(R.id.end_date);
                    final AtomicInteger atomicInteger7 = new AtomicInteger(0);
                    final AtomicInteger atomicInteger8 = new AtomicInteger(0);
                    final AtomicInteger atomicInteger9 = new AtomicInteger(0);
                    final AtomicInteger atomicInteger10 = new AtomicInteger(0);
                    final AtomicInteger atomicInteger11 = new AtomicInteger(0);
                    final AtomicInteger atomicInteger12 = new AtomicInteger(0);
                    setDateText(textView3, R.string.start_date_x, null);
                    setDateText(textView4, R.string.end_date_x, null);
                    final int i8 = 0;
                    inflate3.findViewById(R.id.select_start_date).setOnClickListener(new View.OnClickListener(this) { // from class: i.tk

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ BrowserHistoryActivity f14136;

                        {
                            this.f14136 = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62 = i8;
                            AtomicInteger atomicInteger72 = atomicInteger9;
                            if (i62 == 0) {
                                this.f14136.lambda$onOptionsItemSelected$9(atomicInteger7, atomicInteger8, atomicInteger72, textView3, view);
                                return;
                            }
                            TextView textView32 = textView3;
                            if (i62 == 1) {
                                this.f14136.lambda$onOptionsItemSelected$10(atomicInteger7, atomicInteger8, atomicInteger72, textView32, view);
                                return;
                            }
                            BrowserHistoryActivity browserHistoryActivity = this.f14136;
                            if (i62 != 2) {
                                browserHistoryActivity.lambda$onOptionsItemSelected$5(atomicInteger7, atomicInteger8, atomicInteger72, textView32, view);
                            } else {
                                browserHistoryActivity.lambda$onOptionsItemSelected$4(atomicInteger7, atomicInteger8, atomicInteger72, textView32, view);
                            }
                        }
                    });
                    final int i9 = 1;
                    inflate3.findViewById(R.id.select_end_date).setOnClickListener(new View.OnClickListener(this) { // from class: i.tk

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ BrowserHistoryActivity f14136;

                        {
                            this.f14136 = this;
                        }

                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i62 = i9;
                            AtomicInteger atomicInteger72 = atomicInteger12;
                            if (i62 == 0) {
                                this.f14136.lambda$onOptionsItemSelected$9(atomicInteger10, atomicInteger11, atomicInteger72, textView4, view);
                                return;
                            }
                            TextView textView32 = textView4;
                            if (i62 == 1) {
                                this.f14136.lambda$onOptionsItemSelected$10(atomicInteger10, atomicInteger11, atomicInteger72, textView32, view);
                                return;
                            }
                            BrowserHistoryActivity browserHistoryActivity = this.f14136;
                            if (i62 != 2) {
                                browserHistoryActivity.lambda$onOptionsItemSelected$5(atomicInteger10, atomicInteger11, atomicInteger72, textView32, view);
                            } else {
                                browserHistoryActivity.lambda$onOptionsItemSelected$4(atomicInteger10, atomicInteger11, atomicInteger72, textView32, view);
                            }
                        }
                    });
                    final int i10 = 0;
                    new ei1(this).canceledOnTouchOutside(false).autoDismiss(false).title(menuItem.getTitle()).customView(inflate3, false).neutralText(R.string.reset).positiveText(TextUtils.concat(getString(R.string.action_yes), ", ", getString(R.string.clear))).negativeText(getString(R.string.action_cancel)).onNegative(new jk(2)).onNeutral(new li1(this) { // from class: i.uk

                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                        public final /* synthetic */ BrowserHistoryActivity f14732;

                        {
                            this.f14732 = this;
                        }

                        @Override // i.li1
                        public final void onClick(mi1 mi1Var, m30 m30Var) {
                            int i82 = i10;
                            TextView textView32 = textView3;
                            TextView textView42 = textView4;
                            BrowserHistoryActivity browserHistoryActivity = this.f14732;
                            if (i82 != 0) {
                                browserHistoryActivity.lambda$onOptionsItemSelected$7(atomicInteger7, atomicInteger8, atomicInteger9, atomicInteger10, atomicInteger11, atomicInteger12, textView32, textView42, mi1Var, m30Var);
                            } else {
                                browserHistoryActivity.lambda$onOptionsItemSelected$12(atomicInteger7, atomicInteger8, atomicInteger9, atomicInteger10, atomicInteger11, atomicInteger12, textView32, textView42, mi1Var, m30Var);
                            }
                        }
                    }).onPositive(new sk(this, atomicInteger7, atomicInteger8, atomicInteger9, atomicInteger10, atomicInteger11, atomicInteger12, 1)).show();
                    return true;
                }
                d43.m4244(this, getString(R.string.nothing_to_delete), 1);
            }
            onPositive.show();
        }
        return true;
    }

    public void shareText(String str) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
            startActivityForResult(Intent.createChooser(intent, "Share"), 1);
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }
}
