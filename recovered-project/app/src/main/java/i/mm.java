package i;

import acr.browser.lightning.activity.MyAppCompatActivity;
import android.app.Activity;
import android.content.Intent;
import idm.internet.download.manager.userscript.UserScript;
import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mm {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public Object f9696;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Object f9697;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Object f9698;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public boolean f9699;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object f9700;

    public mm() {
        this.f9698 = new HashSet();
        this.f9700 = new HashSet();
        this.f9697 = new HashSet();
        this.f9696 = new HashMap();
    }

    public mm(n9 n9Var, boolean z, MyAppCompatActivity myAppCompatActivity, Activity activity, xz2 xz2Var) {
        this.f9698 = n9Var;
        this.f9699 = z;
        this.f9700 = myAppCompatActivity;
        this.f9697 = activity;
        this.f9696 = xz2Var;
    }

    public mm(nm nmVar, qm qmVar) {
        this.f9696 = nmVar;
        this.f9698 = qmVar;
        nf2 m8644 = qmVar.m8644(1);
        this.f9700 = m8644;
        this.f9697 = new lm(nmVar, this, m8644);
    }

    public mm(String str, String str2, String str3, String str4, String str5) {
        this.f9698 = str;
        this.f9700 = str2;
        str4 = lz2.f9231.contains(str4) ? str4 : "strict-origin-when-cross-origin";
        this.f9697 = str4;
        this.f9696 = lz2.m7064(str3, str5, str4);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m7298(UserScript userScript) {
        MyAppCompatActivity myAppCompatActivity = (MyAppCompatActivity) this.f9700;
        ConcurrentHashMap concurrentHashMap = UserScriptPermissionActivity.f18308;
        if (myAppCompatActivity.isFinishing() || myAppCompatActivity.isDestroyed()) {
            jk.m6318("Userscript preview owner is no longer active");
            return;
        }
        UserScript userScript2 = new UserScript();
        userScript2.setScriptId(userScript.getScriptId());
        userScript2.setName(userScript.getName());
        userScript2.setDescription(userScript.getDescription());
        userScript2.setMethodsUsed(userScript.getMethodsUsed());
        userScript2.getConnectUrls().addAll(userScript.getConnectUrls());
        UserScriptPermissionActivity.m10992(userScript, userScript2);
        y13 y13Var = new y13(myAppCompatActivity, userScript2);
        ConcurrentHashMap concurrentHashMap2 = UserScriptPermissionActivity.f18308;
        String str = y13Var.f16510;
        concurrentHashMap2.put(str, y13Var);
        myAppCompatActivity.getLifecycle().mo5099(y13Var);
        Intent putExtra = new Intent(myAppCompatActivity, (Class<?>) UserScriptPermissionActivity.class).putExtra("userscript_permission_preview", str);
        myAppCompatActivity.setActivityResultListener(new ck((n9) this.f9698, myAppCompatActivity, userScript, (xz2) this.f9696, putExtra, 2));
        try {
            myAppCompatActivity.startActivityForResult(putExtra, 161);
        } catch (Error | RuntimeException e) {
            UserScriptPermissionActivity.m10991(putExtra);
            myAppCompatActivity.setActivityResultListener(null);
            throw e;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        r7 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[LOOP:0: B:4:0x0015->B:30:?, LOOP_END, SYNTHETIC] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean m7299(cy cyVar) {
        boolean z;
        String str = cyVar.f3919;
        HashMap hashMap = (HashMap) this.f9696;
        String str2 = cyVar.f3923;
        List<cy> list = (List) hashMap.get(str2);
        if (list == null) {
            return false;
        }
        for (cy cyVar2 : list) {
            String str3 = cyVar2.f3917;
            if (cyVar2.m4141() && !cyVar2.m4144()) {
                boolean m4141 = cyVar.m4141();
                z = cyVar.f3918;
                if (!m4141 && !cyVar.m4144() && d43.m4273(cyVar2.f3923, str2)) {
                    if (!cyVar2.f3918) {
                        if ((r3 = cyVar2.f3919) == null) {
                        }
                    }
                    if (!z) {
                        return true;
                    }
                }
            }
            z = false;
            if (!z) {
            }
        }
        return false;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m7300(cy cyVar) {
        HashMap hashMap = (HashMap) this.f9696;
        if (cyVar != null) {
            String str = cyVar.f3923;
            if (cyVar.m4141()) {
                if (!cyVar.m4144()) {
                    List list = (List) hashMap.get(str);
                    if (list == null) {
                        list = new ArrayList();
                        hashMap.put(str, list);
                    }
                    list.add(cyVar);
                    return;
                }
                if (cyVar.m4143()) {
                    if (str.isEmpty()) {
                        return;
                    }
                    ((HashSet) this.f9700).add(str);
                    return;
                }
                if (str.isEmpty()) {
                    l80 l80Var = cyVar.f3925;
                    if (l80Var == null || !l80Var.m6719()) {
                        return;
                    }
                    this.f9699 = true;
                    return;
                }
                ((HashSet) this.f9698).add(str);
                ct m4132 = cy.m4132(str);
                if (m4132 == null || m4132.f3841 != 2) {
                    return;
                }
                ct m41322 = cy.m4132(str);
                if ((m41322 != null ? ((List) m41322.f3842).size() : -1) == 0) {
                    ct m41323 = cy.m4132(str);
                    String str2 = m41323 != null ? (String) m41323.f3843 : null;
                    if (str2 == null || str2.isEmpty()) {
                        return;
                    }
                    ((HashSet) this.f9697).add(str2);
                }
            }
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m7301() {
        synchronized (((nm) this.f9696)) {
            if (this.f9699) {
                return;
            }
            this.f9699 = true;
            te3.m9321((nf2) this.f9700);
            try {
                ((qm) this.f9698).m8658();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public boolean m7302(cy cyVar) {
        boolean m4144 = cyVar.m4144();
        String str = cyVar.f3923;
        if (!m4144) {
            return false;
        }
        if (cyVar.m4143()) {
            return ((HashSet) this.f9700).contains(str);
        }
        if (!this.f9699 && !((HashSet) this.f9698).contains(str)) {
            ct m4132 = cy.m4132(str);
            if (m4132 == null || m4132.f3841 != 2) {
                return false;
            }
            HashSet hashSet = (HashSet) this.f9697;
            ct m41322 = cy.m4132(str);
            if (!hashSet.contains(m41322 != null ? (String) m41322.f3843 : null)) {
                return false;
            }
        }
        return true;
    }
}
