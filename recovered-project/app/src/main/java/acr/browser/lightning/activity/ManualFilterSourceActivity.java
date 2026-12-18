package acr.browser.lightning.activity;

import acr.browser.lightning.activity.ManualFilterSourceActivity;
import acr.browser.lightning.utils.ManualAdBlockRefreshEvent;
import acr.browser.lightning.view.ESearchView;
import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.cardview.widget.CardView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.rengwuxian.materialedittext.EImageView;
import com.turbr00t.idm.R;
import i.bb1;
import i.bk0;
import i.d43;
import i.ei1;
import i.hb1;
import i.hi1;
import i.hu0;
import i.m30;
import i.mi1;
import i.mw;
import i.rz0;
import i.vs1;
import i.xg0;
import i.ym0;
import i.zg1;
import i.zj0;
import idm.internet.download.manager.adblocker.ManualFilterInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class ManualFilterSourceActivity extends MyAppCompatActivity {
    private FilterListAdapter adapter;
    private View fab;
    private String lastSearchString;
    private MaterialProgressBar mProgressBar;
    private TextView noRecord;
    private final AtomicBoolean parsingRequired = new AtomicBoolean(false);
    private Toolbar toolbar;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class FilterListAdapter extends androidx.recyclerview.widget.m {
        private final LinkedHashMap<Integer, ManualFilterInfo> mSelection = new LinkedHashMap<>();
        private final List<ManualFilterInfo> originalValues;
        private final List<ManualFilterInfo> values;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class ViewHolder extends androidx.recyclerview.widget.y {
            public EImageView delete;
            public EImageView edit;
            public TextView filter;
            public CardView row;

            public ViewHolder(View view) {
                super(view);
                this.row = (CardView) view.findViewById(R.id.row);
                this.filter = (TextView) view.findViewById(R.id.filter);
                this.edit = (EImageView) view.findViewById(R.id.action_edit);
                this.delete = (EImageView) view.findViewById(R.id.action_delete);
                final int i2 = 0;
                view.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.h0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ ManualFilterSourceActivity.FilterListAdapter.ViewHolder f80;

                    {
                        this.f80 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i3 = i2;
                        ManualFilterSourceActivity.FilterListAdapter.ViewHolder viewHolder = this.f80;
                        if (i3 == 0) {
                            viewHolder.lambda$new$0(view2);
                        } else if (i3 != 1) {
                            viewHolder.lambda$new$6(view2);
                        } else {
                            viewHolder.lambda$new$5(view2);
                        }
                    }
                });
                view.setOnLongClickListener(new i0(this, i2));
                final int i3 = 1;
                this.edit.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.h0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ ManualFilterSourceActivity.FilterListAdapter.ViewHolder f80;

                    {
                        this.f80 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i32 = i3;
                        ManualFilterSourceActivity.FilterListAdapter.ViewHolder viewHolder = this.f80;
                        if (i32 == 0) {
                            viewHolder.lambda$new$0(view2);
                        } else if (i32 != 1) {
                            viewHolder.lambda$new$6(view2);
                        } else {
                            viewHolder.lambda$new$5(view2);
                        }
                    }
                });
                final int i4 = 2;
                this.delete.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.h0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ ManualFilterSourceActivity.FilterListAdapter.ViewHolder f80;

                    {
                        this.f80 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i32 = i4;
                        ManualFilterSourceActivity.FilterListAdapter.ViewHolder viewHolder = this.f80;
                        if (i32 == 0) {
                            viewHolder.lambda$new$0(view2);
                        } else if (i32 != 1) {
                            viewHolder.lambda$new$6(view2);
                        } else {
                            viewHolder.lambda$new$5(view2);
                        }
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$0(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    ManualFilterInfo manualFilterInfo = (ManualFilterInfo) FilterListAdapter.this.values.get(adapterPosition);
                    if (FilterListAdapter.this.mSelection.size() > 0) {
                        boolean containsKey = FilterListAdapter.this.mSelection.containsKey(Integer.valueOf(manualFilterInfo.getId()));
                        FilterListAdapter filterListAdapter = FilterListAdapter.this;
                        if (containsKey) {
                            filterListAdapter.mSelection.remove(Integer.valueOf(manualFilterInfo.getId()));
                        } else {
                            filterListAdapter.mSelection.put(Integer.valueOf(manualFilterInfo.getId()), manualFilterInfo);
                        }
                        int size = FilterListAdapter.this.mSelection.size();
                        FilterListAdapter filterListAdapter2 = FilterListAdapter.this;
                        if (size > 0) {
                            filterListAdapter2.notifyItemChanged(adapterPosition);
                        } else {
                            filterListAdapter2.notifyDataSetChanged();
                        }
                        ManualFilterSourceActivity.this.toggleMultiSelect();
                    }
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ boolean lambda$new$1(View view) {
                if (FilterListAdapter.this.mSelection.size() > 0) {
                    return false;
                }
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    ManualFilterInfo manualFilterInfo = (ManualFilterInfo) FilterListAdapter.this.values.get(adapterPosition);
                    FilterListAdapter.this.mSelection.put(Integer.valueOf(manualFilterInfo.getId()), manualFilterInfo);
                    FilterListAdapter.this.notifyDataSetChanged();
                    ManualFilterSourceActivity.this.toggleMultiSelect();
                }
                return true;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static /* synthetic */ void lambda$new$2(mi1 mi1Var, CharSequence charSequence) {
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$4(final ManualFilterInfo manualFilterInfo, final int i2, final mi1 mi1Var, m30 m30Var) {
                new bb1(mi1Var) { // from class: acr.browser.lightning.activity.ManualFilterSourceActivity.FilterListAdapter.ViewHolder.1
                    private boolean reloadRecords;

                    @Override // i.xg0
                    public String doInBackground() {
                        boolean z;
                        SQLiteStatement sQLiteStatement;
                        ManualFilterSourceActivity manualFilterSourceActivity;
                        int i3;
                        zj0 m8972 = rz0.m8972(ManualFilterSourceActivity.this.getApplicationContext());
                        SQLiteStatement sQLiteStatement2 = null;
                        if (m8972 != null) {
                            String trim = d43.m4251(MyAppCompatActivity.getTrimmedText(mi1Var.f9660), "\n").trim();
                            int indexOf = trim.indexOf(10);
                            boolean z2 = false;
                            if (indexOf != -1) {
                                trim = trim.substring(0, indexOf);
                            }
                            boolean isEmpty = TextUtils.isEmpty(trim);
                            ViewHolder viewHolder = ViewHolder.this;
                            if (isEmpty) {
                                ManualFilterSourceActivity manualFilterSourceActivity2 = ManualFilterSourceActivity.this;
                                return manualFilterSourceActivity2.getString(R.string.please_enter_valid_x, manualFilterSourceActivity2.getString(R.string.filter).toLowerCase(ManualFilterSourceActivity.this.getResources().getConfiguration().locale));
                            }
                            if (ManualFilterSourceActivity.this.adapter.exists(manualFilterInfo.getId(), trim)) {
                                manualFilterSourceActivity = ManualFilterSourceActivity.this;
                                i3 = R.string.filter_exists;
                            } else if (d43.m4273(trim, manualFilterInfo.getFilter())) {
                                manualFilterSourceActivity = ManualFilterSourceActivity.this;
                                i3 = R.string.no_change_made;
                            } else {
                                int id = manualFilterInfo.getId();
                                SQLiteDatabase writableDatabase = m8972.getWritableDatabase();
                                StringBuilder sb = new StringBuilder();
                                ArrayList arrayList = new ArrayList(4);
                                bk0 m4999 = i.e.m4999(trim, sb, arrayList);
                                bk0 bk0Var = bk0.HOSTS;
                                if (m4999 == bk0Var) {
                                    try {
                                        if (writableDatabase.inTransaction()) {
                                            z = false;
                                        } else {
                                            writableDatabase.beginTransaction();
                                            z = true;
                                        }
                                        try {
                                            writableDatabase.execSQL("update manual_filters set type = ?, filter = ? where _id = ?", new Object[]{3, arrayList.get(0), Integer.valueOf(id)});
                                            if (arrayList.size() > 1) {
                                                sQLiteStatement = writableDatabase.compileStatement("INSERT INTO manual_filters(type, filter) VALUES (?, ?)");
                                                for (int i4 = 1; i4 < arrayList.size(); i4++) {
                                                    try {
                                                        String str = (String) arrayList.get(i4);
                                                        sQLiteStatement.clearBindings();
                                                        sQLiteStatement.bindLong(1, 3L);
                                                        sQLiteStatement.bindString(2, str);
                                                        sQLiteStatement.executeInsert();
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        sQLiteStatement2 = sQLiteStatement;
                                                        z2 = z;
                                                        zj0.m10371(sQLiteStatement2);
                                                        if (z2) {
                                                            writableDatabase.endTransaction();
                                                        }
                                                        throw th;
                                                    }
                                                }
                                            } else {
                                                sQLiteStatement = null;
                                            }
                                            if (z) {
                                                writableDatabase.setTransactionSuccessful();
                                            }
                                            zj0.m10371(sQLiteStatement);
                                            if (z) {
                                                writableDatabase.endTransaction();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                } else if (m4999 == bk0.NETWORK || m4999 == bk0.COSMETIC) {
                                    writableDatabase.execSQL("update manual_filters set type = ?, filter = ? where _id = ?", new Object[]{Integer.valueOf(m4999.f3310), trim, Integer.valueOf(id)});
                                } else {
                                    writableDatabase.execSQL("update manual_filters set filter = ? where _id = ?", new Object[]{trim, Integer.valueOf(id)});
                                }
                                if (i.e.m4999(trim, new StringBuilder(), null) == bk0Var) {
                                    this.reloadRecords = true;
                                } else {
                                    manualFilterInfo.setFilter(trim);
                                }
                            }
                            return manualFilterSourceActivity.getString(i3);
                        }
                        mw.m7326("Unable to open database");
                        return null;
                    }

                    @Override // i.bb1
                    public void onSuccess2(String str) {
                        if (!TextUtils.isEmpty(str)) {
                            mi1Var.f9660.setError(str);
                            return;
                        }
                        ManualFilterSourceActivity.this.parsingRequired.set(true);
                        ManualFilterSourceActivity manualFilterSourceActivity = ManualFilterSourceActivity.this;
                        d43.m4244(manualFilterSourceActivity, manualFilterSourceActivity.getString(R.string.success_action), 1);
                        boolean z = this.reloadRecords;
                        ViewHolder viewHolder = ViewHolder.this;
                        if (z) {
                            new InitData().execute();
                        } else {
                            ManualFilterSourceActivity.this.adapter.update(i2, manualFilterInfo);
                        }
                        mi1Var.dismiss();
                    }
                }.execute();
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$5(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    ManualFilterInfo manualFilterInfo = (ManualFilterInfo) FilterListAdapter.this.values.get(adapterPosition);
                    new ei1(ManualFilterSourceActivity.this).title(R.string.edit_filter).showKeyboard(false).autoDismiss(false).canceledOnTouchOutside(false).inputType(1).input((CharSequence) null, (CharSequence) manualFilterInfo.getFilter(), true, (hi1) new x(8)).lineCount(5).maxLineCount(8).positiveText(ManualFilterSourceActivity.this.getString(R.string.action_save)).negativeText(ManualFilterSourceActivity.this.getString(R.string.action_cancel)).onNegative(new x(9)).onPositive(new j0(adapterPosition, this, manualFilterInfo)).show();
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$6(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    FilterListAdapter filterListAdapter = FilterListAdapter.this;
                    ManualFilterSourceActivity.this.deleteRecords(Collections.singletonList((ManualFilterInfo) filterListAdapter.values.get(adapterPosition)), true);
                }
            }
        }

        public FilterListAdapter(List<ManualFilterInfo> list) {
            this.values = new ArrayList(list);
            this.originalValues = list;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean exists(int i2, String str) {
            String upperCase = str.toUpperCase(Locale.ROOT);
            for (ManualFilterInfo manualFilterInfo : this.originalValues) {
                if (manualFilterInfo.getId() != i2 && upperCase.equals(manualFilterInfo.getFilter().toUpperCase(Locale.ROOT))) {
                    return true;
                }
            }
            return false;
        }

        private boolean isSelected(ManualFilterInfo manualFilterInfo) {
            return this.mSelection.containsKey(Integer.valueOf(manualFilterInfo.getId()));
        }

        public void add(ManualFilterInfo manualFilterInfo) {
            this.originalValues.add(manualFilterInfo);
            this.values.add(manualFilterInfo);
            notifyItemInserted(this.values.size() - 1);
            MyAppCompatActivity.setVisibility(ManualFilterSourceActivity.this.noRecord, this.values.size() == 0 ? 0 : 8);
        }

        public void clear() {
            int size = this.values.size();
            this.values.clear();
            this.originalValues.clear();
            this.mSelection.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            MyAppCompatActivity.setVisibility(ManualFilterSourceActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
            ManualFilterSourceActivity.this.toggleMultiSelect();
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
                ManualFilterSourceActivity.this.toolbar.postDelayed(new ym0(this, 12), i2);
            } else {
                notifyDataSetChanged();
            }
            ManualFilterSourceActivity.this.toggleMultiSelect();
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

        public List<ManualFilterInfo> getOriginalValues() {
            return this.originalValues;
        }

        public Collection<ManualFilterInfo> getSelected() {
            return this.mSelection.values();
        }

        public int getSelectedCount() {
            return this.mSelection.size();
        }

        public Set<Integer> getUniqueManualFiltersCaseInsensitiveHashes() {
            HashSet hashSet = new HashSet(this.originalValues.size());
            Iterator<ManualFilterInfo> it = this.originalValues.iterator();
            while (it.hasNext()) {
                hashSet.add(Integer.valueOf(it.next().getFilter().toUpperCase(Locale.ROOT).hashCode()));
            }
            return hashSet;
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(ViewHolder viewHolder, int i2) {
            ManualFilterInfo manualFilterInfo = this.values.get(i2);
            viewHolder.filter.setText(manualFilterInfo.getFilter());
            if (isSelected(manualFilterInfo)) {
                CardView cardView = viewHolder.row;
                ManualFilterSourceActivity manualFilterSourceActivity = ManualFilterSourceActivity.this;
                cardView.setForeground(ContextCompat.getDrawable(manualFilterSourceActivity, manualFilterSourceActivity.isDarkTheme() ? R.color.selection_overlay_dark : R.color.selection_overlay_light));
            } else {
                r0 = ManualFilterSourceActivity.this.adapter.mSelection.size() == 0;
                viewHolder.row.setForeground(null);
            }
            viewHolder.edit.setClickable(r0);
            viewHolder.delete.setClickable(r0);
            viewHolder.edit.setFocusable(r0);
            viewHolder.delete.setFocusable(r0);
            viewHolder.edit.setEnabled(r0);
            viewHolder.delete.setEnabled(r0);
        }

        @Override // androidx.recyclerview.widget.m
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            return new ViewHolder(ManualFilterSourceActivity.this.getLayoutInflater().inflate(R.layout.row_manual_filter, viewGroup, false));
        }

        public void remove(int i2) {
            this.originalValues.remove(this.values.remove(i2));
            notifyItemRemoved(i2);
            MyAppCompatActivity.setVisibility(ManualFilterSourceActivity.this.noRecord, this.values.size() == 0 ? 0 : 8);
            clearSelection();
        }

        public void remove(Collection<ManualFilterInfo> collection) {
            if (collection == null || collection.size() == 0) {
                return;
            }
            Iterator<ManualFilterInfo> it = collection.iterator();
            while (it.hasNext()) {
                int indexOf = this.values.indexOf(it.next());
                if (indexOf != -1) {
                    this.originalValues.remove(this.values.remove(indexOf));
                    notifyItemRemoved(indexOf);
                }
            }
            MyAppCompatActivity.setVisibility(ManualFilterSourceActivity.this.noRecord, this.values.size() == 0 ? 0 : 8);
            if (clearSelection()) {
                return;
            }
            ManualFilterSourceActivity.this.toggleMultiSelect();
        }

        public void replace(List<ManualFilterInfo> list) {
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
            search(ManualFilterSourceActivity.this.lastSearchString);
        }

        public void search(String str) {
            int size = this.values.size();
            this.values.clear();
            this.mSelection.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (TextUtils.isEmpty(str)) {
                this.values.addAll(this.originalValues);
            } else {
                String lowerCase = str.toLowerCase(Locale.ROOT);
                ArrayList arrayList = new ArrayList(this.originalValues.size());
                for (ManualFilterInfo manualFilterInfo : this.originalValues) {
                    if (manualFilterInfo.getFilter() != null && manualFilterInfo.getFilter().toLowerCase(Locale.ROOT).contains(lowerCase)) {
                        arrayList.add(manualFilterInfo);
                    }
                }
                this.values.addAll(arrayList);
                arrayList.clear();
            }
            if (this.values.size() > 0) {
                notifyItemRangeInserted(0, this.values.size());
            }
            MyAppCompatActivity.setVisibility(ManualFilterSourceActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
            ManualFilterSourceActivity.this.toggleMultiSelect();
        }

        public void update(int i2, ManualFilterInfo manualFilterInfo) {
            ManualFilterInfo manualFilterInfo2 = this.values.get(i2);
            if (manualFilterInfo2 != manualFilterInfo) {
                this.values.set(i2, manualFilterInfo);
                int indexOf = this.originalValues.indexOf(manualFilterInfo2);
                if (indexOf != -1) {
                    this.originalValues.set(indexOf, manualFilterInfo);
                }
            }
            notifyItemChanged(i2);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class InitData extends xg0 {
        private Throwable error;

        public InitData() {
        }

        @Override // i.xg0
        public List<ManualFilterInfo> doInBackground() {
            ArrayList m10382;
            try {
                zj0 m8972 = rz0.m8972(ManualFilterSourceActivity.this.getApplicationContext());
                if (m8972 == null) {
                    this.error = new Exception("Unable to open database");
                    m10382 = new ArrayList(0);
                } else {
                    m10382 = m8972.m10382();
                }
                return m10382;
            } catch (Throwable th) {
                this.error = th;
                return new ArrayList(0);
            }
        }

        @Override // i.xg0
        public void onPostExecute(List<ManualFilterInfo> list) {
            MyAppCompatActivity.setVisibility(ManualFilterSourceActivity.this.mProgressBar, 8);
            MyAppCompatActivity.setVisibility(ManualFilterSourceActivity.this.fab, 0);
            Throwable th = this.error;
            if (th != null) {
                d43.m4315(ManualFilterSourceActivity.this, th.getMessage(), 1);
            }
            ManualFilterSourceActivity.this.adapter.replace(list);
        }

        @Override // i.xg0
        public void onPreExecute() {
            MyAppCompatActivity.setVisibility(ManualFilterSourceActivity.this.mProgressBar, 0);
            MyAppCompatActivity.setVisibility(ManualFilterSourceActivity.this.noRecord, 8);
            MyAppCompatActivity.setVisibility(ManualFilterSourceActivity.this.fab, 8);
        }
    }

    private void deleteAllRecords() {
        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.q_delete_all_records).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new zg1(this, 2)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deleteRecords(Collection<ManualFilterInfo> collection, boolean z) {
        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(z ? R.string.q_delete_this_record : R.string.q_delete_selected_records).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new hu0(19, this, collection)).show();
    }

    private void editRecords() {
        int i2 = 1;
        try {
            StringBuilder sb = new StringBuilder();
            Iterator<ManualFilterInfo> it = this.adapter.getOriginalValues().iterator();
            while (it.hasNext()) {
                sb.append(it.next().getFilter());
                sb.append("\n");
            }
            new ei1(this).title(R.string.edit_filters).showKeyboard(false).autoDismiss(false).canceledOnTouchOutside(false).inputType(1).input((CharSequence) getString(R.string.one_per_line), (CharSequence) sb, true, (hi1) new hb1(21)).inputMatchParent(true).positiveText(getString(R.string.action_save)).negativeText(getString(R.string.action_cancel)).onNegative(new hb1(22)).onPositive(new zg1(this, i2)).show();
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteAllRecords$8(final mi1 mi1Var, m30 m30Var) {
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.ManualFilterSourceActivity.5
            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(ManualFilterSourceActivity.this.getApplicationContext());
                if (m8972 != null) {
                    SQLiteDatabase writableDatabase = m8972.getWritableDatabase();
                    writableDatabase.delete("manual_filters", null, null);
                    try {
                        writableDatabase.execSQL("delete from sqlite_sequence where name='manual_filters'");
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                } else {
                    mw.m7326("Unable to open database");
                }
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                ManualFilterSourceActivity.this.parsingRequired.set(true);
                ManualFilterSourceActivity manualFilterSourceActivity = ManualFilterSourceActivity.this;
                d43.m4244(manualFilterSourceActivity, manualFilterSourceActivity.getString(R.string.success_action), 1);
                mi1Var.dismiss();
                ManualFilterSourceActivity.this.adapter.clear();
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteRecords$9(final Collection collection, final mi1 mi1Var, m30 m30Var) {
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.ManualFilterSourceActivity.6
            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(ManualFilterSourceActivity.this.getApplicationContext());
                if (m8972 != null) {
                    m8972.m10377(collection);
                } else {
                    mw.m7326("Unable to open database");
                }
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                ManualFilterSourceActivity.this.parsingRequired.set(true);
                ManualFilterSourceActivity manualFilterSourceActivity = ManualFilterSourceActivity.this;
                d43.m4244(manualFilterSourceActivity, manualFilterSourceActivity.getString(R.string.success_action), 1);
                mi1Var.dismiss();
                ManualFilterSourceActivity.this.adapter.remove(collection);
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$editRecords$5(mi1 mi1Var, CharSequence charSequence) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$editRecords$7(final mi1 mi1Var, m30 m30Var) {
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.ManualFilterSourceActivity.4
            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(ManualFilterSourceActivity.this.getApplicationContext());
                if (m8972 != null) {
                    String[] split = MyAppCompatActivity.getTrimmedText(mi1Var.f9660).split("\r?\n");
                    LinkedHashSet linkedHashSet = new LinkedHashSet(split.length);
                    for (String str : split) {
                        String trim = str.trim();
                        if (!TextUtils.isEmpty(trim)) {
                            linkedHashSet.add(trim);
                        }
                    }
                    m8972.m10386(linkedHashSet, true);
                    linkedHashSet.clear();
                } else {
                    mw.m7326("Unable to open database");
                }
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                ManualFilterSourceActivity.this.parsingRequired.set(true);
                ManualFilterSourceActivity manualFilterSourceActivity = ManualFilterSourceActivity.this;
                d43.m4244(manualFilterSourceActivity, manualFilterSourceActivity.getString(R.string.success_action), 1);
                new InitData().execute();
                mi1Var.dismiss();
            }
        }.execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(View view) {
        showManualFilterSourceAddCombinedInfo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showManualFilterSourceAddCombinedInfo$2(mi1 mi1Var, CharSequence charSequence) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showManualFilterSourceAddCombinedInfo$4(final mi1 mi1Var, m30 m30Var) {
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.ManualFilterSourceActivity.1
            private boolean filtersAdded = false;

            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(ManualFilterSourceActivity.this.getApplicationContext());
                if (m8972 != null) {
                    String trimmedText = MyAppCompatActivity.getTrimmedText(mi1Var.f9660);
                    if (!TextUtils.isEmpty(trimmedText)) {
                        String[] split = trimmedText.split("\r?\n");
                        LinkedHashSet linkedHashSet = new LinkedHashSet(split.length);
                        Set<Integer> uniqueManualFiltersCaseInsensitiveHashes = ManualFilterSourceActivity.this.adapter.getUniqueManualFiltersCaseInsensitiveHashes();
                        for (String str : split) {
                            String trim = str.trim();
                            if (!TextUtils.isEmpty(trim) && !uniqueManualFiltersCaseInsensitiveHashes.contains(Integer.valueOf(trim.toUpperCase(Locale.ROOT).hashCode()))) {
                                linkedHashSet.add(trim);
                            }
                        }
                        uniqueManualFiltersCaseInsensitiveHashes.clear();
                        m8972.m10386(linkedHashSet, false);
                        this.filtersAdded = linkedHashSet.size() > 0;
                        linkedHashSet.clear();
                    }
                } else {
                    mw.m7326("Unable to open database");
                }
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                if (this.filtersAdded) {
                    ManualFilterSourceActivity.this.parsingRequired.set(true);
                    ManualFilterSourceActivity manualFilterSourceActivity = ManualFilterSourceActivity.this;
                    d43.m4244(manualFilterSourceActivity, manualFilterSourceActivity.getString(R.string.success_action), 1);
                    new InitData().execute();
                }
                mi1Var.dismiss();
            }
        }.execute();
    }

    private void showManualFilterSourceAddCombinedInfo() {
        try {
            new ei1(this).title(R.string.add_filters).showKeyboard(false).autoDismiss(false).canceledOnTouchOutside(false).inputType(1).input((CharSequence) getString(R.string.one_per_line), (CharSequence) null, true, (hi1) new hb1(19)).inputMatchParent(true).positiveText(getString(R.string.action_save)).negativeText(getString(R.string.action_cancel)).onNegative(new hb1(20)).onPositive(new zg1(this, 0)).show();
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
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
        this.toolbar.setTitle(selectedCount > 0 ? getString(R.string.x_selected, Integer.valueOf(selectedCount)) : getString(R.string.manual_filters));
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, android.app.Activity
    public void finish() {
        if (this.adapter != null) {
            setResult(-1, new Intent().putExtra("extra_count", this.adapter.getItemOriginalCount()));
        }
        super.finish();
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
        this.toolbar.setTitle(getString(R.string.manual_filters));
        try {
            setSupportActionBar(this.toolbar);
        } catch (Exception unused) {
        }
        this.adapter = new FilterListAdapter(new ArrayList());
        this.toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        final int i2 = 0;
        this.toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.yg1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ManualFilterSourceActivity f16751;

            {
                this.f16751 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                ManualFilterSourceActivity manualFilterSourceActivity = this.f16751;
                if (i3 != 0) {
                    manualFilterSourceActivity.lambda$onCreate$1(view);
                } else {
                    manualFilterSourceActivity.lambda$onCreate$0(view);
                }
            }
        });
        recyclerView.setLayoutManager(new LinearLayoutManager());
        recyclerView.setItemAnimator(null);
        recyclerView.setAdapter(this.adapter);
        final int i3 = 1;
        this.fab.setOnClickListener(new View.OnClickListener(this) { // from class: i.yg1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ManualFilterSourceActivity f16751;

            {
                this.f16751 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                ManualFilterSourceActivity manualFilterSourceActivity = this.f16751;
                if (i32 != 0) {
                    manualFilterSourceActivity.lambda$onCreate$1(view);
                } else {
                    manualFilterSourceActivity.lambda$onCreate$0(view);
                }
            }
        });
        new InitData().execute();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_manual_filters, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, vs1.m9741(m7873, findItem, menu, R.id.action_edit), menu, R.id.action_delete), m7873.intValue());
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
        eSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: acr.browser.lightning.activity.ManualFilterSourceActivity.2
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String str) {
                if (!eSearchView.isProgrammaticCollapse() && !d43.m4681(str, ManualFilterSourceActivity.this.lastSearchString)) {
                    ManualFilterSourceActivity.this.lastSearchString = str;
                    ManualFilterSourceActivity.this.adapter.search(ManualFilterSourceActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String str) {
                if (!eSearchView.isProgrammaticCollapse() && !d43.m4681(str, ManualFilterSourceActivity.this.lastSearchString)) {
                    ManualFilterSourceActivity.this.lastSearchString = str;
                    ManualFilterSourceActivity.this.adapter.search(ManualFilterSourceActivity.this.lastSearchString);
                }
                return true;
            }
        });
        findItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: acr.browser.lightning.activity.ManualFilterSourceActivity.3
            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem) {
                if (!eSearchView.isProgrammaticCollapse() && !TextUtils.isEmpty(ManualFilterSourceActivity.this.lastSearchString)) {
                    ManualFilterSourceActivity.this.lastSearchString = "";
                    ManualFilterSourceActivity.this.adapter.search(ManualFilterSourceActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem) {
                if (!eSearchView.isProgrammaticCollapse() && !TextUtils.isEmpty(ManualFilterSourceActivity.this.lastSearchString)) {
                    ManualFilterSourceActivity.this.lastSearchString = "";
                    ManualFilterSourceActivity.this.adapter.search(ManualFilterSourceActivity.this.lastSearchString);
                }
                return true;
            }
        });
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        FilterListAdapter filterListAdapter = this.adapter;
        if (filterListAdapter != null) {
            filterListAdapter.destroy();
        }
        if (this.parsingRequired.get()) {
            rz0.m9086(getApplicationContext(), new ManualAdBlockRefreshEvent());
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == R.id.action_edit) {
            editRecords();
        } else if (menuItem.getItemId() == R.id.action_delete) {
            if (this.adapter.getItemOriginalCount() <= 0) {
                d43.m4315(this, getString(R.string.nothing_to_delete), 1);
            } else if (this.adapter.getSelectedCount() > 0) {
                deleteRecords(this.adapter.getSelected(), false);
            } else {
                deleteAllRecords();
            }
        }
        return true;
    }

    @Override // i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        if (this.parsingRequired.getAndSet(false)) {
            rz0.m9086(getApplicationContext(), new ManualAdBlockRefreshEvent());
        }
    }
}
