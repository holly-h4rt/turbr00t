package acr.browser.lightning.activity;

import acr.browser.lightning.activity.HideElementFilterSourceActivity;
import acr.browser.lightning.view.ESearchView;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.CheckBox;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.bb1;
import i.c01;
import i.cy;
import i.d43;
import i.ei1;
import i.f30;
import i.hi1;
import i.i9;
import i.kr0;
import i.lx0;
import i.m30;
import i.mi1;
import i.mt0;
import i.nk;
import i.o7;
import i.oy;
import i.p7;
import i.rz0;
import i.s4;
import i.vk0;
import i.vs1;
import i.xg0;
import i.y92;
import i.yi2;
import i.ym0;
import i.yv2;
import i.zj0;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.adblocker.HideElementInfo;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class HideElementFilterSourceActivity extends MyAppCompatActivity {
    public static final String EXTRA_FILTERS_CHANGED = "hide_element_filters_changed";
    private static final String SEARCH_MODE_TOGGLE_TAG = "hide_element_search_mode_toggle";
    private FilterListAdapter adapter;
    private View fab;
    private int filterLoadGeneration;
    private int filterWorkGeneration;
    private boolean filtersLoaded;
    private String lastSearchString;
    private MaterialProgressBar mProgressBar;
    private ESearchView menuSearchView;
    private TextView noRecord;
    private String pageDomain;
    private FilterWorkTask pendingFilterTask;
    private boolean searchByDomain = true;
    private boolean switchSaving;
    private Toolbar toolbar;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends bb1 {
        final /* synthetic */ List val$filters;
        final /* synthetic */ mi1 val$inputDialog;
        final /* synthetic */ mi1 val$reviewDialog;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(c01 c01Var, List list, mi1 mi1Var, mi1 mi1Var2) {
            super(c01Var);
            r3 = list;
            r4 = mi1Var;
            r5 = mi1Var2;
        }

        @Override // i.xg0
        public Void doInBackground() {
            zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
            if (m8972 == null) {
                throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
            }
            m8972.m10385(r3, false);
            rz0.m9031(HideElementFilterSourceActivity.this.getApplicationContext(), null, true);
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            HideElementFilterSourceActivity.this.markFiltersChanged();
            HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
            d43.m4244(hideElementFilterSourceActivity, hideElementFilterSourceActivity.getString(R.string.success_action), 1);
            new InitData().execute();
            r4.dismiss();
            mi1 mi1Var = r5;
            if (mi1Var != null) {
                mi1Var.dismiss();
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$10 */
    /* loaded from: classes.dex */
    public class AnonymousClass10 extends bb1 {
        final /* synthetic */ mi1 val$dialog;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(c01 c01Var, mi1 mi1Var) {
            super(c01Var);
            r3 = mi1Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
            if (m8972 == null) {
                throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
            }
            SQLiteDatabase writableDatabase = m8972.getWritableDatabase();
            writableDatabase.delete("hide_element_filters", null, null);
            try {
                writableDatabase.execSQL("delete from sqlite_sequence where name='hide_element_filters'");
            } catch (Throwable th) {
                th.printStackTrace();
            }
            rz0.m9031(HideElementFilterSourceActivity.this.getApplicationContext(), null, true);
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            HideElementFilterSourceActivity.this.markFiltersChanged();
            HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
            d43.m4244(hideElementFilterSourceActivity, hideElementFilterSourceActivity.getString(R.string.success_action), 1);
            r3.dismiss();
            HideElementFilterSourceActivity.this.adapter.clear();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$11 */
    /* loaded from: classes.dex */
    public class AnonymousClass11 extends bb1 {
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ Collection val$filters;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(c01 c01Var, Collection collection, mi1 mi1Var) {
            super(c01Var);
            r3 = collection;
            r4 = mi1Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
            if (m8972 == null) {
                throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
            }
            ArrayList arrayList = new ArrayList(r3.size());
            for (HideElementInfo hideElementInfo : r3) {
                if (hideElementInfo != null && hideElementInfo.getId() > 0) {
                    arrayList.add(Long.valueOf(hideElementInfo.getId()));
                }
            }
            m8972.m10376(arrayList, null);
            rz0.m9031(HideElementFilterSourceActivity.this.getApplicationContext(), null, true);
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            HideElementFilterSourceActivity.this.markFiltersChanged();
            HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
            d43.m4244(hideElementFilterSourceActivity, hideElementFilterSourceActivity.getString(R.string.success_action), 1);
            r4.dismiss();
            HideElementFilterSourceActivity.this.adapter.remove(r3);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$12 */
    /* loaded from: classes.dex */
    public class AnonymousClass12 extends bb1 {
        private volatile boolean saved;
        final /* synthetic */ boolean val$enabled;
        final /* synthetic */ HideElementInfo val$filter;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(c01 c01Var, HideElementInfo hideElementInfo, boolean z) {
            super(c01Var);
            r3 = hideElementInfo;
            r4 = z;
        }

        @Override // i.xg0
        public Void doInBackground() {
            zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
            if (m8972 == null) {
                throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
            }
            int id = r3.getId();
            m8972.getWritableDatabase().execSQL("update hide_element_filters set enabled = ? where _id = ?", new Object[]{Integer.valueOf(r4 ? 1 : 0), Integer.valueOf(id)});
            this.saved = true;
            Context applicationContext = HideElementFilterSourceActivity.this.getApplicationContext();
            String normalizeDomain = HideElementInfo.normalizeDomain(r3.getDomain());
            if (TextUtils.isEmpty(normalizeDomain)) {
                return null;
            }
            rz0.m9031(applicationContext, normalizeDomain, true);
            return null;
        }

        @Override // i.bb1
        public void onError2(Throwable th) {
            HideElementFilterSourceActivity.this.switchSaving = false;
            if (!this.saved) {
                r3.setEnabled(!r4);
                HideElementFilterSourceActivity.this.adapter.refresh(r3);
            }
            super.onError2(th);
        }

        @Override // i.bb1
        public void onSuccess2(Void r1) {
            HideElementFilterSourceActivity.this.switchSaving = false;
            HideElementFilterSourceActivity.this.markFiltersChanged();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends FilterWorkTask {
        private List<BulkHideElementFilterReviewItem> initialValues;
        private List<BulkHideElementFilterReviewItem> reviewItems;
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ List val$existing;
        final /* synthetic */ String val$input;
        private List<HideElementInfo> validFilters;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(String str, List list, mi1 mi1Var) {
            super();
            r2 = str;
            r3 = list;
            r4 = mi1Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            List<BulkHideElementFilterReviewItem> validateHideElementFilterLinesForBulkAdd = HideElementFilterSourceActivity.this.validateHideElementFilterLinesForBulkAdd(r2, r3);
            this.reviewItems = validateHideElementFilterLinesForBulkAdd;
            this.validFilters = HideElementFilterSourceActivity.this.getValidHideElementFilters(validateHideElementFilterLinesForBulkAdd);
            this.initialValues = new ArrayList(this.reviewItems);
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r7) {
            super.onPostExecute(r7);
            if (isCurrent() && r4.isShowing()) {
                if (this.reviewItems.isEmpty()) {
                    MaterialEditText materialEditText = r4.f9660;
                    HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
                    materialEditText.setError(hideElementFilterSourceActivity.getString(R.string.please_enter_valid_x, hideElementFilterSourceActivity.getString(R.string.filter).toLowerCase(HideElementFilterSourceActivity.this.getResources().getConfiguration().locale)));
                } else {
                    HideElementFilterSourceActivity hideElementFilterSourceActivity2 = HideElementFilterSourceActivity.this;
                    mi1 mi1Var = r4;
                    List<BulkHideElementFilterReviewItem> list = this.reviewItems;
                    List<BulkHideElementFilterReviewItem> list2 = this.initialValues;
                    List<HideElementInfo> list3 = this.validFilters;
                    hideElementFilterSourceActivity2.showBulkHideElementFilterReviewDialog(mi1Var, list, list2, list3, list3.size());
                }
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends FilterWorkTask {
        private List<BulkHideElementFilterReviewItem> initialValues;
        private List<BulkHideElementFilterReviewItem> reviewItems;
        final /* synthetic */ String val$filePath;
        private List<HideElementInfo> validFilters;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(String str) {
            super();
            r2 = str;
        }

        @Override // i.xg0
        public Void doInBackground() {
            zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
            if (m8972 == null) {
                throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
            }
            ArrayList m10378 = m8972.m10378(null);
            HashSet hashSet = new HashSet(m10378.size());
            Iterator it = m10378.iterator();
            while (it.hasNext()) {
                HideElementInfo hideElementInfo = (HideElementInfo) it.next();
                HideElementFilterSourceActivity.throwIfHideElementImportCancelled();
                hashSet.add(hideElementInfo.getFilter());
            }
            List<BulkHideElementFilterReviewItem> readHideElementImportReviewItems = HideElementFilterSourceActivity.this.readHideElementImportReviewItems(r2, hashSet);
            this.reviewItems = readHideElementImportReviewItems;
            this.validFilters = HideElementFilterSourceActivity.this.getValidHideElementFilters(readHideElementImportReviewItems);
            this.initialValues = new ArrayList(this.reviewItems);
            HideElementFilterSourceActivity.throwIfHideElementImportCancelled();
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r7) {
            super.onPostExecute(r7);
            if (isCurrent()) {
                HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
                List<BulkHideElementFilterReviewItem> list = this.reviewItems;
                List<BulkHideElementFilterReviewItem> list2 = this.initialValues;
                List<HideElementInfo> list3 = this.validFilters;
                hideElementFilterSourceActivity.showBulkHideElementFilterReviewDialog(null, list, list2, list3, list3.size());
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$4 */
    /* loaded from: classes3.dex */
    public class AnonymousClass4 extends kr0 {
        private String path;
        final /* synthetic */ String val$directoryPath;
        final /* synthetic */ List val$filters;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Activity activity, List list, String str) {
            super(activity);
            r3 = list;
            r4 = str;
        }

        @Override // i.xg0
        public Void doInBackground() {
            if (r3.size() == 0) {
                throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.nothing_to_export));
            }
            this.path = r4 + "/1DM_Hide_elements_" + d43.f4175.format(new Date()) + ".json";
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new lx0(this.path).m7025(null), StandardCharsets.UTF_8);
            try {
                JsonWriter m10078 = ((y92) p7.m8078().f11545).m10078(outputStreamWriter);
                try {
                    m10078.beginArray();
                    for (HideElementInfo hideElementInfo : r3) {
                        HideElementFilterSourceActivity.throwIfHideElementImportCancelled();
                        ((y92) p7.m8078().f11545).m10094(hideElementInfo, HideElementInfo.class, m10078);
                    }
                    m10078.endArray();
                    m10078.close();
                    outputStreamWriter.close();
                    return null;
                } finally {
                }
            } catch (Throwable th) {
                try {
                    outputStreamWriter.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r4) {
            super.onPostExecute(r4);
            d43.m4244(HideElementFilterSourceActivity.this.getApplicationContext(), Html.fromHtml(HideElementFilterSourceActivity.this.getString(R.string.export_file_success, vs1.m9757(new StringBuilder("<b>"), this.path, "</b>")), 0), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 implements SearchView.OnQueryTextListener {
        final /* synthetic */ ESearchView val$searchView;

        public AnonymousClass5(ESearchView eSearchView) {
            r2 = eSearchView;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            if (!r2.isProgrammaticCollapse() && !d43.m4681(str, HideElementFilterSourceActivity.this.lastSearchString)) {
                HideElementFilterSourceActivity.this.lastSearchString = str;
                HideElementFilterSourceActivity.this.adapter.search(HideElementFilterSourceActivity.this.lastSearchString, HideElementFilterSourceActivity.this.searchByDomain);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            if (!r2.isProgrammaticCollapse() && !d43.m4681(str, HideElementFilterSourceActivity.this.lastSearchString)) {
                HideElementFilterSourceActivity.this.lastSearchString = str;
                HideElementFilterSourceActivity.this.adapter.search(HideElementFilterSourceActivity.this.lastSearchString, HideElementFilterSourceActivity.this.searchByDomain);
            }
            return true;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 implements MenuItem.OnActionExpandListener {
        final /* synthetic */ ESearchView val$searchView;

        public AnonymousClass6(ESearchView eSearchView) {
            r2 = eSearchView;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(HideElementFilterSourceActivity.this.lastSearchString)) {
                HideElementFilterSourceActivity.this.lastSearchString = "";
                HideElementFilterSourceActivity.this.adapter.search(HideElementFilterSourceActivity.this.lastSearchString, HideElementFilterSourceActivity.this.searchByDomain);
            }
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(HideElementFilterSourceActivity.this.lastSearchString)) {
                HideElementFilterSourceActivity.this.lastSearchString = "";
                HideElementFilterSourceActivity.this.adapter.search(HideElementFilterSourceActivity.this.lastSearchString, HideElementFilterSourceActivity.this.searchByDomain);
            }
            return true;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$7 */
    /* loaded from: classes.dex */
    public class AnonymousClass7 extends FilterWorkTask {
        private final Set<String> disabled;
        private String text;
        final /* synthetic */ List val$existing;
        final /* synthetic */ int val$loadGeneration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(List list, int i2) {
            super();
            r2 = list;
            r3 = i2;
            this.disabled = new HashSet();
        }

        @Override // i.xg0
        public Void doInBackground() {
            StringBuilder sb = new StringBuilder();
            for (HideElementInfo hideElementInfo : r2) {
                HideElementFilterSourceActivity.throwIfHideElementImportCancelled();
                sb.append(hideElementInfo.getFilter());
                sb.append('\n');
                if (!hideElementInfo.isEnabled()) {
                    this.disabled.add(hideElementInfo.getFilter());
                }
            }
            this.text = sb.toString();
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r2) {
            super.onPostExecute(r2);
            if (isCurrent() && HideElementFilterSourceActivity.this.filtersLoaded && r3 == HideElementFilterSourceActivity.this.filterLoadGeneration) {
                HideElementFilterSourceActivity.this.showEditRecordsDialog(this.text, this.disabled);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$8 */
    /* loaded from: classes.dex */
    public class AnonymousClass8 extends FilterWorkTask {
        private List<HideElementInfo> filters;
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ Set val$disabled;
        final /* synthetic */ String val$input;
        final /* synthetic */ int val$loadGeneration;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(String str, Set set, mi1 mi1Var, int i2) {
            super();
            r2 = str;
            r3 = set;
            r4 = mi1Var;
            r5 = i2;
        }

        @Override // i.xg0
        public Void doInBackground() {
            List<HideElementInfo> parseHideElementFilterLines = HideElementFilterSourceActivity.this.parseHideElementFilterLines(r2, false);
            this.filters = parseHideElementFilterLines;
            for (HideElementInfo hideElementInfo : parseHideElementFilterLines) {
                if (r3.contains(hideElementInfo.getFilter())) {
                    hideElementInfo.setEnabled(false);
                }
            }
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r2) {
            super.onPostExecute(r2);
            if (isCurrent() && r4.isShowing() && HideElementFilterSourceActivity.this.filtersLoaded && r5 == HideElementFilterSourceActivity.this.filterLoadGeneration) {
                HideElementFilterSourceActivity.this.saveEditedRecords(r4, this.filters);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$9 */
    /* loaded from: classes.dex */
    public class AnonymousClass9 extends bb1 {
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ List val$filters;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(c01 c01Var, List list, mi1 mi1Var) {
            super(c01Var);
            r3 = list;
            r4 = mi1Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
            if (m8972 == null) {
                throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
            }
            m8972.m10385(r3, true);
            rz0.m9031(HideElementFilterSourceActivity.this.getApplicationContext(), null, true);
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            HideElementFilterSourceActivity.this.markFiltersChanged();
            HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
            d43.m4244(hideElementFilterSourceActivity, hideElementFilterSourceActivity.getString(R.string.success_action), 1);
            new InitData().execute();
            r4.dismiss();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class BulkHideElementFilterReviewAdapter extends androidx.recyclerview.widget.m {
        private final TextView noRecord;
        private final List<BulkHideElementFilterReviewItem> results;
        private boolean showInvalid;
        private boolean showValid;
        private final List<BulkHideElementFilterReviewItem> values;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class ViewHolder extends androidx.recyclerview.widget.y {
            private final TextView error;
            private final TextView line;
            private final TextView status;

            private ViewHolder(View view) {
                super(view);
                this.status = (TextView) view.findViewById(R.id.status_mark);
                this.line = (TextView) view.findViewById(R.id.filter_line);
                this.error = (TextView) view.findViewById(R.id.filter_error);
            }

            public /* synthetic */ ViewHolder(BulkHideElementFilterReviewAdapter bulkHideElementFilterReviewAdapter, View view, int i2) {
                this(view);
            }
        }

        private BulkHideElementFilterReviewAdapter(HideElementFilterSourceActivity hideElementFilterSourceActivity, List<BulkHideElementFilterReviewItem> list, TextView textView) {
            this(list, null, textView);
        }

        private BulkHideElementFilterReviewAdapter(List<BulkHideElementFilterReviewItem> list, List<BulkHideElementFilterReviewItem> list2, TextView textView) {
            this.showValid = true;
            this.showInvalid = true;
            this.results = list;
            List<BulkHideElementFilterReviewItem> arrayList = list2 == null ? new ArrayList<>() : list2;
            this.values = arrayList;
            this.noRecord = textView;
            if (list2 == null) {
                applyFilter();
            } else {
                textView.setVisibility(arrayList.isEmpty() ? 0 : 8);
            }
        }

        public /* synthetic */ BulkHideElementFilterReviewAdapter(HideElementFilterSourceActivity hideElementFilterSourceActivity, List list, List list2, TextView textView, int i2) {
            this(list, list2, textView);
        }

        private void applyFilter() {
            this.values.clear();
            for (BulkHideElementFilterReviewItem bulkHideElementFilterReviewItem : this.results) {
                if ((bulkHideElementFilterReviewItem.isValid() && this.showValid) || (!bulkHideElementFilterReviewItem.isValid() && this.showInvalid)) {
                    this.values.add(bulkHideElementFilterReviewItem);
                }
            }
            this.noRecord.setVisibility(this.values.isEmpty() ? 0 : 8);
        }

        public void setFilter(boolean z, boolean z2) {
            if (this.showValid == z && this.showInvalid == z2) {
                return;
            }
            this.showValid = z;
            this.showInvalid = z2;
            applyFilter();
            notifyDataSetChanged();
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.values.size();
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(ViewHolder viewHolder, int i2) {
            BulkHideElementFilterReviewItem bulkHideElementFilterReviewItem = this.values.get(i2);
            boolean isValid = bulkHideElementFilterReviewItem.isValid();
            Context applicationContext = HideElementFilterSourceActivity.this.getApplicationContext();
            int m4485 = isValid ? d43.m4485(applicationContext) : d43.m4483(applicationContext);
            viewHolder.status.setText(isValid ? "✓" : "✕");
            viewHolder.status.setTextColor(m4485);
            String displayLine = bulkHideElementFilterReviewItem.getDisplayLine();
            TextView textView = viewHolder.line;
            if (TextUtils.isEmpty(displayLine)) {
                displayLine = HideElementFilterSourceActivity.this.getString(R.string.hide_element_filter_empty_line);
            }
            textView.setText(displayLine);
            TextView textView2 = viewHolder.error;
            if (isValid) {
                textView2.setVisibility(8);
                viewHolder.error.setText((CharSequence) null);
            } else {
                textView2.setVisibility(0);
                viewHolder.error.setText(bulkHideElementFilterReviewItem.error);
                viewHolder.error.setTextColor(m4485);
            }
        }

        @Override // androidx.recyclerview.widget.m
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            return new ViewHolder(this, HideElementFilterSourceActivity.this.getLayoutInflater().inflate(R.layout.row_hide_element_filter_bulk_review, viewGroup, false), 0);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class BulkHideElementFilterReviewItem {
        private final String error;
        private final HideElementInfo filter;
        private final String line;

        private BulkHideElementFilterReviewItem(String str, HideElementInfo hideElementInfo, String str2) {
            this.line = str == null ? "" : str.trim();
            this.filter = hideElementInfo;
            this.error = str2;
        }

        public /* synthetic */ BulkHideElementFilterReviewItem(String str, HideElementInfo hideElementInfo, String str2, int i2) {
            this(str, hideElementInfo, str2);
        }

        public String getDisplayLine() {
            return this.line;
        }

        public boolean isValid() {
            return this.filter != null && TextUtils.isEmpty(this.error);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class FilterListAdapter extends androidx.recyclerview.widget.m {
        private final Set<Integer> mSelection = new HashSet();
        private final List<HideElementInfo> originalValues;
        private final List<HideElementInfo> values;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class ViewHolder extends androidx.recyclerview.widget.y {
            public View action;
            public CheckBox name;
            public ESwitch toggle;

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.activity.HideElementFilterSourceActivity$FilterListAdapter$ViewHolder$1 */
            /* loaded from: classes.dex */
            public class AnonymousClass1 extends bb1 {
                final /* synthetic */ mi1 val$dialog;
                final /* synthetic */ int val$index;
                final /* synthetic */ HideElementInfo val$parsedFilterInfo;
                final /* synthetic */ HideElementInfo val$record;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(c01 c01Var, HideElementInfo hideElementInfo, HideElementInfo hideElementInfo2, int i2, mi1 mi1Var) {
                    super(c01Var);
                    r3 = hideElementInfo;
                    r4 = hideElementInfo2;
                    r5 = i2;
                    r6 = mi1Var;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
                    if (m8972 == null) {
                        throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
                    }
                    int id = r3.getId();
                    m8972.getWritableDatabase().execSQL("update hide_element_filters set domain = ?, selector = ? where _id = ?", new Object[]{HideElementInfo.normalizeDomain(r4.getDomain()), r4.getSelector().trim(), Integer.valueOf(id)});
                    rz0.m9031(HideElementFilterSourceActivity.this.getApplicationContext(), null, true);
                    return null;
                }

                @Override // i.bb1
                public void onSuccess2(Void r3) {
                    r3.setDomain(r4.getDomain());
                    r3.setSelector(r4.getSelector());
                    HideElementFilterSourceActivity.this.markFiltersChanged();
                    HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
                    d43.m4244(hideElementFilterSourceActivity, hideElementFilterSourceActivity.getString(R.string.success_action), 1);
                    HideElementFilterSourceActivity.this.adapter.update(r5, r3);
                    r6.dismiss();
                }
            }

            public ViewHolder(View view) {
                super(view);
                this.name = (CheckBox) view.findViewById(R.id.name);
                this.toggle = (ESwitch) view.findViewById(R.id.toggle);
                this.action = view.findViewById(R.id.action);
                final int i2 = 0;
                view.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.f0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ HideElementFilterSourceActivity.FilterListAdapter.ViewHolder f58;

                    {
                        this.f58 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i3 = i2;
                        HideElementFilterSourceActivity.FilterListAdapter.ViewHolder viewHolder = this.f58;
                        if (i3 != 0) {
                            viewHolder.lambda$new$3(view2);
                        } else {
                            viewHolder.lambda$new$0(view2);
                        }
                    }
                });
                this.toggle.setOnCheckedChangeListener(new b(this, 2));
                final int i3 = 1;
                this.action.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.f0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ HideElementFilterSourceActivity.FilterListAdapter.ViewHolder f58;

                    {
                        this.f58 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i32 = i3;
                        HideElementFilterSourceActivity.FilterListAdapter.ViewHolder viewHolder = this.f58;
                        if (i32 != 0) {
                            viewHolder.lambda$new$3(view2);
                        } else {
                            viewHolder.lambda$new$0(view2);
                        }
                    }
                });
            }

            private void editRecord(int i2, HideElementInfo hideElementInfo) {
                new ei1(HideElementFilterSourceActivity.this).title(R.string.edit_filter).showKeyboard(false).autoDismiss(false).canceledOnTouchOutside(false).content(R.string.hide_element_filter_format_example).inputType(1).input((CharSequence) null, (CharSequence) hideElementInfo.getFilter(), true, (hi1) new x(6)).lineCount(5).maxLineCount(8).positiveText(HideElementFilterSourceActivity.this.getString(R.string.action_save)).negativeText(HideElementFilterSourceActivity.this.getString(R.string.action_cancel)).onNegative(new x(7)).onPositive(new g0(this, hideElementInfo, i2)).show();
            }

            public static /* synthetic */ void lambda$editRecord$4(mi1 mi1Var, CharSequence charSequence) {
            }

            public void lambda$editRecord$6(HideElementInfo hideElementInfo, int i2, mi1 mi1Var, m30 m30Var) {
                MaterialEditText materialEditText;
                String message;
                HideElementFilterSourceActivity hideElementFilterSourceActivity;
                int i3;
                String trimmedText = MyAppCompatActivity.getTrimmedText(mi1Var.f9660);
                if (trimmedText.indexOf(10) != -1 || trimmedText.indexOf(13) != -1) {
                    MaterialEditText materialEditText2 = mi1Var.f9660;
                    HideElementFilterSourceActivity hideElementFilterSourceActivity2 = HideElementFilterSourceActivity.this;
                    materialEditText2.setError(hideElementFilterSourceActivity2.getString(R.string.please_enter_valid_x, hideElementFilterSourceActivity2.getString(R.string.filter).toLowerCase(HideElementFilterSourceActivity.this.getResources().getConfiguration().locale)));
                    return;
                }
                try {
                    HideElementInfo parseHideElementFilterLine = HideElementFilterSourceActivity.this.parseHideElementFilterLine(trimmedText);
                    String filter = parseHideElementFilterLine.getFilter();
                    if (HideElementFilterSourceActivity.this.adapter.exists(hideElementInfo.getId(), filter)) {
                        materialEditText = mi1Var.f9660;
                        hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
                        i3 = R.string.filter_exists;
                    } else if (!TextUtils.equals(filter, hideElementInfo.getFilter())) {
                        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.FilterListAdapter.ViewHolder.1
                            final /* synthetic */ mi1 val$dialog;
                            final /* synthetic */ int val$index;
                            final /* synthetic */ HideElementInfo val$parsedFilterInfo;
                            final /* synthetic */ HideElementInfo val$record;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(mi1 mi1Var2, HideElementInfo hideElementInfo2, HideElementInfo parseHideElementFilterLine2, int i22, mi1 mi1Var22) {
                                super(mi1Var22);
                                r3 = hideElementInfo2;
                                r4 = parseHideElementFilterLine2;
                                r5 = i22;
                                r6 = mi1Var22;
                            }

                            @Override // i.xg0
                            public Void doInBackground() {
                                zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
                                if (m8972 == null) {
                                    throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
                                }
                                int id = r3.getId();
                                m8972.getWritableDatabase().execSQL("update hide_element_filters set domain = ?, selector = ? where _id = ?", new Object[]{HideElementInfo.normalizeDomain(r4.getDomain()), r4.getSelector().trim(), Integer.valueOf(id)});
                                rz0.m9031(HideElementFilterSourceActivity.this.getApplicationContext(), null, true);
                                return null;
                            }

                            @Override // i.bb1
                            public void onSuccess2(Void r3) {
                                r3.setDomain(r4.getDomain());
                                r3.setSelector(r4.getSelector());
                                HideElementFilterSourceActivity.this.markFiltersChanged();
                                HideElementFilterSourceActivity hideElementFilterSourceActivity3 = HideElementFilterSourceActivity.this;
                                d43.m4244(hideElementFilterSourceActivity3, hideElementFilterSourceActivity3.getString(R.string.success_action), 1);
                                HideElementFilterSourceActivity.this.adapter.update(r5, r3);
                                r6.dismiss();
                            }
                        }.execute();
                        return;
                    } else {
                        materialEditText = mi1Var22.f9660;
                        hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
                        i3 = R.string.no_change_made;
                    }
                    message = hideElementFilterSourceActivity.getString(i3);
                } catch (HideElementFilterValidationException e) {
                    materialEditText = mi1Var22.f9660;
                    message = e.getMessage();
                }
                materialEditText.setError(message);
            }

            public /* synthetic */ void lambda$new$0(View view) {
                int adapterPosition;
                if (!HideElementFilterSourceActivity.this.filtersLoaded || (adapterPosition = getAdapterPosition()) == -1) {
                    return;
                }
                HideElementInfo hideElementInfo = (HideElementInfo) FilterListAdapter.this.values.get(adapterPosition);
                boolean contains = FilterListAdapter.this.mSelection.contains(Integer.valueOf(hideElementInfo.getId()));
                FilterListAdapter filterListAdapter = FilterListAdapter.this;
                if (contains) {
                    filterListAdapter.mSelection.remove(Integer.valueOf(hideElementInfo.getId()));
                } else {
                    filterListAdapter.mSelection.add(Integer.valueOf(hideElementInfo.getId()));
                }
                FilterListAdapter.this.notifyItemChanged(adapterPosition);
                HideElementFilterSourceActivity.this.toggleMultiSelect();
            }

            public /* synthetic */ void lambda$new$1(CompoundButton compoundButton, boolean z) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    HideElementInfo hideElementInfo = (HideElementInfo) FilterListAdapter.this.values.get(adapterPosition);
                    if (z != hideElementInfo.isEnabled()) {
                        if (!HideElementFilterSourceActivity.this.filtersLoaded || HideElementFilterSourceActivity.this.switchSaving) {
                            FilterListAdapter.this.notifyItemChanged(adapterPosition);
                        } else {
                            HideElementFilterSourceActivity.this.saveFilterEnabled(hideElementInfo, z);
                        }
                    }
                }
            }

            public /* synthetic */ boolean lambda$new$2(int i2, HideElementInfo hideElementInfo, MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.action_edit) {
                    editRecord(i2, hideElementInfo);
                } else if (menuItem.getItemId() == R.id.action_delete) {
                    HideElementFilterSourceActivity.this.deleteRecords(Collections.singletonList(hideElementInfo), true);
                }
                return true;
            }

            public /* synthetic */ void lambda$new$3(View view) {
                int adapterPosition;
                if (!HideElementFilterSourceActivity.this.filtersLoaded || (adapterPosition = getAdapterPosition()) == -1) {
                    return;
                }
                HideElementInfo hideElementInfo = (HideElementInfo) FilterListAdapter.this.values.get(adapterPosition);
                PopupMenu popupMenu = new PopupMenu(HideElementFilterSourceActivity.this, view);
                HideElementFilterSourceActivity.this.getMenuInflater().inflate(R.menu.menu_edit_delete_row, popupMenu.getMenu());
                popupMenu.setOnMenuItemClickListener(new g0(this, adapterPosition, hideElementInfo));
                popupMenu.show();
            }
        }

        public FilterListAdapter(List<HideElementInfo> list) {
            this.values = new ArrayList(list);
            this.originalValues = list;
        }

        public boolean exists(int i2, String str) {
            for (HideElementInfo hideElementInfo : this.originalValues) {
                if (hideElementInfo.getId() != i2 && str.equals(hideElementInfo.getFilter())) {
                    return true;
                }
            }
            return false;
        }

        private boolean isSelected(HideElementInfo hideElementInfo) {
            return this.mSelection.contains(Integer.valueOf(hideElementInfo.getId()));
        }

        public void clear() {
            int size = this.values.size();
            this.values.clear();
            this.originalValues.clear();
            this.mSelection.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            MyAppCompatActivity.setVisibility(HideElementFilterSourceActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
            HideElementFilterSourceActivity.this.toggleMultiSelect();
        }

        public boolean clearSelection() {
            return clearSelection(0);
        }

        public boolean clearSelection(int i2) {
            if (this.mSelection.size() <= 0) {
                return false;
            }
            this.mSelection.clear();
            if (i2 > 0) {
                HideElementFilterSourceActivity.this.toolbar.postDelayed(new ym0(this, 3), i2);
            } else {
                notifyDataSetChanged();
            }
            HideElementFilterSourceActivity.this.toggleMultiSelect();
            return true;
        }

        public void destroy() {
            this.values.clear();
            this.originalValues.clear();
            this.mSelection.clear();
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.values.size();
        }

        public int getItemOriginalCount() {
            return this.originalValues.size();
        }

        public List<HideElementInfo> getOriginalValues() {
            return this.originalValues;
        }

        public List<HideElementInfo> getSelected() {
            ArrayList arrayList = new ArrayList(this.mSelection.size());
            for (HideElementInfo hideElementInfo : this.originalValues) {
                if (this.mSelection.contains(Integer.valueOf(hideElementInfo.getId()))) {
                    arrayList.add(hideElementInfo);
                }
            }
            return arrayList;
        }

        public int getSelectedCount() {
            return this.mSelection.size();
        }

        public List<HideElementInfo> getShown() {
            return new ArrayList(this.values);
        }

        public Set<String> getUniqueHideElementFilters() {
            HashSet hashSet = new HashSet(this.originalValues.size());
            Iterator<HideElementInfo> it = this.originalValues.iterator();
            while (it.hasNext()) {
                hashSet.add(it.next().getFilter());
            }
            return hashSet;
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(ViewHolder viewHolder, int i2) {
            HideElementInfo hideElementInfo = this.values.get(i2);
            CheckBox checkBox = viewHolder.name;
            ColorStateList createHideElementFilterCheckboxTint = HideElementFilterSourceActivity.this.createHideElementFilterCheckboxTint();
            checkBox.getClass();
            try {
                checkBox.f1741 = createHideElementFilterCheckboxTint;
                if (createHideElementFilterCheckboxTint != null) {
                    checkBox.f1739.m3812(createHideElementFilterCheckboxTint);
                }
                checkBox.setCheckedImmediate(checkBox.isChecked());
            } catch (Exception unused) {
            }
            viewHolder.name.setText(hideElementInfo.getFilter());
            viewHolder.name.setChecked(isSelected(hideElementInfo));
            viewHolder.toggle.setChecked(hideElementInfo.isEnabled());
            viewHolder.toggle.setContentDescription(hideElementInfo.getFilter());
        }

        @Override // androidx.recyclerview.widget.m
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            return new ViewHolder(HideElementFilterSourceActivity.this.getLayoutInflater().inflate(R.layout.row_hide_element_filter, viewGroup, false));
        }

        public void refresh(HideElementInfo hideElementInfo) {
            int indexOf = this.values.indexOf(hideElementInfo);
            if (indexOf != -1) {
                notifyItemChanged(indexOf);
            }
        }

        public void remove(Collection<HideElementInfo> collection) {
            if (collection == null || collection.size() == 0) {
                return;
            }
            boolean z = false;
            for (HideElementInfo hideElementInfo : collection) {
                if (hideElementInfo != null) {
                    this.mSelection.remove(Integer.valueOf(hideElementInfo.getId()));
                    int indexOf = this.originalValues.indexOf(hideElementInfo);
                    if (indexOf != -1) {
                        this.originalValues.remove(indexOf);
                    }
                    int indexOf2 = this.values.indexOf(hideElementInfo);
                    if (indexOf2 != -1) {
                        this.values.remove(indexOf2);
                        notifyItemRemoved(indexOf2);
                    } else {
                        z = true;
                    }
                }
            }
            if (z) {
                notifyDataSetChanged();
            }
            MyAppCompatActivity.setVisibility(HideElementFilterSourceActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
            if (clearSelection()) {
                return;
            }
            HideElementFilterSourceActivity.this.toggleMultiSelect();
        }

        public void replace(List<HideElementInfo> list) {
            int size = this.values.size();
            this.values.clear();
            this.originalValues.clear();
            this.mSelection.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (list != null && list.size() > 0) {
                this.originalValues.addAll(list);
            }
            search(HideElementFilterSourceActivity.this.lastSearchString, HideElementFilterSourceActivity.this.searchByDomain);
        }

        public void search(String str, boolean z) {
            int size = this.values.size();
            this.values.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (TextUtils.isEmpty(str)) {
                this.values.addAll(this.originalValues);
            } else {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                boolean z2 = z && lowerCase.equals(HideElementFilterSourceActivity.this.pageDomain);
                ArrayList arrayList = new ArrayList(this.originalValues.size());
                for (HideElementInfo hideElementInfo : this.originalValues) {
                    String domain = z ? hideElementInfo.getDomain() : hideElementInfo.getFilter();
                    if (domain != null) {
                        if (z2) {
                            if (domain.equals(lowerCase)) {
                                arrayList.add(hideElementInfo);
                            }
                        } else if (domain.toLowerCase(Locale.ROOT).contains(lowerCase)) {
                            arrayList.add(hideElementInfo);
                        }
                    }
                }
                this.values.addAll(arrayList);
                arrayList.clear();
            }
            if (this.values.size() > 0) {
                notifyItemRangeInserted(0, this.values.size());
            }
            MyAppCompatActivity.setVisibility(HideElementFilterSourceActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
            HideElementFilterSourceActivity.this.toggleMultiSelect();
        }

        public void update(int i2, HideElementInfo hideElementInfo) {
            HideElementInfo hideElementInfo2 = this.values.get(i2);
            if (hideElementInfo2 != hideElementInfo) {
                this.values.set(i2, hideElementInfo);
                int indexOf = this.originalValues.indexOf(hideElementInfo2);
                if (indexOf != -1) {
                    this.originalValues.set(indexOf, hideElementInfo);
                }
            }
            notifyItemChanged(i2);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public abstract class FilterWorkTask extends kr0 {
        private final int generation;

        public FilterWorkTask() {
            super(HideElementFilterSourceActivity.this, true, -1);
            HideElementFilterSourceActivity.this.cancelPendingFilterTask();
            this.generation = HideElementFilterSourceActivity.this.filterWorkGeneration;
            HideElementFilterSourceActivity.this.pendingFilterTask = this;
        }

        public final boolean isCurrent() {
            return (this.generation != HideElementFilterSourceActivity.this.filterWorkGeneration || isCancelled() || HideElementFilterSourceActivity.this.isFinishing() || HideElementFilterSourceActivity.this.isDestroyed()) ? false : true;
        }

        @Override // i.kr0, i.xg0
        public void onCleanup() {
            super.onCleanup();
            if (HideElementFilterSourceActivity.this.pendingFilterTask == this) {
                HideElementFilterSourceActivity.this.pendingFilterTask = null;
            }
        }

        @Override // i.kr0, i.xg0
        public void onError(Throwable th) {
            if (isCurrent()) {
                super.onError(th);
            } else {
                getDialog().dismiss();
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class HideElementFilterValidationException extends Exception {
        public HideElementFilterValidationException(String str) {
            super(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class InitData extends xg0 {
        private Throwable error;
        private int generation;

        public InitData() {
        }

        @Override // i.xg0
        public List<HideElementInfo> doInBackground() {
            ArrayList m10378;
            try {
                zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
                if (m8972 == null) {
                    this.error = new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
                    m10378 = new ArrayList(0);
                } else {
                    m10378 = m8972.m10378(null);
                }
                return m10378;
            } catch (Throwable th) {
                this.error = th;
                return new ArrayList(0);
            }
        }

        @Override // i.xg0
        public void onPostExecute(List<HideElementInfo> list) {
            if (this.generation != HideElementFilterSourceActivity.this.filterLoadGeneration || HideElementFilterSourceActivity.this.isFinishing() || HideElementFilterSourceActivity.this.isDestroyed()) {
                return;
            }
            HideElementFilterSourceActivity.this.filtersLoaded = this.error == null;
            HideElementFilterSourceActivity.this.invalidateOptionsMenu();
            MyAppCompatActivity.setVisibility(HideElementFilterSourceActivity.this.mProgressBar, 8);
            MyAppCompatActivity.setVisibility(HideElementFilterSourceActivity.this.fab, 0);
            Throwable th = this.error;
            if (th != null) {
                d43.m4315(HideElementFilterSourceActivity.this, th.getMessage(), 1);
            }
            HideElementFilterSourceActivity.this.adapter.replace(list);
        }

        @Override // i.xg0
        public void onPreExecute() {
            HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
            int i2 = hideElementFilterSourceActivity.filterLoadGeneration + 1;
            hideElementFilterSourceActivity.filterLoadGeneration = i2;
            this.generation = i2;
            HideElementFilterSourceActivity.this.filtersLoaded = false;
            if (HideElementFilterSourceActivity.this.adapter != null) {
                HideElementFilterSourceActivity.this.adapter.clear();
            }
            HideElementFilterSourceActivity.this.invalidateOptionsMenu();
            MyAppCompatActivity.setVisibility(HideElementFilterSourceActivity.this.mProgressBar, 0);
            MyAppCompatActivity.setVisibility(HideElementFilterSourceActivity.this.noRecord, 8);
            MyAppCompatActivity.setVisibility(HideElementFilterSourceActivity.this.fab, 8);
        }
    }

    private void addHideElementFilterReviewItem(List<BulkHideElementFilterReviewItem> list, Set<String> set, String str) {
        String trim = str == null ? null : str.trim();
        if (TextUtils.isEmpty(trim)) {
            return;
        }
        try {
            HideElementInfo parseHideElementFilterLine = parseHideElementFilterLine(trim);
            String filter = parseHideElementFilterLine.getFilter();
            if (set.contains(filter)) {
                list.add(new BulkHideElementFilterReviewItem(trim, parseHideElementFilterLine, getString(R.string.filter_exists), 0));
            } else {
                set.add(filter);
                list.add(new BulkHideElementFilterReviewItem(trim, parseHideElementFilterLine, null, 0));
            }
        } catch (HideElementFilterValidationException e) {
            list.add(new BulkHideElementFilterReviewItem(trim, null, e.getMessage(), 0));
        }
    }

    private String buildHideElementImportLine(HideElementInfo hideElementInfo) {
        if (hideElementInfo == null) {
            return null;
        }
        String trim = hideElementInfo.getDomain() == null ? "" : hideElementInfo.getDomain().trim();
        String trim2 = hideElementInfo.getSelector() != null ? hideElementInfo.getSelector().trim() : "";
        if (TextUtils.isEmpty(trim) && TextUtils.isEmpty(trim2)) {
            return null;
        }
        return f30.m5296(trim, "##", trim2);
    }

    public void cancelPendingFilterTask() {
        this.filterWorkGeneration++;
        FilterWorkTask filterWorkTask = this.pendingFilterTask;
        this.pendingFilterTask = null;
        if (filterWorkTask != null) {
            filterWorkTask.cancel();
            filterWorkTask.getDialog().dismiss();
        }
    }

    public ColorStateList createHideElementFilterCheckboxTint() {
        return new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{android.R.attr.state_checked}, new int[]{-16842912}}, new int[]{-9079435, -16728914, -1118482});
    }

    private void deleteAllRecords() {
        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.q_delete_all_records).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new mt0(this, 1)).show();
    }

    public void deleteRecords(Collection<HideElementInfo> collection, boolean z) {
        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(z ? R.string.q_delete_this_record : R.string.q_delete_selected_records).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new s4(29, this, collection)).show();
    }

    private void editRecords() {
        if (this.filtersLoaded) {
            new FilterWorkTask() { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.7
                private final Set<String> disabled;
                private String text;
                final /* synthetic */ List val$existing;
                final /* synthetic */ int val$loadGeneration;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass7(List list, int i2) {
                    super();
                    r2 = list;
                    r3 = i2;
                    this.disabled = new HashSet();
                }

                @Override // i.xg0
                public Void doInBackground() {
                    StringBuilder sb = new StringBuilder();
                    for (HideElementInfo hideElementInfo : r2) {
                        HideElementFilterSourceActivity.throwIfHideElementImportCancelled();
                        sb.append(hideElementInfo.getFilter());
                        sb.append('\n');
                        if (!hideElementInfo.isEnabled()) {
                            this.disabled.add(hideElementInfo.getFilter());
                        }
                    }
                    this.text = sb.toString();
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r2) {
                    super.onPostExecute(r2);
                    if (isCurrent() && HideElementFilterSourceActivity.this.filtersLoaded && r3 == HideElementFilterSourceActivity.this.filterLoadGeneration) {
                        HideElementFilterSourceActivity.this.showEditRecordsDialog(this.text, this.disabled);
                    }
                }
            }.execute();
        } else {
            d43.m4315(this, getString(R.string.hide_element_rules_loading), 1);
        }
    }

    private void exportHideElements(String str) {
        FilterListAdapter filterListAdapter = this.adapter;
        new kr0(this) { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.4
            private String path;
            final /* synthetic */ String val$directoryPath;
            final /* synthetic */ List val$filters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass4(Activity this, List list, String str2) {
                super(this);
                r3 = list;
                r4 = str2;
            }

            @Override // i.xg0
            public Void doInBackground() {
                if (r3.size() == 0) {
                    throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.nothing_to_export));
                }
                this.path = r4 + "/1DM_Hide_elements_" + d43.f4175.format(new Date()) + ".json";
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new lx0(this.path).m7025(null), StandardCharsets.UTF_8);
                try {
                    JsonWriter m10078 = ((y92) p7.m8078().f11545).m10078(outputStreamWriter);
                    try {
                        m10078.beginArray();
                        for (HideElementInfo hideElementInfo : r3) {
                            HideElementFilterSourceActivity.throwIfHideElementImportCancelled();
                            ((y92) p7.m8078().f11545).m10094(hideElementInfo, HideElementInfo.class, m10078);
                        }
                        m10078.endArray();
                        m10078.close();
                        outputStreamWriter.close();
                        return null;
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        outputStreamWriter.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r4) {
                super.onPostExecute(r4);
                d43.m4244(HideElementFilterSourceActivity.this.getApplicationContext(), Html.fromHtml(HideElementFilterSourceActivity.this.getString(R.string.export_file_success, vs1.m9757(new StringBuilder("<b>"), this.path, "</b>")), 0), 1);
            }
        }.execute();
    }

    private int getBulkReviewValidCount(List<BulkHideElementFilterReviewItem> list) {
        Iterator<BulkHideElementFilterReviewItem> it = list.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().isValid()) {
                i2++;
            }
        }
        return i2;
    }

    private String getHideElementFilterFormatError() {
        return getString(R.string.hide_element_filters_only_domain_rules);
    }

    private String getHideElementFilterPartError(boolean z, boolean z2) {
        int i2;
        if (z) {
            i2 = z2 ? R.string.hide_element_filter_invalid_url_domain_and_css_selector : R.string.hide_element_filter_invalid_url_domain;
        } else {
            if (!z2) {
                return getHideElementFilterFormatError();
            }
            i2 = R.string.hide_element_filter_invalid_css_selector;
        }
        return getString(i2);
    }

    public List<HideElementInfo> getValidHideElementFilters(List<BulkHideElementFilterReviewItem> list) {
        ArrayList arrayList = new ArrayList(list.size());
        for (BulkHideElementFilterReviewItem bulkHideElementFilterReviewItem : list) {
            if (bulkHideElementFilterReviewItem.isValid()) {
                arrayList.add(bulkHideElementFilterReviewItem.filter);
            }
        }
        return arrayList;
    }

    private void importHideElements(String str) {
        new FilterWorkTask() { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.3
            private List<BulkHideElementFilterReviewItem> initialValues;
            private List<BulkHideElementFilterReviewItem> reviewItems;
            final /* synthetic */ String val$filePath;
            private List<HideElementInfo> validFilters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(String str2) {
                super();
                r2 = str2;
            }

            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
                if (m8972 == null) {
                    throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
                }
                ArrayList m10378 = m8972.m10378(null);
                HashSet hashSet = new HashSet(m10378.size());
                Iterator it = m10378.iterator();
                while (it.hasNext()) {
                    HideElementInfo hideElementInfo = (HideElementInfo) it.next();
                    HideElementFilterSourceActivity.throwIfHideElementImportCancelled();
                    hashSet.add(hideElementInfo.getFilter());
                }
                List<BulkHideElementFilterReviewItem> readHideElementImportReviewItems = HideElementFilterSourceActivity.this.readHideElementImportReviewItems(r2, hashSet);
                this.reviewItems = readHideElementImportReviewItems;
                this.validFilters = HideElementFilterSourceActivity.this.getValidHideElementFilters(readHideElementImportReviewItems);
                this.initialValues = new ArrayList(this.reviewItems);
                HideElementFilterSourceActivity.throwIfHideElementImportCancelled();
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r7) {
                super.onPostExecute(r7);
                if (isCurrent()) {
                    HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
                    List<BulkHideElementFilterReviewItem> list = this.reviewItems;
                    List<BulkHideElementFilterReviewItem> list2 = this.initialValues;
                    List<HideElementInfo> list3 = this.validFilters;
                    hideElementFilterSourceActivity.showBulkHideElementFilterReviewDialog(null, list, list2, list3, list3.size());
                }
            }
        }.execute();
    }

    private boolean isHideElementJsonImportFile(String str, lx0 lx0Var) {
        String name = lx0Var.f9191.getName();
        if (!TextUtils.isEmpty(name)) {
            str = name;
        }
        return str.toLowerCase(Locale.ROOT).endsWith(".json");
    }

    private boolean isValidHideElementDomainLabels(String str) {
        for (String str2 : str.split("\\.", -1)) {
            if (TextUtils.isEmpty(str2) || str2.startsWith("-") || str2.endsWith("-")) {
                return false;
            }
        }
        return true;
    }

    private boolean isValidHideElementSelector(String str) {
        return (!oy.m8016(str) || cy.m4128(str) || oy.m8001(0, str) == -1) ? false : true;
    }

    public /* synthetic */ void lambda$deleteAllRecords$15(mi1 mi1Var, m30 m30Var) {
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.10
            final /* synthetic */ mi1 val$dialog;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass10(mi1 mi1Var2, mi1 mi1Var22) {
                super(mi1Var22);
                r3 = mi1Var22;
            }

            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
                if (m8972 == null) {
                    throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
                }
                SQLiteDatabase writableDatabase = m8972.getWritableDatabase();
                writableDatabase.delete("hide_element_filters", null, null);
                try {
                    writableDatabase.execSQL("delete from sqlite_sequence where name='hide_element_filters'");
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                rz0.m9031(HideElementFilterSourceActivity.this.getApplicationContext(), null, true);
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                HideElementFilterSourceActivity.this.markFiltersChanged();
                HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
                d43.m4244(hideElementFilterSourceActivity, hideElementFilterSourceActivity.getString(R.string.success_action), 1);
                r3.dismiss();
                HideElementFilterSourceActivity.this.adapter.clear();
            }
        }.execute();
    }

    public /* synthetic */ void lambda$deleteRecords$16(Collection collection, mi1 mi1Var, m30 m30Var) {
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.11
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ Collection val$filters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass11(mi1 mi1Var2, Collection collection2, mi1 mi1Var22) {
                super(mi1Var22);
                r3 = collection2;
                r4 = mi1Var22;
            }

            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
                if (m8972 == null) {
                    throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
                }
                ArrayList arrayList = new ArrayList(r3.size());
                for (HideElementInfo hideElementInfo : r3) {
                    if (hideElementInfo != null && hideElementInfo.getId() > 0) {
                        arrayList.add(Long.valueOf(hideElementInfo.getId()));
                    }
                }
                m8972.m10376(arrayList, null);
                rz0.m9031(HideElementFilterSourceActivity.this.getApplicationContext(), null, true);
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                HideElementFilterSourceActivity.this.markFiltersChanged();
                HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
                d43.m4244(hideElementFilterSourceActivity, hideElementFilterSourceActivity.getString(R.string.success_action), 1);
                r4.dismiss();
                HideElementFilterSourceActivity.this.adapter.remove(r3);
            }
        }.execute();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        try {
            FilterListAdapter filterListAdapter = this.adapter;
            if (filterListAdapter == null || filterListAdapter.getSelectedCount() <= 0) {
                finish();
            } else {
                this.adapter.clearSelection();
            }
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        showHideElementFilterSourceAddCombinedInfo();
    }

    public static /* synthetic */ void lambda$onCreateOptionsMenu$11(ESearchView eSearchView, MenuItem menuItem, String str) {
        eSearchView.setProgrammaticCollapse(true);
        if (menuItem.expandActionView()) {
            eSearchView.setQuery(str, false);
            eSearchView.clearFocus();
        }
        eSearchView.setProgrammaticCollapse(false);
    }

    public /* synthetic */ void lambda$setupSearchModeToggle$10(ESearchView eSearchView, EditText editText, Integer num, View view) {
        this.searchByDomain = !this.searchByDomain;
        updateSearchModeToggle((TextView) view, eSearchView, editText, num);
        this.adapter.search(this.lastSearchString, this.searchByDomain);
    }

    public /* synthetic */ void lambda$showBulkHideElementFilterReviewDialog$2(boolean[] zArr, BulkHideElementFilterReviewAdapter bulkHideElementFilterReviewAdapter, boolean[] zArr2, TextView textView, TextView textView2, View view) {
        boolean z = !zArr[0];
        zArr[0] = z;
        bulkHideElementFilterReviewAdapter.setFilter(z, zArr2[0]);
        updateBulkReviewFilterToggleState(textView, textView2, zArr[0], zArr2[0]);
    }

    public /* synthetic */ void lambda$showBulkHideElementFilterReviewDialog$3(boolean[] zArr, BulkHideElementFilterReviewAdapter bulkHideElementFilterReviewAdapter, boolean[] zArr2, TextView textView, TextView textView2, View view) {
        boolean z = !zArr[0];
        zArr[0] = z;
        bulkHideElementFilterReviewAdapter.setFilter(zArr2[0], z);
        updateBulkReviewFilterToggleState(textView, textView2, zArr2[0], zArr[0]);
    }

    public /* synthetic */ void lambda$showBulkHideElementFilterReviewDialog$5(mi1 mi1Var, List list, mi1 mi1Var2, m30 m30Var) {
        saveHideElementFiltersFromReviewDialog(mi1Var2, mi1Var, list);
    }

    public static /* synthetic */ void lambda$showEditRecordsDialog$12(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$showEditRecordsDialog$14(int i2, Set set, mi1 mi1Var, m30 m30Var) {
        if (this.filtersLoaded && i2 == this.filterLoadGeneration) {
            new FilterWorkTask() { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.8
                private List<HideElementInfo> filters;
                final /* synthetic */ mi1 val$dialog;
                final /* synthetic */ Set val$disabled;
                final /* synthetic */ String val$input;
                final /* synthetic */ int val$loadGeneration;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass8(String str, Set set2, mi1 mi1Var2, int i22) {
                    super();
                    r2 = str;
                    r3 = set2;
                    r4 = mi1Var2;
                    r5 = i22;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    List<HideElementInfo> parseHideElementFilterLines = HideElementFilterSourceActivity.this.parseHideElementFilterLines(r2, false);
                    this.filters = parseHideElementFilterLines;
                    for (HideElementInfo hideElementInfo : parseHideElementFilterLines) {
                        if (r3.contains(hideElementInfo.getFilter())) {
                            hideElementInfo.setEnabled(false);
                        }
                    }
                    return null;
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r2) {
                    super.onPostExecute(r2);
                    if (isCurrent() && r4.isShowing() && HideElementFilterSourceActivity.this.filtersLoaded && r5 == HideElementFilterSourceActivity.this.filterLoadGeneration) {
                        HideElementFilterSourceActivity.this.saveEditedRecords(r4, this.filters);
                    }
                }
            }.execute();
        } else {
            d43.m4315(this, getString(R.string.hide_element_rules_loading), 1);
        }
    }

    public static /* synthetic */ void lambda$showHideElementFilterSourceAddCombinedInfo$7(mi1 mi1Var, CharSequence charSequence) {
    }

    public void lambda$showHideElementFilterSourceAddCombinedInfo$9(mi1 mi1Var, m30 m30Var) {
        new FilterWorkTask() { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.2
            private List<BulkHideElementFilterReviewItem> initialValues;
            private List<BulkHideElementFilterReviewItem> reviewItems;
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ List val$existing;
            final /* synthetic */ String val$input;
            private List<HideElementInfo> validFilters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(String str, List list, mi1 mi1Var2) {
                super();
                r2 = str;
                r3 = list;
                r4 = mi1Var2;
            }

            @Override // i.xg0
            public Void doInBackground() {
                List<BulkHideElementFilterReviewItem> validateHideElementFilterLinesForBulkAdd = HideElementFilterSourceActivity.this.validateHideElementFilterLinesForBulkAdd(r2, r3);
                this.reviewItems = validateHideElementFilterLinesForBulkAdd;
                this.validFilters = HideElementFilterSourceActivity.this.getValidHideElementFilters(validateHideElementFilterLinesForBulkAdd);
                this.initialValues = new ArrayList(this.reviewItems);
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r7) {
                super.onPostExecute(r7);
                if (isCurrent() && r4.isShowing()) {
                    if (this.reviewItems.isEmpty()) {
                        MaterialEditText materialEditText = r4.f9660;
                        HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
                        materialEditText.setError(hideElementFilterSourceActivity.getString(R.string.please_enter_valid_x, hideElementFilterSourceActivity.getString(R.string.filter).toLowerCase(HideElementFilterSourceActivity.this.getResources().getConfiguration().locale)));
                    } else {
                        HideElementFilterSourceActivity hideElementFilterSourceActivity2 = HideElementFilterSourceActivity.this;
                        mi1 mi1Var2 = r4;
                        List<BulkHideElementFilterReviewItem> list = this.reviewItems;
                        List<BulkHideElementFilterReviewItem> list2 = this.initialValues;
                        List<HideElementInfo> list3 = this.validFilters;
                        hideElementFilterSourceActivity2.showBulkHideElementFilterReviewDialog(mi1Var2, list, list2, list3, list3.size());
                    }
                }
            }
        }.execute();
    }

    public void markFiltersChanged() {
        setResult(-1, new Intent().putExtra(EXTRA_FILTERS_CHANGED, true));
    }

    private String parseHideElementFilterHost(String str) {
        String trim = str == null ? null : str.trim();
        if (TextUtils.isEmpty(trim)) {
            return null;
        }
        try {
            boolean contains = trim.contains("://");
            String host = Uri.parse(trim).getHost();
            if (TextUtils.isEmpty(host) && !contains) {
                Uri parse = Uri.parse("https://".concat(trim));
                if (!TextUtils.isEmpty(parse.getUserInfo())) {
                    return null;
                }
                host = parse.getHost();
            }
            if (!TextUtils.isEmpty(host) && d43.m4292(host) && isValidHideElementDomainLabels(host)) {
                return HideElementInfo.normalizeDomain(host);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public HideElementInfo parseHideElementFilterLine(String str) {
        String trim = str == null ? null : str.trim();
        if (TextUtils.isEmpty(trim)) {
            throw new HideElementFilterValidationException(getString(R.string.please_enter_valid_x, getString(R.string.filter).toLowerCase(getResources().getConfiguration().locale)));
        }
        int indexOf = trim.indexOf("##");
        if (indexOf == -1) {
            throw new HideElementFilterValidationException(getHideElementFilterFormatError());
        }
        boolean z = false;
        boolean z2 = false;
        while (indexOf != -1) {
            String parseHideElementFilterHost = parseHideElementFilterHost(trim.substring(0, indexOf));
            String trim2 = trim.substring(indexOf + 2).trim();
            boolean isEmpty = TextUtils.isEmpty(parseHideElementFilterHost);
            boolean isValidHideElementSelector = isValidHideElementSelector(trim2);
            z = z || !isEmpty;
            z2 = z2 || isValidHideElementSelector;
            if (!isEmpty && isValidHideElementSelector) {
                return new HideElementInfo(0, parseHideElementFilterHost, trim2);
            }
            indexOf = trim.indexOf("##", indexOf + 1);
        }
        throw new HideElementFilterValidationException(getHideElementFilterPartError(!z, !z2));
    }

    public List<HideElementInfo> parseHideElementFilterLines(String str, boolean z) {
        FilterListAdapter filterListAdapter;
        if (TextUtils.isEmpty(str)) {
            return new ArrayList(0);
        }
        String[] split = str.split("\r?\n");
        int length = split.length;
        LinkedHashMap linkedHashMap = new LinkedHashMap(length);
        Set<String> uniqueHideElementFilters = (!z || (filterListAdapter = this.adapter) == null) ? Collections.EMPTY_SET : filterListAdapter.getUniqueHideElementFilters();
        for (int i2 = 0; i2 < length; i2++) {
            throwIfHideElementImportCancelled();
            String str2 = split[i2];
            String trim = str2 == null ? null : str2.trim();
            if (!TextUtils.isEmpty(trim)) {
                try {
                    HideElementInfo parseHideElementFilterLine = parseHideElementFilterLine(trim);
                    String filter = parseHideElementFilterLine.getFilter();
                    if (!uniqueHideElementFilters.contains(filter)) {
                        linkedHashMap.putIfAbsent(filter, parseHideElementFilterLine);
                    }
                } catch (HideElementFilterValidationException e) {
                    throw new HideElementFilterValidationException(getString(R.string.hide_element_filter_line_error_x, Integer.valueOf(i2 + 1), e.getMessage()));
                }
            }
        }
        return new ArrayList(linkedHashMap.values());
    }

    public List<BulkHideElementFilterReviewItem> readHideElementImportReviewItems(String str, Set<String> set) {
        BufferedReader bufferedReader;
        try {
            lx0 lx0Var = new lx0(str);
            if (!lx0Var.m7014()) {
                throw new Exception(getString(R.string.file_does_not_exist));
            }
            bufferedReader = new BufferedReader(new InputStreamReader(lx0Var.m7012(), "UTF-8"));
            try {
                List<BulkHideElementFilterReviewItem> readHideElementJsonImportReviewItems = isHideElementJsonImportFile(str, lx0Var) ? readHideElementJsonImportReviewItems(bufferedReader, set) : readHideElementTextImportReviewItems(bufferedReader, set);
                d43.m4387(bufferedReader);
                return readHideElementJsonImportReviewItems;
            } catch (Throwable th) {
                th = th;
                d43.m4387(bufferedReader);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    private List<BulkHideElementFilterReviewItem> readHideElementJsonImportReviewItems(BufferedReader bufferedReader, Set<String> set) {
        ArrayList arrayList = new ArrayList();
        d43.f4186.getClass();
        JsonReader jsonReader = new JsonReader(bufferedReader);
        jsonReader.setStrictness(yi2.f16771);
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            throwIfHideElementImportCancelled();
            y92 y92Var = d43.f4186;
            y92Var.getClass();
            HideElementInfo hideElementInfo = (HideElementInfo) y92Var.m10084(jsonReader, yv2.get((Type) HideElementInfo.class));
            int size = arrayList.size();
            addHideElementFilterReviewItem(arrayList, set, buildHideElementImportLine(hideElementInfo));
            if (hideElementInfo != null && !hideElementInfo.isEnabled() && arrayList.size() > size && ((BulkHideElementFilterReviewItem) arrayList.get(size)).filter != null) {
                ((BulkHideElementFilterReviewItem) arrayList.get(size)).filter.setEnabled(false);
            }
        }
        jsonReader.endArray();
        if (arrayList.size() != 0) {
            return arrayList;
        }
        throw new Exception(getString(R.string.no_records_found));
    }

    private List<BulkHideElementFilterReviewItem> readHideElementTextImportReviewItems(BufferedReader bufferedReader, Set<String> set) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                break;
            }
            throwIfHideElementImportCancelled();
            addHideElementFilterReviewItem(arrayList, set, readLine);
        }
        if (arrayList.size() != 0) {
            return arrayList;
        }
        throw new Exception(getString(R.string.no_records_found));
    }

    public void saveEditedRecords(mi1 mi1Var, List<HideElementInfo> list) {
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.9
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ List val$filters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass9(mi1 mi1Var2, List list2, mi1 mi1Var22) {
                super(mi1Var22);
                r3 = list2;
                r4 = mi1Var22;
            }

            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
                if (m8972 == null) {
                    throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
                }
                m8972.m10385(r3, true);
                rz0.m9031(HideElementFilterSourceActivity.this.getApplicationContext(), null, true);
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                HideElementFilterSourceActivity.this.markFiltersChanged();
                HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
                d43.m4244(hideElementFilterSourceActivity, hideElementFilterSourceActivity.getString(R.string.success_action), 1);
                new InitData().execute();
                r4.dismiss();
            }
        }.execute();
    }

    public void saveFilterEnabled(HideElementInfo hideElementInfo, boolean z) {
        hideElementInfo.setEnabled(z);
        this.switchSaving = true;
        new bb1(this) { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.12
            private volatile boolean saved;
            final /* synthetic */ boolean val$enabled;
            final /* synthetic */ HideElementInfo val$filter;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass12(c01 this, HideElementInfo hideElementInfo2, boolean z2) {
                super(this);
                r3 = hideElementInfo2;
                r4 = z2;
            }

            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
                if (m8972 == null) {
                    throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
                }
                int id = r3.getId();
                m8972.getWritableDatabase().execSQL("update hide_element_filters set enabled = ? where _id = ?", new Object[]{Integer.valueOf(r4 ? 1 : 0), Integer.valueOf(id)});
                this.saved = true;
                Context applicationContext = HideElementFilterSourceActivity.this.getApplicationContext();
                String normalizeDomain = HideElementInfo.normalizeDomain(r3.getDomain());
                if (TextUtils.isEmpty(normalizeDomain)) {
                    return null;
                }
                rz0.m9031(applicationContext, normalizeDomain, true);
                return null;
            }

            @Override // i.bb1
            public void onError2(Throwable th) {
                HideElementFilterSourceActivity.this.switchSaving = false;
                if (!this.saved) {
                    r3.setEnabled(!r4);
                    HideElementFilterSourceActivity.this.adapter.refresh(r3);
                }
                super.onError2(th);
            }

            @Override // i.bb1
            public void onSuccess2(Void r1) {
                HideElementFilterSourceActivity.this.switchSaving = false;
                HideElementFilterSourceActivity.this.markFiltersChanged();
            }
        }.execute();
    }

    private void saveHideElementFiltersFromReviewDialog(mi1 mi1Var, mi1 mi1Var2, List<HideElementInfo> list) {
        if (list.size() == 0) {
            mi1Var.dismiss();
        } else {
            new bb1(mi1Var) { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.1
                final /* synthetic */ List val$filters;
                final /* synthetic */ mi1 val$inputDialog;
                final /* synthetic */ mi1 val$reviewDialog;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(mi1 mi1Var3, List list2, mi1 mi1Var32, mi1 mi1Var22) {
                    super(mi1Var32);
                    r3 = list2;
                    r4 = mi1Var32;
                    r5 = mi1Var22;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    zj0 m8972 = rz0.m8972(HideElementFilterSourceActivity.this.getApplicationContext());
                    if (m8972 == null) {
                        throw new Exception(HideElementFilterSourceActivity.this.getString(R.string.unable_to_open_database));
                    }
                    m8972.m10385(r3, false);
                    rz0.m9031(HideElementFilterSourceActivity.this.getApplicationContext(), null, true);
                    return null;
                }

                @Override // i.bb1
                public void onSuccess2(Void r3) {
                    HideElementFilterSourceActivity.this.markFiltersChanged();
                    HideElementFilterSourceActivity hideElementFilterSourceActivity = HideElementFilterSourceActivity.this;
                    d43.m4244(hideElementFilterSourceActivity, hideElementFilterSourceActivity.getString(R.string.success_action), 1);
                    new InitData().execute();
                    r4.dismiss();
                    mi1 mi1Var3 = r5;
                    if (mi1Var3 != null) {
                        mi1Var3.dismiss();
                    }
                }
            }.execute();
        }
    }

    private void setupSearchModeToggle(ESearchView eSearchView, EditText editText, Integer num) {
        HideElementFilterSourceActivity hideElementFilterSourceActivity;
        ESearchView eSearchView2;
        EditText editText2;
        Integer num2;
        ViewGroup viewGroup = (ViewGroup) eSearchView.findViewById(R.id.search_edit_frame);
        if (viewGroup != null) {
            if (viewGroup instanceof LinearLayout) {
                ((LinearLayout) viewGroup).setGravity(16);
            }
            TextView textView = (TextView) viewGroup.findViewWithTag(SEARCH_MODE_TOGGLE_TAG);
            if (textView == null) {
                textView = new AppCompatTextView(this);
                textView.setTag(SEARCH_MODE_TOGGLE_TAG);
                textView.setSingleLine(true);
                textView.setGravity(17);
                textView.setIncludeFontPadding(false);
                textView.setTextSize(2, 12.0f);
                textView.setMinHeight(d43.m4435(28.0f));
                textView.setPadding(d43.m4435(10.0f), d43.m4435(5.0f), d43.m4435(10.0f), d43.m4435(5.0f));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                layoutParams.setMarginStart(d43.m4435(6.0f));
                layoutParams.gravity = 16;
                textView.setLayoutParams(layoutParams);
                hideElementFilterSourceActivity = this;
                eSearchView2 = eSearchView;
                editText2 = editText;
                num2 = num;
                textView.setOnClickListener(new nk(hideElementFilterSourceActivity, eSearchView2, editText2, num2, 4));
                viewGroup.addView(textView);
            } else {
                hideElementFilterSourceActivity = this;
                eSearchView2 = eSearchView;
                editText2 = editText;
                num2 = num;
            }
            hideElementFilterSourceActivity.updateSearchModeToggle(textView, eSearchView2, editText2, num2);
        }
    }

    private void showBulkHideElementFilterReviewDialog(mi1 mi1Var, List<BulkHideElementFilterReviewItem> list) {
        showBulkHideElementFilterReviewDialog(mi1Var, list, null, getValidHideElementFilters(list), getBulkReviewValidCount(list));
    }

    public void showBulkHideElementFilterReviewDialog(mi1 mi1Var, List<BulkHideElementFilterReviewItem> list, List<BulkHideElementFilterReviewItem> list2, List<HideElementInfo> list3, int i2) {
        int size = list.size() - i2;
        View inflate = getLayoutInflater().inflate(R.layout.dialog_hide_element_filter_bulk_review, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.review_note);
        final TextView textView2 = (TextView) inflate.findViewById(R.id.valid_count);
        final TextView textView3 = (TextView) inflate.findViewById(R.id.invalid_count);
        TextView textView4 = (TextView) inflate.findViewById(R.id.noRecord);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R.id.list);
        textView.setText(size > 0 ? R.string.hide_element_filter_review_note_invalid : R.string.hide_element_filter_review_note_all_valid);
        textView2.setText(getString(R.string.hide_element_filter_review_valid_count, Integer.valueOf(i2)));
        textView2.setTextColor(d43.m4485(getApplicationContext()));
        textView3.setText(getString(R.string.hide_element_filter_review_invalid_count, Integer.valueOf(size)));
        textView3.setTextColor(d43.m4483(getApplicationContext()));
        textView4.setTextColor(d43.m4483(getApplicationContext()));
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        final BulkHideElementFilterReviewAdapter bulkHideElementFilterReviewAdapter = new BulkHideElementFilterReviewAdapter(this, list, list2, textView4, 0);
        recyclerView.setAdapter(bulkHideElementFilterReviewAdapter);
        final boolean[] zArr = {true};
        final boolean[] zArr2 = {true};
        updateBulkReviewFilterToggleState(textView2, textView3, zArr[0], zArr2[0]);
        final int i3 = 0;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.e0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ HideElementFilterSourceActivity f47;

            {
                this.f47 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                TextView textView5 = textView2;
                TextView textView6 = textView3;
                HideElementFilterSourceActivity hideElementFilterSourceActivity = this.f47;
                if (i4 != 0) {
                    hideElementFilterSourceActivity.lambda$showBulkHideElementFilterReviewDialog$3(zArr, bulkHideElementFilterReviewAdapter, zArr2, textView5, textView6, view);
                } else {
                    hideElementFilterSourceActivity.lambda$showBulkHideElementFilterReviewDialog$2(zArr, bulkHideElementFilterReviewAdapter, zArr2, textView5, textView6, view);
                }
            }
        });
        final int i4 = 1;
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.e0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ HideElementFilterSourceActivity f47;

            {
                this.f47 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                TextView textView5 = textView2;
                TextView textView6 = textView3;
                HideElementFilterSourceActivity hideElementFilterSourceActivity = this.f47;
                if (i42 != 0) {
                    hideElementFilterSourceActivity.lambda$showBulkHideElementFilterReviewDialog$3(zArr2, bulkHideElementFilterReviewAdapter, zArr, textView5, textView6, view);
                } else {
                    hideElementFilterSourceActivity.lambda$showBulkHideElementFilterReviewDialog$2(zArr2, bulkHideElementFilterReviewAdapter, zArr, textView5, textView6, view);
                }
            }
        });
        ei1 customView = new ei1(this).title(R.string.hide_element_filter_review_title).autoDismiss(false).canceledOnTouchOutside(false).customView(inflate, false);
        if (i2 > 0) {
            customView.positiveText(i2 == list.size() ? R.string.action_save : R.string.hide_element_filter_save_valid_filters).negativeText(R.string.close).onNegative(new vk0(26)).onPositive(new i.m1(this, mi1Var, list3, 23));
        } else {
            customView.positiveText(R.string.close).onPositive(new vk0(27));
        }
        customView.show();
    }

    public void showEditRecordsDialog(String str, Set<String> set) {
        new ei1(this).title(R.string.edit_filters).showKeyboard(false).autoDismiss(false).canceledOnTouchOutside(false).content(R.string.hide_element_filter_format_example).inputType(1).input((CharSequence) getString(R.string.one_per_line), (CharSequence) str, true, (hi1) new vk0(24)).inputMatchParent(true).positiveText(getString(R.string.action_save)).negativeText(getString(R.string.action_cancel)).onNegative(new vk0(25)).onPositive(new i9(this, this.filterLoadGeneration, set, 3)).show();
    }

    private void showHideElementFilterSourceAddCombinedInfo() {
        try {
            new ei1(this).title(R.string.add_filters).showKeyboard(false).autoDismiss(false).canceledOnTouchOutside(false).content(R.string.hide_element_filter_format_example).inputType(1).input((CharSequence) getString(R.string.one_per_line), (CharSequence) null, true, (hi1) new vk0(22)).inputMatchParent(true).positiveText(getString(R.string.action_save)).negativeText(getString(R.string.action_cancel)).onNegative(new vk0(23)).onPositive(new mt0(this, 0)).show();
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    private void showHideElementFilterValidationDialog(String str) {
        new ei1(this).title(R.string.title_error).content(str).positiveText(R.string.action_ok).show();
    }

    private void startExport() {
        FilterListAdapter filterListAdapter = this.adapter;
        if (filterListAdapter == null || filterListAdapter.getItemOriginalCount() == 0) {
            d43.m4244(this, getString(R.string.nothing_to_export), 1);
        } else {
            startActivityForResult(new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", 140), 128);
        }
    }

    private void startImport() {
        startActivityForResult(new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipForegroundColor).putExtra("extra_file_extensions", new String[]{"json", "txt", "text"}), 129);
    }

    public static void throwIfHideElementImportCancelled() {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedException("Hide-element import was cancelled");
        }
    }

    public void toggleMultiSelect() {
        FilterListAdapter filterListAdapter;
        if (this.toolbar == null || (filterListAdapter = this.adapter) == null) {
            return;
        }
        int selectedCount = filterListAdapter.getSelectedCount();
        MenuItem findItem = this.toolbar.getMenu().findItem(R.id.action_edit);
        if (findItem != null) {
            findItem.setVisible(selectedCount <= 0);
        }
        this.toolbar.setTitle(selectedCount > 0 ? getString(R.string.x_selected, Integer.valueOf(selectedCount)) : getString(R.string.hide_elements));
    }

    private void updateBulkReviewFilterToggleState(TextView textView, TextView textView2, boolean z, boolean z2) {
        textView.setSelected(z);
        textView.setActivated(z);
        textView2.setSelected(z2);
        textView2.setActivated(z2);
    }

    private void updateSearchModeToggle(TextView textView, SearchView searchView, EditText editText, Integer num) {
        textView.setText(getString(this.searchByDomain ? R.string.hint_url : R.string.all).toLowerCase(getResources().getConfiguration().locale));
        int intValue = num != null ? num.intValue() : -1;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        gradientDrawable.setCornerRadius(d43.m4435(14.0f));
        gradientDrawable.setStroke(Math.max(1, d43.m4435(1.0f)), intValue);
        textView.setBackground(gradientDrawable);
        textView.setTextColor(intValue);
        String string = getString(this.searchByDomain ? R.string.search_hide_elements_by_domain_hint : R.string.search_hide_elements_by_text_hint);
        if (editText != null) {
            editText.setHint(string);
        } else {
            searchView.setQueryHint(string);
        }
    }

    public List<BulkHideElementFilterReviewItem> validateHideElementFilterLinesForBulkAdd(String str, List<HideElementInfo> list) {
        if (TextUtils.isEmpty(str)) {
            return new ArrayList(0);
        }
        String[] split = str.split("\r?\n", -1);
        List<BulkHideElementFilterReviewItem> arrayList = new ArrayList<>(split.length);
        HashSet hashSet = new HashSet(list.size());
        for (HideElementInfo hideElementInfo : list) {
            throwIfHideElementImportCancelled();
            hashSet.add(hideElementInfo.getFilter());
        }
        for (String str2 : split) {
            throwIfHideElementImportCancelled();
            addHideElementFilterReviewItem(arrayList, hashSet, str2);
        }
        return arrayList;
    }

    @Override // i.v7, android.app.Activity
    public void invalidateOptionsMenu() {
        ESearchView eSearchView = this.menuSearchView;
        if (eSearchView != null) {
            eSearchView.setProgrammaticCollapse(true);
        }
        super.invalidateOptionsMenu();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        String stringExtra;
        super.onActivityResult(i2, i3, intent);
        if (i3 == -1) {
            if (intent == null) {
                stringExtra = null;
            } else {
                try {
                    stringExtra = intent.getStringExtra("result");
                } catch (Throwable th) {
                    d43.m4315(getApplicationContext(), th.getMessage(), 1);
                    return;
                }
            }
            if (TextUtils.isEmpty(stringExtra)) {
                d43.m4315(getApplicationContext(), i2 == 129 ? getString(R.string.invalid_file) : getString(R.string.invalid_path), 1);
            } else if (i2 == 129) {
                importHideElements(stringExtra);
            } else if (i2 == 128) {
                exportHideElements(stringExtra);
            }
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, android.app.Activity
    public void onBackPressed() {
        FilterListAdapter filterListAdapter = this.adapter;
        if (filterListAdapter == null || filterListAdapter.getSelectedCount() <= 0) {
            super.onBackPressed();
        } else {
            this.adapter.clearSelection();
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_manual_filters);
        this.toolbar = (Toolbar) findViewById(R.id.toolbar);
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.list);
        this.mProgressBar = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.fab = findViewById(R.id.fab);
        TextView textView = (TextView) findViewById(R.id.noRecord);
        this.noRecord = textView;
        textView.setTextColor(d43.m4483(getApplicationContext()));
        this.toolbar.setTitle(getString(R.string.hide_elements));
        try {
            setSupportActionBar(this.toolbar);
        } catch (Exception unused) {
        }
        this.adapter = new FilterListAdapter(new ArrayList());
        this.toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        final int i2 = 0;
        this.toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.nt0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ HideElementFilterSourceActivity f10361;

            {
                this.f10361 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                HideElementFilterSourceActivity hideElementFilterSourceActivity = this.f10361;
                if (i3 != 0) {
                    hideElementFilterSourceActivity.lambda$onCreate$1(view);
                } else {
                    hideElementFilterSourceActivity.lambda$onCreate$0(view);
                }
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.adapter);
        final int i3 = 1;
        this.fab.setOnClickListener(new View.OnClickListener(this) { // from class: i.nt0

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ HideElementFilterSourceActivity f10361;

            {
                this.f10361 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                HideElementFilterSourceActivity hideElementFilterSourceActivity = this.f10361;
                if (i32 != 0) {
                    hideElementFilterSourceActivity.lambda$onCreate$1(view);
                } else {
                    hideElementFilterSourceActivity.lambda$onCreate$0(view);
                }
            }
        });
        String stringExtra = getIntent().getStringExtra("extra_domain");
        String parseHideElementFilterHost = parseHideElementFilterHost(stringExtra);
        if (TextUtils.isEmpty(parseHideElementFilterHost) && stringExtra != null && stringExtra.trim().matches("[A-Za-z0-9._-]+|\\[[0-9A-Fa-f:.]+\\]")) {
            parseHideElementFilterHost = HideElementInfo.normalizeDomain(stringExtra);
        }
        if (!TextUtils.isEmpty(parseHideElementFilterHost)) {
            this.pageDomain = parseHideElementFilterHost;
            this.lastSearchString = parseHideElementFilterHost;
        }
        new InitData().execute();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_hide_element_filters, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, findItem, menu, R.id.action_edit), m7873.intValue());
        }
        ESearchView eSearchView = (ESearchView) findItem.getActionView();
        EditText editText = (EditText) eSearchView.findViewById(R.id.search_src_text);
        Integer m7844 = d43.m4567(getApplicationContext()).m7844(null);
        if (m7844 != null) {
            d43.m4226(editText, m7844.intValue());
        }
        if (m7873 != null) {
            try {
                ImageView imageView = (ImageView) eSearchView.findViewById(R.id.search_close_btn);
                if (imageView != null) {
                    imageView.setColorFilter(m7873.intValue());
                }
                if (editText != null) {
                    editText.setTextColor(m7873.intValue());
                    editText.setHintTextColor(m7873.intValue() & (-2130706433));
                }
            } catch (Throwable unused) {
            }
        }
        if (editText != null && m7873 == null) {
            editText.setHintTextColor((-2130706433) & editText.getCurrentTextColor());
        }
        setupSearchModeToggle(eSearchView, editText, m7873);
        eSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.5
            final /* synthetic */ ESearchView val$searchView;

            public AnonymousClass5(ESearchView eSearchView2) {
                r2 = eSearchView2;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String str) {
                if (!r2.isProgrammaticCollapse() && !d43.m4681(str, HideElementFilterSourceActivity.this.lastSearchString)) {
                    HideElementFilterSourceActivity.this.lastSearchString = str;
                    HideElementFilterSourceActivity.this.adapter.search(HideElementFilterSourceActivity.this.lastSearchString, HideElementFilterSourceActivity.this.searchByDomain);
                }
                return true;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String str) {
                if (!r2.isProgrammaticCollapse() && !d43.m4681(str, HideElementFilterSourceActivity.this.lastSearchString)) {
                    HideElementFilterSourceActivity.this.lastSearchString = str;
                    HideElementFilterSourceActivity.this.adapter.search(HideElementFilterSourceActivity.this.lastSearchString, HideElementFilterSourceActivity.this.searchByDomain);
                }
                return true;
            }
        });
        findItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: acr.browser.lightning.activity.HideElementFilterSourceActivity.6
            final /* synthetic */ ESearchView val$searchView;

            public AnonymousClass6(ESearchView eSearchView2) {
                r2 = eSearchView2;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem) {
                if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(HideElementFilterSourceActivity.this.lastSearchString)) {
                    HideElementFilterSourceActivity.this.lastSearchString = "";
                    HideElementFilterSourceActivity.this.adapter.search(HideElementFilterSourceActivity.this.lastSearchString, HideElementFilterSourceActivity.this.searchByDomain);
                }
                return true;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem) {
                if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(HideElementFilterSourceActivity.this.lastSearchString)) {
                    HideElementFilterSourceActivity.this.lastSearchString = "";
                    HideElementFilterSourceActivity.this.adapter.search(HideElementFilterSourceActivity.this.lastSearchString, HideElementFilterSourceActivity.this.searchByDomain);
                }
                return true;
            }
        });
        this.menuSearchView = eSearchView2;
        if (TextUtils.isEmpty(this.lastSearchString)) {
            return true;
        }
        d43.m4400(eSearchView2, new o7(eSearchView2, findItem, this.lastSearchString, 26));
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        this.filterLoadGeneration++;
        this.filtersLoaded = false;
        cancelPendingFilterTask();
        super.onDestroy();
        FilterListAdapter filterListAdapter = this.adapter;
        if (filterListAdapter != null) {
            filterListAdapter.destroy();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        int i2;
        List<HideElementInfo> shown;
        if (this.filtersLoaded || !(menuItem.getItemId() == R.id.action_edit || menuItem.getItemId() == R.id.action_delete || menuItem.getItemId() == R.id.action_export)) {
            if (menuItem.getItemId() == R.id.action_edit) {
                editRecords();
            } else if (menuItem.getItemId() == R.id.action_import) {
                startImport();
            } else if (menuItem.getItemId() == R.id.action_export) {
                startExport();
            } else if (menuItem.getItemId() == R.id.action_delete) {
                if (this.adapter.getItemOriginalCount() > 0) {
                    if (this.adapter.getSelectedCount() > 0) {
                        shown = this.adapter.getSelected();
                    } else {
                        if (TextUtils.isEmpty(this.lastSearchString)) {
                            deleteAllRecords();
                            return true;
                        }
                        if (this.adapter.getItemCount() > 0) {
                            shown = this.adapter.getShown();
                        }
                    }
                    deleteRecords(shown, false);
                    return true;
                }
                i2 = R.string.nothing_to_delete;
            }
            return super.onOptionsItemSelected(menuItem);
        }
        i2 = R.string.hide_element_rules_loading;
        d43.m4315(this, getString(i2), 1);
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        MenuItem findItem = menu.findItem(R.id.action_edit);
        if (findItem != null) {
            findItem.setEnabled(this.filtersLoaded);
        }
        return super.onPrepareOptionsMenu(menu);
    }
}
