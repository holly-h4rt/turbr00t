package acr.browser.lightning.activity;

import acr.browser.lightning.activity.ObjectCrudActivity;
import acr.browser.lightning.utils.Utils;
import acr.browser.lightning.view.ESearchView;
import android.content.Context;
import android.database.Cursor;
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
import com.aspsine.multithreaddownload.core.AlphanumComparator;
import com.aspsine.multithreaddownload.core.ObjectCrudInfo;
import com.dropbox.core.oauth.DbxOAuthError;
import com.rengwuxian.materialedittext.ERecyclerView;
import com.turbr00t.idm.R;
import i.bb1;
import i.br1;
import i.c01;
import i.d43;
import i.ei1;
import i.hu0;
import i.i9;
import i.lx0;
import i.m30;
import i.mi1;
import i.mz;
import i.rz0;
import i.s3;
import i.vs1;
import i.xg0;
import i.yw0;
import i.z3;
import idm.internet.download.manager.MyTextView;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class ObjectCrudActivity<T extends ObjectCrudInfo> extends MyAppCompatActivity {
    private ObjectCrudActivity<T>.Adapter adapter;
    private View fab;
    private String lastSearchString;
    private int lastSortId = -1;
    private MaterialProgressBar mProgressBar;
    private MyTextView noRecord;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.ObjectCrudActivity$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 implements SearchView.OnQueryTextListener {
        final /* synthetic */ ESearchView val$searchView;

        public AnonymousClass1(ESearchView eSearchView) {
            r2 = eSearchView;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            if (!r2.isProgrammaticCollapse() && !d43.m4681(str, ObjectCrudActivity.this.lastSearchString)) {
                ObjectCrudActivity.this.lastSearchString = str;
                ObjectCrudActivity.this.adapter.search(ObjectCrudActivity.this.lastSearchString);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            if (!r2.isProgrammaticCollapse() && !d43.m4681(str, ObjectCrudActivity.this.lastSearchString)) {
                ObjectCrudActivity.this.lastSearchString = str;
                ObjectCrudActivity.this.adapter.search(ObjectCrudActivity.this.lastSearchString);
            }
            return true;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.ObjectCrudActivity$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements MenuItem.OnActionExpandListener {
        final /* synthetic */ ESearchView val$searchView;

        public AnonymousClass2(ESearchView eSearchView) {
            r2 = eSearchView;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(ObjectCrudActivity.this.lastSearchString)) {
                ObjectCrudActivity.this.lastSearchString = "";
                ObjectCrudActivity.this.adapter.search(ObjectCrudActivity.this.lastSearchString);
            }
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(ObjectCrudActivity.this.lastSearchString)) {
                ObjectCrudActivity.this.lastSearchString = "";
                ObjectCrudActivity.this.adapter.search(ObjectCrudActivity.this.lastSearchString);
            }
            return true;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.ObjectCrudActivity$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 extends bb1 {
        public AnonymousClass3(c01 c01Var) {
            super(c01Var);
        }

        @Override // i.xg0
        public Void doInBackground() {
            BufferedReader bufferedReader;
            BufferedReader bufferedReader2 = null;
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(ObjectCrudActivity.this.getAssets().open(ObjectCrudActivity.this.getResetAssetFile())));
            } catch (Throwable th) {
                th = th;
            }
            try {
                ArrayList arrayList = new ArrayList();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        d43.m4387(bufferedReader);
                        ObjectCrudActivity.this.saveRecords(arrayList, false);
                        d43.m4387(bufferedReader);
                        return null;
                    }
                    ObjectCrudInfo importRecordFromData = ObjectCrudActivity.this.getImportRecordFromData(readLine);
                    if (importRecordFromData != null) {
                        arrayList.add(importRecordFromData);
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                d43.m4387(bufferedReader2);
                throw th;
            }
        }

        @Override // i.bb1
        public void onSuccess2(Void r2) {
            ObjectCrudActivity.this.refreshData();
            d43.m4244(ObjectCrudActivity.this.getApplicationContext(), ObjectCrudActivity.this.getString(R.string.reset_complete), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.ObjectCrudActivity$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 extends bb1 {
        final /* synthetic */ String val$path;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(c01 c01Var, String str) {
            super(c01Var);
            r3 = str;
        }

        @Override // i.xg0
        public Void doInBackground() {
            ObjectCrudActivity objectCrudActivity = ObjectCrudActivity.this;
            objectCrudActivity.saveRecords(objectCrudActivity.readImportRecords(new lx0(r3)), true);
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r2) {
            ObjectCrudActivity.this.refreshData();
            d43.m4244(ObjectCrudActivity.this.getApplicationContext(), ObjectCrudActivity.this.getString(R.string.import_complete), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.ObjectCrudActivity$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 extends bb1 {
        final /* synthetic */ String val$path;
        final /* synthetic */ List val$values;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(c01 c01Var, String str, List list) {
            super(c01Var);
            r3 = str;
            r4 = list;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // i.xg0
        public Void doInBackground() {
            FileOutputStream m7025;
            lx0 lx0Var = new lx0(ObjectCrudActivity.this.getExportNamePrefix() + d43.f4175.format(new Date()) + "." + ObjectCrudActivity.this.getExportFileExtension(), new lx0(r3));
            FileOutputStream fileOutputStream = null;
            try {
                m7025 = lx0Var.m7025(null);
            } catch (Throwable th) {
                th = th;
            }
            try {
                Iterator it = r4.iterator();
                while (it.hasNext()) {
                    m7025.write(ObjectCrudActivity.this.getExportDataForRecord((ObjectCrudInfo) it.next()).getBytes());
                    m7025.write("\n".getBytes());
                }
                m7025.flush();
                d43.m4387(m7025);
                return null;
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = m7025;
                d43.m4387(fileOutputStream);
                d43.m4408(lx0Var);
                throw th;
            }
        }

        @Override // i.bb1
        public void onSuccess2(Void r2) {
            d43.m4244(ObjectCrudActivity.this.getApplicationContext(), ObjectCrudActivity.this.getString(R.string.export_complete), 1);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.ObjectCrudActivity$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 extends bb1 {
        final /* synthetic */ boolean val$allRecords;
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ Collection val$records;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(c01 c01Var, boolean z, Collection collection, mi1 mi1Var) {
            super(c01Var);
            r3 = z;
            r4 = collection;
            r5 = mi1Var;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // i.xg0
        public Integer doInBackground() {
            int size;
            if (r3) {
                ObjectCrudActivity.this.getCrudProvider().mo6415(ObjectCrudActivity.this.getDatabaseTableName());
                ObjectCrudActivity.this.onRecordDeleted(null, true);
                size = ObjectCrudActivity.this.adapter.getItemOriginalCount();
            } else {
                HashSet hashSet = new HashSet(r4.size());
                Iterator it = r4.iterator();
                while (it.hasNext()) {
                    hashSet.add(Long.valueOf(((ObjectCrudInfo) it.next()).getId()));
                }
                ObjectCrudActivity.this.getCrudProvider().mo6414(ObjectCrudActivity.this.getDatabaseTableName(), hashSet);
                Iterator it2 = r4.iterator();
                while (it2.hasNext()) {
                    ObjectCrudActivity.this.onRecordDeleted((ObjectCrudInfo) it2.next(), false);
                }
                size = hashSet.size();
            }
            return Integer.valueOf(size);
        }

        @Override // i.bb1
        public void onSuccess2(Integer num) {
            r5.dismiss();
            ObjectCrudActivity.this.refreshData();
            if (num == null || num.intValue() <= 0) {
                d43.m4244(ObjectCrudActivity.this.getApplicationContext(), ObjectCrudActivity.this.getString(R.string.success_action), 1);
            } else {
                d43.m4244(ObjectCrudActivity.this.getApplicationContext(), ObjectCrudActivity.this.getString(R.string.x_records_deleted, num), 1);
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class Adapter extends androidx.recyclerview.widget.m {
        private final List<T> originalValues;
        private final List<T> values;

        public Adapter(List<T> list) {
            this.values = new ArrayList(list);
            this.originalValues = list;
        }

        public static /* synthetic */ int lambda$add$0(AlphanumComparator alphanumComparator, ObjectCrudInfo objectCrudInfo, ObjectCrudInfo objectCrudInfo2) {
            return alphanumComparator.compare(objectCrudInfo.getNameForComparison(), objectCrudInfo2.getNameForComparison());
        }

        public void add(T t) {
            int i2 = 0;
            while (true) {
                if (i2 >= this.originalValues.size()) {
                    i2 = -1;
                    break;
                } else if (this.originalValues.get(i2).getId() == t.getId()) {
                    break;
                } else {
                    i2++;
                }
            }
            List<T> list = this.originalValues;
            if (i2 != -1) {
                list.set(i2, t);
            } else {
                list.add(0, t);
                Collections.sort(this.originalValues, new z3(4, new AlphanumComparator()));
            }
            int i3 = 0;
            while (true) {
                int size = this.values.size();
                List<T> list2 = this.values;
                if (i3 >= size) {
                    list2.add(0, t);
                    notifyItemInserted(0);
                    MyAppCompatActivity.setVisibility(ObjectCrudActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
                    return;
                } else {
                    if (list2.get(i3).getId() == t.getId()) {
                        this.values.set(i3, t);
                        notifyItemChanged(i3);
                        return;
                    }
                    i3++;
                }
            }
        }

        public void addOrUpdate(int i2, T t) {
            if (i2 < 0 || !update(i2, t)) {
                add(t);
            }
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
            MyAppCompatActivity.setVisibility(ObjectCrudActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
        }

        public T getItemAtPosition(int i2) {
            if (i2 < 0 || i2 >= this.values.size()) {
                return null;
            }
            return this.values.get(i2);
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.values.size();
        }

        public int getItemOriginalCount() {
            return this.originalValues.size();
        }

        public List<T> getOriginalValues() {
            return this.originalValues;
        }

        public List<T> getSelectedItems() {
            ArrayList arrayList = new ArrayList(this.values.size());
            for (T t : this.values) {
                if (t.isSelected()) {
                    arrayList.add(t);
                }
            }
            return arrayList;
        }

        public List<T> getValues() {
            return this.values;
        }

        public boolean isFiltered() {
            return this.originalValues.size() != this.values.size();
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(ObjectCrudActivity<T>.ViewHolder viewHolder, int i2) {
            ObjectCrudActivity.this.onBindViewHolder(viewHolder, i2, this.values.get(i2));
        }

        @Override // androidx.recyclerview.widget.m
        public ObjectCrudActivity<T>.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            return ObjectCrudActivity.this.onCreateViewHolder(viewGroup, i2);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void remove(int i2, T t) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.originalValues.size()) {
                    i3 = -1;
                    break;
                } else if (this.originalValues.get(i3).getId() == t.getId()) {
                    break;
                } else {
                    i3++;
                }
            }
            if (i3 != -1) {
                this.originalValues.remove(i3);
            }
            if (i2 < 0 || i2 >= this.values.size() || this.values.get(i2).getId() != t.getId()) {
                i2 = 0;
                while (i2 < this.values.size()) {
                    if (this.values.get(i2).getId() != t.getId()) {
                        i2++;
                    }
                }
                MyAppCompatActivity.setVisibility(ObjectCrudActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
            }
            this.values.remove(i2);
            notifyItemRemoved(i2);
            MyAppCompatActivity.setVisibility(ObjectCrudActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
        }

        public void replace(List<T> list) {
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
            MyAppCompatActivity.setVisibility(ObjectCrudActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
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
                Pattern searchPattern = Utils.searchPattern(str);
                ArrayList arrayList = new ArrayList(this.originalValues.size());
                for (T t : this.originalValues) {
                    if (t.isMatch(searchPattern)) {
                        arrayList.add(t);
                    }
                }
                this.values.addAll(arrayList);
                arrayList.clear();
            }
            if (this.values.size() > 0) {
                notifyItemRangeInserted(0, this.values.size());
            }
            MyAppCompatActivity.setVisibility(ObjectCrudActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
        }

        public boolean update(int i2, T t) {
            int i3 = 0;
            while (true) {
                if (i3 >= this.originalValues.size()) {
                    i3 = -1;
                    break;
                }
                if (this.originalValues.get(i3).getId() == t.getId()) {
                    break;
                }
                i3++;
            }
            if (i3 != -1) {
                this.originalValues.set(i3, t);
            }
            if (i2 < 0 || i2 >= this.values.size() || this.values.get(i2).getId() != t.getId()) {
                i2 = 0;
                while (i2 < this.values.size()) {
                    if (this.values.get(i2).getId() != t.getId()) {
                        i2++;
                    }
                }
                return false;
            }
            this.values.set(i2, t);
            notifyItemChanged(i2);
            return true;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class GetData extends xg0 {
        public GetData() {
        }

        @Override // i.xg0
        public List<T> doInBackground() {
            return ObjectCrudActivity.this.getAllRecordsFromDatabase();
        }

        @Override // i.xg0
        public void onError(Throwable th) {
            ObjectCrudActivity.this.mProgressBar.setVisibility(8);
            ObjectCrudActivity.this.fab.setVisibility(0);
            d43.m4243(ObjectCrudActivity.this.getApplicationContext(), th);
        }

        @Override // i.xg0
        public void onPostExecute(List<T> list) {
            ObjectCrudActivity.this.mProgressBar.setVisibility(8);
            ObjectCrudActivity.this.fab.setVisibility(0);
            ObjectCrudActivity.this.adapter.replace(list);
        }

        @Override // i.xg0
        public void onPreExecute() {
            ObjectCrudActivity.this.mProgressBar.setVisibility(0);
            ObjectCrudActivity.this.fab.setVisibility(8);
            ObjectCrudActivity.this.adapter.clear(true);
            ObjectCrudActivity.this.noRecord.setVisibility(8);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class ViewHolder extends androidx.recyclerview.widget.y {
        public View action;
        public CheckBox name;

        public ViewHolder(View view) {
            super(view);
            this.name = (CheckBox) view.findViewById(R.id.name);
            View findViewById = view.findViewById(R.id.action);
            this.action = findViewById;
            final int i2 = 0;
            findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: i.dr1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ ObjectCrudActivity.ViewHolder f4574;

                {
                    this.f4574 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i3 = i2;
                    ObjectCrudActivity.ViewHolder viewHolder = this.f4574;
                    if (i3 != 0) {
                        viewHolder.lambda$new$2(view2);
                    } else {
                        viewHolder.lambda$new$1(view2);
                    }
                }
            });
            final int i3 = 1;
            view.setOnClickListener(new View.OnClickListener(this) { // from class: i.dr1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ ObjectCrudActivity.ViewHolder f4574;

                {
                    this.f4574 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    int i32 = i3;
                    ObjectCrudActivity.ViewHolder viewHolder = this.f4574;
                    if (i32 != 0) {
                        viewHolder.lambda$new$2(view2);
                    } else {
                        viewHolder.lambda$new$1(view2);
                    }
                }
            });
        }

        public /* synthetic */ boolean lambda$new$0(int i2, ObjectCrudInfo objectCrudInfo, MenuItem menuItem) {
            if (!ObjectCrudActivity.this.handleRowMenuItemClick(i2, menuItem, objectCrudInfo)) {
                try {
                    if (menuItem.getItemId() == R.id.action_edit) {
                        ObjectCrudActivity.this.onEditRecordAction(i2, objectCrudInfo);
                    } else if (menuItem.getItemId() == R.id.action_delete) {
                        ObjectCrudActivity.this.deleteRecords(new ArrayList(Collections.singletonList(objectCrudInfo)), false, false);
                    } else if (menuItem.getItemId() == R.id.action_export) {
                        ObjectCrudActivity.this.exportData(Collections.singletonList(objectCrudInfo));
                    }
                } catch (Throwable th) {
                    d43.m4243(ObjectCrudActivity.this, th);
                }
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public /* synthetic */ void lambda$new$1(View view) {
            int adapterPosition = getAdapterPosition();
            if (adapterPosition != -1) {
                ObjectCrudInfo objectCrudInfo = (ObjectCrudInfo) ObjectCrudActivity.this.adapter.values.get(adapterPosition);
                PopupMenu popupMenu = new PopupMenu(ObjectCrudActivity.this, view);
                ObjectCrudActivity.this.getMenuInflater().inflate(ObjectCrudActivity.this.getRowMenuXml(objectCrudInfo), popupMenu.getMenu());
                MenuItem findItem = popupMenu.getMenu().findItem(R.id.title);
                if (findItem != null) {
                    CharSequence rowMenuTitle = ObjectCrudActivity.this.getRowMenuTitle(objectCrudInfo);
                    if (TextUtils.isEmpty(rowMenuTitle)) {
                        findItem.setVisible(false);
                    } else {
                        findItem.setTitle(rowMenuTitle);
                        findItem.setEnabled(false);
                    }
                }
                popupMenu.setOnMenuItemClickListener(new i9(this, adapterPosition, objectCrudInfo, 6));
                popupMenu.show();
            }
        }

        public /* synthetic */ void lambda$new$2(View view) {
            int adapterPosition = getAdapterPosition();
            if (adapterPosition != -1) {
                ((ObjectCrudInfo) ObjectCrudActivity.this.adapter.values.get(adapterPosition)).setSelected(!r0.isSelected());
                ObjectCrudActivity.this.adapter.notifyItemChanged(adapterPosition);
            }
        }
    }

    public void deleteRecords(Collection<T> collection, boolean z, boolean z2) {
        if (collection.isEmpty()) {
            d43.m4315(this, getString(R.string.nothing_to_delete), 1);
        } else {
            new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(z2 ? R.string.q_delete_all_records : z ? R.string.q_delete_selected_records : R.string.q_delete_this_record).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new s3(this, z2, collection)).show();
        }
    }

    public void exportData(List<T> list) {
        if (d43.m4746(list)) {
            d43.m4315(getApplicationContext(), getString(R.string.nothing_to_export), 1);
        } else {
            rz0.m9028(this, new hu0(23, this, list), true, null);
        }
    }

    public /* synthetic */ void lambda$deleteRecords$5(boolean z, Collection collection, mi1 mi1Var, m30 m30Var) {
        new bb1(this) { // from class: acr.browser.lightning.activity.ObjectCrudActivity.6
            final /* synthetic */ boolean val$allRecords;
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ Collection val$records;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(c01 this, boolean z2, Collection collection2, mi1 mi1Var2) {
                super(this);
                r3 = z2;
                r4 = collection2;
                r5 = mi1Var2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // i.xg0
            public Integer doInBackground() {
                int size;
                if (r3) {
                    ObjectCrudActivity.this.getCrudProvider().mo6415(ObjectCrudActivity.this.getDatabaseTableName());
                    ObjectCrudActivity.this.onRecordDeleted(null, true);
                    size = ObjectCrudActivity.this.adapter.getItemOriginalCount();
                } else {
                    HashSet hashSet = new HashSet(r4.size());
                    Iterator it = r4.iterator();
                    while (it.hasNext()) {
                        hashSet.add(Long.valueOf(((ObjectCrudInfo) it.next()).getId()));
                    }
                    ObjectCrudActivity.this.getCrudProvider().mo6414(ObjectCrudActivity.this.getDatabaseTableName(), hashSet);
                    Iterator it2 = r4.iterator();
                    while (it2.hasNext()) {
                        ObjectCrudActivity.this.onRecordDeleted((ObjectCrudInfo) it2.next(), false);
                    }
                    size = hashSet.size();
                }
                return Integer.valueOf(size);
            }

            @Override // i.bb1
            public void onSuccess2(Integer num) {
                r5.dismiss();
                ObjectCrudActivity.this.refreshData();
                if (num == null || num.intValue() <= 0) {
                    d43.m4244(ObjectCrudActivity.this.getApplicationContext(), ObjectCrudActivity.this.getString(R.string.success_action), 1);
                } else {
                    d43.m4244(ObjectCrudActivity.this.getApplicationContext(), ObjectCrudActivity.this.getString(R.string.x_records_deleted, num), 1);
                }
            }
        }.execute();
    }

    public void lambda$exportData$4(List list, String str) {
        if (TextUtils.isEmpty(str)) {
            d43.m4315(getApplicationContext(), getString(R.string.select_folder), 1);
        } else {
            new bb1(this) { // from class: acr.browser.lightning.activity.ObjectCrudActivity.5
                final /* synthetic */ String val$path;
                final /* synthetic */ List val$values;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass5(c01 this, String str2, List list2) {
                    super(this);
                    r3 = str2;
                    r4 = list2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // i.xg0
                public Void doInBackground() {
                    FileOutputStream m7025;
                    lx0 lx0Var = new lx0(ObjectCrudActivity.this.getExportNamePrefix() + d43.f4175.format(new Date()) + "." + ObjectCrudActivity.this.getExportFileExtension(), new lx0(r3));
                    FileOutputStream fileOutputStream = null;
                    try {
                        m7025 = lx0Var.m7025(null);
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        Iterator it = r4.iterator();
                        while (it.hasNext()) {
                            m7025.write(ObjectCrudActivity.this.getExportDataForRecord((ObjectCrudInfo) it.next()).getBytes());
                            m7025.write("\n".getBytes());
                        }
                        m7025.flush();
                        d43.m4387(m7025);
                        return null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileOutputStream = m7025;
                        d43.m4387(fileOutputStream);
                        d43.m4408(lx0Var);
                        throw th;
                    }
                }

                @Override // i.bb1
                public void onSuccess2(Void r2) {
                    d43.m4244(ObjectCrudActivity.this.getApplicationContext(), ObjectCrudActivity.this.getString(R.string.export_complete), 1);
                }
            }.execute();
        }
    }

    public void lambda$importData$3(String str) {
        if (TextUtils.isEmpty(str)) {
            d43.m4315(getApplicationContext(), getString(R.string.select_file), 1);
        } else {
            new bb1(this) { // from class: acr.browser.lightning.activity.ObjectCrudActivity.4
                final /* synthetic */ String val$path;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(c01 this, String str2) {
                    super(this);
                    r3 = str2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    ObjectCrudActivity objectCrudActivity = ObjectCrudActivity.this;
                    objectCrudActivity.saveRecords(objectCrudActivity.readImportRecords(new lx0(r3)), true);
                    return null;
                }

                @Override // i.bb1
                public void onSuccess2(Void r2) {
                    ObjectCrudActivity.this.refreshData();
                    d43.m4244(ObjectCrudActivity.this.getApplicationContext(), ObjectCrudActivity.this.getString(R.string.import_complete), 1);
                }
            }.execute();
        }
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        try {
            finish();
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        onAddRecordAction();
    }

    public /* synthetic */ void lambda$onOptionsItemSelected$2(mi1 mi1Var, m30 m30Var) {
        try {
            resetData();
        } catch (Exception e) {
            d43.m4243(getApplicationContext(), e);
        }
    }

    public void addRecord(T t) {
        this.adapter.add(t);
    }

    public void deleteRecord(int i2, T t) {
        this.adapter.remove(i2, t);
    }

    public abstract CharSequence getActivityTitle(Context context);

    public ObjectCrudActivity<T>.Adapter getAdapter() {
        return this.adapter;
    }

    public List<T> getAllRecordsFromDatabase() {
        ArrayList arrayList;
        try {
            Cursor mo6412 = getCrudProvider().mo6412(getDatabaseTableName(), getDatabaseTableSortBy(this.lastSortId));
            if (mo6412.getCount() > 0) {
                arrayList = new ArrayList(mo6412.getCount());
                while (mo6412.moveToNext()) {
                    arrayList.add(getNextRecord(mo6412));
                }
            } else {
                arrayList = new ArrayList(0);
            }
            d43.m4385(mo6412);
            return arrayList;
        } catch (Throwable th) {
            d43.m4385(null);
            throw th;
        }
    }

    public yw0 getCrudProvider() {
        return mz.m7342(getApplicationContext());
    }

    public String getDataTypeName() {
        return d43.m4429(getActivityTitle(this), DbxOAuthError.UNKNOWN);
    }

    public abstract String getDatabaseTableName();

    public abstract String getDatabaseTableSortBy(int i2);

    public abstract String getExportDataForRecord(T t);

    public String getExportFileExtension() {
        return "txt";
    }

    public String getExportNamePrefix() {
        return "1DM_" + getDataTypeName() + "_";
    }

    public abstract T getImportRecordFromData(String str);

    public int getMenuXml() {
        return R.menu.menu_object_crud_list;
    }

    public abstract T getNextRecord(Cursor cursor);

    public abstract String getResetAssetFile();

    public CharSequence getRowMenuTitle(T t) {
        return null;
    }

    public int getRowMenuXml(T t) {
        return R.menu.menu_edit_delete_row;
    }

    public int getSortId() {
        return -1;
    }

    public int getSortIdFromMenuId(int i2) {
        return -1;
    }

    public boolean handleRowMenuItemClick(int i2, MenuItem menuItem, T t) {
        return false;
    }

    public boolean handleToolbarMenuItemClick(MenuItem menuItem) {
        return false;
    }

    public void importData() {
        rz0.m9028(this, new br1(this), false, new String[]{getExportFileExtension()});
    }

    public abstract boolean isExportSupported();

    public abstract boolean isHelpSupported();

    public abstract boolean isImportSupported();

    public abstract boolean isResetSupported();

    public abstract boolean isSortSupported();

    public abstract void onAddRecordAction();

    public void onBindViewHolder(ObjectCrudActivity<T>.ViewHolder viewHolder, int i2, T t) {
        viewHolder.name.setText(t.getName());
        viewHolder.name.setChecked(t.isSelected());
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
        this.adapter = new Adapter(new ArrayList());
        eRecyclerView.setLayoutManager(new LinearLayoutManager());
        eRecyclerView.setItemAnimator(null);
        eRecyclerView.setAdapter(this.adapter);
        toolbar.setTitle(getActivityTitle(this));
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        final int i2 = 0;
        toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.cr1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ObjectCrudActivity f3831;

            {
                this.f3831 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i3 = i2;
                ObjectCrudActivity objectCrudActivity = this.f3831;
                if (i3 != 0) {
                    objectCrudActivity.lambda$onCreate$1(view);
                } else {
                    objectCrudActivity.lambda$onCreate$0(view);
                }
            }
        });
        final int i3 = 1;
        this.fab.setOnClickListener(new View.OnClickListener(this) { // from class: i.cr1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ ObjectCrudActivity f3831;

            {
                this.f3831 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i32 = i3;
                ObjectCrudActivity objectCrudActivity = this.f3831;
                if (i32 != 0) {
                    objectCrudActivity.lambda$onCreate$1(view);
                } else {
                    objectCrudActivity.lambda$onCreate$0(view);
                }
            }
        });
        this.lastSortId = getSortId();
        refreshData();
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuItem menuItem;
        menu.clear();
        getMenuInflater().inflate(getMenuXml(), menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (isImportSupported()) {
            menu.findItem(R.id.action_import).setVisible(true);
        }
        if (isExportSupported()) {
            menu.findItem(R.id.action_export).setVisible(true);
            menu.findItem(R.id.action_export_all).setVisible(true);
        }
        if (isResetSupported()) {
            menu.findItem(R.id.action_reset).setVisible(true);
        }
        MenuItem visible = isHelpSupported() ? menu.findItem(R.id.action_help).setVisible(true) : null;
        if (isSortSupported()) {
            menuItem = menu.findItem(R.id.action_sort).setVisible(true);
            setMenuIdFromSortId(menu, this.lastSortId);
        } else {
            menuItem = null;
        }
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, findItem, menu, R.id.action_delete), m7873.intValue());
            rz0.m9062(visible, m7873.intValue());
            rz0.m9062(menuItem, m7873.intValue());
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
        if (editText != null) {
            editText.setHint(R.string.hint_search);
            if (m7873 == null) {
                editText.setHintTextColor(editText.getCurrentTextColor() & (-2130706433));
            }
        } else {
            eSearchView.setQueryHint(getString(R.string.search_hint));
        }
        eSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: acr.browser.lightning.activity.ObjectCrudActivity.1
            final /* synthetic */ ESearchView val$searchView;

            public AnonymousClass1(ESearchView eSearchView2) {
                r2 = eSearchView2;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String str) {
                if (!r2.isProgrammaticCollapse() && !d43.m4681(str, ObjectCrudActivity.this.lastSearchString)) {
                    ObjectCrudActivity.this.lastSearchString = str;
                    ObjectCrudActivity.this.adapter.search(ObjectCrudActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String str) {
                if (!r2.isProgrammaticCollapse() && !d43.m4681(str, ObjectCrudActivity.this.lastSearchString)) {
                    ObjectCrudActivity.this.lastSearchString = str;
                    ObjectCrudActivity.this.adapter.search(ObjectCrudActivity.this.lastSearchString);
                }
                return true;
            }
        });
        findItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: acr.browser.lightning.activity.ObjectCrudActivity.2
            final /* synthetic */ ESearchView val$searchView;

            public AnonymousClass2(ESearchView eSearchView2) {
                r2 = eSearchView2;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem2) {
                if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(ObjectCrudActivity.this.lastSearchString)) {
                    ObjectCrudActivity.this.lastSearchString = "";
                    ObjectCrudActivity.this.adapter.search(ObjectCrudActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem2) {
                if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(ObjectCrudActivity.this.lastSearchString)) {
                    ObjectCrudActivity.this.lastSearchString = "";
                    ObjectCrudActivity.this.adapter.search(ObjectCrudActivity.this.lastSearchString);
                }
                return true;
            }
        });
        return true;
    }

    public ObjectCrudActivity<T>.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
        return new ViewHolder(getLayoutInflater().inflate(R.layout.row_checkbox_action_list, viewGroup, false));
    }

    public void onDeleteRecordAction(int i2, T t) {
        deleteRecord(i2, t);
    }

    public abstract void onEditRecordAction(int i2, T t);

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        List<T> originalValues;
        try {
            if (!handleToolbarMenuItemClick(menuItem)) {
                if (menuItem.getGroupId() == R.id.action_sort_group) {
                    int sortIdFromMenuId = getSortIdFromMenuId(menuItem.getItemId());
                    menuItem.setChecked(!menuItem.isChecked());
                    if (sortIdFromMenuId != this.lastSortId) {
                        this.lastSortId = sortIdFromMenuId;
                        saveSortId(sortIdFromMenuId);
                        refreshData();
                        return true;
                    }
                } else {
                    if (menuItem.getItemId() == R.id.action_help) {
                        showHelp();
                        return true;
                    }
                    if (menuItem.getItemId() == R.id.action_delete) {
                        deleteRecords(this.adapter.getSelectedItems(), true, false);
                        return true;
                    }
                    if (menuItem.getItemId() == R.id.action_import) {
                        importData();
                        return true;
                    }
                    if (menuItem.getItemId() == R.id.action_export) {
                        originalValues = this.adapter.getSelectedItems();
                    } else if (menuItem.getItemId() == R.id.action_export_all) {
                        originalValues = this.adapter.getOriginalValues();
                    } else if (menuItem.getItemId() == R.id.action_reset) {
                        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(R.string.q_confirm_x, getString(R.string.reset_x, getDataTypeName())).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new br1(this)).show();
                    } else if (menuItem.getItemId() == R.id.action_delete_all) {
                        deleteRecords(this.adapter.getOriginalValues(), false, true);
                    }
                    exportData(originalValues);
                }
            }
        } catch (Throwable th) {
            d43.m4243(getApplicationContext(), th);
        }
        return true;
    }

    public void onRecordDeleted(T t, boolean z) {
    }

    public List<T> readImportRecords(lx0 lx0Var) {
        BufferedReader bufferedReader;
        try {
            ArrayList arrayList = new ArrayList();
            bufferedReader = new BufferedReader(new InputStreamReader(lx0Var.m7012()));
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        d43.m4387(bufferedReader);
                        return arrayList;
                    }
                    T importRecordFromData = getImportRecordFromData(readLine);
                    if (importRecordFromData != null) {
                        arrayList.add(importRecordFromData);
                    }
                } catch (Throwable th) {
                    th = th;
                    d43.m4387(bufferedReader);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader = null;
        }
    }

    public void refreshData() {
        new GetData().execute();
    }

    public void resetData() {
        new bb1(this) { // from class: acr.browser.lightning.activity.ObjectCrudActivity.3
            public AnonymousClass3(c01 this) {
                super(this);
            }

            @Override // i.xg0
            public Void doInBackground() {
                BufferedReader bufferedReader;
                BufferedReader bufferedReader2 = null;
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(ObjectCrudActivity.this.getAssets().open(ObjectCrudActivity.this.getResetAssetFile())));
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            d43.m4387(bufferedReader);
                            ObjectCrudActivity.this.saveRecords(arrayList, false);
                            d43.m4387(bufferedReader);
                            return null;
                        }
                        ObjectCrudInfo importRecordFromData = ObjectCrudActivity.this.getImportRecordFromData(readLine);
                        if (importRecordFromData != null) {
                            arrayList.add(importRecordFromData);
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader2 = bufferedReader;
                    d43.m4387(bufferedReader2);
                    throw th;
                }
            }

            @Override // i.bb1
            public void onSuccess2(Void r2) {
                ObjectCrudActivity.this.refreshData();
                d43.m4244(ObjectCrudActivity.this.getApplicationContext(), ObjectCrudActivity.this.getString(R.string.reset_complete), 1);
            }
        }.execute();
    }

    public abstract void saveRecords(List<T> list, boolean z);

    public void saveSortId(int i2) {
    }

    public void setMenuIdFromSortId(Menu menu, int i2) {
    }

    public abstract void showHelp();

    public void updateRecord(int i2, T t) {
        this.adapter.update(i2, t);
    }
}
