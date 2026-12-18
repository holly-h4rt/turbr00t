package acr.browser.lightning.activity;

import acr.browser.lightning.activity.WebsiteSettingsListActivity;
import acr.browser.lightning.view.ESearchView;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import carbon.widget.CheckBox;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.rengwuxian.materialedittext.ERecyclerView;
import com.turbr00t.idm.R;
import i.bb1;
import i.c53;
import i.cz;
import i.d43;
import i.ei1;
import i.hi1;
import i.le1;
import i.m30;
import i.mi1;
import i.mz;
import i.om2;
import i.rz0;
import i.vs1;
import i.x12;
import i.xg0;
import i.z3;
import idm.internet.download.manager.MyTextView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class WebsiteSettingsListActivity extends MyAppCompatActivity {
    private static final int INSERT = 1;
    private static final int UPDATE = 2;
    private SiteAdapter adapter;
    private View fab;
    private String lastSearchString;
    private MaterialProgressBar mProgressBar;
    private MyTextView noRecord;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class GetData extends xg0 {
        public GetData() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$doInBackground$0(AlphanumComparator alphanumComparator, WebsiteSettingsInfo websiteSettingsInfo, WebsiteSettingsInfo websiteSettingsInfo2) {
            return alphanumComparator.compare(websiteSettingsInfo.getDomain(), websiteSettingsInfo2.getDomain());
        }

        @Override // i.xg0
        public List<WebsiteSettingsInfo> doInBackground() {
            ArrayList arrayList = new ArrayList(d43.m4239(false).values());
            Collections.sort(arrayList, new z3(7, new AlphanumComparator()));
            return arrayList;
        }

        @Override // i.xg0
        public void onError(Throwable th) {
            WebsiteSettingsListActivity.this.mProgressBar.setVisibility(8);
            WebsiteSettingsListActivity.this.fab.setVisibility(0);
            d43.m4243(WebsiteSettingsListActivity.this.getApplicationContext(), th);
        }

        @Override // i.xg0
        public void onPostExecute(List<WebsiteSettingsInfo> list) {
            WebsiteSettingsListActivity.this.mProgressBar.setVisibility(8);
            WebsiteSettingsListActivity.this.fab.setVisibility(0);
            WebsiteSettingsListActivity.this.adapter.replace(list);
        }

        @Override // i.xg0
        public void onPreExecute() {
            WebsiteSettingsListActivity.this.mProgressBar.setVisibility(0);
            WebsiteSettingsListActivity.this.fab.setVisibility(8);
            WebsiteSettingsListActivity.this.adapter.clear(true);
            WebsiteSettingsListActivity.this.noRecord.setVisibility(8);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class SiteAdapter extends androidx.recyclerview.widget.m {
        private final List<WebsiteSettingsInfo> originalValues;
        private final List<WebsiteSettingsInfo> values;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class ViewHolder extends androidx.recyclerview.widget.y {
            public View action;
            public CheckBox domain;

            public ViewHolder(View view) {
                super(view);
                this.domain = (CheckBox) view.findViewById(R.id.name);
                View findViewById = view.findViewById(R.id.action);
                this.action = findViewById;
                final int i2 = 0;
                findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.m1

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ WebsiteSettingsListActivity.SiteAdapter.ViewHolder f154;

                    {
                        this.f154 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i3 = i2;
                        WebsiteSettingsListActivity.SiteAdapter.ViewHolder viewHolder = this.f154;
                        if (i3 != 0) {
                            viewHolder.lambda$new$2(view2);
                        } else {
                            viewHolder.lambda$new$1(view2);
                        }
                    }
                });
                final int i3 = 1;
                view.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.m1

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ WebsiteSettingsListActivity.SiteAdapter.ViewHolder f154;

                    {
                        this.f154 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i32 = i3;
                        WebsiteSettingsListActivity.SiteAdapter.ViewHolder viewHolder = this.f154;
                        if (i32 != 0) {
                            viewHolder.lambda$new$2(view2);
                        } else {
                            viewHolder.lambda$new$1(view2);
                        }
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ boolean lambda$new$0(WebsiteSettingsInfo websiteSettingsInfo, int i2, MenuItem menuItem) {
                if (menuItem.getItemId() == R.id.action_edit) {
                    WebsiteSettingsListActivity.this.startActivityForResult(new Intent(WebsiteSettingsListActivity.this, (Class<?>) WebSiteSettingsActivity.class).putExtra("extra_domain", websiteSettingsInfo.getDomain()).putExtra("ext_position", i2).putExtra("ext_selected", websiteSettingsInfo.isSelected()), 2);
                    return true;
                }
                if (menuItem.getItemId() != R.id.action_delete) {
                    return true;
                }
                WebsiteSettingsListActivity.this.deleteSettings(new ArrayList(Collections.singletonList(websiteSettingsInfo)), false);
                return true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$1(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    PopupMenu popupMenu = new PopupMenu(WebsiteSettingsListActivity.this, view);
                    WebsiteSettingsListActivity.this.getMenuInflater().inflate(R.menu.menu_edit_delete_row, popupMenu.getMenu());
                    popupMenu.setOnMenuItemClickListener(new j0(adapterPosition, this, (WebsiteSettingsInfo) SiteAdapter.this.values.get(adapterPosition)));
                    popupMenu.show();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$2(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    ((WebsiteSettingsInfo) SiteAdapter.this.values.get(adapterPosition)).setSelected(!r0.isSelected());
                    SiteAdapter.this.notifyItemChanged(adapterPosition);
                }
            }
        }

        public SiteAdapter(List<WebsiteSettingsInfo> list) {
            this.values = new ArrayList(list);
            this.originalValues = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ int lambda$add$0(AlphanumComparator alphanumComparator, WebsiteSettingsInfo websiteSettingsInfo, WebsiteSettingsInfo websiteSettingsInfo2) {
            return alphanumComparator.compare(websiteSettingsInfo.getDomain(), websiteSettingsInfo2.getDomain());
        }

        public void add(int i2, WebsiteSettingsInfo websiteSettingsInfo) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.originalValues.size()) {
                    i3 = -1;
                    break;
                } else if (this.originalValues.get(i3).getId() == websiteSettingsInfo.getId()) {
                    break;
                } else {
                    i3++;
                }
            }
            List<WebsiteSettingsInfo> list = this.originalValues;
            if (i3 != -1) {
                list.set(i3, websiteSettingsInfo);
            } else {
                list.add(websiteSettingsInfo);
                Collections.sort(this.originalValues, new z3(8, new AlphanumComparator()));
            }
            for (int i4 = 0; i4 < this.values.size(); i4++) {
                if (this.values.get(i4).getId() == websiteSettingsInfo.getId()) {
                    this.values.set(i4, websiteSettingsInfo);
                    notifyItemChanged(i4);
                    return;
                }
            }
            if (i2 < 0 || i2 >= this.values.size()) {
                this.values.add(websiteSettingsInfo);
                i2 = this.values.size() - 1;
            } else {
                this.values.add(i2, websiteSettingsInfo);
            }
            notifyItemInserted(i2);
        }

        public void clear(boolean z) {
            int size = this.values.size();
            this.originalValues.clear();
            this.values.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (z) {
                return;
            }
            MyAppCompatActivity.setVisibility(WebsiteSettingsListActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.values.size();
        }

        public int getItemOriginalCount() {
            return this.originalValues.size();
        }

        public List<WebsiteSettingsInfo> getSelectedItems() {
            ArrayList arrayList = new ArrayList(this.values.size());
            for (WebsiteSettingsInfo websiteSettingsInfo : this.values) {
                if (websiteSettingsInfo.isSelected()) {
                    arrayList.add(websiteSettingsInfo);
                }
            }
            return arrayList;
        }

        public List<WebsiteSettingsInfo> getValues() {
            return this.values;
        }

        public boolean isFiltered() {
            return this.originalValues.size() != this.values.size();
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(ViewHolder viewHolder, int i2) {
            WebsiteSettingsInfo websiteSettingsInfo = this.values.get(i2);
            viewHolder.domain.setText(websiteSettingsInfo.getDomain());
            viewHolder.domain.setChecked(websiteSettingsInfo.isSelected());
        }

        @Override // androidx.recyclerview.widget.m
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            return new ViewHolder(WebsiteSettingsListActivity.this.getLayoutInflater().inflate(R.layout.row_checkbox_action_list, viewGroup, false));
        }

        public void remove(int i2, WebsiteSettingsInfo websiteSettingsInfo) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.originalValues.size()) {
                    i3 = -1;
                    break;
                } else if (this.originalValues.get(i3).getId() == websiteSettingsInfo.getId()) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 != -1) {
                this.originalValues.remove(i3);
            }
            if (i2 >= 0 && i2 < this.values.size() && this.values.get(i2).getId() == websiteSettingsInfo.getId()) {
                this.values.remove(i2);
                notifyItemRemoved(i2);
                return;
            }
            for (int i4 = 0; i4 < this.values.size(); i4++) {
                if (this.values.get(i4).getId() == websiteSettingsInfo.getId()) {
                    this.values.remove(i4);
                    notifyItemRemoved(i4);
                    return;
                }
            }
        }

        public void replace(List<WebsiteSettingsInfo> list) {
            int size = this.values.size();
            this.originalValues.clear();
            this.values.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (list != null && list.size() > 0) {
                this.originalValues.addAll(list);
                this.values.addAll(list);
                notifyItemRangeInserted(0, list.size());
            }
            MyAppCompatActivity.setVisibility(WebsiteSettingsListActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
        }

        public void search(String str) {
            int size = this.values.size();
            this.values.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (TextUtils.isEmpty(str)) {
                this.values.addAll(this.originalValues);
            } else {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                ArrayList arrayList = new ArrayList(this.originalValues.size());
                for (WebsiteSettingsInfo websiteSettingsInfo : this.originalValues) {
                    if (websiteSettingsInfo.getDomain().toLowerCase(Locale.ROOT).contains(lowerCase)) {
                        arrayList.add(websiteSettingsInfo);
                    }
                }
                this.values.addAll(arrayList);
                arrayList.clear();
            }
            if (this.values.size() > 0) {
                notifyItemRangeInserted(0, this.values.size());
            }
            MyAppCompatActivity.setVisibility(WebsiteSettingsListActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
        }

        public void update(int i2, WebsiteSettingsInfo websiteSettingsInfo) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.originalValues.size()) {
                    i3 = -1;
                    break;
                } else if (this.originalValues.get(i3).getId() == websiteSettingsInfo.getId()) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 != -1) {
                this.originalValues.set(i3, websiteSettingsInfo);
            }
            if (i2 >= 0 && i2 < this.values.size() && this.values.get(i2).getId() == websiteSettingsInfo.getId()) {
                this.values.set(i2, websiteSettingsInfo);
                notifyItemChanged(i2);
                return;
            }
            for (int i4 = 0; i4 < this.values.size(); i4++) {
                if (this.values.get(i4).getId() == websiteSettingsInfo.getId()) {
                    this.values.set(i4, websiteSettingsInfo);
                    notifyItemChanged(i4);
                    return;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteSettings(Collection<WebsiteSettingsInfo> collection, boolean z) {
        if (collection.size() == 0 && this.adapter.getItemOriginalCount() == 0) {
            d43.m4315(this, getString(R.string.nothing_to_delete), 1);
        } else {
            new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(collection.size() == 0 ? R.string.q_delete_all_records : z ? R.string.q_delete_selected_records : R.string.q_delete_this_record).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new x12(12, this, collection)).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteSettings$4(final Collection collection, mi1 mi1Var, m30 m30Var) {
        new bb1(this) { // from class: acr.browser.lightning.activity.WebsiteSettingsListActivity.3
            @Override // i.xg0
            public Void doInBackground() {
                boolean z;
                if (collection.size() == 0) {
                    SQLiteDatabase writableDatabase = ((cz) ((om2) mz.m7342(WebsiteSettingsListActivity.this.getApplicationContext()).f9939).f10826).getWritableDatabase();
                    writableDatabase.delete("site_settings", null, null);
                    d43.m4239(true);
                    try {
                        writableDatabase.execSQL("delete from sqlite_sequence where name='site_settings'");
                        return null;
                    } catch (Exception unused) {
                    }
                } else {
                    HashSet hashSet = new HashSet(collection.size());
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        hashSet.add(Long.valueOf(((WebsiteSettingsInfo) it.next()).getId()));
                    }
                    om2 om2Var = (om2) mz.m7342(WebsiteSettingsListActivity.this.getApplicationContext()).f9939;
                    om2Var.getClass();
                    HashMap hashMap = new HashMap();
                    Iterator it2 = hashSet.iterator();
                    int i2 = 0;
                    while (it2.hasNext()) {
                        Long l = (Long) it2.next();
                        Set set = (Set) hashMap.get(Integer.valueOf(i2));
                        if (set != null) {
                            if (set.size() > 99) {
                                i2++;
                            } else {
                                set.add(l);
                            }
                        }
                        set = new HashSet();
                        hashMap.put(Integer.valueOf(i2), set);
                        set.add(l);
                    }
                    SQLiteDatabase writableDatabase2 = ((cz) om2Var.f10826).getWritableDatabase();
                    if (writableDatabase2.inTransaction()) {
                        z = false;
                    } else {
                        writableDatabase2.beginTransaction();
                        z = true;
                    }
                    try {
                        for (Set set2 : hashMap.values()) {
                            writableDatabase2.execSQL("delete from site_settings where " + d43.m4487(set2.size(), "_id"), set2.toArray(new Long[0]));
                        }
                        if (z) {
                            writableDatabase2.setTransactionSuccessful();
                            try {
                                writableDatabase2.endTransaction();
                            } catch (Throwable unused2) {
                            }
                        }
                        d43.m4239(true);
                    } catch (Throwable th) {
                        if (z) {
                            try {
                                writableDatabase2.endTransaction();
                            } catch (Throwable unused3) {
                            }
                        }
                        throw th;
                    }
                }
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r1) {
                new GetData().execute();
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$0(View view) {
        try {
            finish();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onCreate$1(mi1 mi1Var, CharSequence charSequence) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$2(mi1 mi1Var, m30 m30Var) {
        try {
            startActivityForResult(new Intent(this, (Class<?>) WebSiteSettingsActivity.class).putExtra("extra_domain", d43.m4508(mi1Var.f9660.getText().toString().trim())), 1);
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(View view) {
        new ei1(this).title(R.string.title_domain).canceledOnTouchOutside(false).inputType(16).input((CharSequence) getString(R.string.title_domain), (CharSequence) null, false, (hi1) new c53(16)).positiveText(R.string.settings).negativeText(R.string.action_cancel).onPositive(new le1(this, 25)).show();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        WebsiteSettingsInfo websiteSettingsInfo;
        SiteAdapter siteAdapter;
        int position;
        if (i2 == 1) {
            if (intent != null && (websiteSettingsInfo = (WebsiteSettingsInfo) intent.getParcelableExtra("extra_return_object")) != null) {
                WebsiteSettingsInfo m4679 = d43.m4679(websiteSettingsInfo.getDomain(), true);
                siteAdapter = this.adapter;
                if (m4679 != null) {
                    siteAdapter.add(0, websiteSettingsInfo);
                } else {
                    position = -1;
                    siteAdapter.remove(position, websiteSettingsInfo);
                }
            }
        } else if (i2 == 2 && intent != null && (websiteSettingsInfo = (WebsiteSettingsInfo) intent.getParcelableExtra("extra_return_object")) != null) {
            WebsiteSettingsInfo m46792 = d43.m4679(websiteSettingsInfo.getDomain(), true);
            siteAdapter = this.adapter;
            if (m46792 != null) {
                siteAdapter.update(websiteSettingsInfo.getPosition(), websiteSettingsInfo);
            } else {
                position = websiteSettingsInfo.getPosition();
                siteAdapter.remove(position, websiteSettingsInfo);
            }
        }
        super.onActivityResult(i2, i3, intent);
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_record_list);
        this.mProgressBar = (MaterialProgressBar) findViewById(R.id.progressWheel);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        ERecyclerView eRecyclerView = (ERecyclerView) findViewById(R.id.list);
        this.fab = findViewById(R.id.fab);
        MyTextView myTextView = (MyTextView) findViewById(R.id.noRecord);
        this.noRecord = myTextView;
        myTextView.setTextColor(d43.m4483(getApplicationContext()));
        this.adapter = new SiteAdapter(new ArrayList());
        eRecyclerView.setLayoutManager(new LinearLayoutManager());
        eRecyclerView.setItemAnimator(null);
        eRecyclerView.setAdapter(this.adapter);
        toolbar.setTitle(getString(R.string.site_settings_list));
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        final int i2 = 0;
        toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.ua3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ WebsiteSettingsListActivity f14538;

            {
                this.f14538 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                WebsiteSettingsListActivity websiteSettingsListActivity = this.f14538;
                if (i3 != 0) {
                    websiteSettingsListActivity.lambda$onCreate$3(view);
                } else {
                    websiteSettingsListActivity.lambda$onCreate$0(view);
                }
            }
        });
        final int i3 = 1;
        this.fab.setOnClickListener(new View.OnClickListener(this) { // from class: i.ua3

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ WebsiteSettingsListActivity f14538;

            {
                this.f14538 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                WebsiteSettingsListActivity websiteSettingsListActivity = this.f14538;
                if (i32 != 0) {
                    websiteSettingsListActivity.lambda$onCreate$3(view);
                } else {
                    websiteSettingsListActivity.lambda$onCreate$0(view);
                }
            }
        });
        new GetData().execute();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_site_settings_list, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, findItem, menu, R.id.action_delete), m7873.intValue());
        }
        final ESearchView eSearchView = (ESearchView) findItem.getActionView();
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
        if (editText != null) {
            editText.setHint(R.string.hint_search);
            if (m7873 == null) {
                editText.setHintTextColor(editText.getCurrentTextColor() & (-2130706433));
            }
        } else {
            eSearchView.setQueryHint(getString(R.string.search_hint));
        }
        eSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: acr.browser.lightning.activity.WebsiteSettingsListActivity.1
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String str) {
                if (!eSearchView.isProgrammaticCollapse() && !d43.m4681(str, WebsiteSettingsListActivity.this.lastSearchString)) {
                    WebsiteSettingsListActivity.this.lastSearchString = str;
                    WebsiteSettingsListActivity.this.adapter.search(WebsiteSettingsListActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String str) {
                if (!eSearchView.isProgrammaticCollapse() && !d43.m4681(str, WebsiteSettingsListActivity.this.lastSearchString)) {
                    WebsiteSettingsListActivity.this.lastSearchString = str;
                    WebsiteSettingsListActivity.this.adapter.search(WebsiteSettingsListActivity.this.lastSearchString);
                }
                return true;
            }
        });
        findItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: acr.browser.lightning.activity.WebsiteSettingsListActivity.2
            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem) {
                if (!eSearchView.isProgrammaticCollapse() && !TextUtils.isEmpty(WebsiteSettingsListActivity.this.lastSearchString)) {
                    WebsiteSettingsListActivity.this.lastSearchString = "";
                    WebsiteSettingsListActivity.this.adapter.search(WebsiteSettingsListActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem) {
                if (!eSearchView.isProgrammaticCollapse() && !TextUtils.isEmpty(WebsiteSettingsListActivity.this.lastSearchString)) {
                    WebsiteSettingsListActivity.this.lastSearchString = "";
                    WebsiteSettingsListActivity.this.adapter.search(WebsiteSettingsListActivity.this.lastSearchString);
                }
                return true;
            }
        });
        return true;
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_delete) {
            deleteSettings(this.adapter.getSelectedItems(), true);
        }
        return true;
    }
}
