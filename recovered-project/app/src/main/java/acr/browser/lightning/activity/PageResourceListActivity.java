package acr.browser.lightning.activity;

import acr.browser.lightning.activity.PageResourceListActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.bus.BrowserEvents;
import acr.browser.lightning.dialog.AdblockerHelper;
import acr.browser.lightning.utils.AdBlock;
import acr.browser.lightning.utils.DataHolder;
import acr.browser.lightning.view.ESearchView;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.PopupMenu;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.afollestad.materialdialogs.internal.MDRootLayout;
import com.aspsine.multithreaddownload.WebsiteSettingsInfo;
import com.aspsine.multithreaddownload.core.Pair;
import com.rengwuxian.materialedittext.ERecyclerView;
import com.turbr00t.idm.R;
import i.a52;
import i.ai;
import i.bb1;
import i.bk0;
import i.c01;
import i.cp1;
import i.d43;
import i.ee;
import i.ei1;
import i.fu;
import i.ge0;
import i.he0;
import i.hu0;
import i.it1;
import i.k4;
import i.m30;
import i.ma1;
import i.mi1;
import i.mw;
import i.ol;
import i.oy2;
import i.qi;
import i.r60;
import i.rz0;
import i.u02;
import i.vs1;
import i.z8;
import i.zj0;
import i.zj1;
import idm.internet.download.manager.MyTextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.locks.Lock;
import javax.inject.Inject;
import me.zhanghai.android.materialprogressbar.MaterialProgressBar;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public class PageResourceListActivity extends MyAppCompatActivity {
    private static final int MAX_TEXT_LENGTH_TO_SHOW = 512;
    private static final int VIEW_TYPE_COSMETIC = 1;
    private PageResourceListAdapter adapter;
    private MyTextView adblockerNote;
    private String dataUUID;
    private String domain;
    private boolean incognito;
    private boolean lastAudio = false;
    private u02 lastFilter;
    private String lastSearchString;
    private StatusType lastStatusType;
    private ERecyclerView list;

    @Inject
    AdBlock mAdBlock;

    @Inject
    ol mEventBus;
    private MyTextView noRecord;
    private int tabId;
    private boolean useProxy;
    private String userAgent;

    /* compiled from: RBMods */
    /* renamed from: acr.browser.lightning.activity.PageResourceListActivity$9, reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass9 {
        static final /* synthetic */ int[] $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;

        static {
            int[] iArr = new int[u02.values().length];
            $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK = iArr;
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                int[] iArr2 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var = u02.loadUrl;
                iArr2[13] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                int[] iArr3 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var2 = u02.loadUrl;
                iArr3[17] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                int[] iArr4 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var3 = u02.loadUrl;
                iArr4[18] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                int[] iArr5 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var4 = u02.loadUrl;
                iArr5[19] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                int[] iArr6 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var5 = u02.loadUrl;
                iArr6[20] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                int[] iArr7 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var6 = u02.loadUrl;
                iArr7[15] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                int[] iArr8 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var7 = u02.loadUrl;
                iArr8[14] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                int[] iArr9 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var8 = u02.loadUrl;
                iArr9[10] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                int[] iArr10 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var9 = u02.loadUrl;
                iArr10[11] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                int[] iArr11 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var10 = u02.loadUrl;
                iArr11[3] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                int[] iArr12 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var11 = u02.loadUrl;
                iArr12[7] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                int[] iArr13 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var12 = u02.loadUrl;
                iArr13[2] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                int[] iArr14 = $SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK;
                u02 u02Var13 = u02.loadUrl;
                iArr14[24] = 14;
            } catch (NoSuchFieldError unused14) {
            }
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public class PageResourceListAdapter extends androidx.recyclerview.widget.m {
        private final List<ai> originalValues;
        private final List<ai> values;

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class CosmeticViewHolder extends androidx.recyclerview.widget.y {
            public View action;
            public TextView script;
            public TextView time;

            public CosmeticViewHolder(View view) {
                super(view);
                this.time = (TextView) view.findViewById(R.id.time);
                this.script = (TextView) view.findViewById(R.id.script);
                View findViewById = view.findViewById(R.id.action);
                this.action = findViewById;
                final int i2 = 0;
                findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.t0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PageResourceListActivity.PageResourceListAdapter.CosmeticViewHolder f200;

                    {
                        this.f200 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i3 = i2;
                        PageResourceListActivity.PageResourceListAdapter.CosmeticViewHolder cosmeticViewHolder = this.f200;
                        if (i3 != 0) {
                            cosmeticViewHolder.lambda$new$1(view2);
                        } else {
                            cosmeticViewHolder.lambda$new$0(view2);
                        }
                    }
                });
                final int i3 = 1;
                view.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.t0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PageResourceListActivity.PageResourceListAdapter.CosmeticViewHolder f200;

                    {
                        this.f200 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i32 = i3;
                        PageResourceListActivity.PageResourceListAdapter.CosmeticViewHolder cosmeticViewHolder = this.f200;
                        if (i32 != 0) {
                            cosmeticViewHolder.lambda$new$1(view2);
                        } else {
                            cosmeticViewHolder.lambda$new$0(view2);
                        }
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$0(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    PageResourceListAdapter pageResourceListAdapter = PageResourceListAdapter.this;
                    PageResourceListActivity.this.showCosmeticMenu(view, adapterPosition, (ai) pageResourceListAdapter.values.get(adapterPosition));
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$1(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    PageResourceListAdapter pageResourceListAdapter = PageResourceListAdapter.this;
                    PageResourceListActivity.this.showCosmeticInfo(this.action, adapterPosition, (ai) pageResourceListAdapter.values.get(adapterPosition));
                }
            }
        }

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public class ViewHolder extends androidx.recyclerview.widget.y {
            public View action;
            public TextView status;
            public TextView time;
            public TextView type;
            public TextView url;

            public ViewHolder(View view) {
                super(view);
                this.time = (TextView) view.findViewById(R.id.time);
                this.status = (TextView) view.findViewById(R.id.status);
                this.type = (TextView) view.findViewById(R.id.type);
                this.url = (TextView) view.findViewById(R.id.url);
                View findViewById = view.findViewById(R.id.action);
                this.action = findViewById;
                final int i2 = 0;
                findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.u0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PageResourceListActivity.PageResourceListAdapter.ViewHolder f203;

                    {
                        this.f203 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i3 = i2;
                        PageResourceListActivity.PageResourceListAdapter.ViewHolder viewHolder = this.f203;
                        if (i3 != 0) {
                            viewHolder.lambda$new$1(view2);
                        } else {
                            viewHolder.lambda$new$0(view2);
                        }
                    }
                });
                final int i3 = 1;
                view.setOnClickListener(new View.OnClickListener(this) { // from class: acr.browser.lightning.activity.u0

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PageResourceListActivity.PageResourceListAdapter.ViewHolder f203;

                    {
                        this.f203 = this;
                    }

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        int i32 = i3;
                        PageResourceListActivity.PageResourceListAdapter.ViewHolder viewHolder = this.f203;
                        if (i32 != 0) {
                            viewHolder.lambda$new$1(view2);
                        } else {
                            viewHolder.lambda$new$0(view2);
                        }
                    }
                });
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$0(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    PageResourceListAdapter pageResourceListAdapter = PageResourceListAdapter.this;
                    PageResourceListActivity.this.showMenu(view, adapterPosition, (ai) pageResourceListAdapter.values.get(adapterPosition));
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            public /* synthetic */ void lambda$new$1(View view) {
                int adapterPosition = getAdapterPosition();
                if (adapterPosition != -1) {
                    PageResourceListAdapter pageResourceListAdapter = PageResourceListAdapter.this;
                    PageResourceListActivity.this.showInfo(this.action, adapterPosition, (ai) pageResourceListAdapter.values.get(adapterPosition));
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0085, code lost:
        
            if (i.d43.m4567(r7.getApplicationContext()).f11217 == false) goto L26;
         */
        /* JADX WARN: Code restructure failed: missing block: B:28:0x0094, code lost:
        
            r7.adblockerNote.setText(com.turbr00t.idm.R.string.adblocker_disabled);
         */
        /* JADX WARN: Code restructure failed: missing block: B:30:0x0092, code lost:
        
            if (i.d43.m4567(r7.getApplicationContext()).f11217 == false) goto L26;
         */
        /* JADX WARN: Removed duplicated region for block: B:20:0x00b1  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public PageResourceListAdapter(fu fuVar) {
            ArrayList arrayList;
            if (fuVar != null) {
                ArrayList arrayList2 = new ArrayList(fuVar.m5448());
                this.values = arrayList2;
                ArrayList arrayList3 = fuVar.f5776;
                Lock readLock = fuVar.f5775.readLock();
                try {
                    readLock.lock();
                    for (int size = arrayList3.size() - 1; size >= 0; size--) {
                        arrayList2.add((ai) arrayList3.get(size));
                    }
                    readLock.unlock();
                    arrayList = new ArrayList(arrayList2);
                } catch (Throwable th) {
                    readLock.unlock();
                    throw th;
                }
            } else {
                this.values = new ArrayList(0);
                arrayList = new ArrayList(0);
            }
            this.originalValues = arrayList;
            WebsiteSettingsInfo m4679 = d43.m4679(PageResourceListActivity.this.domain, true);
            if (m4679 != null) {
                if (m4679.getAdblock() != 0) {
                    if (m4679.getAdblock() != 1) {
                    }
                    MyAppCompatActivity.setVisibility(PageResourceListActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
                }
                PageResourceListActivity.this.adblockerNote.setText(PageResourceListActivity.this.getString(R.string.adblocker_disabled_on_x, PageResourceListActivity.this.domain));
            }
            PageResourceListActivity.this.adblockerNote.setVisibility(0);
            MyAppCompatActivity.setVisibility(PageResourceListActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
        }

        public void destroy() {
            this.values.clear();
            this.originalValues.clear();
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemCount() {
            return this.values.size();
        }

        @Override // androidx.recyclerview.widget.m
        public int getItemViewType(int i2) {
            return this.values.get(i2).f2732 == bk0.COSMETIC ? 1 : 0;
        }

        @Override // androidx.recyclerview.widget.m
        public void onBindViewHolder(androidx.recyclerview.widget.y yVar, int i2) {
            TextView textView;
            int i3;
            TextView textView2;
            String m4429;
            TextView textView3;
            ai aiVar = this.values.get(i2);
            if (yVar instanceof CosmeticViewHolder) {
                CosmeticViewHolder cosmeticViewHolder = (CosmeticViewHolder) yVar;
                TextView textView4 = cosmeticViewHolder.time;
                PageResourceListActivity pageResourceListActivity = PageResourceListActivity.this;
                a52 a52Var = aiVar.f2731;
                String str = aiVar.f2735;
                textView4.setText(rz0.m8988(pageResourceListActivity, d43.m4493(a52Var.f2539)));
                if (str == null || str.length() <= 512) {
                    textView2 = cosmeticViewHolder.script;
                    m4429 = d43.m4429(str, "N/A");
                    textView2.setText(m4429);
                } else {
                    cosmeticViewHolder.script.setText(str.substring(0, 512));
                    textView3 = cosmeticViewHolder.script;
                    textView3.append("...");
                }
            }
            if (yVar instanceof ViewHolder) {
                ViewHolder viewHolder = (ViewHolder) yVar;
                viewHolder.time.setText(rz0.m8988(PageResourceListActivity.this, d43.m4493(aiVar.f2731.f2539)));
                viewHolder.type.setText(aiVar.f2731.m3335(PageResourceListActivity.this));
                if (aiVar.f2738) {
                    boolean m3484 = aiVar.m3484();
                    TextView textView5 = viewHolder.status;
                    if (m3484) {
                        textView5.setText(R.string.redirected);
                        textView = viewHolder.status;
                        i3 = R.color.redirected;
                    } else {
                        textView5.setText(R.string.blocked);
                        textView = viewHolder.status;
                        i3 = R.color.blocked;
                    }
                } else {
                    boolean m3485 = aiVar.m3485();
                    TextView textView6 = viewHolder.status;
                    if (m3485) {
                        textView6.setText(TextUtils.concat(PageResourceListActivity.this.getString(R.string.allowed), " (W)"));
                    } else {
                        textView6.setText(R.string.allowed);
                    }
                    textView = viewHolder.status;
                    i3 = R.color.allowed;
                }
                textView.setBackgroundResource(i3);
                String str2 = aiVar.f2731.f2536;
                if (str2 == null || str2.length() <= 512) {
                    textView2 = viewHolder.url;
                    m4429 = d43.m4429(aiVar.f2731.f2536, "N/A");
                    textView2.setText(m4429);
                } else {
                    viewHolder.url.setText(aiVar.f2731.f2536.substring(0, 512));
                    textView3 = viewHolder.url;
                    textView3.append("...");
                }
            }
        }

        @Override // androidx.recyclerview.widget.m
        public androidx.recyclerview.widget.y onCreateViewHolder(ViewGroup viewGroup, int i2) {
            return i2 == 1 ? new CosmeticViewHolder(PageResourceListActivity.this.getLayoutInflater().inflate(R.layout.row_page_resource_cosmetic_list, viewGroup, false)) : new ViewHolder(PageResourceListActivity.this.getLayoutInflater().inflate(R.layout.row_page_resource_network_list, viewGroup, false));
        }

        public void replace(fu fuVar) {
            int size = this.values.size();
            this.values.clear();
            this.originalValues.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            if (fuVar != null && fuVar.m5448() > 0) {
                List<ai> list = this.originalValues;
                Objects.requireNonNull(list);
                ArrayList arrayList = fuVar.f5776;
                Lock readLock = fuVar.f5775.readLock();
                try {
                    readLock.lock();
                    int size2 = arrayList.size();
                    while (true) {
                        size2--;
                        if (size2 < 0) {
                            break;
                        } else {
                            list.add((ai) arrayList.get(size2));
                        }
                    }
                    readLock.unlock();
                    search(PageResourceListActivity.this.lastStatusType, PageResourceListActivity.this.lastFilter, PageResourceListActivity.this.lastAudio, PageResourceListActivity.this.lastSearchString);
                } catch (Throwable th) {
                    readLock.unlock();
                    throw th;
                }
            }
            MyAppCompatActivity.setVisibility(PageResourceListActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
        }

        public void search(StatusType statusType, u02 u02Var, boolean z, String str) {
            int size = this.values.size();
            this.values.clear();
            if (size > 0) {
                notifyItemRangeRemoved(0, size);
            }
            boolean isEmpty = TextUtils.isEmpty(str);
            if (isEmpty && u02Var == null && statusType == null) {
                this.values.addAll(this.originalValues);
            } else {
                if (!isEmpty) {
                    str = str.toLowerCase(Locale.ROOT);
                }
                ArrayList arrayList = new ArrayList(this.originalValues.size());
                for (ai aiVar : this.originalValues) {
                    bk0 bk0Var = bk0.COSMETIC;
                    if (statusType != null) {
                        if (statusType == StatusType.COSMETIC) {
                            if (aiVar.f2732 != bk0Var) {
                            }
                        } else if (aiVar.f2732 != bk0Var) {
                            if (statusType == StatusType.REDIRECTED) {
                                if (!aiVar.m3484()) {
                                }
                            } else if (statusType == StatusType.BLOCKED) {
                                if (aiVar.f2738 && !aiVar.m3484()) {
                                }
                            } else if (statusType == StatusType.WHITELISTED) {
                                if (!aiVar.m3485()) {
                                }
                            } else if (statusType == StatusType.FIRST_PARTY) {
                                if (!aiVar.f2731.f2533) {
                                }
                            } else if (statusType == StatusType.THIRD_PARTY) {
                                if (!aiVar.f2731.f2534) {
                                }
                            } else if (!aiVar.f2738) {
                            }
                        }
                    }
                    if (u02Var != null) {
                        a52 a52Var = aiVar.f2731;
                        if (a52Var.f2541 == u02Var) {
                            if (u02Var == u02.media && a52Var.f2538 != z) {
                            }
                        }
                    }
                    if (!isEmpty) {
                        if (aiVar.f2732 == bk0Var) {
                            String str2 = aiVar.f2735;
                            if (str2 != null && str2.toLowerCase(Locale.ROOT).contains(str)) {
                            }
                        } else {
                            String str3 = aiVar.f2731.f2536;
                            if (str3 != null && str3.toLowerCase(Locale.ROOT).contains(str)) {
                            }
                        }
                    }
                    arrayList.add(aiVar);
                }
                this.values.addAll(arrayList);
                arrayList.clear();
            }
            if (this.values.size() > 0) {
                notifyItemRangeInserted(0, this.values.size());
            }
            MyAppCompatActivity.setVisibility(PageResourceListActivity.this.noRecord, this.values.size() != 0 ? 8 : 0);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public enum StatusType {
        BLOCKED,
        REDIRECTED,
        ALLOWED,
        WHITELISTED,
        COSMETIC,
        FIRST_PARTY,
        THIRD_PARTY
    }

    private void blockResourceDomain(final ai aiVar) {
        new bb1(this) { // from class: acr.browser.lightning.activity.PageResourceListActivity.8
            @Override // i.xg0
            public Void doInBackground() {
                zj0 m8972 = rz0.m8972(PageResourceListActivity.this.getApplicationContext());
                if (m8972 == null) {
                    mw.m7326("Unable to open database");
                } else if (!m8972.m10375(aiVar.f2731.f2532)) {
                    m8972.m10386(Collections.singletonList(aiVar.f2731.f2532), false);
                    PageResourceListActivity.this.mAdBlock.addDomainToManualEngineHosts(aiVar.f2731.f2532);
                }
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r2) {
                PageResourceListActivity pageResourceListActivity = PageResourceListActivity.this;
                d43.m4244(pageResourceListActivity, pageResourceListActivity.getString(R.string.success_action), 1);
            }
        }.execute();
    }

    private void blockResourceUrl(final ai aiVar) {
        new bb1(this) { // from class: acr.browser.lightning.activity.PageResourceListActivity.7
            @Override // i.xg0
            public Void doInBackground() {
                String str;
                zj0 m8972 = rz0.m8972(PageResourceListActivity.this.getApplicationContext());
                if (m8972 != null) {
                    if (!m8972.m10375(aiVar.f2731.f2536)) {
                        cp1 m4034 = cp1.m4034(aiVar.f2731.f2536);
                        if (m4034 != null) {
                            m8972.m10386(Collections.singletonList(aiVar.f2731.f2536), false);
                            AdBlock adBlock = PageResourceListActivity.this.mAdBlock;
                            m4034.f3814 = aiVar.f2731.f2536;
                            adBlock.addFilterToTempEngine(m4034);
                        } else {
                            str = "Invalid filter rule";
                        }
                    }
                    return null;
                }
                str = "Unable to open database";
                mw.m7326(str);
                return null;
            }

            @Override // i.bb1
            public void onSuccess2(Void r2) {
                PageResourceListActivity pageResourceListActivity = PageResourceListActivity.this;
                d43.m4244(pageResourceListActivity, pageResourceListActivity.getString(R.string.success_action), 1);
            }
        }.execute();
    }

    private int getStatusFilterMenuId() {
        StatusType statusType = this.lastStatusType;
        if (statusType == null) {
            return R.id.type_status_all;
        }
        switch (statusType) {
            case BLOCKED:
                return R.id.type_blocked;
            case REDIRECTED:
                return R.id.type_redirected;
            case ALLOWED:
                return R.id.type_allowed;
            case WHITELISTED:
                return R.id.type_whitelisted;
            case COSMETIC:
                return R.id.type_cosmetic;
            case FIRST_PARTY:
                return R.id.type_first_party;
            case THIRD_PARTY:
                return R.id.type_third_party;
            default:
                return R.id.type_status_all;
        }
    }

    private int getTypeFilterMenuId() {
        u02 u02Var = this.lastFilter;
        if (u02Var == null) {
            return R.id.type_all;
        }
        switch (AnonymousClass9.$SwitchMap$idm$internet$download$manager$adblocker$REQUEST_TYPE_TO_MASK[u02Var.ordinal()]) {
            case 1:
                return R.id.type_webpage;
            case 2:
                return R.id.type_iframe;
            case 3:
                return R.id.type_popup;
            case 4:
                return R.id.type_new_tab;
            case 5:
                return R.id.type_download;
            case 6:
                return R.id.type_load_url;
            case 7:
                return R.id.type_ajax;
            case 8:
                return R.id.type_websocket;
            case 9:
                return R.id.type_js;
            case 10:
                return R.id.type_css;
            case 11:
                return R.id.type_image;
            case 12:
                return this.lastAudio ? R.id.type_audio : R.id.type_video;
            case 13:
                return R.id.type_font;
            case 14:
                return R.id.type_unknown;
            default:
                return R.id.type_all;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$onCreate$0(TextView textView, mi1 mi1Var, m30 m30Var) {
        if (d43.m4371(this, textView.getText(), false)) {
            d43.m4244(this, getString(R.string.message_link_copied), 1);
        } else {
            d43.m4315(this, getString(R.string.unable_to_copy_text), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$1(TextView textView, View view) {
        new ei1(this).title(R.string.page_url).positiveText(R.string.close).neutralText(R.string.copy).content(textView.getText()).onNeutral(new hu0(24, this, textView)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$2(View view) {
        try {
            finish();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$3(View view) {
        sendOrderedBroadcast(new Intent(this.incognito ? "com.turbr00t.idm:action_refresh_page_resources_incognito" : "com.turbr00t.idm:action_refresh_page_resources").putExtra("extra_data_holder_uuid", this.dataUUID).putExtra("extra_tab_id", this.tabId), null, new BroadcastReceiver() { // from class: acr.browser.lightning.activity.PageResourceListActivity.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                PageResourceListActivity pageResourceListActivity = PageResourceListActivity.this;
                d43.m4244(pageResourceListActivity, pageResourceListActivity.getString(R.string.success_action), 1);
                try {
                    if (getResultCode() == -1) {
                        PageResourceListActivity.this.adapter.replace((fu) DataHolder.getInstance().retrieve(PageResourceListActivity.this.dataUUID));
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }, null, 0, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onCreate$4(View view) {
        Intent intent = new Intent(getApplicationContext(), (Class<?>) WebSiteSettingsActivity.class);
        intent.putExtra("extra_domain", this.domain);
        intent.putExtra("ext_highlight_keys", new int[]{31, 33});
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lambda$setOnClickCopyOptionListener$5(TextView textView, String str, MenuItem menuItem) {
        if (menuItem.getItemId() == 1) {
            if (d43.m4371(getApplicationContext(), textView.getText(), false)) {
                d43.m4244(getApplicationContext(), getString(R.string.x_copied_to_clipboard, str), 1);
            } else {
                d43.m4315(getApplicationContext(), getString(R.string.unable_to_copy_x, str), 1);
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setOnClickCopyOptionListener$6(TextView textView, String str, View view) {
        PopupMenu popupMenu = new PopupMenu(this, textView);
        popupMenu.getMenu().add(1, 1, 1, getBoldString(R.string.copy_x_clipboard, str));
        popupMenu.setOnMenuItemClickListener(new ma1(this, textView, str, 8));
        popupMenu.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showCosmeticInfo$7(String str, String str2, String str3, String str4, long j) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showCosmeticInfo$8(ai aiVar, mi1 mi1Var, m30 m30Var) {
        if (d43.m4371(this, aiVar.f2735, false)) {
            d43.m4244(this, getString(R.string.message_text_copied), 1);
        } else {
            d43.m4315(this, getString(R.string.unable_to_copy_text), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean lambda$showCosmeticMenu$13(ai aiVar, View view, int i2, MenuItem menuItem) {
        try {
            if (menuItem.getItemId() == R.id.action_copy) {
                if (d43.m4371(this, aiVar.f2735, false)) {
                    d43.m4244(this, getString(R.string.message_text_copied), 1);
                } else {
                    d43.m4315(this, getString(R.string.unable_to_copy_text), 1);
                }
            } else if (menuItem.getItemId() == R.id.action_share) {
                d43.m4235(this, aiVar.f2735, null, false);
            } else if (menuItem.getItemId() == R.id.action_details) {
                showCosmeticInfo(view, i2, aiVar);
            }
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showInfo$10(ai aiVar, View view, mi1 mi1Var, View view2) {
        a52 a52Var = aiVar.f2731;
        u02 u02Var = a52Var.f2541;
        String str = a52Var.f2536;
        String str2 = a52Var.f2529;
        String str3 = this.userAgent;
        boolean z = a52Var.f2538;
        idm.internet.download.manager.a.m10877((u02Var == u02.image || u02Var == u02.media) ? null : this.mAdBlock, null, this, null, new oy2(this, aiVar, mi1Var, view, 2), u02Var, str, str2, null, str3, null, null, null, false, z, true, false, this.useProxy, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showInfo$11(View view, int i2, ai aiVar, mi1 mi1Var, m30 m30Var) {
        showMenu(view, i2, aiVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0231 A[Catch: all -> 0x02ac, TryCatch #0 {all -> 0x02ac, blocks: (B:3:0x0007, B:5:0x005b, B:7:0x0061, B:8:0x006e, B:10:0x0077, B:12:0x007d, B:13:0x008a, B:15:0x00b9, B:16:0x00d2, B:18:0x00d6, B:20:0x00dc, B:21:0x0119, B:26:0x013a, B:28:0x013e, B:30:0x0149, B:31:0x0150, B:33:0x0154, B:34:0x0158, B:35:0x01e6, B:36:0x021e, B:38:0x0227, B:40:0x0231, B:41:0x0235, B:43:0x0249, B:45:0x0255, B:46:0x0260, B:49:0x027e, B:55:0x016d, B:57:0x0181, B:58:0x018a, B:60:0x0191, B:61:0x0195, B:63:0x019b, B:64:0x019f, B:66:0x01c3, B:67:0x01ce, B:70:0x01dc, B:71:0x01da, B:72:0x01c7, B:74:0x0186, B:76:0x01ed, B:78:0x01f1, B:79:0x01f8, B:80:0x0200, B:82:0x0204, B:84:0x0208, B:85:0x020f, B:86:0x0223, B:87:0x00e3, B:88:0x00ea, B:90:0x00f3, B:91:0x0116, B:92:0x00c0, B:94:0x00c4, B:96:0x00c8, B:97:0x00cc, B:98:0x0086, B:99:0x006a), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0249 A[Catch: all -> 0x02ac, TryCatch #0 {all -> 0x02ac, blocks: (B:3:0x0007, B:5:0x005b, B:7:0x0061, B:8:0x006e, B:10:0x0077, B:12:0x007d, B:13:0x008a, B:15:0x00b9, B:16:0x00d2, B:18:0x00d6, B:20:0x00dc, B:21:0x0119, B:26:0x013a, B:28:0x013e, B:30:0x0149, B:31:0x0150, B:33:0x0154, B:34:0x0158, B:35:0x01e6, B:36:0x021e, B:38:0x0227, B:40:0x0231, B:41:0x0235, B:43:0x0249, B:45:0x0255, B:46:0x0260, B:49:0x027e, B:55:0x016d, B:57:0x0181, B:58:0x018a, B:60:0x0191, B:61:0x0195, B:63:0x019b, B:64:0x019f, B:66:0x01c3, B:67:0x01ce, B:70:0x01dc, B:71:0x01da, B:72:0x01c7, B:74:0x0186, B:76:0x01ed, B:78:0x01f1, B:79:0x01f8, B:80:0x0200, B:82:0x0204, B:84:0x0208, B:85:0x020f, B:86:0x0223, B:87:0x00e3, B:88:0x00ea, B:90:0x00f3, B:91:0x0116, B:92:0x00c0, B:94:0x00c4, B:96:0x00c8, B:97:0x00cc, B:98:0x0086, B:99:0x006a), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0255 A[Catch: all -> 0x02ac, TryCatch #0 {all -> 0x02ac, blocks: (B:3:0x0007, B:5:0x005b, B:7:0x0061, B:8:0x006e, B:10:0x0077, B:12:0x007d, B:13:0x008a, B:15:0x00b9, B:16:0x00d2, B:18:0x00d6, B:20:0x00dc, B:21:0x0119, B:26:0x013a, B:28:0x013e, B:30:0x0149, B:31:0x0150, B:33:0x0154, B:34:0x0158, B:35:0x01e6, B:36:0x021e, B:38:0x0227, B:40:0x0231, B:41:0x0235, B:43:0x0249, B:45:0x0255, B:46:0x0260, B:49:0x027e, B:55:0x016d, B:57:0x0181, B:58:0x018a, B:60:0x0191, B:61:0x0195, B:63:0x019b, B:64:0x019f, B:66:0x01c3, B:67:0x01ce, B:70:0x01dc, B:71:0x01da, B:72:0x01c7, B:74:0x0186, B:76:0x01ed, B:78:0x01f1, B:79:0x01f8, B:80:0x0200, B:82:0x0204, B:84:0x0208, B:85:0x020f, B:86:0x0223, B:87:0x00e3, B:88:0x00ea, B:90:0x00f3, B:91:0x0116, B:92:0x00c0, B:94:0x00c4, B:96:0x00c8, B:97:0x00cc, B:98:0x0086, B:99:0x006a), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x027b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void lambda$showInfo$12(ai aiVar, View view, int i2) {
        boolean z;
        TextView textView;
        cp1 cp1Var;
        View findViewById;
        try {
            View inflate = getLayoutInflater().inflate(R.layout.dialog_page_resource, (ViewGroup) null);
            TextView textView2 = (TextView) inflate.findViewById(R.id.page_url);
            TextView textView3 = (TextView) inflate.findViewById(R.id.resource_url);
            TextView textView4 = (TextView) inflate.findViewById(R.id.time);
            TextView textView5 = (TextView) inflate.findViewById(R.id.resource_type);
            TextView textView6 = (TextView) inflate.findViewById(R.id.filter_type);
            TextView textView7 = (TextView) inflate.findViewById(R.id.status);
            TextView textView8 = (TextView) inflate.findViewById(R.id.filter);
            String str = aiVar.f2731.f2529;
            textView2.setText((str == null || str.length() <= 512) ? aiVar.f2731.f2529 : aiVar.f2731.f2529.substring(0, 512));
            String str2 = aiVar.f2731.f2536;
            textView3.setText(d43.m4429((str2 == null || str2.length() <= 512) ? aiVar.f2731.f2536 : aiVar.f2731.f2536.substring(0, 512), "N/A"));
            textView4.setText(rz0.m8988(this, d43.m4493(aiVar.f2731.f2539)));
            textView5.setText(aiVar.f2731.m3335(this));
            bk0 bk0Var = aiVar.f2732;
            bk0 bk0Var2 = bk0.HOSTS;
            if (bk0Var == bk0Var2) {
                textView6.setText(R.string.network_hosts);
            } else if (aiVar.f2739 == null && aiVar.f2737 == null) {
                textView6.setText("N/A");
            } else {
                textView6.setText(R.string.network_filter);
            }
            if (aiVar.f2738) {
                if (aiVar.m3484()) {
                    textView7.setText(R.string.redirected);
                } else {
                    textView7.setText(R.string.blocked);
                }
            } else if (aiVar.m3485()) {
                textView7.setText(TextUtils.concat(getString(R.string.allowed), " (", getString(R.string.whitelisted), ")"));
            } else {
                textView7.setText(R.string.allowed);
            }
            TextView textView9 = (TextView) inflate.findViewById(R.id.filter_label);
            boolean m3485 = aiVar.m3485();
            bk0 bk0Var3 = aiVar.f2732;
            if (m3485) {
                if (bk0Var3 == bk0Var2 || aiVar.f2739 != null) {
                    TextView textView10 = (TextView) inflate.findViewById(R.id.filter2);
                    textView9.setText(getString(R.string.blocking_filter));
                    textView8.setText(aiVar.f2732 == bk0Var2 ? aiVar.f2731.f2532 : aiVar.m3487());
                    cp1 cp1Var2 = aiVar.f2737;
                    textView10.setText(d43.m4429(cp1Var2 != null ? cp1Var2.f3814 : null, aiVar.f2732 == bk0Var2 ? aiVar.f2731.f2532 : ""));
                    inflate.findViewById(R.id.filter2_ll).setVisibility(0);
                    if (TextUtils.isEmpty(textView10.getText())) {
                        textView10.setText(R.string.filter_line_not_saved);
                    } else {
                        setOnClickCopyOptionListener(textView10, getString(R.string.whitelisting_filter));
                    }
                    showFilterSources((TextView) inflate.findViewById(R.id.filter_sources), aiVar.f2732 == bk0Var2 ? null : aiVar.f2739);
                    findViewById = inflate.findViewById(R.id.filter2_sources);
                } else {
                    textView9.setText(getString(R.string.whitelisting_filter));
                    cp1 cp1Var3 = aiVar.f2737;
                    textView8.setText(d43.m4429(cp1Var3 != null ? cp1Var3.f3814 : null, aiVar.f2732 == bk0Var2 ? aiVar.f2731.f2532 : ""));
                    findViewById = inflate.findViewById(R.id.filter_sources);
                }
                textView = (TextView) findViewById;
                cp1Var = aiVar.f2737;
            } else {
                if (bk0Var3 == bk0Var2) {
                    if (aiVar.f2738) {
                        textView9.setText(getString(R.string.blocking_filter));
                    }
                    textView8.setText(aiVar.f2731.f2532);
                    z = true;
                    if (TextUtils.isEmpty(textView8.getText())) {
                        textView8.setText(R.string.filter_line_not_saved);
                        z = false;
                    }
                    setOnClickCopyOptionListener(textView2, getString(R.string.page_url));
                    if (!TextUtils.isEmpty(aiVar.f2731.f2536)) {
                        setOnClickCopyOptionListener(textView3, getString(R.string.resource_url));
                    }
                    if (z) {
                        setOnClickCopyOptionListener(textView8, textView9.getText().toString());
                    }
                    new ei1(this).canceledOnTouchOutside(false).title(R.string.details).titleRightIcon(isDarkTheme() ? R.drawable.ic_action_preview_dark : R.drawable.ic_action_preview_light, new ma1(this, aiVar, inflate, 7)).customView(inflate, false).positiveText(R.string.close).neutralText(R.string.options).onNeutral(new it1(this, view, i2, aiVar)).show();
                }
                if (aiVar.f2739 == null) {
                    textView8.setText("N/A");
                    z = false;
                    if (TextUtils.isEmpty(textView8.getText())) {
                    }
                    setOnClickCopyOptionListener(textView2, getString(R.string.page_url));
                    if (!TextUtils.isEmpty(aiVar.f2731.f2536)) {
                    }
                    if (z) {
                    }
                    new ei1(this).canceledOnTouchOutside(false).title(R.string.details).titleRightIcon(isDarkTheme() ? R.drawable.ic_action_preview_dark : R.drawable.ic_action_preview_light, new ma1(this, aiVar, inflate, 7)).customView(inflate, false).positiveText(R.string.close).neutralText(R.string.options).onNeutral(new it1(this, view, i2, aiVar)).show();
                }
                if (aiVar.f2738) {
                    textView9.setText(getString(R.string.blocking_filter));
                }
                textView8.setText(aiVar.m3487());
                textView = (TextView) inflate.findViewById(R.id.filter_sources);
                cp1Var = aiVar.f2739;
            }
            showFilterSources(textView, cp1Var);
            z = true;
            if (TextUtils.isEmpty(textView8.getText())) {
            }
            setOnClickCopyOptionListener(textView2, getString(R.string.page_url));
            if (!TextUtils.isEmpty(aiVar.f2731.f2536)) {
            }
            if (z) {
            }
            new ei1(this).canceledOnTouchOutside(false).title(R.string.details).titleRightIcon(isDarkTheme() ? R.drawable.ic_action_preview_dark : R.drawable.ic_action_preview_light, new ma1(this, aiVar, inflate, 7)).customView(inflate, false).positiveText(R.string.close).neutralText(R.string.options).onNeutral(new it1(this, view, i2, aiVar)).show();
        } catch (Throwable th) {
            d43.m4315(this, th.getMessage(), 1);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showInfo$9(ai aiVar, mi1 mi1Var, View view, Pair pair) {
        this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(d43.m4429(pair != null ? (CharSequence) pair.getValue() : null, aiVar.f2731.f2536), BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB).setFromHistory(true));
        MDRootLayout mDRootLayout = mi1Var.f9645;
        if (mDRootLayout != null) {
            view = mDRootLayout;
        }
        he0.m5796(view, getString(R.string.success_action), 5000).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showMenu$14() {
        d43.m4244(this, getString(R.string.success_action), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showMenu$15() {
        d43.m4244(this, getString(R.string.success_action), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showMenu$16() {
        d43.m4244(this, getString(R.string.success_action), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showMenu$17() {
        d43.m4244(this, getString(R.string.success_action), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showMenu$18() {
        d43.m4244(this, getString(R.string.success_action), 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$showMenu$19(ai aiVar, Pair pair) {
        this.mEventBus.m7683(new BrowserEvents.OpenUrlInNewTab(d43.m4429(pair != null ? (CharSequence) pair.getValue() : null, aiVar.f2731.f2536), BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB).setFromHistory(true));
        he0.m5796(this.list, getString(R.string.success_action), 5000).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x000b. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0010. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0124 A[Catch: all -> 0x013e, TryCatch #3 {all -> 0x013e, blocks: (B:49:0x00e7, B:50:0x00ee, B:51:0x00fa, B:52:0x0103, B:54:0x010e, B:55:0x0119, B:56:0x0124, B:58:0x0131), top: B:4:0x000b }] */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [int] */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v14 */
    /* JADX WARN: Type inference failed for: r10v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean lambda$showMenu$20(ai aiVar, View view, int i2, u02 u02Var, MenuItem menuItem) {
        ?? r10;
        int itemId;
        ol olVar;
        BrowserEvents.OpenUrlInNewTab openUrlInNewTab;
        final PageResourceListActivity pageResourceListActivity = this;
        try {
            itemId = menuItem.getItemId();
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (Throwable th2) {
            th = th2;
            r10 = 1;
        }
        switch (itemId) {
            case R.id.action_allow_this_download /* 2131361866 */:
            case R.id.action_allow_this_load_url_request /* 2131361867 */:
            case R.id.action_allow_this_new_tab /* 2131361868 */:
            case R.id.action_allow_this_popup /* 2131361869 */:
            case R.id.action_allow_this_resource /* 2131361870 */:
                r10 = 1;
                final int i3 = 2;
                AdblockerHelper.showFilterConfiguration(pageResourceListActivity, pageResourceListActivity.mAdBlock, aiVar, true, new ge0(pageResourceListActivity) { // from class: i.kt1

                    /* renamed from: ۦۖۙ, reason: contains not printable characters */
                    public final /* synthetic */ PageResourceListActivity f8573;

                    {
                        this.f8573 = pageResourceListActivity;
                    }

                    @Override // i.ge0
                    /* renamed from: run */
                    public final void mo7149run() {
                        int i4 = i3;
                        PageResourceListActivity pageResourceListActivity2 = this.f8573;
                        if (i4 == 0) {
                            pageResourceListActivity2.lambda$showMenu$14();
                            return;
                        }
                        if (i4 == 1) {
                            pageResourceListActivity2.lambda$showMenu$15();
                            return;
                        }
                        if (i4 == 2) {
                            pageResourceListActivity2.lambda$showMenu$16();
                        } else if (i4 != 3) {
                            pageResourceListActivity2.lambda$showMenu$18();
                        } else {
                            pageResourceListActivity2.lambda$showMenu$17();
                        }
                    }
                });
                return r10;
            default:
                AdBlock adBlock = null;
                final int i4 = 0;
                try {
                } catch (Throwable th3) {
                    th = th3;
                }
                switch (itemId) {
                    case R.id.action_block_download_using_filter /* 2131361885 */:
                        r10 = 1;
                        final int i5 = 4;
                        AdblockerHelper.showFilterConfiguration(pageResourceListActivity, pageResourceListActivity.mAdBlock, aiVar, false, new ge0(pageResourceListActivity) { // from class: i.kt1

                            /* renamed from: ۦۖۙ, reason: contains not printable characters */
                            public final /* synthetic */ PageResourceListActivity f8573;

                            {
                                this.f8573 = pageResourceListActivity;
                            }

                            @Override // i.ge0
                            /* renamed from: run */
                            public final void mo7149run() {
                                int i42 = i5;
                                PageResourceListActivity pageResourceListActivity2 = this.f8573;
                                if (i42 == 0) {
                                    pageResourceListActivity2.lambda$showMenu$14();
                                    return;
                                }
                                if (i42 == 1) {
                                    pageResourceListActivity2.lambda$showMenu$15();
                                    return;
                                }
                                if (i42 == 2) {
                                    pageResourceListActivity2.lambda$showMenu$16();
                                } else if (i42 != 3) {
                                    pageResourceListActivity2.lambda$showMenu$18();
                                } else {
                                    pageResourceListActivity2.lambda$showMenu$17();
                                }
                            }
                        });
                        return r10;
                    case R.id.action_copy_link /* 2131361908 */:
                        r10 = 1;
                        if (d43.m4371(pageResourceListActivity, aiVar.f2731.f2536, false)) {
                            d43.m4244(pageResourceListActivity, pageResourceListActivity.getString(R.string.message_link_copied), 1);
                        } else {
                            d43.m4315(pageResourceListActivity, pageResourceListActivity.getString(R.string.unable_to_copy_text), 1);
                        }
                        return r10;
                    case R.id.action_details /* 2131361923 */:
                        r10 = 1;
                        pageResourceListActivity.showInfo(view, i2, aiVar);
                        return r10;
                    case R.id.action_disable_blocking_filter /* 2131361927 */:
                        r10 = 1;
                        AdBlock adBlock2 = pageResourceListActivity.mAdBlock;
                        final int i6 = r10 == true ? 1 : 0;
                        AdblockerHelper.disableMatchingFilter((c01) pageResourceListActivity, adBlock2, aiVar, false, new ge0(pageResourceListActivity) { // from class: i.kt1

                            /* renamed from: ۦۖۙ, reason: contains not printable characters */
                            public final /* synthetic */ PageResourceListActivity f8573;

                            {
                                this.f8573 = pageResourceListActivity;
                            }

                            @Override // i.ge0
                            /* renamed from: run */
                            public final void mo7149run() {
                                int i42 = i6;
                                PageResourceListActivity pageResourceListActivity2 = this.f8573;
                                if (i42 == 0) {
                                    pageResourceListActivity2.lambda$showMenu$14();
                                    return;
                                }
                                if (i42 == 1) {
                                    pageResourceListActivity2.lambda$showMenu$15();
                                    return;
                                }
                                if (i42 == 2) {
                                    pageResourceListActivity2.lambda$showMenu$16();
                                } else if (i42 != 3) {
                                    pageResourceListActivity2.lambda$showMenu$18();
                                } else {
                                    pageResourceListActivity2.lambda$showMenu$17();
                                }
                            }
                        });
                        return r10;
                    case R.id.action_disable_whitelisting_filter /* 2131361930 */:
                        r10 = 1;
                        AdblockerHelper.disableMatchingFilter((c01) pageResourceListActivity, pageResourceListActivity.mAdBlock, aiVar, true, new ge0(pageResourceListActivity) { // from class: i.kt1

                            /* renamed from: ۦۖۙ, reason: contains not printable characters */
                            public final /* synthetic */ PageResourceListActivity f8573;

                            {
                                this.f8573 = pageResourceListActivity;
                            }

                            @Override // i.ge0
                            /* renamed from: run */
                            public final void mo7149run() {
                                int i42 = i4;
                                PageResourceListActivity pageResourceListActivity2 = this.f8573;
                                if (i42 == 0) {
                                    pageResourceListActivity2.lambda$showMenu$14();
                                    return;
                                }
                                if (i42 == 1) {
                                    pageResourceListActivity2.lambda$showMenu$15();
                                    return;
                                }
                                if (i42 == 2) {
                                    pageResourceListActivity2.lambda$showMenu$16();
                                } else if (i42 != 3) {
                                    pageResourceListActivity2.lambda$showMenu$18();
                                } else {
                                    pageResourceListActivity2.lambda$showMenu$17();
                                }
                            }
                        });
                        return r10;
                    case R.id.action_preview /* 2131362022 */:
                        a52 a52Var = aiVar.f2731;
                        String str = a52Var.f2536;
                        String str2 = a52Var.f2529;
                        String str3 = pageResourceListActivity.userAgent;
                        boolean z = a52Var.f2538;
                        qi qiVar = new qi(8, pageResourceListActivity, aiVar);
                        if (u02Var != u02.image && u02Var != u02.media) {
                            adBlock = pageResourceListActivity.mAdBlock;
                        }
                        AdBlock adBlock3 = adBlock;
                        boolean z2 = pageResourceListActivity.useProxy;
                        pageResourceListActivity = null;
                        try {
                            idm.internet.download.manager.a.m10877(adBlock3, null, this, null, qiVar, u02Var, str, str2, null, str3, null, null, null, false, z, true, false, z2, false);
                            r10 = 1;
                        } catch (Throwable th4) {
                            th = th4;
                            pageResourceListActivity = this;
                            r10 = 1;
                            d43.m4315(pageResourceListActivity, th.getMessage(), r10);
                            return r10;
                        }
                        return r10;
                    case R.id.action_share_link /* 2131362064 */:
                        d43.m4235(pageResourceListActivity, aiVar.f2731.f2536, null, false);
                        return true;
                    default:
                        switch (itemId) {
                            case R.id.action_block_load_url_request_using_filter /* 2131361887 */:
                            case R.id.action_block_resource_using_filter /* 2131361892 */:
                                break;
                            case R.id.action_block_new_tab_using_filter /* 2131361888 */:
                            case R.id.action_block_popup_using_filter /* 2131361889 */:
                                if (d43.m4276(aiVar.f2731.f2536)) {
                                    new ei1(pageResourceListActivity).title(R.string.title_error).canceledOnTouchOutside(false).content(R.string.action_not_allowed).positiveText(R.string.action_ok).show();
                                } else {
                                    final int i7 = 3;
                                    AdblockerHelper.showFilterConfiguration(pageResourceListActivity, pageResourceListActivity.mAdBlock, aiVar, false, new ge0(pageResourceListActivity) { // from class: i.kt1

                                        /* renamed from: ۦۖۙ, reason: contains not printable characters */
                                        public final /* synthetic */ PageResourceListActivity f8573;

                                        {
                                            this.f8573 = pageResourceListActivity;
                                        }

                                        @Override // i.ge0
                                        /* renamed from: run */
                                        public final void mo7149run() {
                                            int i42 = i7;
                                            PageResourceListActivity pageResourceListActivity2 = this.f8573;
                                            if (i42 == 0) {
                                                pageResourceListActivity2.lambda$showMenu$14();
                                                return;
                                            }
                                            if (i42 == 1) {
                                                pageResourceListActivity2.lambda$showMenu$15();
                                                return;
                                            }
                                            if (i42 == 2) {
                                                pageResourceListActivity2.lambda$showMenu$16();
                                            } else if (i42 != 3) {
                                                pageResourceListActivity2.lambda$showMenu$18();
                                            } else {
                                                pageResourceListActivity2.lambda$showMenu$17();
                                            }
                                        }
                                    });
                                }
                                return true;
                            case R.id.action_block_resource_domain /* 2131361890 */:
                                blockResourceDomain(aiVar);
                                return true;
                            case R.id.action_block_resource_url /* 2131361891 */:
                                blockResourceUrl(aiVar);
                                return true;
                            default:
                                switch (itemId) {
                                    case R.id.action_open_incognito_tab /* 2131362010 */:
                                        olVar = pageResourceListActivity.mEventBus;
                                        openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(aiVar.f2731.f2536, BrowserEvents.OpenUrlInNewTab.Location.INCOGNITO);
                                        olVar.m7683(openUrlInNewTab.setFromHistory(true));
                                        he0.m5796(pageResourceListActivity.list, pageResourceListActivity.getString(R.string.success_action), 5000).show();
                                        break;
                                    case R.id.action_open_link_download_editor /* 2131362011 */:
                                        a52 a52Var2 = aiVar.f2731;
                                        rz0.m9024(pageResourceListActivity, a52Var2.f2536, a52Var2.f2529, pageResourceListActivity.userAgent, pageResourceListActivity.useProxy, null, false);
                                        break;
                                    case R.id.action_open_new_tab /* 2131362012 */:
                                        olVar = pageResourceListActivity.mEventBus;
                                        openUrlInNewTab = new BrowserEvents.OpenUrlInNewTab(aiVar.f2731.f2536, BrowserEvents.OpenUrlInNewTab.Location.NEW_TAB);
                                        olVar.m7683(openUrlInNewTab.setFromHistory(true));
                                        he0.m5796(pageResourceListActivity.list, pageResourceListActivity.getString(R.string.success_action), 5000).show();
                                        break;
                                }
                                return true;
                        }
                        return r10;
                }
        }
    }

    private void setOnClickCopyOptionListener(TextView textView, String str) {
        textView.setOnClickListener(new k4(this, textView, str, 18));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCosmeticInfo(View view, int i2, ai aiVar) {
        View inflate = getLayoutInflater().inflate(R.layout.link_preview, (ViewGroup) null);
        WebView webView = (WebView) inflate.findViewById(R.id.preview);
        final MaterialProgressBar materialProgressBar = (MaterialProgressBar) inflate.findViewById(R.id.progressWheel);
        try {
            WebSettings settings = webView.getSettings();
            settings.setJavaScriptEnabled(!d43.m4567(getApplicationContext()).m7927(this.useProxy));
            settings.setDomStorageEnabled(true);
            settings.setCacheMode(-1);
            settings.setDatabaseEnabled(true);
            settings.setSupportZoom(true);
            settings.setBuiltInZoomControls(true);
            settings.setDisplayZoomControls(false);
            settings.setAllowContentAccess(true);
            settings.setAllowFileAccess(true);
            settings.setJavaScriptCanOpenWindowsAutomatically(true);
            settings.setSupportMultipleWindows(false);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setMediaPlaybackRequiresUserGesture(false);
            if (!TextUtils.isEmpty(this.userAgent)) {
                settings.setUserAgentString(this.userAgent);
            }
        } catch (Throwable unused) {
        }
        materialProgressBar.setVisibility(0);
        webView.setWebViewClient(new WebViewClient() { // from class: acr.browser.lightning.activity.PageResourceListActivity.4
            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView2, String str) {
                try {
                    materialProgressBar.setVisibility(8);
                } catch (Exception unused2) {
                }
            }
        });
        webView.setWebChromeClient(new WebChromeClient() { // from class: acr.browser.lightning.activity.PageResourceListActivity.5
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView2, int i3) {
                if (i3 >= 100) {
                    try {
                        materialProgressBar.setVisibility(8);
                    } catch (Exception unused2) {
                    }
                }
            }
        });
        webView.setDownloadListener(new z8(4));
        webView.loadDataWithBaseURL("", TextUtils.concat("<!DOCTYPE html><html><meta name=\"viewport\" content=\"width=device-width, height=device-height, initial-scale=1.0, maximum-scale=1.0, user-scalable=yes\" ><head></head><body style='", isDarkTheme() ? "background-color:#424242; color:white;" : "background-color:#ffffff; color:black;", "'><div style='word-wrap: break-word; font-size:16px; margin-left:10px; margin-right:10px;'>", aiVar.f2735, "</div></body></html>").toString(), "text/html", "utf-8", "");
        new ei1(this).title(R.string.cosmetic_filter).customView(inflate, false).positiveText(R.string.close).neutralText(R.string.copy).onNeutral(new hu0(25, this, aiVar)).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCosmeticMenu(View view, int i2, ai aiVar) {
        MenuInflater menuInflater;
        PopupMenu popupMenu = new PopupMenu(this, view);
        rz0.m9063(popupMenu.getMenu());
        Integer m7856 = d43.m4567(getApplicationContext()).m7856(null);
        int i3 = R.menu.menu_page_resources_cosmetic_row_dark;
        if (m7856 == null) {
            menuInflater = getMenuInflater();
            if (!isDarkTheme()) {
                i3 = R.menu.menu_page_resources_cosmetic_row_light;
            }
        } else {
            menuInflater = getMenuInflater();
        }
        menuInflater.inflate(i3, popupMenu.getMenu());
        popupMenu.setOnMenuItemClickListener(new it1(this, aiVar, view, i2));
        popupMenu.show();
    }

    private static void showFilterSources(TextView textView, cp1 cp1Var) {
        String str;
        if (cp1Var != null) {
            Context context = textView.getContext();
            byte[] bArr = cp1Var.f3811;
            String[] strArr = zj0.f17345;
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            while (bArr != null) {
                int i3 = i2 >> 3;
                if (i3 >= bArr.length) {
                    break;
                }
                if ((bArr[i3] & (1 << (i2 & 7))) != 0) {
                    String string = i2 == 0 ? context.getString(R.string.manual_filters) : i2 < strArr.length ? strArr[i2] : null;
                    if (!TextUtils.isEmpty(string)) {
                        if (sb.length() > 0) {
                            sb.append(", ");
                        }
                        sb.append(string);
                    }
                }
                i2++;
            }
            str = sb.toString();
        } else {
            str = "";
        }
        if (str.isEmpty()) {
            return;
        }
        textView.setText(str);
        ((View) textView.getParent()).setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showInfo(View view, int i2, final ai aiVar) {
        cp1 cp1Var;
        cp1 cp1Var2;
        final ee eeVar = new ee(this, aiVar, view, i2, 3);
        if (aiVar.f2732 == bk0.COSMETIC || (((cp1Var = aiVar.f2739) == null || zj0.m10373(cp1Var)) && ((cp1Var2 = aiVar.f2737) == null || zj0.m10373(cp1Var2)))) {
            eeVar.run();
        } else {
            new bb1(this) { // from class: acr.browser.lightning.activity.PageResourceListActivity.6
                @Override // i.xg0
                public Void doInBackground() {
                    aiVar.m3486(PageResourceListActivity.this.getApplicationContext());
                    return null;
                }

                @Override // i.bb1
                public void onSuccess2(Void r1) {
                    eeVar.run();
                }
            }.execute();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x01ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void showMenu(View view, int i2, ai aiVar) {
        MenuInflater menuInflater;
        Menu menu;
        int i3;
        Menu menu2;
        PopupMenu popupMenu = new PopupMenu(this, view);
        rz0.m9063(popupMenu.getMenu());
        Integer m7856 = d43.m4567(getApplicationContext()).m7856(null);
        int i4 = R.menu.menu_page_resources_network_row_dark;
        if (m7856 == null) {
            menuInflater = getMenuInflater();
            if (!isDarkTheme()) {
                i4 = R.menu.menu_page_resources_network_row_light;
            }
        } else {
            menuInflater = getMenuInflater();
        }
        menuInflater.inflate(i4, popupMenu.getMenu());
        u02 u02Var = aiVar.f2731.f2541;
        boolean z = aiVar.f2738;
        int i5 = R.id.action_block_resource_url;
        if (!z) {
            if (aiVar.m3485()) {
                popupMenu.getMenu().findItem(R.id.action_disable_whitelisting_filter).setVisible(true);
                popupMenu.getMenu().findItem(R.id.action_block_resource_domain).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_block_resource_url).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_block_resource_using_filter).setVisible(false);
            } else if (u02Var == u02.popup) {
                popupMenu.getMenu().findItem(R.id.action_block_resource_domain).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_block_resource_url).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_block_resource_using_filter).setVisible(false);
                menu = popupMenu.getMenu();
                i3 = R.id.action_block_popup_using_filter;
            } else if (u02Var == u02.newTab) {
                popupMenu.getMenu().findItem(R.id.action_block_resource_domain).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_block_resource_url).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_block_resource_using_filter).setVisible(false);
                menu = popupMenu.getMenu();
                i3 = R.id.action_block_new_tab_using_filter;
            } else if (u02Var == u02.download) {
                popupMenu.getMenu().findItem(R.id.action_block_resource_domain).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_block_resource_url).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_block_resource_using_filter).setVisible(false);
                menu = popupMenu.getMenu();
                i3 = R.id.action_block_download_using_filter;
            } else if (u02Var == u02.loadUrl) {
                popupMenu.getMenu().findItem(R.id.action_block_resource_domain).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_block_resource_url).setVisible(false);
                popupMenu.getMenu().findItem(R.id.action_block_resource_using_filter).setVisible(false);
                menu = popupMenu.getMenu();
                i3 = R.id.action_block_load_url_request_using_filter;
            }
            if (TextUtils.isEmpty(aiVar.f2731.f2536)) {
                if (d43.m4238("data:", aiVar.f2731.f2536)) {
                    popupMenu.getMenu().findItem(R.id.action_block_resource_domain).setVisible(false);
                    menu2 = popupMenu.getMenu();
                }
                popupMenu.setOnMenuItemClickListener(new zj1(this, aiVar, view, i2, u02Var));
                popupMenu.show();
            }
            popupMenu.getMenu().findItem(R.id.action_block_resource_domain).setVisible(false);
            popupMenu.getMenu().findItem(R.id.action_block_resource_url).setVisible(false);
            popupMenu.getMenu().findItem(R.id.action_open_new_tab).setVisible(false);
            menu2 = popupMenu.getMenu();
            i5 = R.id.action_open_incognito_tab;
            menu2.findItem(i5).setVisible(false);
            popupMenu.getMenu().findItem(R.id.action_open_link_download_editor).setVisible(false);
            popupMenu.getMenu().findItem(R.id.action_copy_link).setVisible(false);
            popupMenu.getMenu().findItem(R.id.action_share_link).setVisible(false);
            popupMenu.setOnMenuItemClickListener(new zj1(this, aiVar, view, i2, u02Var));
            popupMenu.show();
        }
        popupMenu.getMenu().findItem(R.id.action_disable_blocking_filter).setVisible(true);
        popupMenu.getMenu().findItem(R.id.action_block_resource_domain).setVisible(false);
        popupMenu.getMenu().findItem(R.id.action_block_resource_url).setVisible(false);
        popupMenu.getMenu().findItem(R.id.action_block_resource_using_filter).setVisible(false);
        cp1 cp1Var = aiVar.f2739;
        if (cp1Var == null || (cp1Var.f3823 & (-2147418125)) != -2147418125) {
            u02 u02Var2 = aiVar.f2731.f2541;
            if (u02Var2 == u02.popup) {
                menu = popupMenu.getMenu();
                i3 = R.id.action_allow_this_popup;
            } else if (u02Var2 == u02.newTab) {
                menu = popupMenu.getMenu();
                i3 = R.id.action_allow_this_new_tab;
            } else if (u02Var2 == u02.download) {
                menu = popupMenu.getMenu();
                i3 = R.id.action_allow_this_download;
            } else if (u02Var2 == u02.loadUrl) {
                menu = popupMenu.getMenu();
                i3 = R.id.action_allow_this_load_url_request;
            }
        }
        menu = popupMenu.getMenu();
        i3 = R.id.action_allow_this_resource;
        menu.findItem(i3).setVisible(true);
        if (TextUtils.isEmpty(aiVar.f2731.f2536)) {
        }
        menu2.findItem(i5).setVisible(false);
        popupMenu.getMenu().findItem(R.id.action_open_link_download_editor).setVisible(false);
        popupMenu.getMenu().findItem(R.id.action_copy_link).setVisible(false);
        popupMenu.getMenu().findItem(R.id.action_share_link).setVisible(false);
        popupMenu.setOnMenuItemClickListener(new zj1(this, aiVar, view, i2, u02Var));
        popupMenu.show();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public void onCreate(Bundle bundle) {
        String str;
        fu fuVar;
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        final int i2 = 0;
        if (getIntent() != null) {
            str = getIntent().getStringExtra("extra_url");
            try {
                this.domain = d43.m4508(str);
                this.dataUUID = getIntent().getStringExtra("extra_data_holder_uuid");
                this.tabId = getIntent().getIntExtra("extra_tab_id", -1);
                this.incognito = getIntent().getBooleanExtra("extra_incognito", false);
                this.userAgent = getIntent().getStringExtra("extra_useragent");
                this.useProxy = getIntent().getBooleanExtra("use_proxy", d43.m4561(getApplicationContext(), false).m7973());
                fuVar = (fu) DataHolder.getInstance().retrieve(this.dataUUID);
            } catch (Throwable th) {
                th.printStackTrace();
                fuVar = null;
            }
        } else {
            str = null;
            fuVar = null;
        }
        final int i3 = 1;
        if (TextUtils.isEmpty(this.domain)) {
            d43.m4315(this, getString(R.string.invalid_page), 1);
            finish();
            return;
        }
        setContentView(R.layout.activity_page_resource_list);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        this.list = (ERecyclerView) findViewById(R.id.list);
        TextView textView = (TextView) findViewById(R.id.url);
        if (str.length() > 512) {
            str = str.substring(0, 512);
        }
        textView.setText(str);
        textView.setOnClickListener(new r60(23, this, textView));
        this.noRecord = (MyTextView) findViewById(R.id.noRecord);
        this.adblockerNote = (MyTextView) findViewById(R.id.adblockerNote);
        this.noRecord.setTextColor(d43.m4483(getApplicationContext()));
        this.adblockerNote.setTextColor(d43.m4483(getApplicationContext()));
        toolbar.setTitle(getString(R.string.page_resources));
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.jt1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ PageResourceListActivity f7989;

            {
                this.f7989 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                PageResourceListActivity pageResourceListActivity = this.f7989;
                if (i4 == 0) {
                    pageResourceListActivity.lambda$onCreate$2(view);
                } else if (i4 != 1) {
                    pageResourceListActivity.lambda$onCreate$4(view);
                } else {
                    pageResourceListActivity.lambda$onCreate$3(view);
                }
            }
        });
        this.adapter = new PageResourceListAdapter(fuVar);
        this.list.setLayoutManager(new LinearLayoutManager());
        this.list.setItemAnimator(null);
        this.list.setAdapter(this.adapter);
        if (TextUtils.isEmpty(this.dataUUID) || this.adapter == null || this.tabId == -1) {
            findViewById(R.id.fab).setVisibility(8);
        } else {
            findViewById(R.id.fab).setOnClickListener(new View.OnClickListener(this) { // from class: i.jt1

                /* renamed from: ۦۖۙ, reason: contains not printable characters */
                public final /* synthetic */ PageResourceListActivity f7989;

                {
                    this.f7989 = this;
                }

                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    int i4 = i3;
                    PageResourceListActivity pageResourceListActivity = this.f7989;
                    if (i4 == 0) {
                        pageResourceListActivity.lambda$onCreate$2(view);
                    } else if (i4 != 1) {
                        pageResourceListActivity.lambda$onCreate$4(view);
                    } else {
                        pageResourceListActivity.lambda$onCreate$3(view);
                    }
                }
            });
        }
        final int i4 = 2;
        findViewById(R.id.fab_settings).setOnClickListener(new View.OnClickListener(this) { // from class: i.jt1

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ PageResourceListActivity f7989;

            {
                this.f7989 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                PageResourceListActivity pageResourceListActivity = this.f7989;
                if (i42 == 0) {
                    pageResourceListActivity.lambda$onCreate$2(view);
                } else if (i42 != 1) {
                    pageResourceListActivity.lambda$onCreate$4(view);
                } else {
                    pageResourceListActivity.lambda$onCreate$3(view);
                }
            }
        });
    }

    @Override // android.app.Activity
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.clear();
        getMenuInflater().inflate(R.menu.menu_page_resources_list, menu);
        MenuItem findItem = menu.findItem(getStatusFilterMenuId());
        if (findItem != null) {
            findItem.setChecked(true);
        }
        MenuItem findItem2 = menu.findItem(getTypeFilterMenuId());
        if (findItem2 != null) {
            findItem2.setChecked(true);
        }
        Integer m7873 = d43.m4567(getApplicationContext()).m7873(null);
        MenuItem findItem3 = menu.findItem(R.id.action_search);
        if (m7873 != null) {
            rz0.m9062(vs1.m9741(m7873, vs1.m9741(m7873, findItem3, menu, R.id.action_status_filter), menu, R.id.action_type_filter), m7873.intValue());
        }
        final ESearchView eSearchView = (ESearchView) findItem3.getActionView();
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
        eSearchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() { // from class: acr.browser.lightning.activity.PageResourceListActivity.2
            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextChange(String str) {
                if (!eSearchView.isProgrammaticCollapse() && !d43.m4681(str, PageResourceListActivity.this.lastSearchString)) {
                    PageResourceListActivity.this.lastSearchString = str;
                    PageResourceListActivity.this.adapter.search(PageResourceListActivity.this.lastStatusType, PageResourceListActivity.this.lastFilter, PageResourceListActivity.this.lastAudio, PageResourceListActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // androidx.appcompat.widget.SearchView.OnQueryTextListener
            public boolean onQueryTextSubmit(String str) {
                if (!eSearchView.isProgrammaticCollapse() && !d43.m4681(str, PageResourceListActivity.this.lastSearchString)) {
                    PageResourceListActivity.this.lastSearchString = str;
                    PageResourceListActivity.this.adapter.search(PageResourceListActivity.this.lastStatusType, PageResourceListActivity.this.lastFilter, PageResourceListActivity.this.lastAudio, PageResourceListActivity.this.lastSearchString);
                }
                return true;
            }
        });
        findItem3.setOnActionExpandListener(new MenuItem.OnActionExpandListener() { // from class: acr.browser.lightning.activity.PageResourceListActivity.3
            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionCollapse(MenuItem menuItem) {
                if (!eSearchView.isProgrammaticCollapse() && !TextUtils.isEmpty(PageResourceListActivity.this.lastSearchString)) {
                    PageResourceListActivity.this.lastSearchString = "";
                    PageResourceListActivity.this.adapter.search(PageResourceListActivity.this.lastStatusType, PageResourceListActivity.this.lastFilter, PageResourceListActivity.this.lastAudio, PageResourceListActivity.this.lastSearchString);
                }
                return true;
            }

            @Override // android.view.MenuItem.OnActionExpandListener
            public boolean onMenuItemActionExpand(MenuItem menuItem) {
                if (!eSearchView.isProgrammaticCollapse() && !TextUtils.isEmpty(PageResourceListActivity.this.lastSearchString)) {
                    PageResourceListActivity.this.lastSearchString = "";
                    PageResourceListActivity.this.adapter.search(PageResourceListActivity.this.lastStatusType, PageResourceListActivity.this.lastFilter, PageResourceListActivity.this.lastAudio, PageResourceListActivity.this.lastSearchString);
                }
                return true;
            }
        });
        return true;
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        try {
            PageResourceListAdapter pageResourceListAdapter = this.adapter;
            if (pageResourceListAdapter != null) {
                pageResourceListAdapter.destroy();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0030, code lost:
    
        if (r5 != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x007d, code lost:
    
        r5.search(r4.lastStatusType, r4.lastFilter, r4.lastAudio, r4.lastSearchString);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007b, code lost:
    
        if (r5 != null) goto L41;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:21:0x0048. Please report as an issue. */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        PageResourceListAdapter pageResourceListAdapter;
        u02 u02Var;
        StatusType statusType;
        if (menuItem.getGroupId() == R.id.action_status_filter_group) {
            menuItem.setChecked(true);
            this.lastStatusType = null;
            switch (menuItem.getItemId()) {
                case R.id.type_allowed /* 2131363725 */:
                    statusType = StatusType.ALLOWED;
                    break;
                case R.id.type_blocked /* 2131363727 */:
                    statusType = StatusType.BLOCKED;
                    break;
                case R.id.type_cosmetic /* 2131363728 */:
                    statusType = StatusType.COSMETIC;
                    break;
                case R.id.type_first_party /* 2131363731 */:
                    statusType = StatusType.FIRST_PARTY;
                    break;
                case R.id.type_redirected /* 2131363742 */:
                    statusType = StatusType.REDIRECTED;
                    break;
                case R.id.type_third_party /* 2131363744 */:
                    statusType = StatusType.THIRD_PARTY;
                    break;
                case R.id.type_whitelisted /* 2131363749 */:
                    statusType = StatusType.WHITELISTED;
                    break;
            }
            this.lastStatusType = statusType;
            pageResourceListAdapter = this.adapter;
        } else if (menuItem.getGroupId() == R.id.action_type_filter_group) {
            menuItem.setChecked(true);
            this.lastFilter = null;
            this.lastAudio = false;
            switch (menuItem.getItemId()) {
                case R.id.type_ajax /* 2131363723 */:
                    u02Var = u02.xhr;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_audio /* 2131363726 */:
                    this.lastAudio = true;
                    u02Var = u02.media;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_css /* 2131363729 */:
                    u02Var = u02.stylesheet;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_download /* 2131363730 */:
                    u02Var = u02.download;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_font /* 2131363732 */:
                    u02Var = u02.font;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_iframe /* 2131363734 */:
                    u02Var = u02.sub_frame;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_image /* 2131363735 */:
                    u02Var = u02.image;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_js /* 2131363736 */:
                    u02Var = u02.script;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_load_url /* 2131363739 */:
                    u02Var = u02.loadUrl;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_new_tab /* 2131363740 */:
                    u02Var = u02.newTab;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_popup /* 2131363741 */:
                    u02Var = u02.popup;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_unknown /* 2131363745 */:
                    u02Var = u02.other;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_video /* 2131363746 */:
                    u02Var = u02.media;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_webpage /* 2131363747 */:
                    u02Var = u02.document;
                    this.lastFilter = u02Var;
                    break;
                case R.id.type_websocket /* 2131363748 */:
                    u02Var = u02.websocket;
                    this.lastFilter = u02Var;
                    break;
            }
            pageResourceListAdapter = this.adapter;
        }
        return true;
    }
}
