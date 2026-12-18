package idm.internet.download.manager.userscript.activities;

import acr.browser.lightning.activity.MyAppCompatActivity;
import acr.browser.lightning.app.BrowserApp;
import acr.browser.lightning.utils.AdBlock;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.rengwuxian.materialedittext.ESwitch;
import com.rengwuxian.materialedittext.HeaderFooterRecyclerView;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import i.ck2;
import i.d43;
import i.k13;
import i.lt2;
import i.ok;
import i.p7;
import i.tt;
import i.vc1;
import i.w13;
import i.x13;
import i.y13;
import i.z81;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.IllegalFormatException;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class UserScriptPermissionActivity extends MyAppCompatActivity {

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final ConcurrentHashMap f18308 = new ConcurrentHashMap();

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public w13 f18312;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public boolean f18316;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public AdBlock f18317;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public UserScript f18318;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public View f18320;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f18313 = new ArrayList();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final TreeSet f18315 = new TreeSet();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final TreeSet f18314 = new TreeSet();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ArrayList f18309 = new ArrayList();

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final TreeSet f18310 = new TreeSet();

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final TreeSet f18311 = new TreeSet();

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final ArrayList f18319 = new ArrayList();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static y13 m10991(Intent intent) {
        String stringExtra = intent == null ? null : intent.getStringExtra("userscript_permission_preview");
        if (stringExtra == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = f18308;
        y13 y13Var = (y13) concurrentHashMap.get(stringExtra);
        if (y13Var != null) {
            concurrentHashMap.remove(y13Var.f16510, y13Var);
            tt ttVar = (tt) y13Var.f16511.get();
            if (ttVar != null) {
                ttVar.getLifecycle().mo5098(y13Var);
            }
        }
        return y13Var;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m10992(UserScript userScript, UserScript userScript2) {
        userScript2.setGrantedPermissions(userScript.getGrantedPermissions());
        userScript2.setAllowDownloadWithoutConfirmation(userScript.isAllowDownloadWithoutConfirmation());
        userScript2.setShowToastWhenDownloading(userScript.isShowToastWhenDownloading());
        userScript2.setAllowedHosts(userScript.getAllowedHosts());
        userScript2.setDeniedHosts(userScript.getDeniedHosts());
        userScript2.setBlockedHosts(userScript.getBlockedHosts());
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static void m10993(UserScriptPermissionActivity userScriptPermissionActivity, MaterialEditText materialEditText) {
        String obj = materialEditText.getText() == null ? "" : materialEditText.getText().toString();
        String m6908 = lt2.m6908(obj);
        if (m6908 == null || "*".equals(m6908) || "self".equals(m6908)) {
            materialEditText.setError(userScriptPermissionActivity.getString(lt2.m6884(obj) == 2 ? R.string.userscript_host_tld_rejected : R.string.userscript_host_invalid));
            return;
        }
        userScriptPermissionActivity.f18314.remove(m6908);
        userScriptPermissionActivity.f18309.remove(m6908);
        if (!lt2.m6866(userScriptPermissionActivity.f18318.getConnectUrls(), m6908)) {
            userScriptPermissionActivity.f18315.add(m6908);
        }
        materialEditText.setText("");
        userScriptPermissionActivity.m10996();
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, androidx.fragment.app.FragmentActivity, i.tt, i.st, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BrowserApp.getAppComponent().inject(this);
        setContentView(R.layout.activity_userscript_permission);
        if (m10995()) {
            y13 y13Var = (y13) f18308.get(getIntent().getStringExtra("userscript_permission_preview"));
            m10994(y13Var != null ? y13Var.f16513 : null);
        } else {
            k13 m6389 = k13.m6389(getApplicationContext());
            ok okVar = new ok(this, m6389, getIntent() != null ? getIntent().getStringExtra("extra_script_id") : null, 4);
            m6389.getClass();
            p7.m8078().m8117(new z81(m6389, this, okVar, 15));
        }
    }

    @Override // acr.browser.lightning.activity.MyAppCompatActivity, i.v7, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        k13.m6389(getApplicationContext()).m6418(this);
        if (isFinishing() && m10995() && !this.f18316) {
            m10991(getIntent());
        }
        super.onDestroy();
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final void m10994(UserScript userScript) {
        ArrayList arrayList;
        this.f18318 = userScript;
        final int i2 = 1;
        if (userScript == null) {
            d43.m4315(this, getString(R.string.invalid_userscript), 1);
            m10997();
            return;
        }
        String str = d43.m4567(getApplicationContext()).f10987;
        TreeSet treeSet = new TreeSet(String.CASE_INSENSITIVE_ORDER);
        treeSet.addAll(this.f18318.getGrantedPermissions());
        Iterator<String> it = this.f18318.getMethodsUsed().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            arrayList = this.f18313;
            String str2 = null;
            if (!hasNext) {
                break;
            }
            String next = it.next();
            if (!"GM_info".equals(next)) {
                if (!TextUtils.isEmpty(str)) {
                    boolean startsWith = str.startsWith(".");
                    String substring = startsWith ? str.substring(1) : str;
                    if (!substring.isEmpty()) {
                        try {
                            str2 = String.format(Locale.ROOT, substring, startsWith ? next : next.replaceFirst("GM\\.", "GM_"));
                        } catch (IllegalFormatException unused) {
                        }
                    }
                }
                arrayList.add(new x13(next, str2, treeSet.contains(next)));
            }
        }
        Set<String> allowedHosts = this.f18318.getAllowedHosts();
        TreeSet treeSet2 = this.f18315;
        treeSet2.addAll(allowedHosts);
        Set<String> deniedHosts = this.f18318.getDeniedHosts();
        TreeSet treeSet3 = this.f18314;
        treeSet3.addAll(deniedHosts);
        List<String> blockedHosts = this.f18318.getBlockedHosts();
        ArrayList arrayList2 = this.f18309;
        arrayList2.addAll(blockedHosts);
        this.f18310.addAll(treeSet2);
        this.f18311.addAll(treeSet3);
        this.f18319.addAll(arrayList2);
        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        HeaderFooterRecyclerView headerFooterRecyclerView = (HeaderFooterRecyclerView) findViewById(R.id.list);
        final int i3 = 0;
        this.f18312 = new w13(this, arrayList, (!this.f18318.isNetworkUsed() && this.f18318.getConnectUrls().isEmpty() && treeSet2.isEmpty() && treeSet3.isEmpty() && arrayList2.isEmpty()) ? false : true);
        headerFooterRecyclerView.setLayoutManager(new LinearLayoutManager());
        headerFooterRecyclerView.setItemAnimator(null);
        headerFooterRecyclerView.setAdapter(this.f18312.getAdapter());
        findViewById(R.id.fab).setOnClickListener(new View.OnClickListener(this) { // from class: i.q13

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ UserScriptPermissionActivity f11949;

            {
                this.f11949 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ESwitch eSwitch;
                int i4 = i3;
                UserScriptPermissionActivity userScriptPermissionActivity = this.f11949;
                if (i4 != 0) {
                    ConcurrentHashMap concurrentHashMap = UserScriptPermissionActivity.f18308;
                    try {
                        userScriptPermissionActivity.m10997();
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                ArrayList arrayList3 = userScriptPermissionActivity.f18309;
                TreeSet treeSet4 = userScriptPermissionActivity.f18314;
                TreeSet treeSet5 = userScriptPermissionActivity.f18315;
                ArrayList arrayList4 = userScriptPermissionActivity.f18313;
                TreeSet treeSet6 = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                boolean isAllowDownloadWithoutConfirmation = userScriptPermissionActivity.f18318.isAllowDownloadWithoutConfirmation();
                boolean isShowToastWhenDownloading = userScriptPermissionActivity.f18318.isShowToastWhenDownloading();
                View view2 = userScriptPermissionActivity.f18312.f15525;
                if (view2 != null) {
                    eSwitch = (ESwitch) view2.findViewById(R.id.switchGrantAll);
                    View findViewById = userScriptPermissionActivity.f18312.f15525.findViewById(R.id.llDownloadOptions);
                    ESwitch eSwitch2 = (ESwitch) userScriptPermissionActivity.f18312.f15525.findViewById(R.id.switchAllowDownload);
                    ESwitch eSwitch3 = (ESwitch) userScriptPermissionActivity.f18312.f15525.findViewById(R.id.switchShowToast);
                    if (findViewById != null && findViewById.getVisibility() == 0) {
                        isAllowDownloadWithoutConfirmation = eSwitch2.isChecked();
                        isShowToastWhenDownloading = eSwitch3.isChecked();
                    }
                } else {
                    eSwitch = null;
                }
                boolean z = isShowToastWhenDownloading;
                boolean z2 = isAllowDownloadWithoutConfirmation;
                ESwitch eSwitch4 = eSwitch;
                if (eSwitch4 == null || !eSwitch4.isChecked()) {
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        x13 x13Var = (x13) arrayList4.get(i5);
                        if (x13Var.f16027) {
                            treeSet6.add(x13Var.f16026);
                        }
                    }
                } else {
                    treeSet6.add("*");
                }
                if (!userScriptPermissionActivity.m10995()) {
                    new s13(userScriptPermissionActivity, userScriptPermissionActivity, k13.m6389(userScriptPermissionActivity.getApplicationContext()), treeSet6, z2, z, new TreeSet((Collection) treeSet5), new TreeSet((Collection) treeSet4), new ArrayList(arrayList3)).execute();
                    return;
                }
                userScriptPermissionActivity.f18318.setGrantedPermissions(treeSet6);
                userScriptPermissionActivity.f18318.setAllowDownloadWithoutConfirmation(z2);
                userScriptPermissionActivity.f18318.setShowToastWhenDownloading(z);
                userScriptPermissionActivity.f18318.setAllowedHosts(treeSet5);
                userScriptPermissionActivity.f18318.setDeniedHosts(treeSet4);
                userScriptPermissionActivity.f18318.setBlockedHosts(arrayList3);
                userScriptPermissionActivity.m10997();
            }
        });
        toolbar.setTitle(R.string.manage_permissions);
        try {
            setSupportActionBar(toolbar);
        } catch (Exception unused2) {
        }
        toolbar.setNavigationIcon(R.drawable.ic_action_back_arrow);
        toolbar.setNavigationOnClickListener(new View.OnClickListener(this) { // from class: i.q13

            /* renamed from: ۦۖۙ, reason: contains not printable characters */
            public final /* synthetic */ UserScriptPermissionActivity f11949;

            {
                this.f11949 = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ESwitch eSwitch;
                int i4 = i2;
                UserScriptPermissionActivity userScriptPermissionActivity = this.f11949;
                if (i4 != 0) {
                    ConcurrentHashMap concurrentHashMap = UserScriptPermissionActivity.f18308;
                    try {
                        userScriptPermissionActivity.m10997();
                        return;
                    } catch (Exception unused22) {
                        return;
                    }
                }
                ArrayList arrayList3 = userScriptPermissionActivity.f18309;
                TreeSet treeSet4 = userScriptPermissionActivity.f18314;
                TreeSet treeSet5 = userScriptPermissionActivity.f18315;
                ArrayList arrayList4 = userScriptPermissionActivity.f18313;
                TreeSet treeSet6 = new TreeSet(String.CASE_INSENSITIVE_ORDER);
                boolean isAllowDownloadWithoutConfirmation = userScriptPermissionActivity.f18318.isAllowDownloadWithoutConfirmation();
                boolean isShowToastWhenDownloading = userScriptPermissionActivity.f18318.isShowToastWhenDownloading();
                View view2 = userScriptPermissionActivity.f18312.f15525;
                if (view2 != null) {
                    eSwitch = (ESwitch) view2.findViewById(R.id.switchGrantAll);
                    View findViewById = userScriptPermissionActivity.f18312.f15525.findViewById(R.id.llDownloadOptions);
                    ESwitch eSwitch2 = (ESwitch) userScriptPermissionActivity.f18312.f15525.findViewById(R.id.switchAllowDownload);
                    ESwitch eSwitch3 = (ESwitch) userScriptPermissionActivity.f18312.f15525.findViewById(R.id.switchShowToast);
                    if (findViewById != null && findViewById.getVisibility() == 0) {
                        isAllowDownloadWithoutConfirmation = eSwitch2.isChecked();
                        isShowToastWhenDownloading = eSwitch3.isChecked();
                    }
                } else {
                    eSwitch = null;
                }
                boolean z = isShowToastWhenDownloading;
                boolean z2 = isAllowDownloadWithoutConfirmation;
                ESwitch eSwitch4 = eSwitch;
                if (eSwitch4 == null || !eSwitch4.isChecked()) {
                    for (int i5 = 0; i5 < arrayList4.size(); i5++) {
                        x13 x13Var = (x13) arrayList4.get(i5);
                        if (x13Var.f16027) {
                            treeSet6.add(x13Var.f16026);
                        }
                    }
                } else {
                    treeSet6.add("*");
                }
                if (!userScriptPermissionActivity.m10995()) {
                    new s13(userScriptPermissionActivity, userScriptPermissionActivity, k13.m6389(userScriptPermissionActivity.getApplicationContext()), treeSet6, z2, z, new TreeSet((Collection) treeSet5), new TreeSet((Collection) treeSet4), new ArrayList(arrayList3)).execute();
                    return;
                }
                userScriptPermissionActivity.f18318.setGrantedPermissions(treeSet6);
                userScriptPermissionActivity.f18318.setAllowDownloadWithoutConfirmation(z2);
                userScriptPermissionActivity.f18318.setShowToastWhenDownloading(z);
                userScriptPermissionActivity.f18318.setAllowedHosts(treeSet5);
                userScriptPermissionActivity.f18318.setDeniedHosts(treeSet4);
                userScriptPermissionActivity.f18318.setBlockedHosts(arrayList3);
                userScriptPermissionActivity.m10997();
            }
        });
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final boolean m10995() {
        return getIntent() != null && getIntent().hasExtra("userscript_permission_preview");
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final void m10996() {
        UserScript userScript;
        if (this.f18320 == null || (userScript = this.f18318) == null) {
            return;
        }
        List<String> connectUrls = userScript.getConnectUrls();
        boolean m6866 = lt2.m6866(connectUrls, "*");
        ESwitch eSwitch = (ESwitch) this.f18320.findViewById(R.id.switchAllowAllHosts);
        eSwitch.setOnCheckedChangeListener(null);
        TreeSet treeSet = this.f18315;
        boolean contains = treeSet.contains("*");
        TreeSet treeSet2 = this.f18314;
        boolean z = false;
        eSwitch.setChecked(contains || (m6866 && !treeSet2.contains("*")));
        eSwitch.setOnCheckedChangeListener(new vc1(this, m6866));
        this.f18320.findViewById(R.id.tvAllowAllHostsSource).setVisibility(m6866 ? 0 : 8);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        for (String str : connectUrls) {
            String m6908 = lt2.m6908(str);
            if (m6908 == null) {
                arrayList.add(str);
            } else if (!"*".equals(m6908) && !linkedHashMap.containsKey(m6908)) {
                linkedHashMap.put(m6908, 0);
            }
        }
        Iterator it = treeSet.iterator();
        while (it.hasNext()) {
            String str2 = (String) it.next();
            if (!"*".equals(str2) && !linkedHashMap.containsKey(str2)) {
                linkedHashMap.put(str2, 1);
            }
        }
        Iterator it2 = treeSet2.iterator();
        while (it2.hasNext()) {
            String str3 = (String) it2.next();
            if (!"*".equals(str3) && !linkedHashMap.containsKey(str3)) {
                linkedHashMap.put(str3, 1);
            }
        }
        Iterator it3 = this.f18309.iterator();
        while (it3.hasNext()) {
            String str4 = (String) it3.next();
            if (!linkedHashMap.containsKey(str4)) {
                linkedHashMap.put(str4, 2);
            }
        }
        LinearLayout linearLayout = (LinearLayout) this.f18320.findViewById(R.id.llHosts);
        linearLayout.removeAllViews();
        LayoutInflater from = LayoutInflater.from(this);
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            final String str5 = (String) entry.getKey();
            int intValue = ((Integer) entry.getValue()).intValue();
            View inflate = from.inflate(R.layout.item_userscript_host, linearLayout, z);
            final boolean z2 = intValue == 0 ? true : z;
            if (!treeSet2.contains(str5) && (z2 || treeSet.contains(str5))) {
                z = true;
            }
            ((TextView) inflate.findViewById(R.id.tvHost)).setText(UserScript.getHostRuleLabel(this, str5));
            ((TextView) inflate.findViewById(R.id.tvHostSource)).setText((z || !(z2 || treeSet2.contains(str5))) ? z2 ? R.string.userscript_host_declared : z ? R.string.userscript_host_allowed_by_you : R.string.userscript_host_blocked_recently : R.string.userscript_host_blocked_by_you);
            ESwitch eSwitch2 = (ESwitch) inflate.findViewById(R.id.switchHostAllowed);
            eSwitch2.setChecked(z);
            eSwitch2.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: i.r13
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z3) {
                    UserScriptPermissionActivity userScriptPermissionActivity = UserScriptPermissionActivity.this;
                    TreeSet treeSet3 = userScriptPermissionActivity.f18315;
                    TreeSet treeSet4 = userScriptPermissionActivity.f18314;
                    String str6 = str5;
                    if (z3) {
                        treeSet4.remove(str6);
                        userScriptPermissionActivity.f18309.remove(str6);
                        if (!z2) {
                            treeSet3.add(str6);
                        }
                    } else {
                        treeSet3.remove(str6);
                        treeSet4.add(str6);
                    }
                    compoundButton.post(new ht2(userScriptPermissionActivity, 3));
                }
            });
            View findViewById = inflate.findViewById(R.id.btnRemoveHost);
            findViewById.setVisibility(z2 ? 8 : 0);
            findViewById.setOnClickListener(new ck2(2, this, str5));
            linearLayout.addView(inflate);
            z = false;
        }
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            String str6 = (String) it4.next();
            View inflate2 = from.inflate(R.layout.item_userscript_host, (ViewGroup) linearLayout, false);
            ((TextView) inflate2.findViewById(R.id.tvHost)).setText(str6);
            ((TextView) inflate2.findViewById(R.id.tvHostSource)).setText(lt2.m6884(str6) == 2 ? R.string.userscript_host_ignored_tld : R.string.userscript_host_ignored_invalid);
            inflate2.findViewById(R.id.switchHostAllowed).setVisibility(8);
            inflate2.findViewById(R.id.btnRemoveHost).setVisibility(8);
            linearLayout.addView(inflate2);
        }
        this.f18320.findViewById(R.id.tvNoHosts).setVisibility((linkedHashMap.isEmpty() && arrayList.isEmpty()) ? 0 : 8);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final void m10997() {
        if (this.f18318 == null) {
            setResult(0);
        } else {
            Intent putExtra = new Intent().putExtra("extra_script_id", this.f18318.getScriptId());
            if (m10995()) {
                putExtra.putExtra("userscript_permission_preview", getIntent().getStringExtra("userscript_permission_preview"));
                this.f18316 = true;
            }
            setResult(-1, putExtra);
        }
        finish();
    }
}
