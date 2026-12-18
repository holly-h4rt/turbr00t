package acr.browser.lightning.activity;

import acr.browser.lightning.activity.AdblockerSourceManagementActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.bottomsheets.PreviewBottomSheet;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.ManualAdBlockRefreshEvent;
import acr.browser.lightning.view.DismissListener;
import acr.browser.lightning.view.ESearchView;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import carbon.widget.CheckBox;
import carbon.widget.RadioButton;
import com.aspsine.multithreaddownload.core.Pair;
import com.aspsine.multithreaddownload.util.AdblockerListSource;
import com.rengwuxian.materialedittext.ESwitch;
import com.turbr00t.idm.R;
import i.ak0;
import i.an1;
import i.bb1;
import i.c01;
import i.cp1;
import i.cz;
import i.d43;
import i.ei1;
import i.h4;
import i.hi1;
import i.i4;
import i.j3;
import i.j4;
import i.k4;
import i.kr0;
import i.l4;
import i.li1;
import i.lx0;
import i.m30;
import i.m4;
import i.mi1;
import i.mw;
import i.mz;
import i.o4;
import i.om2;
import i.p32;
import i.p4;
import i.q4;
import i.q60;
import i.r4;
import i.rz0;
import i.s4;
import i.u4;
import i.v4;
import i.vs1;
import i.xg0;
import i.xg1;
import i.zj0;
import idm.internet.download.manager.AdblockWhitelistActivity;
import idm.internet.download.manager.BadFiltersManagement;
import idm.internet.download.manager.CheckAppVersion;
import idm.internet.download.manager.FolderPicker;
import idm.internet.download.manager.HostsWhitelistManagement;
import java.io.BufferedOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AdblockerSourceManagementActivity extends MyAppCompatActivity implements q60 {
    private static final int FILTER_SOURCE_STATE_ENABLED = 1;
    private static final int FILTER_SOURCE_STATE_TRUSTED = 2;
    private static final int INTENT_EDIT_MANUAL_FILTERS = 1;
    private static final int INTENT_EXPORT_MANUAL_FILTERS = 2;
    private static final int INTENT_EXPORT_MANUAL_FILTERS_HIGH_PRIORITY = 3;
    public static final String KEY_SHOW_AUTO_UPDATE_SETTINGS = "show_auto_update_settings";
    private static final ExecutorService SOURCE_WRITES = Executors.newSingleThreadExecutor();
    private AdblockerSourceListAdapter adapter;
    private View fab;
    private String lastSearchString;
    private RecyclerView list;

    @Inject
    AdBlock mAdBlock;
    private MaterialProgressBar mProgressBar;
    private boolean manualFilterState;
    private TextView noRecord;
    private boolean rebuildOwed;
    private int rebuildStateGeneration;
    private boolean rebuilding;
    private int sourceListGeneration;
    private TextView total_count;
    private final AtomicBoolean parsingRequired = new AtomicBoolean(false);
    private final Map<String, Integer> filterSourceStateCache = Collections.synchronizedMap(new HashMap());
    private boolean forceShowAutoUpdateMessage = false;
    private final BroadcastReceiver rebuildStateReceiver = new BroadcastReceiver() { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.1
        public AnonymousClass1() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getBooleanExtra("ab_rebuild_failed", false)) {
                AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                d43.m4315(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.rebuilding_filters_failed), 1);
            }
            AdblockerSourceManagementActivity.this.checkRebuildState();
        }
    };

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$1 */
    /* loaded from: classes.dex */
    public class AnonymousClass1 extends BroadcastReceiver {
        public AnonymousClass1() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getBooleanExtra("ab_rebuild_failed", false)) {
                AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                d43.m4315(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.rebuilding_filters_failed), 1);
            }
            AdblockerSourceManagementActivity.this.checkRebuildState();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$10 */
    /* loaded from: classes.dex */
    public class AnonymousClass10 extends xg0 {
        public AnonymousClass10() {
        }

        @Override // i.xg0
        public Boolean doInBackground() {
            return Boolean.valueOf(CheckAppVersion.m10483(AdblockerSourceManagementActivity.this.getApplicationContext()) == 0);
        }

        @Override // i.xg0
        public void onPostExecute(Boolean bool) {
            boolean booleanValue = bool.booleanValue();
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            if (booleanValue) {
                d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.rebuilding_filters_background), 1);
                return;
            }
            adblockerSourceManagementActivity.parsingRequired.set(true);
            AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
            d43.m4315(adblockerSourceManagementActivity2, adblockerSourceManagementActivity2.getString(R.string.rebuilding_filters_failed), 1);
            if (AdblockerSourceManagementActivity.this.isActivityDestroyed()) {
                return;
            }
            AdblockerSourceManagementActivity.this.checkRebuildState();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$11 */
    /* loaded from: classes.dex */
    public class AnonymousClass11 extends xg0 {
        final /* synthetic */ int val$generation;

        public AnonymousClass11(int i2) {
            r2 = i2;
        }

        @Override // i.xg0
        public Boolean doInBackground() {
            return Boolean.valueOf(CheckAppVersion.m10485(AdblockerSourceManagementActivity.this.getApplicationContext()));
        }

        @Override // i.xg0
        public void onPostExecute(Boolean bool) {
            if (AdblockerSourceManagementActivity.this.isActivityDestroyed() || r2 != AdblockerSourceManagementActivity.this.rebuildStateGeneration) {
                return;
            }
            if (!AdblockerSourceManagementActivity.this.rebuilding || bool.booleanValue()) {
                AdblockerSourceManagementActivity.this.setRebuilding(bool.booleanValue());
            } else {
                new InitData().execute(AdblockerSourceManagementActivity.SOURCE_WRITES);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$12 */
    /* loaded from: classes.dex */
    public class AnonymousClass12 extends bb1 {
        final /* synthetic */ AdblockerListSource val$manualFilterSource;
        final /* synthetic */ Runnable val$onLoad;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$12$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 implements xg1 {
            final /* synthetic */ StringBuilder val$sb;

            public AnonymousClass1(StringBuilder sb) {
                r2 = sb;
            }

            @Override // i.xg1
            public void processCosmeticFilter(String str) {
                if (r2.length() > 0) {
                    r2.append("\n");
                }
                r2.append(str);
            }

            @Override // i.xg1
            public void processNetworkFilter(String str) {
                if (r2.length() > 0) {
                    r2.append("\n");
                }
                r2.append(str);
            }

            @Override // i.xg1
            public void processNetworkHost(String str) {
                if (r2.length() > 0) {
                    r2.append("\n");
                }
                r2.append(str);
            }

            @Override // i.xg1
            public void totalCount(int i2) {
                r3.setTotalFilterCount(i2);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(c01 c01Var, AdblockerListSource adblockerListSource, Runnable runnable) {
            super(c01Var);
            r3 = adblockerListSource;
            r4 = runnable;
        }

        @Override // i.xg0
        public Void doInBackground() {
            StringBuilder sb = new StringBuilder();
            zj0 m8972 = rz0.m8972(AdblockerSourceManagementActivity.this.getApplicationContext());
            if (m8972 == null) {
                return null;
            }
            m8972.m10389(new xg1() { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.12.1
                final /* synthetic */ StringBuilder val$sb;

                public AnonymousClass1(StringBuilder sb2) {
                    r2 = sb2;
                }

                @Override // i.xg1
                public void processCosmeticFilter(String str) {
                    if (r2.length() > 0) {
                        r2.append("\n");
                    }
                    r2.append(str);
                }

                @Override // i.xg1
                public void processNetworkFilter(String str) {
                    if (r2.length() > 0) {
                        r2.append("\n");
                    }
                    r2.append(str);
                }

                @Override // i.xg1
                public void processNetworkHost(String str) {
                    if (r2.length() > 0) {
                        r2.append("\n");
                    }
                    r2.append(str);
                }

                @Override // i.xg1
                public void totalCount(int i2) {
                    r3.setTotalFilterCount(i2);
                }
            }, this);
            r3.setFullFilterText(sb2.toString());
            sb2.setLength(0);
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r1) {
            r4.run();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$13 */
    /* loaded from: classes.dex */
    public class AnonymousClass13 extends bb1 {
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ int val$index;
        final /* synthetic */ AdblockerListSource val$value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass13(c01 c01Var, AdblockerListSource adblockerListSource, mi1 mi1Var, int i2) {
            super(c01Var);
            r3 = adblockerListSource;
            r4 = mi1Var;
            r5 = i2;
        }

        @Override // i.xg0
        public Void doInBackground() {
            zj0 m8972 = rz0.m8972(AdblockerSourceManagementActivity.this.getApplicationContext());
            if (m8972 != null) {
                r3.setFullFilterText(MyAppCompatActivity.getTrimmedText(r4.f9660));
                String[] split = r3.getFullFilterText().split("\r?\n");
                LinkedHashSet linkedHashSet = new LinkedHashSet(split.length);
                for (String str : split) {
                    String trim = str.trim();
                    if (!TextUtils.isEmpty(trim)) {
                        linkedHashSet.add(trim);
                    }
                }
                r3.setLocalLastUpdated(m8972.m10386(linkedHashSet, true));
                linkedHashSet.clear();
                r3.setTotalFilterCount(m8972.m10383());
            } else {
                mw.m7326("Unable to open database");
            }
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            AdblockerSourceManagementActivity.this.manualFilterState = d43.m4265();
            rz0.m9086(AdblockerSourceManagementActivity.this.getApplicationContext(), new ManualAdBlockRefreshEvent());
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
            AdblockerSourceManagementActivity.this.adapter.notifyItemChanged(r5);
            r4.dismiss();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$14 */
    /* loaded from: classes.dex */
    public class AnonymousClass14 extends bb1 {
        private boolean filtersAdded = false;
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ int val$index;
        final /* synthetic */ AdblockerListSource val$value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass14(c01 c01Var, mi1 mi1Var, AdblockerListSource adblockerListSource, int i2) {
            super(c01Var);
            r3 = mi1Var;
            r4 = adblockerListSource;
            r5 = i2;
            this.filtersAdded = false;
        }

        @Override // i.xg0
        public Void doInBackground() {
            zj0 m8972 = rz0.m8972(AdblockerSourceManagementActivity.this.getApplicationContext());
            if (m8972 != null) {
                String trimmedText = MyAppCompatActivity.getTrimmedText(r3.f9660);
                if (!TextUtils.isEmpty(trimmedText)) {
                    String[] split = trimmedText.split("\r?\n");
                    LinkedHashSet linkedHashSet = new LinkedHashSet(split.length);
                    HashSet m10390 = m8972.m10390();
                    for (String str : split) {
                        String trim = str.trim();
                        if (!TextUtils.isEmpty(trim) && !m10390.contains(Integer.valueOf(trim.toUpperCase(Locale.ROOT).hashCode()))) {
                            linkedHashSet.add(trim);
                        }
                    }
                    m10390.clear();
                    r4.setLocalLastUpdated(m8972.m10386(linkedHashSet, false));
                    boolean z = linkedHashSet.size() > 0;
                    this.filtersAdded = z;
                    if (z) {
                        linkedHashSet.clear();
                        r4.setTotalFilterCount(m8972.m10383());
                        r4.setFullFilterText(null);
                    }
                }
            } else {
                mw.m7326("Unable to open database");
            }
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            if (this.filtersAdded) {
                AdblockerSourceManagementActivity.this.manualFilterState = d43.m4265();
                rz0.m9086(AdblockerSourceManagementActivity.this.getApplicationContext(), new ManualAdBlockRefreshEvent());
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
            }
            AdblockerSourceManagementActivity.this.adapter.notifyItemChanged(r5);
            r3.dismiss();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$15 */
    /* loaded from: classes.dex */
    public class AnonymousClass15 extends bb1 {
        final /* synthetic */ mi1 val$dialog;
        final /* synthetic */ int val$index;
        final /* synthetic */ AdblockerListSource val$value;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass15(c01 c01Var, AdblockerListSource adblockerListSource, int i2, mi1 mi1Var) {
            super(c01Var);
            r3 = adblockerListSource;
            r4 = i2;
            r5 = mi1Var;
        }

        @Override // i.xg0
        public Void doInBackground() {
            zj0 m8972 = rz0.m8972(AdblockerSourceManagementActivity.this.getApplicationContext());
            if (m8972 != null) {
                r3.setFullFilterText("");
                r3.setLocalLastUpdated(m8972.m10386(null, true));
                r3.setTotalFilterCount(0);
            } else {
                mw.m7326("Unable to open database");
            }
            return null;
        }

        @Override // i.bb1
        public void onSuccess2(Void r3) {
            AdblockerSourceManagementActivity.this.manualFilterState = d43.m4265();
            rz0.m9086(AdblockerSourceManagementActivity.this.getApplicationContext(), new ManualAdBlockRefreshEvent());
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
            AdblockerSourceManagementActivity.this.adapter.notifyItemChanged(r4);
            r5.dismiss();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$16 */
    /* loaded from: classes.dex */
    public class AnonymousClass16 extends bb1 {
        final /* synthetic */ List val$sources;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass16(c01 c01Var, List list) {
            super(c01Var);
            r3 = list;
        }

        @Override // i.xg0
        public List<Pair<Integer, AdblockerListSource>> doInBackground() {
            ArrayList arrayList = new ArrayList(r3.size());
            try {
                for (Pair pair : r3) {
                    int sourceType = ((AdblockerListSource) pair.getValue()).getSourceType();
                    HashMap hashMap = v4.f14974;
                    if (sourceType == 2 || ((AdblockerListSource) pair.getValue()).getSourceType() == 3) {
                        d43.m4406(((AdblockerListSource) pair.getValue()).getLocalPath(true));
                        mz m7342 = mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext());
                        AdblockerListSource adblockerListSource = (AdblockerListSource) pair.getValue();
                        om2 om2Var = (om2) m7342.f9939;
                        om2Var.getClass();
                        if (adblockerListSource != null && !TextUtils.isEmpty(adblockerListSource.getUuid()) && adblockerListSource.getSourceType() != 1) {
                            ((cz) om2Var.f10826).getWritableDatabase().delete("adblocker_filter_source_details", "uuid = ?", new String[]{adblockerListSource.getUuid()});
                        }
                        arrayList.add(pair);
                        if (r3.size() == 1 && ((AdblockerListSource) pair.getValue()).isOneDMSource()) {
                            AdblockerSourceManagementActivity.this.manualFilterState = !d43.m4265();
                        } else {
                            AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                        }
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            return arrayList;
        }

        @Override // i.bb1
        public void onSuccess2(List<Pair<Integer, AdblockerListSource>> list) {
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
            AdblockerSourceManagementActivity.this.adapter.remove(list);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$17 */
    /* loaded from: classes.dex */
    public class AnonymousClass17 extends kr0 {
        private lx0 path;
        final /* synthetic */ boolean val$highPriority;
        final /* synthetic */ String val$result;

        /* compiled from: RBMods */
        /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$17$1 */
        /* loaded from: classes.dex */
        public class AnonymousClass1 implements xg1 {
            final /* synthetic */ BufferedOutputStream val$os;

            public AnonymousClass1(BufferedOutputStream bufferedOutputStream) {
                r2 = bufferedOutputStream;
            }

            @Override // i.xg1
            public void processCosmeticFilter(String str) {
                r2.write(str.getBytes());
                r2.write("\n".getBytes());
            }

            @Override // i.xg1
            public void processNetworkFilter(String str) {
                if (AnonymousClass17.this.val$highPriority) {
                    cp1 m4034 = cp1.m4034(str);
                    if (m4034 != null) {
                        int i2 = m4034.f3823;
                        if (m4034.m4038() || i.e.m4993(i2, 524288) || i.e.m4993(i2, 2097152) || m4034.m4049() || i.e.m4993(i2, 1048576)) {
                            r2.write(str.getBytes());
                        } else {
                            boolean contains = str.contains("$");
                            BufferedOutputStream bufferedOutputStream = r2;
                            if (contains) {
                                bufferedOutputStream.write(str.concat(",important").getBytes());
                            } else {
                                bufferedOutputStream.write(str.concat("$important").getBytes());
                            }
                        }
                    }
                } else {
                    r2.write(str.getBytes());
                }
                r2.write("\n".getBytes());
            }

            @Override // i.xg1
            public void processNetworkHost(String str) {
                r2.write(str.getBytes());
                r2.write("\n".getBytes());
            }

            @Override // i.xg1
            public void totalCount(int i2) {
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass17(Activity activity, boolean z, String str) {
            super(activity);
            this.val$highPriority = z;
            this.val$result = str;
        }

        public void lambda$onPostExecute$0(mi1 mi1Var, m30 m30Var) {
            try {
                d43.m4304(AdblockerSourceManagementActivity.this, this.path.f9191.getAbsolutePath());
            } catch (Throwable th) {
                d43.m4315(AdblockerSourceManagementActivity.this.getApplicationContext(), th.getMessage(), 1);
            }
        }

        public void lambda$onPostExecute$1(mi1 mi1Var, m30 m30Var) {
            try {
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                d43.m4236(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.share_filters), null, this.path.f9191.getAbsolutePath());
            } catch (Throwable th) {
                d43.m4315(AdblockerSourceManagementActivity.this.getApplicationContext(), th.getMessage(), 1);
            }
        }

        @Override // i.xg0
        public Void doInBackground() {
            lx0 lx0Var;
            zj0 m8972 = rz0.m8972(AdblockerSourceManagementActivity.this.getApplicationContext());
            if (m8972 != null) {
                if (this.val$highPriority) {
                    lx0Var = new lx0(this.val$result + "/1DM_Manual_Adblock_filters_high_priority_" + d43.f4175.format(new Date()) + ".txt");
                } else {
                    lx0Var = new lx0(this.val$result + "/1DM_Manual_Adblock_filters_" + d43.f4175.format(new Date()) + ".txt");
                }
                this.path = lx0Var;
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(this.path.m7025(null));
                try {
                    m8972.m10389(new xg1() { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.17.1
                        final /* synthetic */ BufferedOutputStream val$os;

                        public AnonymousClass1(BufferedOutputStream bufferedOutputStream2) {
                            r2 = bufferedOutputStream2;
                        }

                        @Override // i.xg1
                        public void processCosmeticFilter(String str) {
                            r2.write(str.getBytes());
                            r2.write("\n".getBytes());
                        }

                        @Override // i.xg1
                        public void processNetworkFilter(String str) {
                            if (AnonymousClass17.this.val$highPriority) {
                                cp1 m4034 = cp1.m4034(str);
                                if (m4034 != null) {
                                    int i2 = m4034.f3823;
                                    if (m4034.m4038() || i.e.m4993(i2, 524288) || i.e.m4993(i2, 2097152) || m4034.m4049() || i.e.m4993(i2, 1048576)) {
                                        r2.write(str.getBytes());
                                    } else {
                                        boolean contains = str.contains("$");
                                        BufferedOutputStream bufferedOutputStream2 = r2;
                                        if (contains) {
                                            bufferedOutputStream2.write(str.concat(",important").getBytes());
                                        } else {
                                            bufferedOutputStream2.write(str.concat("$important").getBytes());
                                        }
                                    }
                                }
                            } else {
                                r2.write(str.getBytes());
                            }
                            r2.write("\n".getBytes());
                        }

                        @Override // i.xg1
                        public void processNetworkHost(String str) {
                            r2.write(str.getBytes());
                            r2.write("\n".getBytes());
                        }

                        @Override // i.xg1
                        public void totalCount(int i2) {
                        }
                    }, this);
                    bufferedOutputStream2.flush();
                } finally {
                    d43.m4387(bufferedOutputStream2);
                }
            } else {
                mw.m7326("Unable to open database");
            }
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r6) {
            super.onPostExecute(r6);
            lx0 lx0Var = this.path;
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            final int i2 = 1;
            if (lx0Var == null) {
                d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
                return;
            }
            ei1 title = new ei1(adblockerSourceManagementActivity).title(R.string.information);
            final int i3 = 0;
            title.canceledOnTouchOutside(false).content(AdblockerSourceManagementActivity.this.getBoldString(R.string.file_saved_at_x, this.path.f9191.getAbsolutePath())).positiveText(R.string.action_share).neutralText(R.string.close).negativeText(R.string.action_open).onNegative(new li1(this) { // from class: acr.browser.lightning.activity.a

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ AdblockerSourceManagementActivity.AnonymousClass17 f2;

                {
                    this.f2 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i4 = i3;
                    AdblockerSourceManagementActivity.AnonymousClass17 anonymousClass17 = this.f2;
                    if (i4 != 0) {
                        anonymousClass17.lambda$onPostExecute$1(mi1Var, m30Var);
                    } else {
                        anonymousClass17.lambda$onPostExecute$0(mi1Var, m30Var);
                    }
                }
            }).onPositive(new li1(this) { // from class: acr.browser.lightning.activity.a

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ AdblockerSourceManagementActivity.AnonymousClass17 f2;

                {
                    this.f2 = this;
                }

                @Override // i.li1
                public final void onClick(mi1 mi1Var, m30 m30Var) {
                    int i4 = i2;
                    AdblockerSourceManagementActivity.AnonymousClass17 anonymousClass17 = this.f2;
                    if (i4 != 0) {
                        anonymousClass17.lambda$onPostExecute$1(mi1Var, m30Var);
                    } else {
                        anonymousClass17.lambda$onPostExecute$0(mi1Var, m30Var);
                    }
                }
            }).show();
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$2 */
    /* loaded from: classes.dex */
    public class AnonymousClass2 extends p32 {
        public AnonymousClass2() {
        }

        @Override // i.k32
        public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
            return AdblockerSourceManagementActivity.this.rebuilding;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$3 */
    /* loaded from: classes.dex */
    public class AnonymousClass3 implements SearchView.OnQueryTextListener {
        final /* synthetic */ ESearchView val$searchView;

        public AnonymousClass3(ESearchView eSearchView) {
            r2 = eSearchView;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextChange(String str) {
            if (!r2.isProgrammaticCollapse() && !d43.m4681(str, AdblockerSourceManagementActivity.this.lastSearchString)) {
                AdblockerSourceManagementActivity.this.lastSearchString = str;
                AdblockerSourceManagementActivity.this.adapter.search(AdblockerSourceManagementActivity.this.lastSearchString);
            }
            return true;
        }

        @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
        public boolean onQueryTextSubmit(String str) {
            if (!r2.isProgrammaticCollapse() && !d43.m4681(str, AdblockerSourceManagementActivity.this.lastSearchString)) {
                AdblockerSourceManagementActivity.this.lastSearchString = str;
                AdblockerSourceManagementActivity.this.adapter.search(AdblockerSourceManagementActivity.this.lastSearchString);
            }
            return true;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$4 */
    /* loaded from: classes.dex */
    public class AnonymousClass4 implements MenuItem.OnActionExpandListener {
        final /* synthetic */ ESearchView val$searchView;

        public AnonymousClass4(ESearchView eSearchView) {
            r2 = eSearchView;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionCollapse(MenuItem menuItem) {
            if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(AdblockerSourceManagementActivity.this.lastSearchString)) {
                AdblockerSourceManagementActivity.this.lastSearchString = "";
                AdblockerSourceManagementActivity.this.adapter.search(AdblockerSourceManagementActivity.this.lastSearchString);
            }
            return true;
        }

        @Override // android.view.MenuItem.OnActionExpandListener
        public boolean onMenuItemActionExpand(MenuItem menuItem) {
            if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(AdblockerSourceManagementActivity.this.lastSearchString)) {
                AdblockerSourceManagementActivity.this.lastSearchString = "";
                AdblockerSourceManagementActivity.this.adapter.search(AdblockerSourceManagementActivity.this.lastSearchString);
            }
            return true;
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$5 */
    /* loaded from: classes.dex */
    public class AnonymousClass5 extends kr0 {
        private final AtomicInteger lastSortId = new AtomicInteger(0);
        private List<AdblockerListSource> sources;
        final /* synthetic */ boolean val$downloadFilters;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(Activity activity, boolean z, boolean z2) {
            super(activity, z, -1);
            r4 = z2;
            this.lastSortId = new AtomicInteger(0);
        }

        @Override // i.xg0
        public Void doInBackground() {
            Iterator<AdblockerListSource> it = AdblockerSourceManagementActivity.this.adapter.getOriginalValues().iterator();
            while (true) {
                boolean z = true;
                if (it.hasNext()) {
                    AdblockerListSource next = it.next();
                    try {
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    if (isCancelled()) {
                        break;
                    }
                    String localPath = next.getLocalPath(true);
                    int sourceType = next.getSourceType();
                    HashMap hashMap = v4.f14974;
                    if (sourceType == 2 || next.getSourceType() == 3) {
                        if (!TextUtils.isEmpty(localPath) && new lx0(localPath).m7000()) {
                            AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                        }
                    }
                } else {
                    SQLiteDatabase writableDatabase = ((cz) ((om2) mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).f9939).f10826).getWritableDatabase();
                    if (writableDatabase.inTransaction()) {
                        z = false;
                    } else {
                        writableDatabase.beginTransaction();
                    }
                    try {
                        writableDatabase.delete("adblocker_filter_source_details", null, null);
                        om2.m7699(writableDatabase);
                        if (z) {
                            writableDatabase.setTransactionSuccessful();
                            writableDatabase.endTransaction();
                        }
                        this.sources = AdblockerSourceManagementActivity.this.getSourcesFromDataBase(this.lastSortId);
                    } catch (Throwable th2) {
                        if (z) {
                            writableDatabase.endTransaction();
                        }
                        throw th2;
                    }
                }
            }
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r2) {
            super.onPostExecute(r2);
            AdblockerSourceManagementActivity.this.adapter.replace(this.sources);
            AdblockerSourceManagementActivity.this.setSourceStateBaseline(this.sources);
            AdblockerSourceManagementActivity.this.adapter.setLastSortId(this.lastSortId.get());
            AdblockerSourceManagementActivity.this.setTotalCount();
            boolean z = r4;
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            if (z) {
                adblockerSourceManagementActivity.showUpdateFiltersDialog(adblockerSourceManagementActivity.adapter.getOriginalValues(), false, true, true);
                return;
            }
            boolean z2 = adblockerSourceManagementActivity.parsingRequired.get();
            AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
            if (z2) {
                adblockerSourceManagementActivity2.requestRebuild();
            } else {
                d43.m4244(adblockerSourceManagementActivity2, adblockerSourceManagementActivity2.getString(R.string.success_action), 1);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$6 */
    /* loaded from: classes.dex */
    public class AnonymousClass6 extends kr0 {
        private boolean rebuildRequested;
        final /* synthetic */ List val$filterList;
        final /* synthetic */ boolean val$rebuildEngine;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(Activity activity, boolean z, List list, boolean z2) {
            super(activity, z, -1);
            r4 = list;
            r5 = z2;
        }

        @Override // i.xg0
        public Void doInBackground() {
            boolean z;
            Throwable th;
            if (r4.size() != 1 || !((AdblockerListSource) r4.get(0)).isOneDMSource()) {
                Iterator it = r4.iterator();
                boolean z2 = false;
                while (true) {
                    if (!it.hasNext()) {
                        this.rebuildRequested = r5;
                        break;
                    }
                    AdblockerListSource adblockerListSource = (AdblockerListSource) it.next();
                    try {
                    } catch (Throwable th2) {
                        z = z2;
                        th = th2;
                    }
                    if (isCancelled()) {
                        if (!z2) {
                            break;
                        }
                        AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                        break;
                    }
                    String localPath = adblockerListSource.getLocalPath(true);
                    int sourceType = adblockerListSource.getSourceType();
                    HashMap hashMap = v4.f14974;
                    if (sourceType == 2 || adblockerListSource.getSourceType() == 3) {
                        if (!TextUtils.isEmpty(localPath)) {
                            lx0 lx0Var = new lx0(localPath);
                            if (lx0Var.m7014()) {
                                try {
                                    if (!r5) {
                                        AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                                    }
                                    z2 = true;
                                } catch (Throwable th3) {
                                    th = th3;
                                    z = true;
                                    th.printStackTrace();
                                    z2 = z;
                                }
                            }
                            lx0Var.m7000();
                            adblockerListSource.setTotalFilterCount(0).setLocalSize(0L).setLocalLastUpdated(0L).setLastStatusText("");
                            adblockerListSource.setLocalFileExists(lx0Var.m7014());
                            mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(adblockerListSource);
                        }
                    }
                }
            } else {
                AdblockerListSource adblockerListSource2 = (AdblockerListSource) r4.get(0);
                String localPath2 = adblockerListSource2.getLocalPath(true);
                int sourceType2 = adblockerListSource2.getSourceType();
                HashMap hashMap2 = v4.f14974;
                if ((sourceType2 == 2 || adblockerListSource2.getSourceType() == 3) && !TextUtils.isEmpty(localPath2)) {
                    lx0 lx0Var2 = new lx0(localPath2);
                    AdblockerSourceManagementActivity.this.manualFilterState = true ^ d43.m4265();
                    lx0Var2.m7000();
                    adblockerListSource2.setTotalFilterCount(0).setLocalSize(0L).setLocalLastUpdated(0L).setLastStatusText("");
                    adblockerListSource2.setLocalFileExists(lx0Var2.m7014());
                    mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(adblockerListSource2);
                    return null;
                }
            }
            return null;
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r2) {
            AdblockerSourceManagementActivity.this.adapter.notifyDataSetChanged();
            AdblockerSourceManagementActivity.this.setTotalCount();
            super.onPostExecute(r2);
            boolean z = this.rebuildRequested;
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            if (z) {
                adblockerSourceManagementActivity.requestRebuild();
            } else {
                d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
            }
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$7 */
    /* loaded from: classes.dex */
    public class AnonymousClass7 extends DismissListener {
        public AnonymousClass7() {
        }

        @Override // acr.browser.lightning.view.DismissListener
        public void onDialogDismiss(DialogInterface dialogInterface) {
            AdblockerSourceManagementActivity.this.setActivityResultListener(null);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$8 */
    /* loaded from: classes.dex */
    public class AnonymousClass8 extends kr0 {
        private final an1 multiCall = new an1();
        final /* synthetic */ AdblockerListSource val$adblockerListSource;
        final /* synthetic */ boolean val$downloadFilter;
        final /* synthetic */ int val$index;
        final /* synthetic */ boolean val$nameFromList;
        final /* synthetic */ boolean val$nameFromSavedList;
        final /* synthetic */ AdblockerListSource val$source;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(Activity activity, boolean z, int i2, CharSequence charSequence, boolean z2, AdblockerListSource adblockerListSource, AdblockerListSource adblockerListSource2, boolean z3, boolean z4, int i3) {
            super(activity, z, i2, charSequence);
            r6 = z2;
            r7 = adblockerListSource;
            r8 = adblockerListSource2;
            r9 = z3;
            r10 = z4;
            r11 = i3;
            this.multiCall = new an1();
        }

        @Override // i.xg0
        public Void doInBackground() {
            if (r6) {
                AdblockerSourceManagementActivity.setNameFromListTitle(r7);
            }
            AdblockerListSource adblockerListSource = r8;
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            if (adblockerListSource != null) {
                mz.m7342(adblockerSourceManagementActivity.getApplicationContext()).m7354(r7);
            } else if (!mz.m7342(adblockerSourceManagementActivity.getApplicationContext()).m7355(r7)) {
                throw new Exception(AdblockerSourceManagementActivity.this.getString(R.string.filter_source_already_exists));
            }
            if (r9) {
                AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
                AdblockerListSource adblockerListSource2 = r7;
                int numberOfPartsForDownload = d43.m4460(adblockerSourceManagementActivity2.getApplicationContext()).getNumberOfPartsForDownload();
                an1 an1Var = this.multiCall;
                LinkedHashMap linkedHashMap = rz0.O;
                if (rz0.m8936(adblockerSourceManagementActivity2, adblockerListSource2, true, numberOfPartsForDownload, an1Var, new AtomicBoolean(false))) {
                    if (r10) {
                        AdblockerSourceManagementActivity.setNameFromListTitle(r7);
                    }
                    boolean isOneDMSource = r7.isOneDMSource();
                    AdblockerSourceManagementActivity adblockerSourceManagementActivity3 = AdblockerSourceManagementActivity.this;
                    if (isOneDMSource) {
                        adblockerSourceManagementActivity3.manualFilterState = !d43.m4265();
                    } else {
                        adblockerSourceManagementActivity3.parsingRequired.set(true);
                    }
                }
                if (!this.multiCall.f2793.get()) {
                    mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(r7);
                }
            }
            AdblockerListSource adblockerListSource3 = r7;
            adblockerListSource3.setLocalFileExists(d43.m4423(adblockerListSource3.getLocalPath(true)));
            return null;
        }

        @Override // i.kr0
        public void onCancelled2() {
            try {
                this.multiCall.m3522();
            } catch (Throwable unused) {
            }
            super.onCancelled2();
        }

        @Override // i.kr0, i.xg0
        public void onCleanup() {
            try {
                this.multiCall.f2794.m5446();
            } catch (Throwable unused) {
            }
            super.onCleanup();
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r4) {
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
            AdblockerListSource adblockerListSource = r8;
            AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
            if (adblockerListSource != null) {
                adblockerSourceManagementActivity2.adapter.update(r11, r8);
            } else {
                adblockerSourceManagementActivity2.adapter.add(r7);
            }
            super.onPostExecute(r4);
        }
    }

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$9 */
    /* loaded from: classes.dex */
    public class AnonymousClass9 extends kr0 {
        private final an1 multiCall = new an1();
        private boolean rebuildRequested;
        final /* synthetic */ boolean val$forceUpdate;
        final /* synthetic */ boolean val$parseIfRequired;
        final /* synthetic */ List val$toDownload;
        final /* synthetic */ boolean val$updateLastRun;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(Activity activity, boolean z, List list, boolean z2, boolean z3, boolean z4) {
            super(activity, z, -1);
            r4 = list;
            r5 = z2;
            r6 = z3;
            r7 = z4;
            this.multiCall = new an1();
        }

        @Override // i.xg0
        public Void doInBackground() {
            if (r4.size() == 1 && ((AdblockerListSource) r4.get(0)).isOneDMSource()) {
                AdblockerListSource adblockerListSource = (AdblockerListSource) r4.get(0);
                setDialogTitle(AdblockerSourceManagementActivity.this.getDownloadingText(adblockerListSource));
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                boolean z = r5;
                int numberOfPartsForDownload = d43.m4460(adblockerSourceManagementActivity.getApplicationContext()).getNumberOfPartsForDownload();
                an1 an1Var = this.multiCall;
                LinkedHashMap linkedHashMap = rz0.O;
                if (rz0.m8936(adblockerSourceManagementActivity, adblockerListSource, z, numberOfPartsForDownload, an1Var, new AtomicBoolean(false))) {
                    AdblockerSourceManagementActivity.this.manualFilterState = !d43.m4265();
                }
                adblockerListSource.setLocalFileExists(d43.m4423(adblockerListSource.getLocalPath(true)));
                if (this.multiCall.f2793.get()) {
                    return null;
                }
                mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(adblockerListSource);
                return null;
            }
            File filesDir = AdblockerSourceManagementActivity.this.getFilesDir();
            File file = new File(filesDir, "abnfp.bin");
            File file2 = new File(filesDir, "abnhp.bin");
            File file3 = new File(filesDir, "abcfp.bin");
            if (!file.exists() || !file2.exists() || !file3.exists()) {
                AdblockerSourceManagementActivity.this.parsingRequired.set(true);
            }
            for (AdblockerListSource adblockerListSource2 : r4) {
                setDialogTitle(AdblockerSourceManagementActivity.this.getDownloadingText(adblockerListSource2));
                AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
                boolean z2 = r5;
                int numberOfPartsForDownload2 = d43.m4460(adblockerSourceManagementActivity2.getApplicationContext()).getNumberOfPartsForDownload();
                an1 an1Var2 = this.multiCall;
                LinkedHashMap linkedHashMap2 = rz0.O;
                if (rz0.m8936(adblockerSourceManagementActivity2, adblockerListSource2, z2, numberOfPartsForDownload2, an1Var2, new AtomicBoolean(false))) {
                    AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                }
                adblockerListSource2.setLocalFileExists(d43.m4423(adblockerListSource2.getLocalPath(true)));
                if (!this.multiCall.f2793.get()) {
                    mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(adblockerListSource2);
                }
            }
            if (!r6 || !AdblockerSourceManagementActivity.this.parsingRequired.get()) {
                return null;
            }
            this.rebuildRequested = true;
            if (!r7) {
                return null;
            }
            d43.m4567(AdblockerSourceManagementActivity.this.getApplicationContext()).m7953(System.currentTimeMillis());
            return null;
        }

        @Override // i.kr0
        public void onCancelled2() {
            try {
                this.multiCall.m3522();
            } catch (Throwable unused) {
            }
            super.onCancelled2();
        }

        @Override // i.kr0, i.xg0
        public void onCleanup() {
            try {
                this.multiCall.f2794.m5446();
            } catch (Throwable unused) {
            }
            super.onCleanup();
        }

        @Override // i.kr0, i.xg0
        public void onPostExecute(Void r2) {
            AdblockerSourceManagementActivity.this.adapter.notifyDataSetChanged();
            AdblockerSourceManagementActivity.this.setTotalCount();
            super.onPostExecute(r2);
            boolean z = this.rebuildRequested;
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            if (z) {
                adblockerSourceManagementActivity.requestRebuild();
            } else {
                d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class AdblockerSourceListAdapter extends androidx.recyclerview.widget.m {
        private int lastSortId = 0;
        private final List<AdblockerListSource> originalValues;
        private final List<AdblockerListSource> values;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class ViewHolder extends androidx.recyclerview.widget.y {
            public View action;
            public TextView count;
            public TextView date;
            public ImageView icon;
            public TextView name;
            public TextView size;
            public ESwitch toggle;

            /* compiled from: RBMods */
            /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$AdblockerSourceListAdapter$ViewHolder$1 */
            /* loaded from: classes.dex */
            public class AnonymousClass1 extends bb1 {
                final /* synthetic */ AdblockerListSource val$value;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(c01 c01Var, AdblockerListSource adblockerListSource) {
                    super(c01Var);
                    r3 = adblockerListSource;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(r3);
                    return null;
                }

                @Override // i.bb1
                public void onSuccess2(Void r1) {
                }
            }

            public ViewHolder(View view) {
                super(view);
                this.icon = (ImageView) view.findViewById(R.id.icon);
                this.name = (TextView) view.findViewById(R.id.name);
                this.count = (TextView) view.findViewById(R.id.count);
                this.size = (TextView) view.findViewById(R.id.size);
                this.date = (TextView) view.findViewById(R.id.date);
                this.toggle = (ESwitch) view.findViewById(R.id.toggle);
                this.action = view.findViewById(R.id.action);
                this.toggle.setOnCheckedChangeListener(new b(this, 0));
                this.action.setOnClickListener(new c(this, 0));
                view.setOnClickListener(new c(this, 1));
            }

            public void lambda$new$0(CompoundButton compoundButton, boolean z) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    AdblockerListSource adblockerListSource = (AdblockerListSource) AdblockerSourceListAdapter.this.values.get(adapterPosition);
                    if (adblockerListSource.isProgrammaticChange()) {
                        return;
                    }
                    if (AdblockerSourceManagementActivity.this.rebuilding) {
                        adblockerListSource.setProgrammaticChange(true);
                        compoundButton.setChecked(!z);
                        adblockerListSource.setProgrammaticChange(false);
                        return;
                    }
                    adblockerListSource.setEnabled(z);
                    AdblockerSourceManagementActivity.this.setTotalCount();
                    int sourceType = adblockerListSource.getSourceType();
                    HashMap hashMap = v4.f14974;
                    if (sourceType == 1) {
                        d43.m4465(z);
                    } else {
                        new bb1(AdblockerSourceManagementActivity.this) { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.AdblockerSourceListAdapter.ViewHolder.1
                            final /* synthetic */ AdblockerListSource val$value;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(c01 c01Var, AdblockerListSource adblockerListSource2) {
                                super(c01Var);
                                r3 = adblockerListSource2;
                            }

                            @Override // i.xg0
                            public Void doInBackground() {
                                mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(r3);
                                return null;
                            }

                            @Override // i.bb1
                            public void onSuccess2(Void r1) {
                            }
                        }.execute(AdblockerSourceManagementActivity.SOURCE_WRITES);
                    }
                }
            }

            public /* synthetic */ void lambda$new$1(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition == -1 || AdblockerSourceManagementActivity.this.rebuilding) {
                    return;
                }
                AdblockerSourceListAdapter adblockerSourceListAdapter = AdblockerSourceListAdapter.this;
                AdblockerSourceManagementActivity.this.showFilterSourceMenu(view, adapterPosition, (AdblockerListSource) adblockerSourceListAdapter.values.get(adapterPosition));
            }

            public /* synthetic */ void lambda$new$2(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition == -1 || AdblockerSourceManagementActivity.this.rebuilding) {
                    return;
                }
                AdblockerSourceListAdapter adblockerSourceListAdapter = AdblockerSourceListAdapter.this;
                AdblockerSourceManagementActivity.this.showFilterSourceInfo(this.action, adapterPosition, (AdblockerListSource) adblockerSourceListAdapter.values.get(adapterPosition));
            }
        }

        public AdblockerSourceListAdapter(List<AdblockerListSource> list) {
            this.values = new ArrayList(list);
            this.originalValues = list;
        }

        public static /* synthetic */ int lambda$remove$0(Pair pair, Pair pair2) {
            return ((Integer) pair2.getKey()).compareTo((Integer) pair.getKey());
        }

        public void add(AdblockerListSource adblockerListSource) {
            this.originalValues.add(adblockerListSource);
            this.values.add(adblockerListSource);
            notifyItemInserted(this.values.size() - 1);
            MyAppCompatActivity.setVisibility(AdblockerSourceManagementActivity.this.noRecord, this.values.size() == 0 ? 0 : 8);
            AdblockerSourceManagementActivity.this.setTotalCount();
        }

        public void clear() {
            int size = this.values.size();
            this.values.clear();
            this.originalValues.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            AdblockerSourceManagementActivity.this.setTotalCount();
        }

        public void destroy() {
            this.values.clear();
            this.originalValues.clear();
        }

        public boolean exists(String str, String str2, int i2) {
            for (AdblockerListSource adblockerListSource : this.originalValues) {
                if (i2 == adblockerListSource.getSourceType() && (str == null || !str.equals(adblockerListSource.getUuid()))) {
                    if (d43.m4273(str2, adblockerListSource.getSourceUrl())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.values.size();
        }

        public Pair<Integer, AdblockerListSource> getManualFilterSource() {
            AdblockerListSource adblockerListSource;
            Iterator<AdblockerListSource> it = this.originalValues.iterator();
            while (true) {
                if (!it.hasNext()) {
                    adblockerListSource = null;
                    break;
                }
                adblockerListSource = it.next();
                int sourceType = adblockerListSource.getSourceType();
                HashMap hashMap = v4.f14974;
                if (sourceType == 1) {
                    break;
                }
            }
            if (adblockerListSource == null) {
                return null;
            }
            int indexOf = this.values.indexOf(adblockerListSource);
            return indexOf != -1 ? new Pair<>(Integer.valueOf(indexOf), adblockerListSource) : new Pair<>(null, adblockerListSource);
        }

        public int getNextSortId() {
            int i2 = this.lastSortId + 1;
            this.lastSortId = i2;
            return i2;
        }

        public List<AdblockerListSource> getOriginalValues() {
            return this.originalValues;
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(ViewHolder viewHolder, int i2) {
            AdblockerListSource adblockerListSource = this.values.get(i2);
            ImageView imageView = viewHolder.icon;
            int sourceType = adblockerListSource.getSourceType();
            boolean isDarkTheme = AdblockerSourceManagementActivity.this.isDarkTheme();
            LinkedHashMap linkedHashMap = rz0.O;
            HashMap hashMap = v4.f14974;
            imageView.setImageResource(sourceType == 1 ? isDarkTheme ? R.drawable.ic_action_edit_regular_dark : R.drawable.ic_action_edit_regular_light : sourceType == 3 ? isDarkTheme ? R.drawable.ic_file_dark : R.drawable.ic_file_light : sourceType == 2 ? isDarkTheme ? R.drawable.ic_action_web_dark : R.drawable.ic_action_web_light : isDarkTheme ? R.drawable.ic_action_other_dark : R.drawable.ic_action_other_light);
            viewHolder.name.setText(adblockerListSource.getName());
            viewHolder.date.setText(rz0.m8985(AdblockerSourceManagementActivity.this, d43.m4493(adblockerListSource.getLocalLastUpdated())));
            viewHolder.count.setText(AdblockerSourceManagementActivity.this.getString(R.string.filters_x, Integer.valueOf(adblockerListSource.getTotalFilterCount())));
            if (adblockerListSource.getSourceType() == 1) {
                viewHolder.size.setText((CharSequence) null);
            } else {
                boolean isLocalFileExists = adblockerListSource.isLocalFileExists();
                TextView textView = viewHolder.size;
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                textView.setText(isLocalFileExists ? adblockerSourceManagementActivity.getString(R.string.size_x, d43.m4704(adblockerListSource.getLocalSize(), null, 1, false)) : adblockerSourceManagementActivity.getString(R.string.size_x, "N/A"));
            }
            adblockerListSource.setProgrammaticChange(true);
            viewHolder.toggle.setChecked(adblockerListSource.isEnabled());
            adblockerListSource.setProgrammaticChange(false);
            viewHolder.itemView.setEnabled(!AdblockerSourceManagementActivity.this.rebuilding);
            viewHolder.toggle.setEnabled(!AdblockerSourceManagementActivity.this.rebuilding);
            viewHolder.action.setEnabled(!AdblockerSourceManagementActivity.this.rebuilding);
        }

        @Override // androidx.recyclerview.widget.m
        public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i2) {
            return new ViewHolder(AdblockerSourceManagementActivity.this.getLayoutInflater().inflate(R.layout.row_adblocker_source_list, viewGroup, false));
        }

        public void remove(int i2) {
            this.originalValues.remove(this.values.remove(i2));
            notifyItemRemoved(i2);
            AdblockerSourceManagementActivity.this.setTotalCount();
        }

        public void remove(List<Pair<Integer, AdblockerListSource>> list) {
            if (list == null || list.size() == 0) {
                return;
            }
            Collections.sort(list, new i.k1(2));
            Iterator<Pair<Integer, AdblockerListSource>> it = list.iterator();
            while (it.hasNext()) {
                int intValue = it.next().getKey().intValue();
                this.originalValues.remove(this.values.remove(intValue));
                notifyItemRemoved(intValue);
            }
            AdblockerSourceManagementActivity.this.setTotalCount();
        }

        public void replace(List<AdblockerListSource> list) {
            int size = this.values.size();
            this.values.clear();
            this.originalValues.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (list != null && list.size() > 0) {
                this.originalValues.addAll(list);
            }
            search(AdblockerSourceManagementActivity.this.lastSearchString);
            AdblockerSourceManagementActivity.this.setTotalCount();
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
                Locale locale = AdblockerSourceManagementActivity.this.getResources().getConfiguration().locale;
                String lowerCase = str.toLowerCase(Locale.ROOT);
                String lowerCase2 = str.toLowerCase(locale);
                ArrayList arrayList = new ArrayList(this.originalValues.size());
                for (AdblockerListSource adblockerListSource : this.originalValues) {
                    if ((adblockerListSource.getName() != null && adblockerListSource.getName().toLowerCase(locale).contains(lowerCase2)) || (adblockerListSource.getSourceUrl() != null && adblockerListSource.getSourceUrl().toLowerCase(Locale.ROOT).contains(lowerCase))) {
                        arrayList.add(adblockerListSource);
                    }
                }
                this.values.addAll(arrayList);
                arrayList.clear();
            }
            if (this.values.size() > 0) {
                notifyItemRangeInserted(0, this.values.size());
            }
            MyAppCompatActivity.setVisibility(AdblockerSourceManagementActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
        }

        public void setLastSortId(int i2) {
            this.lastSortId = i2;
        }

        public void update(int i2, AdblockerListSource adblockerListSource) {
            AdblockerListSource adblockerListSource2 = this.values.get(i2);
            if (adblockerListSource2 != adblockerListSource) {
                this.values.set(i2, adblockerListSource);
                int indexOf = this.originalValues.indexOf(adblockerListSource2);
                if (indexOf != -1) {
                    this.originalValues.set(indexOf, adblockerListSource);
                }
            }
            notifyItemChanged(i2);
            AdblockerSourceManagementActivity.this.setTotalCount();
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class InitData extends xg0 {
        private int generation;
        private final AtomicInteger lastSortId = new AtomicInteger(0);
        private int listGeneration;
        private boolean owedNow;
        private boolean rebuildingNow;
        private boolean showFilterSettings;

        public InitData() {
        }

        public /* synthetic */ void lambda$onError$0(DialogInterface dialogInterface) {
            AdblockerSourceManagementActivity.this.finish();
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0043  */
        @Override // i.xg0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public List<AdblockerListSource> doInBackground() {
            boolean z;
            boolean m10485 = CheckAppVersion.m10485(AdblockerSourceManagementActivity.this.getApplicationContext());
            this.rebuildingNow = m10485;
            boolean z2 = false;
            if (!m10485) {
                Context applicationContext = AdblockerSourceManagementActivity.this.getApplicationContext();
                if (d43.m4566(applicationContext).m7599(0L, "ab_rebuild_wanted") > d43.m4566(applicationContext).m7599(0L, "ab_rebuild_done")) {
                    z = true;
                    this.owedNow = z;
                    if (!d43.m4567(AdblockerSourceManagementActivity.this.getApplicationContext()).f11164) {
                        d43.m4567(AdblockerSourceManagementActivity.this.getApplicationContext()).f11164 = true;
                        d43.m4566(d43.f4112).m7591("cabs_shown_n", true);
                    }
                    if (!this.rebuildingNow && !d43.m4567(AdblockerSourceManagementActivity.this.getApplicationContext()).f11161) {
                        z2 = true;
                    }
                    this.showFilterSettings = z2;
                    if (z2) {
                        d43.m4567(AdblockerSourceManagementActivity.this.getApplicationContext()).f11161 = true;
                        d43.m4566(d43.f4112).m7591("abau_shown", true);
                    }
                    return AdblockerSourceManagementActivity.this.getSourcesFromDataBase(this.lastSortId);
                }
            }
            z = false;
            this.owedNow = z;
            if (!d43.m4567(AdblockerSourceManagementActivity.this.getApplicationContext()).f11164) {
            }
            if (!this.rebuildingNow) {
                z2 = true;
            }
            this.showFilterSettings = z2;
            if (z2) {
            }
            return AdblockerSourceManagementActivity.this.getSourcesFromDataBase(this.lastSortId);
        }

        @Override // i.xg0
        public void onError(Throwable th) {
            if (AdblockerSourceManagementActivity.this.isActivityDestroyed() || this.listGeneration != AdblockerSourceManagementActivity.this.sourceListGeneration) {
                return;
            }
            MyAppCompatActivity.setVisibility(AdblockerSourceManagementActivity.this.mProgressBar, 8);
            new ei1(AdblockerSourceManagementActivity.this).canceledOnTouchOutside(false).title(R.string.title_error).content(d43.m4429(th.getMessage(), AdblockerSourceManagementActivity.this.getString(R.string.loading_failed))).positiveText(R.string.close).dismissListener(new i.i(this, 1)).show();
        }

        @Override // i.xg0
        public void onPostExecute(List<AdblockerListSource> list) {
            boolean z;
            if (AdblockerSourceManagementActivity.this.isActivityDestroyed() || this.listGeneration != AdblockerSourceManagementActivity.this.sourceListGeneration) {
                return;
            }
            MyAppCompatActivity.setVisibility(AdblockerSourceManagementActivity.this.mProgressBar, 8);
            MyAppCompatActivity.setVisibility(AdblockerSourceManagementActivity.this.total_count, 0);
            MyAppCompatActivity.setVisibility(AdblockerSourceManagementActivity.this.fab, 0);
            AdblockerSourceManagementActivity.this.adapter.setLastSortId(this.lastSortId.get());
            AdblockerSourceManagementActivity.this.adapter.replace(list);
            AdblockerSourceManagementActivity.this.setSourceStateBaseline(list);
            boolean z2 = this.generation == AdblockerSourceManagementActivity.this.rebuildStateGeneration;
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            if (z2) {
                adblockerSourceManagementActivity.rebuildOwed = this.owedNow;
                z = this.rebuildingNow;
            } else {
                z = adblockerSourceManagementActivity.rebuilding;
            }
            if (!z && (this.showFilterSettings || AdblockerSourceManagementActivity.this.forceShowAutoUpdateMessage)) {
                AdblockerSourceManagementActivity.this.forceShowAutoUpdateMessage = false;
                AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
                idm.internet.download.manager.a.m10886(adblockerSourceManagementActivity2, adblockerSourceManagementActivity2.parsingRequired);
            }
            AdblockerSourceManagementActivity.this.setRebuilding(z);
        }

        @Override // i.xg0
        public void onPreExecute() {
            AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
            int i2 = adblockerSourceManagementActivity.rebuildStateGeneration + 1;
            adblockerSourceManagementActivity.rebuildStateGeneration = i2;
            this.generation = i2;
            AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
            int i3 = adblockerSourceManagementActivity2.sourceListGeneration + 1;
            adblockerSourceManagementActivity2.sourceListGeneration = i3;
            this.listGeneration = i3;
            MyAppCompatActivity.setVisibility(AdblockerSourceManagementActivity.this.mProgressBar, 0);
            MyAppCompatActivity.setVisibility(AdblockerSourceManagementActivity.this.total_count, 8);
            MyAppCompatActivity.setVisibility(AdblockerSourceManagementActivity.this.noRecord, 8);
            MyAppCompatActivity.setVisibility(AdblockerSourceManagementActivity.this.fab, 8);
            AdblockerSourceManagementActivity.this.adapter.clear();
        }
    }

    public void checkRebuildState() {
        int i2 = this.rebuildStateGeneration + 1;
        this.rebuildStateGeneration = i2;
        new xg0() { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.11
            final /* synthetic */ int val$generation;

            public AnonymousClass11(int i22) {
                r2 = i22;
            }

            @Override // i.xg0
            public Boolean doInBackground() {
                return Boolean.valueOf(CheckAppVersion.m10485(AdblockerSourceManagementActivity.this.getApplicationContext()));
            }

            @Override // i.xg0
            public void onPostExecute(Boolean bool) {
                if (AdblockerSourceManagementActivity.this.isActivityDestroyed() || r2 != AdblockerSourceManagementActivity.this.rebuildStateGeneration) {
                    return;
                }
                if (!AdblockerSourceManagementActivity.this.rebuilding || bool.booleanValue()) {
                    AdblockerSourceManagementActivity.this.setRebuilding(bool.booleanValue());
                } else {
                    new InitData().execute(AdblockerSourceManagementActivity.SOURCE_WRITES);
                }
            }
        }.execute();
    }

    private void copyFilterSourceLinks(List<AdblockerListSource> list) {
        String string;
        StringBuilder sb = new StringBuilder();
        for (AdblockerListSource adblockerListSource : list) {
            int sourceType = adblockerListSource.getSourceType();
            HashMap hashMap = v4.f14974;
            if (sourceType == 2 || adblockerListSource.getSourceType() == 3) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(adblockerListSource.getSourceUrl());
            }
        }
        if (sb.length() == 0) {
            string = getString(R.string.nothing_to_x, getString(R.string.copy));
        } else {
            if (d43.m4371(this, sb, false)) {
                d43.m4244(this, getString(R.string.message_link_copied), 1);
                return;
            }
            string = getString(R.string.unable_to_copy_text);
        }
        d43.m4315(this, string, 1);
    }

    private CharSequence getAddFilterSourceWarning() {
        int i2 = 0;
        int i3 = 0;
        for (AdblockerListSource adblockerListSource : this.adapter.getOriginalValues()) {
            if (adblockerListSource.isEnabled()) {
                i3 += adblockerListSource.getTotalFilterCount();
                int sourceType = adblockerListSource.getSourceType();
                HashMap hashMap = v4.f14974;
                if (sourceType != 1) {
                    i2++;
                }
            }
        }
        return idm.internet.download.manager.a.m10851(i2, i3, this, false);
    }

    public CharSequence getDownloadingText(AdblockerListSource adblockerListSource) {
        return TextUtils.concat(getString(R.string.downloading), " ", adblockerListSource.getName());
    }

    private static int getFilterSourceState(AdblockerListSource adblockerListSource) {
        boolean isEnabled = adblockerListSource.isEnabled();
        return adblockerListSource.isTrusted() ? (isEnabled ? 1 : 0) | 2 : isEnabled ? 1 : 0;
    }

    public List<AdblockerListSource> getSourcesFromDataBase(AtomicInteger atomicInteger) {
        ArrayList arrayList = new ArrayList();
        AdblockerListSource adblockerListSource = new AdblockerListSource(AdblockerListSource.MANUAL_FILTER_SOURCE_UUID, 0);
        HashMap hashMap = v4.f14974;
        AdblockerListSource localLastUpdated = adblockerListSource.setSourceType(1).setName(getString(R.string.manual_filters)).setEnabled(d43.m4265()).setTrusted(true).setLocalLastUpdated(d43.m4575());
        zj0 m8972 = rz0.m8972(getApplicationContext());
        if (m8972 != null) {
            localLastUpdated.setTotalFilterCount(m8972.m10383());
        }
        arrayList.add(localLastUpdated);
        arrayList.addAll(mz.m7342(getApplicationContext()).m7367(atomicInteger));
        return arrayList;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0054, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean isManualParseRequiredBasedOnStateOnExit() {
        if (this.filterSourceStateCache.size() == 0) {
            return false;
        }
        Iterator<AdblockerListSource> it = this.adapter.getOriginalValues().iterator();
        while (true) {
            if (it.hasNext()) {
                AdblockerListSource next = it.next();
                if (next.isOneDMSource()) {
                    Integer num = this.filterSourceStateCache.get(next.getUuid());
                    if (num == null || num.intValue() == getFilterSourceState(next)) {
                        return false;
                    }
                }
            } else {
                Integer num2 = this.filterSourceStateCache.get(d43.f4098);
                if (num2 == null || (num2.intValue() & 1) == 0) {
                    return false;
                }
            }
        }
    }

    private boolean isParseRequiredBasedOnStateOnExit() {
        Integer num;
        if (this.filterSourceStateCache.size() == 0) {
            return false;
        }
        for (AdblockerListSource adblockerListSource : this.adapter.getOriginalValues()) {
            int sourceType = adblockerListSource.getSourceType();
            HashMap hashMap = v4.f14974;
            if (sourceType != 1 && !adblockerListSource.isOneDMSource() && (num = this.filterSourceStateCache.get(adblockerListSource.getUuid())) != null && num.intValue() != getFilterSourceState(adblockerListSource)) {
                return true;
            }
        }
        return false;
    }

    private boolean isRebuildRequired() {
        return this.parsingRequired.get() || this.rebuildOwed || isParseRequiredBasedOnStateOnExit();
    }

    public /* synthetic */ void lambda$onBackPressed$15() {
        super.onBackPressed();
    }

    public /* synthetic */ void lambda$onCreate$0(View view) {
        showParseFilterConfirmationIfRequired(new o4(this, 1));
    }

    public /* synthetic */ void lambda$onCreate$1(View view) {
        rebuildOrConfirmIfUnchanged();
    }

    public /* synthetic */ void lambda$rebuildOrConfirmIfUnchanged$14(mi1 mi1Var, m30 m30Var) {
        if (idm.internet.download.manager.a.m10875(this)) {
            return;
        }
        requestRebuild();
    }

    public boolean lambda$setOnClickCopyOptionListener$31(TextView textView, String str, MenuItem menuItem) {
        if (menuItem.getItemId() == 1) {
            if (d43.m4371(getApplicationContext(), textView.getText(), false)) {
                d43.m4244(getApplicationContext(), getString(R.string.x_copied_to_clipboard, str), 1);
            } else {
                d43.m4315(getApplicationContext(), getString(R.string.unable_to_copy_x, str), 1);
            }
        }
        return true;
    }

    public /* synthetic */ void lambda$setOnClickCopyOptionListener$32(TextView textView, String str, View view) {
        PopupMenu popupMenu = new PopupMenu(this, textView);
        popupMenu.getMenu().add(1, 1, 1, getBoldString(R.string.copy_x_clipboard, str));
        popupMenu.setOnMenuItemClickListener(new i.m1(this, textView, str, 2));
        popupMenu.show();
    }

    public static /* synthetic */ boolean lambda$showAddOrEditFiltersDialog$10(EditText editText, int i2, int i3, Intent intent) {
        if (i2 != 123) {
            return false;
        }
        if (i3 != -1) {
            return true;
        }
        String stringExtra = intent.getStringExtra("result");
        if (TextUtils.isEmpty(stringExtra)) {
            return true;
        }
        editText.setEnabled(true);
        editText.setText(stringExtra);
        editText.setSelection(editText.length());
        return true;
    }

    public /* synthetic */ void lambda$showAddOrEditFiltersDialog$11(EditText editText, DialogInterface dialogInterface) {
        setActivityResultListener(new p4(editText, 0));
    }

    public static /* synthetic */ void lambda$showAddOrEditFiltersDialog$6(TextView textView, EditText editText, View view, RadioGroup radioGroup, int i2) {
        if (i2 == R.id.online_source) {
            MyAppCompatActivity.setVisibility(textView, 8);
        } else {
            if (i2 == R.id.local_source) {
                MyAppCompatActivity.setVisibility(textView, 8);
                MyAppCompatActivity.setVisibility(editText, 8);
                MyAppCompatActivity.setVisibility(view, 0);
                return;
            }
            MyAppCompatActivity.setVisibility(textView, 0);
        }
        MyAppCompatActivity.setVisibility(editText, 0);
        MyAppCompatActivity.setVisibility(view, 8);
    }

    public /* synthetic */ void lambda$showAddOrEditFiltersDialog$7(View view) {
        startActivityForResult(new Intent(this, (Class<?>) FolderPicker.class).putExtra("ext_disable_finish_anim", true).putExtra("type", me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_tooltipForegroundColor), me.zhanghai.android.materialprogressbar.R.styleable.AppCompatTheme_windowFixedWidthMinor);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void lambda$showAddOrEditFiltersDialog$9(EditText editText, RadioButton radioButton, RadioButton radioButton2, TextView textView, AdblockerListSource adblockerListSource, EditText editText2, EditText editText3, CheckBox checkBox, CheckBox checkBox2, CheckBox checkBox3, int i2, mi1 mi1Var, m30 m30Var) {
        String m4519;
        String string;
        String str;
        RadioButton radioButton3;
        String string2;
        if (idm.internet.download.manager.a.m10875(this)) {
            return;
        }
        String trimmedText = MyAppCompatActivity.getTrimmedText(editText);
        int i3 = 3;
        RadioButton radioButton4 = null;
        if (radioButton.isChecked() || radioButton2.isChecked()) {
            String uuid = adblockerListSource != null ? adblockerListSource.getUuid() : null;
            if (radioButton.isChecked()) {
                m4519 = d43.m4519(MyAppCompatActivity.getTrimmedText(editText2), "/");
                if (TextUtils.isEmpty(m4519)) {
                    string2 = getString(R.string.invalid_url);
                } else {
                    AdblockerSourceListAdapter adblockerSourceListAdapter = this.adapter;
                    HashMap hashMap = v4.f14974;
                    if (adblockerSourceListAdapter.exists(uuid, m4519, 2)) {
                        string2 = getString(R.string.filter_source_already_exists);
                    }
                }
                str = string2;
                radioButton3 = editText2;
                radioButton3.setError(str);
                radioButton4 = radioButton3;
            } else {
                m4519 = d43.m4519(MyAppCompatActivity.getTrimmedText(editText3), "/");
                if (TextUtils.isEmpty(m4519)) {
                    string = getString(R.string.invalid_path);
                } else {
                    AdblockerSourceListAdapter adblockerSourceListAdapter2 = this.adapter;
                    HashMap hashMap2 = v4.f14974;
                    if (adblockerSourceListAdapter2.exists(uuid, m4519, 3)) {
                        string = getString(R.string.filter_source_already_exists);
                    }
                }
                str = string;
                radioButton3 = editText3;
                radioButton3.setError(str);
                radioButton4 = radioButton3;
            }
        } else {
            MyAppCompatActivity.setVisibility(textView, 0);
            m4519 = null;
            radioButton4 = radioButton;
        }
        if (radioButton4 != null) {
            d43.m4486(radioButton4);
            return;
        }
        boolean z = checkBox.isChecked() && (adblockerListSource == null || !d43.m4273(adblockerListSource.getSourceUrl(), m4519));
        boolean isEmpty = TextUtils.isEmpty(trimmedText);
        boolean z2 = isEmpty && adblockerListSource != null && d43.m4273(adblockerListSource.getSourceUrl(), m4519);
        AdblockerListSource adblockerListSource2 = adblockerListSource != null ? adblockerListSource : new AdblockerListSource(UUID.randomUUID().toString(), this.adapter.getNextSortId());
        if (radioButton2.isChecked()) {
            HashMap hashMap3 = v4.f14974;
        } else {
            HashMap hashMap4 = v4.f14974;
            i3 = 2;
        }
        adblockerListSource2.setSourceType(i3);
        if (isEmpty) {
            trimmedText = ak0.m3512(m4519);
        }
        adblockerListSource2.setName(trimmedText);
        adblockerListSource2.setSourceUrl(m4519);
        adblockerListSource2.setEnabled(checkBox2.isChecked());
        adblockerListSource2.setTrusted(checkBox3.isChecked());
        adblockerListSource2.setLocalPath(d43.m4567(getApplicationContext()).m7846(adblockerListSource2.getUuid()));
        new kr0(this, true, -1, getDownloadingText(adblockerListSource2)) { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.8
            private final an1 multiCall = new an1();
            final /* synthetic */ AdblockerListSource val$adblockerListSource;
            final /* synthetic */ boolean val$downloadFilter;
            final /* synthetic */ int val$index;
            final /* synthetic */ boolean val$nameFromList;
            final /* synthetic */ boolean val$nameFromSavedList;
            final /* synthetic */ AdblockerListSource val$source;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass8(Activity this, boolean z3, int i22, CharSequence charSequence, boolean z22, AdblockerListSource adblockerListSource22, AdblockerListSource adblockerListSource3, boolean z4, boolean isEmpty2, int i23) {
                super(this, z3, i22, charSequence);
                r6 = z22;
                r7 = adblockerListSource22;
                r8 = adblockerListSource3;
                r9 = z4;
                r10 = isEmpty2;
                r11 = i23;
                this.multiCall = new an1();
            }

            @Override // i.xg0
            public Void doInBackground() {
                if (r6) {
                    AdblockerSourceManagementActivity.setNameFromListTitle(r7);
                }
                AdblockerListSource adblockerListSource3 = r8;
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                if (adblockerListSource3 != null) {
                    mz.m7342(adblockerSourceManagementActivity.getApplicationContext()).m7354(r7);
                } else if (!mz.m7342(adblockerSourceManagementActivity.getApplicationContext()).m7355(r7)) {
                    throw new Exception(AdblockerSourceManagementActivity.this.getString(R.string.filter_source_already_exists));
                }
                if (r9) {
                    AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
                    AdblockerListSource adblockerListSource22 = r7;
                    int numberOfPartsForDownload = d43.m4460(adblockerSourceManagementActivity2.getApplicationContext()).getNumberOfPartsForDownload();
                    an1 an1Var = this.multiCall;
                    LinkedHashMap linkedHashMap = rz0.O;
                    if (rz0.m8936(adblockerSourceManagementActivity2, adblockerListSource22, true, numberOfPartsForDownload, an1Var, new AtomicBoolean(false))) {
                        if (r10) {
                            AdblockerSourceManagementActivity.setNameFromListTitle(r7);
                        }
                        boolean isOneDMSource = r7.isOneDMSource();
                        AdblockerSourceManagementActivity adblockerSourceManagementActivity3 = AdblockerSourceManagementActivity.this;
                        if (isOneDMSource) {
                            adblockerSourceManagementActivity3.manualFilterState = !d43.m4265();
                        } else {
                            adblockerSourceManagementActivity3.parsingRequired.set(true);
                        }
                    }
                    if (!this.multiCall.f2793.get()) {
                        mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(r7);
                    }
                }
                AdblockerListSource adblockerListSource32 = r7;
                adblockerListSource32.setLocalFileExists(d43.m4423(adblockerListSource32.getLocalPath(true)));
                return null;
            }

            @Override // i.kr0
            public void onCancelled2() {
                try {
                    this.multiCall.m3522();
                } catch (Throwable unused) {
                }
                super.onCancelled2();
            }

            @Override // i.kr0, i.xg0
            public void onCleanup() {
                try {
                    this.multiCall.f2794.m5446();
                } catch (Throwable unused) {
                }
                super.onCleanup();
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r4) {
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
                AdblockerListSource adblockerListSource3 = r8;
                AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
                if (adblockerListSource3 != null) {
                    adblockerSourceManagementActivity2.adapter.update(r11, r8);
                } else {
                    adblockerSourceManagementActivity2.adapter.add(r7);
                }
                super.onPostExecute(r4);
            }
        }.execute();
        mi1Var.dismiss();
    }

    public static /* synthetic */ boolean lambda$showDeleteCacheDialog$4(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return true;
    }

    public /* synthetic */ void lambda$showDeleteCacheDialog$5(List list, mi1 mi1Var, m30 m30Var) {
        if (idm.internet.download.manager.a.m10875(this)) {
            return;
        }
        new kr0(this, true) { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.6
            private boolean rebuildRequested;
            final /* synthetic */ List val$filterList;
            final /* synthetic */ boolean val$rebuildEngine;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass6(Activity this, boolean z, List list2, boolean z2) {
                super(this, z, -1);
                r4 = list2;
                r5 = z2;
            }

            @Override // i.xg0
            public Void doInBackground() {
                boolean z;
                Throwable th;
                if (r4.size() != 1 || !((AdblockerListSource) r4.get(0)).isOneDMSource()) {
                    Iterator it = r4.iterator();
                    boolean z2 = false;
                    while (true) {
                        if (!it.hasNext()) {
                            this.rebuildRequested = r5;
                            break;
                        }
                        AdblockerListSource adblockerListSource = (AdblockerListSource) it.next();
                        try {
                        } catch (Throwable th2) {
                            z = z2;
                            th = th2;
                        }
                        if (isCancelled()) {
                            if (!z2) {
                                break;
                            }
                            AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                            break;
                        }
                        String localPath = adblockerListSource.getLocalPath(true);
                        int sourceType = adblockerListSource.getSourceType();
                        HashMap hashMap = v4.f14974;
                        if (sourceType == 2 || adblockerListSource.getSourceType() == 3) {
                            if (!TextUtils.isEmpty(localPath)) {
                                lx0 lx0Var = new lx0(localPath);
                                if (lx0Var.m7014()) {
                                    try {
                                        if (!r5) {
                                            AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                                        }
                                        z2 = true;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        z = true;
                                        th.printStackTrace();
                                        z2 = z;
                                    }
                                }
                                lx0Var.m7000();
                                adblockerListSource.setTotalFilterCount(0).setLocalSize(0L).setLocalLastUpdated(0L).setLastStatusText("");
                                adblockerListSource.setLocalFileExists(lx0Var.m7014());
                                mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(adblockerListSource);
                            }
                        }
                    }
                } else {
                    AdblockerListSource adblockerListSource2 = (AdblockerListSource) r4.get(0);
                    String localPath2 = adblockerListSource2.getLocalPath(true);
                    int sourceType2 = adblockerListSource2.getSourceType();
                    HashMap hashMap2 = v4.f14974;
                    if ((sourceType2 == 2 || adblockerListSource2.getSourceType() == 3) && !TextUtils.isEmpty(localPath2)) {
                        lx0 lx0Var2 = new lx0(localPath2);
                        AdblockerSourceManagementActivity.this.manualFilterState = true ^ d43.m4265();
                        lx0Var2.m7000();
                        adblockerListSource2.setTotalFilterCount(0).setLocalSize(0L).setLocalLastUpdated(0L).setLastStatusText("");
                        adblockerListSource2.setLocalFileExists(lx0Var2.m7014());
                        mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(adblockerListSource2);
                        return null;
                    }
                }
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r2) {
                AdblockerSourceManagementActivity.this.adapter.notifyDataSetChanged();
                AdblockerSourceManagementActivity.this.setTotalCount();
                super.onPostExecute(r2);
                boolean z = this.rebuildRequested;
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                if (z) {
                    adblockerSourceManagementActivity.requestRebuild();
                } else {
                    d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
                }
            }
        }.execute();
    }

    public /* synthetic */ void lambda$showFilterSourceDeleteInfo$27(List list, mi1 mi1Var, m30 m30Var) {
        if (idm.internet.download.manager.a.m10875(this)) {
            return;
        }
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.16
            final /* synthetic */ List val$sources;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass16(c01 mi1Var2, List list2) {
                super(mi1Var2);
                r3 = list2;
            }

            @Override // i.xg0
            public List<Pair<Integer, AdblockerListSource>> doInBackground() {
                ArrayList arrayList = new ArrayList(r3.size());
                try {
                    for (Pair pair : r3) {
                        int sourceType = ((AdblockerListSource) pair.getValue()).getSourceType();
                        HashMap hashMap = v4.f14974;
                        if (sourceType == 2 || ((AdblockerListSource) pair.getValue()).getSourceType() == 3) {
                            d43.m4406(((AdblockerListSource) pair.getValue()).getLocalPath(true));
                            mz m7342 = mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext());
                            AdblockerListSource adblockerListSource = (AdblockerListSource) pair.getValue();
                            om2 om2Var = (om2) m7342.f9939;
                            om2Var.getClass();
                            if (adblockerListSource != null && !TextUtils.isEmpty(adblockerListSource.getUuid()) && adblockerListSource.getSourceType() != 1) {
                                ((cz) om2Var.f10826).getWritableDatabase().delete("adblocker_filter_source_details", "uuid = ?", new String[]{adblockerListSource.getUuid()});
                            }
                            arrayList.add(pair);
                            if (r3.size() == 1 && ((AdblockerListSource) pair.getValue()).isOneDMSource()) {
                                AdblockerSourceManagementActivity.this.manualFilterState = !d43.m4265();
                            } else {
                                AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                            }
                        }
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                return arrayList;
            }

            @Override // i.bb1
            public void onSuccess2(List<Pair<Integer, AdblockerListSource>> list2) {
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
                AdblockerSourceManagementActivity.this.adapter.remove(list2);
            }
        }.execute();
    }

    public /* synthetic */ void lambda$showFilterSourceInfo$29(View view, int i2, AdblockerListSource adblockerListSource, mi1 mi1Var, m30 m30Var) {
        showFilterSourceMenu(view, i2, adblockerListSource);
    }

    public boolean lambda$showFilterSourceMenu$30(int i2, AdblockerListSource adblockerListSource, View view, MenuItem menuItem) {
        if (!idm.internet.download.manager.a.m10875(this)) {
            try {
                switch (menuItem.getItemId()) {
                    case R.id.action_add_manual_combined /* 2131361861 */:
                        showManualFilterSourceAddCombinedInfo(i2, adblockerListSource);
                        break;
                    case R.id.action_copy_link /* 2131361908 */:
                        copyFilterSourceLinks(Collections.singletonList(adblockerListSource));
                        break;
                    case R.id.action_copy_manual /* 2131361909 */:
                        showManualFilterSourceCopyInfo(i2, adblockerListSource);
                        break;
                    case R.id.action_delete /* 2131361918 */:
                        showFilterSourceDeleteInfo(Collections.singletonList(new Pair(Integer.valueOf(i2), adblockerListSource)));
                        break;
                    case R.id.action_delete_cache /* 2131361920 */:
                        showDeleteCacheDialog(Collections.singletonList(adblockerListSource), true);
                        break;
                    case R.id.action_delete_manual /* 2131361921 */:
                        showManualFilterSourceDeleteInfo(i2, adblockerListSource);
                        break;
                    case R.id.action_details /* 2131361923 */:
                        showFilterSourceInfo(view, i2, adblockerListSource);
                        break;
                    case R.id.action_edit /* 2131361939 */:
                        showAddOrEditFiltersDialog(i2, adblockerListSource);
                        break;
                    case R.id.action_edit_manual /* 2131361940 */:
                        startActivityForResult(new Intent(this, (Class<?>) ManualFilterSourceActivity.class), 1);
                        break;
                    case R.id.action_edit_manual_combined /* 2131361941 */:
                        showManualFilterSourceEditCombinedInfo(i2, adblockerListSource);
                        break;
                    case R.id.action_force_update /* 2131361963 */:
                        showUpdateFiltersDialog(Collections.singletonList(adblockerListSource), true, false, false);
                        break;
                    case R.id.action_manual_warning /* 2131361991 */:
                        showManualFiltersWarning();
                        break;
                    case R.id.action_save_manual /* 2131362047 */:
                        startActivityForResult(new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", 140), 2);
                        break;
                    case R.id.action_save_manual_high_priority /* 2131362048 */:
                        startActivityForResult(new Intent(this, (Class<?>) FolderPicker.class).putExtra("type", 140), 3);
                        break;
                    case R.id.action_share_link /* 2131362064 */:
                        shareFilterSourceLinks(Collections.singletonList(adblockerListSource));
                        break;
                    case R.id.action_share_manual /* 2131362066 */:
                        showManualFilterSourceShareInfo(i2, adblockerListSource);
                        break;
                    case R.id.action_update /* 2131362099 */:
                        showUpdateFiltersDialog(Collections.singletonList(adblockerListSource), false, false, false);
                        return true;
                    case R.id.action_view_source_file /* 2131362117 */:
                        d43.m4304(getApplicationContext(), adblockerListSource.getSourceUrl());
                        return true;
                    default:
                        return true;
                }
            } catch (Throwable th) {
                d43.m4315(this, th.getMessage(), 1);
            }
        }
        return true;
    }

    public static /* synthetic */ void lambda$showManualFilterSourceAddCombinedInfo$20(mi1 mi1Var, CharSequence charSequence) {
    }

    public /* synthetic */ void lambda$showManualFilterSourceAddCombinedInfo$22(AdblockerListSource adblockerListSource, int i2, mi1 mi1Var, m30 m30Var) {
        if (idm.internet.download.manager.a.m10875(this)) {
            return;
        }
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.14
            private boolean filtersAdded = false;
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ int val$index;
            final /* synthetic */ AdblockerListSource val$value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass14(mi1 mi1Var2, mi1 mi1Var22, AdblockerListSource adblockerListSource2, int i22) {
                super(mi1Var22);
                r3 = mi1Var22;
                r4 = adblockerListSource2;
                r5 = i22;
                this.filtersAdded = false;
            }

            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(AdblockerSourceManagementActivity.this.getApplicationContext());
                if (m8972 != null) {
                    String trimmedText = MyAppCompatActivity.getTrimmedText(r3.f9660);
                    if (!TextUtils.isEmpty(trimmedText)) {
                        String[] split = trimmedText.split("\r?\n");
                        LinkedHashSet linkedHashSet = new LinkedHashSet(split.length);
                        HashSet m10390 = m8972.m10390();
                        for (String str : split) {
                            String trim = str.trim();
                            if (!TextUtils.isEmpty(trim) && !m10390.contains(Integer.valueOf(trim.toUpperCase(Locale.ROOT).hashCode()))) {
                                linkedHashSet.add(trim);
                            }
                        }
                        m10390.clear();
                        r4.setLocalLastUpdated(m8972.m10386(linkedHashSet, false));
                        boolean z = linkedHashSet.size() > 0;
                        this.filtersAdded = z;
                        if (z) {
                            linkedHashSet.clear();
                            r4.setTotalFilterCount(m8972.m10383());
                            r4.setFullFilterText(null);
                        }
                    }
                } else {
                    mw.m7326("Unable to open database");
                }
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                if (this.filtersAdded) {
                    AdblockerSourceManagementActivity.this.manualFilterState = d43.m4265();
                    rz0.m9086(AdblockerSourceManagementActivity.this.getApplicationContext(), new ManualAdBlockRefreshEvent());
                    AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                    d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
                }
                AdblockerSourceManagementActivity.this.adapter.notifyItemChanged(r5);
                r3.dismiss();
            }
        }.execute();
    }

    public void lambda$showManualFilterSourceCopyInfo$24(AdblockerListSource adblockerListSource) {
        String string;
        if (TextUtils.isEmpty(adblockerListSource.getFullFilterText())) {
            string = getString(R.string.nothing_to_x, getString(R.string.copy));
        } else {
            if (d43.m4371(this, adblockerListSource.getFullFilterText(), false)) {
                d43.m4244(this, getString(R.string.message_text_copied), 1);
                return;
            }
            string = getString(R.string.unable_to_copy_text);
        }
        d43.m4315(this, string, 1);
    }

    public /* synthetic */ void lambda$showManualFilterSourceDeleteInfo$26(AdblockerListSource adblockerListSource, int i2, mi1 mi1Var, m30 m30Var) {
        if (idm.internet.download.manager.a.m10875(this)) {
            return;
        }
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.15
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ int val$index;
            final /* synthetic */ AdblockerListSource val$value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass15(mi1 mi1Var2, AdblockerListSource adblockerListSource2, int i22, mi1 mi1Var22) {
                super(mi1Var22);
                r3 = adblockerListSource2;
                r4 = i22;
                r5 = mi1Var22;
            }

            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(AdblockerSourceManagementActivity.this.getApplicationContext());
                if (m8972 != null) {
                    r3.setFullFilterText("");
                    r3.setLocalLastUpdated(m8972.m10386(null, true));
                    r3.setTotalFilterCount(0);
                } else {
                    mw.m7326("Unable to open database");
                }
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                AdblockerSourceManagementActivity.this.manualFilterState = d43.m4265();
                rz0.m9086(AdblockerSourceManagementActivity.this.getApplicationContext(), new ManualAdBlockRefreshEvent());
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
                AdblockerSourceManagementActivity.this.adapter.notifyItemChanged(r4);
                r5.dismiss();
            }
        }.execute();
    }

    public static /* synthetic */ void lambda$showManualFilterSourceEditCombinedInfo$16(mi1 mi1Var, CharSequence charSequence) {
    }

    public /* synthetic */ void lambda$showManualFilterSourceEditCombinedInfo$18(AdblockerListSource adblockerListSource, int i2, mi1 mi1Var, m30 m30Var) {
        if (idm.internet.download.manager.a.m10875(this)) {
            return;
        }
        new bb1(mi1Var) { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.13
            final /* synthetic */ mi1 val$dialog;
            final /* synthetic */ int val$index;
            final /* synthetic */ AdblockerListSource val$value;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass13(mi1 mi1Var2, AdblockerListSource adblockerListSource2, mi1 mi1Var22, int i22) {
                super(mi1Var22);
                r3 = adblockerListSource2;
                r4 = mi1Var22;
                r5 = i22;
            }

            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(AdblockerSourceManagementActivity.this.getApplicationContext());
                if (m8972 != null) {
                    r3.setFullFilterText(MyAppCompatActivity.getTrimmedText(r4.f9660));
                    String[] split = r3.getFullFilterText().split("\r?\n");
                    LinkedHashSet linkedHashSet = new LinkedHashSet(split.length);
                    for (String str : split) {
                        String trim = str.trim();
                        if (!TextUtils.isEmpty(trim)) {
                            linkedHashSet.add(trim);
                        }
                    }
                    r3.setLocalLastUpdated(m8972.m10386(linkedHashSet, true));
                    linkedHashSet.clear();
                    r3.setTotalFilterCount(m8972.m10383());
                } else {
                    mw.m7326("Unable to open database");
                }
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r3) {
                AdblockerSourceManagementActivity.this.manualFilterState = d43.m4265();
                rz0.m9086(AdblockerSourceManagementActivity.this.getApplicationContext(), new ManualAdBlockRefreshEvent());
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
                AdblockerSourceManagementActivity.this.adapter.notifyItemChanged(r5);
                r4.dismiss();
            }
        }.execute();
    }

    public void lambda$showManualFilterSourceEditCombinedInfo$19(AdblockerListSource adblockerListSource, int i2) {
        try {
            new ei1(this).title(R.string.edit_filters).showKeyboard(false).autoDismiss(false).canceledOnTouchOutside(false).inputType(1).input((CharSequence) getString(R.string.one_per_line), (CharSequence) adblockerListSource.getFullFilterText(), true, (hi1) new i.z0(25)).inputMatchParent(true).positiveText(getString(R.string.action_save)).negativeText(getString(R.string.action_cancel)).onNegative(new i.z0(26)).onPositive(new i4(this, adblockerListSource, i2, 2)).show();
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    public /* synthetic */ void lambda$showManualFilterSourceInfo$28(View view, int i2, AdblockerListSource adblockerListSource, mi1 mi1Var, m30 m30Var) {
        showFilterSourceMenu(view, i2, adblockerListSource);
    }

    public void lambda$showManualFilterSourceShareInfo$23(AdblockerListSource adblockerListSource) {
        if (TextUtils.isEmpty(adblockerListSource.getFullFilterText())) {
            d43.m4315(this, getString(R.string.nothing_to_x, getString(R.string.action_share)), 1);
        } else {
            shareText(adblockerListSource.getFullFilterText());
        }
    }

    public /* synthetic */ void lambda$showParseFilterConfirmationIfRequired$13(Runnable runnable, mi1 mi1Var, m30 m30Var) {
        requestRebuild();
        runnable.run();
    }

    public static /* synthetic */ boolean lambda$showResetDialog$2(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return true;
    }

    public /* synthetic */ void lambda$showResetDialog$3(mi1 mi1Var, m30 m30Var) {
        if (idm.internet.download.manager.a.m10875(this)) {
            return;
        }
        new kr0(this, true) { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.5
            private final AtomicInteger lastSortId = new AtomicInteger(0);
            private List<AdblockerListSource> sources;
            final /* synthetic */ boolean val$downloadFilters;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass5(Activity this, boolean z, boolean z2) {
                super(this, z, -1);
                r4 = z2;
                this.lastSortId = new AtomicInteger(0);
            }

            @Override // i.xg0
            public Void doInBackground() {
                Iterator<AdblockerListSource> it = AdblockerSourceManagementActivity.this.adapter.getOriginalValues().iterator();
                while (true) {
                    boolean z = true;
                    if (it.hasNext()) {
                        AdblockerListSource next = it.next();
                        try {
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        if (isCancelled()) {
                            break;
                        }
                        String localPath = next.getLocalPath(true);
                        int sourceType = next.getSourceType();
                        HashMap hashMap = v4.f14974;
                        if (sourceType == 2 || next.getSourceType() == 3) {
                            if (!TextUtils.isEmpty(localPath) && new lx0(localPath).m7000()) {
                                AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                            }
                        }
                    } else {
                        SQLiteDatabase writableDatabase = ((cz) ((om2) mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).f9939).f10826).getWritableDatabase();
                        if (writableDatabase.inTransaction()) {
                            z = false;
                        } else {
                            writableDatabase.beginTransaction();
                        }
                        try {
                            writableDatabase.delete("adblocker_filter_source_details", null, null);
                            om2.m7699(writableDatabase);
                            if (z) {
                                writableDatabase.setTransactionSuccessful();
                                writableDatabase.endTransaction();
                            }
                            this.sources = AdblockerSourceManagementActivity.this.getSourcesFromDataBase(this.lastSortId);
                        } catch (Throwable th2) {
                            if (z) {
                                writableDatabase.endTransaction();
                            }
                            throw th2;
                        }
                    }
                }
                return null;
            }

            @Override // i.kr0, i.xg0
            public void onPostExecute(Void r2) {
                super.onPostExecute(r2);
                AdblockerSourceManagementActivity.this.adapter.replace(this.sources);
                AdblockerSourceManagementActivity.this.setSourceStateBaseline(this.sources);
                AdblockerSourceManagementActivity.this.adapter.setLastSortId(this.lastSortId.get());
                AdblockerSourceManagementActivity.this.setTotalCount();
                boolean z = r4;
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                if (z) {
                    adblockerSourceManagementActivity.showUpdateFiltersDialog(adblockerSourceManagementActivity.adapter.getOriginalValues(), false, true, true);
                    return;
                }
                boolean z2 = adblockerSourceManagementActivity.parsingRequired.get();
                AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
                if (z2) {
                    adblockerSourceManagementActivity2.requestRebuild();
                } else {
                    d43.m4244(adblockerSourceManagementActivity2, adblockerSourceManagementActivity2.getString(R.string.success_action), 1);
                }
            }
        }.execute(SOURCE_WRITES);
    }

    private void loadManualFiltersAndRun(AdblockerListSource adblockerListSource, Runnable runnable) {
        if (adblockerListSource.getFullFilterText() == null) {
            new bb1(this) { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.12
                final /* synthetic */ AdblockerListSource val$manualFilterSource;
                final /* synthetic */ Runnable val$onLoad;

                /* compiled from: RBMods */
                /* renamed from: acr.browser.lightning.activity.AdblockerSourceManagementActivity$12$1 */
                /* loaded from: classes.dex */
                public class AnonymousClass1 implements xg1 {
                    final /* synthetic */ StringBuilder val$sb;

                    public AnonymousClass1(StringBuilder sb2) {
                        r2 = sb2;
                    }

                    @Override // i.xg1
                    public void processCosmeticFilter(String str) {
                        if (r2.length() > 0) {
                            r2.append("\n");
                        }
                        r2.append(str);
                    }

                    @Override // i.xg1
                    public void processNetworkFilter(String str) {
                        if (r2.length() > 0) {
                            r2.append("\n");
                        }
                        r2.append(str);
                    }

                    @Override // i.xg1
                    public void processNetworkHost(String str) {
                        if (r2.length() > 0) {
                            r2.append("\n");
                        }
                        r2.append(str);
                    }

                    @Override // i.xg1
                    public void totalCount(int i2) {
                        r3.setTotalFilterCount(i2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass12(c01 this, AdblockerListSource adblockerListSource2, Runnable runnable2) {
                    super(this);
                    r3 = adblockerListSource2;
                    r4 = runnable2;
                }

                @Override // i.xg0
                public Void doInBackground() {
                    StringBuilder sb2 = new StringBuilder();
                    zj0 m8972 = rz0.m8972(AdblockerSourceManagementActivity.this.getApplicationContext());
                    if (m8972 == null) {
                        return null;
                    }
                    m8972.m10389(new xg1() { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.12.1
                        final /* synthetic */ StringBuilder val$sb;

                        public AnonymousClass1(StringBuilder sb22) {
                            r2 = sb22;
                        }

                        @Override // i.xg1
                        public void processCosmeticFilter(String str) {
                            if (r2.length() > 0) {
                                r2.append("\n");
                            }
                            r2.append(str);
                        }

                        @Override // i.xg1
                        public void processNetworkFilter(String str) {
                            if (r2.length() > 0) {
                                r2.append("\n");
                            }
                            r2.append(str);
                        }

                        @Override // i.xg1
                        public void processNetworkHost(String str) {
                            if (r2.length() > 0) {
                                r2.append("\n");
                            }
                            r2.append(str);
                        }

                        @Override // i.xg1
                        public void totalCount(int i2) {
                            r3.setTotalFilterCount(i2);
                        }
                    }, this);
                    r3.setFullFilterText(sb22.toString());
                    sb22.setLength(0);
                    return null;
                }

                @Override // i.bb1
                public void onSuccess2(Void r1) {
                    r4.run();
                }
            }.execute();
        } else {
            runnable2.run();
        }
    }

    private void rebuildOrConfirmIfUnchanged() {
        if (isRebuildRequired()) {
            requestRebuild();
        } else {
            new ei1(this).canceledOnTouchOutside(false).title(R.string.confirm).content(R.string.q_rebuild_filter_engine_unchanged).positiveText(R.string.yes).negativeText(R.string.no).onPositive(new j4(this, 1)).show();
        }
    }

    private void refreshManualFiltersIfChanged() {
        try {
            if (this.manualFilterState != d43.m4265() || isManualParseRequiredBasedOnStateOnExit()) {
                this.manualFilterState = d43.m4265();
                this.filterSourceStateCache.remove(d43.f4098);
                for (AdblockerListSource adblockerListSource : this.adapter.getOriginalValues()) {
                    if (adblockerListSource.isOneDMSource()) {
                        this.filterSourceStateCache.put(adblockerListSource.getUuid(), Integer.valueOf(getFilterSourceState(adblockerListSource)));
                    }
                }
                rz0.m9086(getApplicationContext(), new ManualAdBlockRefreshEvent());
            }
        } catch (Throwable unused) {
        }
    }

    public void requestRebuild() {
        for (AdblockerListSource adblockerListSource : this.adapter.getOriginalValues()) {
            int sourceType = adblockerListSource.getSourceType();
            HashMap hashMap = v4.f14974;
            if (sourceType != 1 && !adblockerListSource.isOneDMSource()) {
                this.filterSourceStateCache.put(adblockerListSource.getUuid(), Integer.valueOf(getFilterSourceState(adblockerListSource)));
            }
        }
        this.parsingRequired.set(false);
        this.rebuildOwed = false;
        this.rebuildStateGeneration++;
        setRebuilding(true);
        new xg0() { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.10
            public AnonymousClass10() {
            }

            @Override // i.xg0
            public Boolean doInBackground() {
                return Boolean.valueOf(CheckAppVersion.m10483(AdblockerSourceManagementActivity.this.getApplicationContext()) == 0);
            }

            @Override // i.xg0
            public void onPostExecute(Boolean bool) {
                boolean booleanValue = bool.booleanValue();
                AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                if (booleanValue) {
                    d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.rebuilding_filters_background), 1);
                    return;
                }
                adblockerSourceManagementActivity.parsingRequired.set(true);
                AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
                d43.m4315(adblockerSourceManagementActivity2, adblockerSourceManagementActivity2.getString(R.string.rebuilding_filters_failed), 1);
                if (AdblockerSourceManagementActivity.this.isActivityDestroyed()) {
                    return;
                }
                AdblockerSourceManagementActivity.this.checkRebuildState();
            }
        }.execute(SOURCE_WRITES);
    }

    public static void setNameFromListTitle(AdblockerListSource adblockerListSource) {
        String m3515 = ak0.m3515(adblockerListSource.getLocalPath(true));
        if (m3515 != null) {
            adblockerListSource.setName(m3515);
        }
    }

    private void setOnClickCopyOptionListener(TextView textView, String str) {
        textView.setOnClickListener(new k4(this, textView, str, 0));
    }

    public void setRebuilding(boolean z) {
        boolean z2 = this.rebuilding != z;
        this.rebuilding = z;
        MyAppCompatActivity.setVisibility(this.mProgressBar, z ? 0 : 8);
        MyAppCompatActivity.setVisibility(this.fab, z ? 8 : 0);
        this.list.setAlpha(z ? 0.4f : 1.0f);
        if (z2) {
            this.adapter.notifyDataSetChanged();
        }
        setTotalCount();
        invalidateOptionsMenu();
    }

    public void setSourceStateBaseline(List<AdblockerListSource> list) {
        this.filterSourceStateCache.clear();
        for (AdblockerListSource adblockerListSource : list) {
            this.filterSourceStateCache.put(adblockerListSource.getUuid(), Integer.valueOf(getFilterSourceState(adblockerListSource)));
        }
    }

    public void setTotalCount() {
        TextView textView;
        String string;
        if (this.rebuilding) {
            textView = this.total_count;
            string = getString(R.string.rebuilding_filters_close_screen);
        } else {
            AdblockerSourceListAdapter adblockerSourceListAdapter = this.adapter;
            int i2 = 0;
            if (adblockerSourceListAdapter != null) {
                for (AdblockerListSource adblockerListSource : adblockerSourceListAdapter.getOriginalValues()) {
                    if (adblockerListSource.isEnabled()) {
                        i2 = adblockerListSource.getTotalFilterCount() + i2;
                    }
                }
            }
            textView = this.total_count;
            string = getString(R.string.total_active_filters_x, Integer.valueOf(i2));
        }
        MyAppCompatActivity.setText(textView, string);
    }

    private void shareFilterSourceLinks(List<AdblockerListSource> list) {
        StringBuilder sb = new StringBuilder();
        for (AdblockerListSource adblockerListSource : list) {
            int sourceType = adblockerListSource.getSourceType();
            HashMap hashMap = v4.f14974;
            if (sourceType == 2 || adblockerListSource.getSourceType() == 3) {
                if (sb.length() > 0) {
                    sb.append("\n");
                }
                sb.append(adblockerListSource.getSourceUrl());
            }
        }
        if (sb.length() == 0) {
            d43.m4315(this, getString(R.string.nothing_to_x, getString(R.string.action_share)), 1);
        } else {
            shareText(sb.toString());
        }
    }

    private void shareText(String str) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("text/plain");
            intent.putExtra("android.intent.extra.TEXT", str);
            startActivity(Intent.createChooser(intent, "Share"));
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    private void showAddOrEditFiltersDialog(final int i2, final AdblockerListSource adblockerListSource) {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_add_filter_source, (ViewGroup) null);
        final CheckBox checkBox = (CheckBox) inflate.findViewById(R.id.download);
        final CheckBox checkBox2 = (CheckBox) inflate.findViewById(R.id.enable);
        final CheckBox checkBox3 = (CheckBox) inflate.findViewById(R.id.trusted);
        final EditText editText = (EditText) inflate.findViewById(R.id.name);
        final RadioButton radioButton = (RadioButton) inflate.findViewById(R.id.online_source);
        final RadioButton radioButton2 = (RadioButton) inflate.findViewById(R.id.local_source);
        final TextView textView = (TextView) inflate.findViewById(R.id.source_error);
        RadioGroup radioGroup = (RadioGroup) inflate.findViewById(R.id.source_group);
        final EditText editText2 = (EditText) inflate.findViewById(R.id.source_url_online);
        final View findViewById = inflate.findViewById(R.id.source_url_local_ll);
        final EditText editText3 = (EditText) inflate.findViewById(R.id.source_url_local);
        TextView textView2 = (TextView) inflate.findViewById(R.id.warning);
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: i.n4
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup2, int i3) {
                AdblockerSourceManagementActivity.lambda$showAddOrEditFiltersDialog$6(textView, editText2, findViewById, radioGroup2, i3);
            }
        });
        int i3 = 0;
        if (adblockerListSource != null) {
            editText.setText(adblockerListSource.getName());
            int sourceType = adblockerListSource.getSourceType();
            HashMap hashMap = v4.f14974;
            if (sourceType == 3) {
                radioButton2.setChecked(true);
                editText3.setText(adblockerListSource.getSourceUrl());
            } else {
                radioButton.setChecked(true);
                editText2.setText(adblockerListSource.getSourceUrl());
            }
            checkBox2.setChecked(adblockerListSource.isEnabled());
            checkBox3.setChecked(adblockerListSource.isTrusted());
        } else {
            textView2.setText(getAddFilterSourceWarning());
            textView2.setTextColor(d43.m4483(getApplicationContext()));
            textView2.setVisibility(0);
        }
        inflate.findViewById(R.id.fmDestBrowse).setOnClickListener(new h4(this, 1));
        new ei1(this).title(adblockerListSource != null ? R.string.edit_filter_source : R.string.add_filter_source).autoDismiss(false).canceledOnTouchOutside(false).customView(inflate, false).positiveText(adblockerListSource != null ? R.string.action_edit : R.string.add).negativeText(R.string.action_cancel).onNegative(new i.z0(27)).onPositive(new li1() { // from class: i.t4
            @Override // i.li1
            public final void onClick(mi1 mi1Var, m30 m30Var) {
                AdblockerSourceManagementActivity.this.lambda$showAddOrEditFiltersDialog$9(editText, radioButton, radioButton2, textView, adblockerListSource, editText2, editText3, checkBox, checkBox2, checkBox3, i2, mi1Var, m30Var);
            }
        }).showListener(new u4(i3, this, editText3)).dismissListener(new DismissListener() { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.7
            public AnonymousClass7() {
            }

            @Override // acr.browser.lightning.view.DismissListener
            public void onDialogDismiss(DialogInterface dialogInterface) {
                AdblockerSourceManagementActivity.this.setActivityResultListener(null);
            }
        }).show();
    }

    private void showDeleteCacheDialog(List<AdblockerListSource> list, boolean z) {
        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(getBoldString(R.string.q_confirm_x, getString(R.string.delete_filter_cache))).items(getString(R.string.rebuild_filter_engine)).itemsCallbackMultiChoice(z ? null : new Integer[]{0}, new i.z0(23)).positiveText(R.string.yes).negativeText(R.string.no).onPositive(new l4(this, list, 1)).show();
    }

    private void showFilterSourceDeleteInfo(List<Pair<Integer, AdblockerListSource>> list) {
        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(list.size() > 1 ? R.string.q_delete_selected_records : R.string.q_delete_this_record).positiveText(getString(R.string.action_yes)).negativeText(getString(R.string.action_no)).onPositive(new l4(this, list, 0)).show();
    }

    public void showFilterSourceInfo(View view, int i2, AdblockerListSource adblockerListSource) {
        int sourceType = adblockerListSource.getSourceType();
        HashMap hashMap = v4.f14974;
        if (sourceType == 1) {
            showManualFilterSourceInfo(view, i2, adblockerListSource);
            return;
        }
        View inflate = getLayoutInflater().inflate(R.layout.dialog_adblocker_source, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.enabled);
        TextView textView2 = (TextView) inflate.findViewById(R.id.name);
        TextView textView3 = (TextView) inflate.findViewById(R.id.source_type);
        TextView textView4 = (TextView) inflate.findViewById(R.id.source_url);
        TextView textView5 = (TextView) inflate.findViewById(R.id.source_size);
        TextView textView6 = (TextView) inflate.findViewById(R.id.source_last_modified);
        TextView textView7 = (TextView) inflate.findViewById(R.id.cache_path);
        TextView textView8 = (TextView) inflate.findViewById(R.id.cache_size);
        TextView textView9 = (TextView) inflate.findViewById(R.id.cache_last_updated);
        TextView textView10 = (TextView) inflate.findViewById(R.id.last_status_text);
        TextView textView11 = (TextView) inflate.findViewById(R.id.filter_count);
        textView.setText(adblockerListSource.isEnabled() ? R.string.action_yes : R.string.action_no);
        textView2.setText(adblockerListSource.getName());
        textView3.setText(adblockerListSource.getSourceType() == 3 ? R.string.local_file : R.string.online_file);
        textView4.setText(adblockerListSource.getSourceUrl());
        textView5.setText(d43.m4674(adblockerListSource.getSourceSize(), false));
        int sourceType2 = adblockerListSource.getSourceType();
        int i3 = R.string.source_path;
        if (sourceType2 == 2) {
            inflate.findViewById(R.id.source_last_modified_ll).setVisibility(8);
        } else {
            ((TextView) inflate.findViewById(R.id.source_url_label)).setText(R.string.source_path);
            textView6.setText(rz0.m8985(this, d43.m4493(adblockerListSource.getSourceLastModified())));
        }
        textView7.setText(adblockerListSource.getLocalPath(true));
        textView8.setText(d43.m4674(adblockerListSource.getLocalSize(), false));
        textView9.setText(rz0.m8985(this, d43.m4493(adblockerListSource.getLocalLastUpdated())));
        textView10.setText(adblockerListSource.isLocalFileExists() ? d43.m4429(adblockerListSource.getLastStatusText(), "-") : getString(R.string.file_not_exist));
        textView11.setText(String.valueOf(adblockerListSource.getTotalFilterCount()));
        if (adblockerListSource.getSourceType() == 2) {
            i3 = R.string.source_url;
        }
        setOnClickCopyOptionListener(textView4, getString(i3));
        setOnClickCopyOptionListener(textView7, getString(R.string.cache_path));
        new ei1(this).canceledOnTouchOutside(false).title(R.string.details).customView(inflate, false).positiveText(R.string.close).neutralText(R.string.options).onNeutral(new q4(this, view, i2, adblockerListSource, 1)).show();
    }

    public void showFilterSourceMenu(View view, int i2, AdblockerListSource adblockerListSource) {
        if (idm.internet.download.manager.a.m10875(this)) {
            return;
        }
        PopupMenu popupMenu = new PopupMenu(this, view);
        rz0.m9063(popupMenu.getMenu());
        boolean z = d43.m4567(getApplicationContext()).m7856(null) != null || isDarkTheme();
        int sourceType = adblockerListSource.getSourceType();
        HashMap hashMap = v4.f14974;
        if (sourceType == 1) {
            getMenuInflater().inflate(z ? R.menu.menu_adblocker_manual_source_row_dark : R.menu.menu_adblocker_manual_source_row_light, popupMenu.getMenu());
        } else {
            getMenuInflater().inflate(z ? R.menu.menu_adblocker_source_row_dark : R.menu.menu_adblocker_source_row_light, popupMenu.getMenu());
            if (adblockerListSource.getSourceType() == 3) {
                popupMenu.getMenu().findItem(R.id.action_copy_link).setTitle(R.string.copy_path);
                popupMenu.getMenu().findItem(R.id.action_share_link).setTitle(R.string.share_path);
                popupMenu.getMenu().findItem(R.id.action_view_source_file).setVisible(true);
            }
        }
        popupMenu.setOnMenuItemClickListener(new q4(i2, this, view, adblockerListSource));
        popupMenu.show();
    }

    private void showManualFilterSourceAddCombinedInfo(int i2, AdblockerListSource adblockerListSource) {
        try {
            new ei1(this).title(R.string.add_filters).showKeyboard(false).autoDismiss(false).canceledOnTouchOutside(false).inputType(1).input((CharSequence) getString(R.string.one_per_line), (CharSequence) null, true, (hi1) new i.z0(20)).inputMatchParent(true).positiveText(getString(R.string.action_save)).negativeText(getString(R.string.action_cancel)).onNegative(new i.z0(21)).onPositive(new i4(this, adblockerListSource, i2, 0)).show();
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    private void showManualFilterSourceCopyInfo(int i2, AdblockerListSource adblockerListSource) {
        loadManualFiltersAndRun(adblockerListSource, new m4(this, adblockerListSource, 0));
    }

    private void showManualFilterSourceDeleteInfo(int i2, AdblockerListSource adblockerListSource) {
        new ei1(this).title(R.string.confirm).autoDismiss(false).canceledOnTouchOutside(false).content(R.string.q_delete_all_records).positiveText(R.string.action_yes).negativeText(R.string.action_no).onNegative(new i.z0(24)).onPositive(new i4(this, adblockerListSource, i2, 1)).show();
    }

    private void showManualFilterSourceEditCombinedInfo(int i2, AdblockerListSource adblockerListSource) {
        loadManualFiltersAndRun(adblockerListSource, new j3(this, adblockerListSource, i2, 1));
    }

    private void showManualFilterSourceInfo(View view, int i2, AdblockerListSource adblockerListSource) {
        View inflate = getLayoutInflater().inflate(R.layout.dialog_adblocker_manual_source, (ViewGroup) null);
        TextView textView = (TextView) inflate.findViewById(R.id.enabled);
        TextView textView2 = (TextView) inflate.findViewById(R.id.name);
        TextView textView3 = (TextView) inflate.findViewById(R.id.last_updated);
        TextView textView4 = (TextView) inflate.findViewById(R.id.filter_count);
        textView.setText(adblockerListSource.isEnabled() ? R.string.action_yes : R.string.action_no);
        textView2.setText(adblockerListSource.getName());
        textView3.setText(rz0.m8985(this, d43.m4493(adblockerListSource.getLocalLastUpdated())));
        textView4.setText(String.valueOf(adblockerListSource.getTotalFilterCount()));
        new ei1(this).canceledOnTouchOutside(false).title(R.string.manual_filters).customView(inflate, false).positiveText(R.string.close).neutralText(R.string.options).onNeutral(new q4(this, view, i2, adblockerListSource, 2)).show();
    }

    private void showManualFilterSourceShareInfo(int i2, AdblockerListSource adblockerListSource) {
        loadManualFiltersAndRun(adblockerListSource, new m4(this, adblockerListSource, 1));
    }

    private void showManualFiltersWarning() {
        new ei1(this).canceledOnTouchOutside(false).title(R.string.title_warning).content(R.string.warn_manual_filter_performance).positiveText(R.string.action_ok).show();
    }

    private void showParseFilterConfirmationIfRequired(Runnable runnable) {
        if (isDisableBackPress()) {
            return;
        }
        boolean isRebuildRequired = isRebuildRequired();
        if (this.rebuilding) {
            if (isRebuildRequired) {
                requestRebuild();
            }
        } else if (isRebuildRequired) {
            new ei1(this).cancelable(false).title(R.string.confirm).content(R.string.q_rebuild_filter_engine).positiveText(R.string.yes).negativeText(R.string.no).neutralText(R.string.action_cancel).onNegative(new r4(runnable, 0)).onPositive(new s4(0, this, runnable)).show();
            return;
        }
        runnable.run();
    }

    private void showResetDialog() {
        new ei1(this).title(R.string.confirm).canceledOnTouchOutside(false).content(getBoldString(R.string.q_confirm_x, getString(R.string.reset_adblocker_default))).items(getString(R.string.download_filter)).itemsCallbackMultiChoice(new Integer[]{0}, new i.z0(22)).positiveText(R.string.yes).negativeText(R.string.no).onPositive(new j4(this, 0)).show();
    }

    public void showUpdateFiltersDialog(Collection<AdblockerListSource> collection, boolean z, boolean z2, boolean z3) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (AdblockerListSource adblockerListSource : collection) {
            if (adblockerListSource.isEnabled()) {
                int sourceType = adblockerListSource.getSourceType();
                HashMap hashMap = v4.f14974;
                if (sourceType == 2 || adblockerListSource.getSourceType() == 3) {
                    if (!TextUtils.isEmpty(adblockerListSource.getSourceUrl())) {
                        arrayList.add(adblockerListSource);
                    }
                }
            }
        }
        if (arrayList.size() > 0) {
            new kr0(this, true) { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.9
                private final an1 multiCall = new an1();
                private boolean rebuildRequested;
                final /* synthetic */ boolean val$forceUpdate;
                final /* synthetic */ boolean val$parseIfRequired;
                final /* synthetic */ List val$toDownload;
                final /* synthetic */ boolean val$updateLastRun;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass9(Activity this, boolean z4, List arrayList2, boolean z5, boolean z22, boolean z32) {
                    super(this, z4, -1);
                    r4 = arrayList2;
                    r5 = z5;
                    r6 = z22;
                    r7 = z32;
                    this.multiCall = new an1();
                }

                @Override // i.xg0
                public Void doInBackground() {
                    if (r4.size() == 1 && ((AdblockerListSource) r4.get(0)).isOneDMSource()) {
                        AdblockerListSource adblockerListSource2 = (AdblockerListSource) r4.get(0);
                        setDialogTitle(AdblockerSourceManagementActivity.this.getDownloadingText(adblockerListSource2));
                        AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                        boolean z4 = r5;
                        int numberOfPartsForDownload = d43.m4460(adblockerSourceManagementActivity.getApplicationContext()).getNumberOfPartsForDownload();
                        an1 an1Var = this.multiCall;
                        LinkedHashMap linkedHashMap = rz0.O;
                        if (rz0.m8936(adblockerSourceManagementActivity, adblockerListSource2, z4, numberOfPartsForDownload, an1Var, new AtomicBoolean(false))) {
                            AdblockerSourceManagementActivity.this.manualFilterState = !d43.m4265();
                        }
                        adblockerListSource2.setLocalFileExists(d43.m4423(adblockerListSource2.getLocalPath(true)));
                        if (this.multiCall.f2793.get()) {
                            return null;
                        }
                        mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(adblockerListSource2);
                        return null;
                    }
                    File filesDir = AdblockerSourceManagementActivity.this.getFilesDir();
                    File file = new File(filesDir, "abnfp.bin");
                    File file2 = new File(filesDir, "abnhp.bin");
                    File file3 = new File(filesDir, "abcfp.bin");
                    if (!file.exists() || !file2.exists() || !file3.exists()) {
                        AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                    }
                    for (AdblockerListSource adblockerListSource22 : r4) {
                        setDialogTitle(AdblockerSourceManagementActivity.this.getDownloadingText(adblockerListSource22));
                        AdblockerSourceManagementActivity adblockerSourceManagementActivity2 = AdblockerSourceManagementActivity.this;
                        boolean z22 = r5;
                        int numberOfPartsForDownload2 = d43.m4460(adblockerSourceManagementActivity2.getApplicationContext()).getNumberOfPartsForDownload();
                        an1 an1Var2 = this.multiCall;
                        LinkedHashMap linkedHashMap2 = rz0.O;
                        if (rz0.m8936(adblockerSourceManagementActivity2, adblockerListSource22, z22, numberOfPartsForDownload2, an1Var2, new AtomicBoolean(false))) {
                            AdblockerSourceManagementActivity.this.parsingRequired.set(true);
                        }
                        adblockerListSource22.setLocalFileExists(d43.m4423(adblockerListSource22.getLocalPath(true)));
                        if (!this.multiCall.f2793.get()) {
                            mz.m7342(AdblockerSourceManagementActivity.this.getApplicationContext()).m7354(adblockerListSource22);
                        }
                    }
                    if (!r6 || !AdblockerSourceManagementActivity.this.parsingRequired.get()) {
                        return null;
                    }
                    this.rebuildRequested = true;
                    if (!r7) {
                        return null;
                    }
                    d43.m4567(AdblockerSourceManagementActivity.this.getApplicationContext()).m7953(System.currentTimeMillis());
                    return null;
                }

                @Override // i.kr0
                public void onCancelled2() {
                    try {
                        this.multiCall.m3522();
                    } catch (Throwable unused) {
                    }
                    super.onCancelled2();
                }

                @Override // i.kr0, i.xg0
                public void onCleanup() {
                    try {
                        this.multiCall.f2794.m5446();
                    } catch (Throwable unused) {
                    }
                    super.onCleanup();
                }

                @Override // i.kr0, i.xg0
                public void onPostExecute(Void r2) {
                    AdblockerSourceManagementActivity.this.adapter.notifyDataSetChanged();
                    AdblockerSourceManagementActivity.this.setTotalCount();
                    super.onPostExecute(r2);
                    boolean z4 = this.rebuildRequested;
                    AdblockerSourceManagementActivity adblockerSourceManagementActivity = AdblockerSourceManagementActivity.this;
                    if (z4) {
                        adblockerSourceManagementActivity.requestRebuild();
                    } else {
                        d43.m4244(adblockerSourceManagementActivity, adblockerSourceManagementActivity.getString(R.string.success_action), 1);
                    }
                }
            }.execute();
        } else {
            d43.m4244(this, getString(R.string.nothing_to_update), 1);
        }
    }

    @Override // i.q60
    public boolean isRebuildingFilters() {
        return this.rebuilding;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, android.app.Activity
    public void onActivityResult(int i2, int i3, Intent intent) {
        int intExtra;
        super.onActivityResult(i2, i3, intent);
        if (i2 != 1) {
            if ((i2 == 2 || i2 == 3) && i3 == -1) {
                boolean z = i2 == 3;
                String stringExtra = intent != null ? intent.getStringExtra("result") : null;
                if (d43.m4749(stringExtra)) {
                    return;
                }
                new AnonymousClass17(this, z, stringExtra).execute();
                return;
            }
            return;
        }
        Pair<Integer, AdblockerListSource> manualFilterSource = this.adapter.getManualFilterSource();
        if (manualFilterSource == null || manualFilterSource.getKey() == null || manualFilterSource.getKey().intValue() == -1) {
            return;
        }
        manualFilterSource.getValue().setLocalLastUpdated(d43.m4575());
        manualFilterSource.getValue().setFullFilterText(null);
        if (intent != null && (intExtra = intent.getIntExtra("extra_count", -1)) >= 0) {
            manualFilterSource.getValue().setTotalFilterCount(intExtra);
        }
        this.adapter.notifyItemChanged(manualFilterSource.getKey().intValue());
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.tt, android.app.Activity
    public void onBackPressed() {
        showParseFilterConfirmationIfRequired(new o4(this, 0));
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        setContentView(R.layout.activity_hosts_filters_management);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.list = (RecyclerView) findViewById(R.id.list);
        this.mProgressBar = (MaterialProgressBar) findViewById(R.id.progressWheel);
        this.fab = findViewById(R.id.fab);
        this.total_count = (TextView) findViewById(R.id.total_count);
        TextView textView = (TextView) findViewById(R.id.noRecord);
        this.noRecord = textView;
        textView.setTextColor(d43.m4483(getApplicationContext()));
        toolbar.setTitle(getString(R.string.hosts_and_filters));
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        toolbar.setNavigationOnClickListener(new h4(this, 2));
        this.adapter = new AdblockerSourceListAdapter(new ArrayList());
        this.list.setLayoutManager(new LinearLayoutManager());
        this.list.setItemAnimator(null);
        this.list.setAdapter(this.adapter);
        this.list.addOnItemTouchListener(new p32() { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.2
            public AnonymousClass2() {
            }

            @Override // i.k32
            public boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                return AdblockerSourceManagementActivity.this.rebuilding;
            }
        });
        boolean z = false;
        this.fab.setOnClickListener(new h4(this, 0));
        this.manualFilterState = d43.m4265();
        if (getIntent() != null && getIntent().getBooleanExtra(KEY_SHOW_AUTO_UPDATE_SETTINGS, this.forceShowAutoUpdateMessage)) {
            z = true;
        }
        this.forceShowAutoUpdateMessage = z;
        ContextCompat.registerReceiver(this, this.rebuildStateReceiver, new IntentFilter("intent.action.ACTION_ADBLOCK_REBUILD_STATE"), 4);
        new InitData().execute(SOURCE_WRITES);
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_adblocker_source_list, menu);
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem = menu.findItem(R.id.action_search);
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, vs1.m9741(m7873, vs1.m9741(m7873, vs1.m9741(m7873, vs1.m9741(m7873, findItem, menu, R.id.action_help), menu, R.id.action_update_filters), menu, R.id.action_add_filters), menu, R.id.action_settings), menu, R.id.action_force_update_filters), m7873.intValue());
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
        eSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.3
            final /* synthetic */ ESearchView val$searchView;

            public AnonymousClass3(ESearchView eSearchView2) {
                r2 = eSearchView2;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String str) {
                if (!r2.isProgrammaticCollapse() && !d43.m4681(str, AdblockerSourceManagementActivity.this.lastSearchString)) {
                    AdblockerSourceManagementActivity.this.lastSearchString = str;
                    AdblockerSourceManagementActivity.this.adapter.search(AdblockerSourceManagementActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String str) {
                if (!r2.isProgrammaticCollapse() && !d43.m4681(str, AdblockerSourceManagementActivity.this.lastSearchString)) {
                    AdblockerSourceManagementActivity.this.lastSearchString = str;
                    AdblockerSourceManagementActivity.this.adapter.search(AdblockerSourceManagementActivity.this.lastSearchString);
                }
                return true;
            }
        });
        findItem.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: acr.browser.lightning.activity.AdblockerSourceManagementActivity.4
            final /* synthetic */ ESearchView val$searchView;

            public AnonymousClass4(ESearchView eSearchView2) {
                r2 = eSearchView2;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem) {
                if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(AdblockerSourceManagementActivity.this.lastSearchString)) {
                    AdblockerSourceManagementActivity.this.lastSearchString = "";
                    AdblockerSourceManagementActivity.this.adapter.search(AdblockerSourceManagementActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem) {
                if (!r2.isProgrammaticCollapse() && !TextUtils.isEmpty(AdblockerSourceManagementActivity.this.lastSearchString)) {
                    AdblockerSourceManagementActivity.this.lastSearchString = "";
                    AdblockerSourceManagementActivity.this.adapter.search(AdblockerSourceManagementActivity.this.lastSearchString);
                }
                return true;
            }
        });
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        try {
            unregisterReceiver(this.rebuildStateReceiver);
        } catch (Throwable unused) {
        }
        refreshManualFiltersIfChanged();
        AdblockerSourceListAdapter adblockerSourceListAdapter = this.adapter;
        if (adblockerSourceListAdapter != null) {
            adblockerSourceListAdapter.destroy();
        }
        super.onDestroy();
    }

    @Override // i.q60
    public void onFilterListAdded(AdblockerListSource adblockerListSource) {
        AdblockerSourceListAdapter adblockerSourceListAdapter = this.adapter;
        if (adblockerSourceListAdapter != null) {
            adblockerSourceListAdapter.setLastSortId(Math.max(adblockerSourceListAdapter.lastSortId, adblockerListSource.getOrderId()));
            this.adapter.add(adblockerListSource);
            this.filterSourceStateCache.put(adblockerListSource.getUuid(), Integer.valueOf(getFilterSourceState(adblockerListSource)));
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        Intent intent;
        if (!this.rebuilding) {
            if (menuItem.getItemId() == R.id.action_update_filters) {
                showUpdateFiltersDialog(this.adapter.getOriginalValues(), false, true, true);
                return true;
            }
            if (menuItem.getItemId() == R.id.action_force_update_filters) {
                showUpdateFiltersDialog(this.adapter.getOriginalValues(), true, true, true);
                return true;
            }
            if (menuItem.getItemId() == R.id.action_add_filters) {
                showAddOrEditFiltersDialog(-1, null);
                return true;
            }
            if (menuItem.getItemId() == R.id.action_settings) {
                idm.internet.download.manager.a.m10886(this, this.parsingRequired);
                return true;
            }
            if (menuItem.getItemId() == R.id.action_tutorial) {
                d43.m4370(getApplicationContext(), "https://www.apps2sd.info/idmp/adblocker_tutorial", true);
                return true;
            }
            if (menuItem.getItemId() == R.id.action_delete_cache) {
                showDeleteCacheDialog(this.adapter.getOriginalValues(), false);
            } else {
                if (menuItem.getItemId() == R.id.action_manage_website_whitelist) {
                    intent = new Intent(this, (Class<?>) AdblockWhitelistActivity.class);
                } else if (menuItem.getItemId() == R.id.action_manage_whitelist) {
                    intent = new Intent(this, (Class<?>) HostsWhitelistManagement.class);
                } else if (menuItem.getItemId() == R.id.action_manage_disabled_filters) {
                    intent = new Intent(this, (Class<?>) BadFiltersManagement.class);
                } else if (menuItem.getItemId() == R.id.action_manage_hide_elements) {
                    intent = new Intent(this, (Class<?>) HideElementFilterSourceActivity.class);
                } else if (menuItem.getItemId() == R.id.action_reset_adblocker_default) {
                    showResetDialog();
                } else if (menuItem.getItemId() == R.id.action_help) {
                    PreviewBottomSheet.newInstance(getApplicationContext(), d43.m4567(getApplicationContext()).f10985, this.mAdBlock).show(this);
                }
                startActivity(intent);
            }
        }
        return true;
    }

    @Override // android.app.Activity
    public boolean onPrepareOptionsMenu(Menu menu) {
        for (int i2 = 0; i2 < menu.size(); i2++) {
            menu.getItem(i2).setVisible(!this.rebuilding);
        }
        return super.onPrepareOptionsMenu(menu);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (this.rebuilding) {
            checkRebuildState();
        }
    }

    @Override // i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        refreshManualFiltersIfChanged();
    }
}
