package i;

import acr.browser.lightning.activity.BrowserHistoryActivity;
import acr.browser.lightning.activity.MyAppCompatActivity;
import com.turbr00t.idm.R;
import com.weiwangcn.betterspinner.library.material.MaterialBetterSpinner;
import idm.internet.download.manager.userscript.activities.UserScriptLogActivity;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class sk implements li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f13505;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f13506;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f13507;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13508;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ MyAppCompatActivity f13509;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Number f13510;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Number f13511;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f13512;

    public /* synthetic */ sk(MyAppCompatActivity myAppCompatActivity, Number number, Number number2, Object obj, Object obj2, Object obj3, Object obj4, int i2) {
        this.f13508 = i2;
        this.f13509 = myAppCompatActivity;
        this.f13511 = number;
        this.f13510 = number2;
        this.f13505 = obj;
        this.f13506 = obj2;
        this.f13507 = obj3;
        this.f13512 = obj4;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        if (android.text.TextUtils.isEmpty(r1) != false) goto L23;
     */
    @Override // i.li1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(mi1 mi1Var, m30 m30Var) {
        String str;
        int i2 = this.f13508;
        Object obj = this.f13512;
        Object obj2 = this.f13507;
        Object obj3 = this.f13506;
        Object obj4 = this.f13505;
        Number number = this.f13510;
        Number number2 = this.f13511;
        MyAppCompatActivity myAppCompatActivity = this.f13509;
        if (i2 == 0) {
            ((BrowserHistoryActivity) myAppCompatActivity).lambda$onOptionsItemSelected$8((AtomicInteger) number2, (AtomicInteger) number, (AtomicInteger) obj4, (AtomicInteger) obj3, (AtomicInteger) obj2, (AtomicInteger) obj, mi1Var, m30Var);
            return;
        }
        if (i2 == 1) {
            ((BrowserHistoryActivity) myAppCompatActivity).lambda$onOptionsItemSelected$13((AtomicInteger) number2, (AtomicInteger) number, (AtomicInteger) obj4, (AtomicInteger) obj3, (AtomicInteger) obj2, (AtomicInteger) obj, mi1Var, m30Var);
            return;
        }
        UserScriptLogActivity userScriptLogActivity = (UserScriptLogActivity) myAppCompatActivity;
        AtomicLong atomicLong = (AtomicLong) number2;
        AtomicLong atomicLong2 = (AtomicLong) number;
        MaterialBetterSpinner materialBetterSpinner = (MaterialBetterSpinner) obj4;
        f5 f5Var = (f5) obj3;
        MaterialBetterSpinner materialBetterSpinner2 = (MaterialBetterSpinner) obj2;
        MaterialBetterSpinner materialBetterSpinner3 = (MaterialBetterSpinner) obj;
        int i3 = UserScriptLogActivity.f18282;
        if (atomicLong.get() > 0 && atomicLong2.get() > 0 && atomicLong.get() > atomicLong2.get()) {
            d43.m4315(userScriptLogActivity, userScriptLogActivity.getString(R.string.err_start_date_greater_than_end_date), 1);
            return;
        }
        int selectedIndex = materialBetterSpinner.getSelectedIndex();
        yx2 yx2Var = (selectedIndex <= 0 || selectedIndex >= f5Var.getCount()) ? null : (yx2) f5Var.getItem(selectedIndex);
        if (yx2Var != null) {
            str = yx2Var.f17013;
        }
        str = null;
        userScriptLogActivity.f18296 = str;
        userScriptLogActivity.f18295 = userScriptLogActivity.f18300.m6661(str);
        String obj5 = materialBetterSpinner2.getText().toString();
        if (obj5.equals(userScriptLogActivity.f18292)) {
            userScriptLogActivity.f18294 = null;
        } else {
            userScriptLogActivity.f18294 = obj5;
        }
        String obj6 = materialBetterSpinner3.getText().toString();
        if (obj6.equals(userScriptLogActivity.f18292)) {
            userScriptLogActivity.f18297 = null;
        } else {
            userScriptLogActivity.f18297 = obj6;
        }
        userScriptLogActivity.f18298 = atomicLong.get();
        userScriptLogActivity.f18291 = atomicLong2.get();
        userScriptLogActivity.f18288 = 0L;
        userScriptLogActivity.m10990();
        mi1Var.dismiss();
    }
}
