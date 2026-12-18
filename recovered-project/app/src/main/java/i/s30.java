package i;

import acr.browser.lightning.adapters.ActionableAdapter;
import android.app.Activity;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.turbr00t.idm.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class s30 implements Runnable {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f13308;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f13309;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f13310;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f13311 = 0;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f13312;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f13313;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ KeyEvent.Callback f13314;

    public /* synthetic */ s30(LinearLayout linearLayout, CustomDNSInfo customDNSInfo, boolean z, Activity activity, Runnable[] runnableArr, TextView textView) {
        this.f13314 = linearLayout;
        this.f13313 = customDNSInfo;
        this.f13312 = z;
        this.f13308 = activity;
        this.f13309 = runnableArr;
        this.f13310 = textView;
    }

    public /* synthetic */ s30(mi1 mi1Var, n9 n9Var, AtomicReference atomicReference, c01 c01Var, ActionableAdapter actionableAdapter, boolean z) {
        this.f13314 = mi1Var;
        this.f13313 = n9Var;
        this.f13308 = atomicReference;
        this.f13309 = c01Var;
        this.f13310 = actionableAdapter;
        this.f13312 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f13311;
        boolean z = this.f13312;
        Object obj = this.f13310;
        Object obj2 = this.f13309;
        Object obj3 = this.f13308;
        Object obj4 = this.f13313;
        KeyEvent.Callback callback = this.f13314;
        if (i2 != 0) {
            n9 n9Var = (n9) obj4;
            c01 c01Var = (c01) obj2;
            ActionableAdapter actionableAdapter = (ActionableAdapter) obj;
            ((mi1) callback).dismiss();
            c01 c01Var2 = (c01) ((AtomicReference) obj3).get();
            HashMap hashMap = d43.O;
            if (c01Var2 != null) {
                c01Var = c01Var2;
            }
            n9Var.mo1159(new du2(c01Var, actionableAdapter.getSelectedItems(), Boolean.valueOf(z)));
            return;
        }
        LinearLayout linearLayout = (LinearLayout) callback;
        CustomDNSInfo customDNSInfo = (CustomDNSInfo) obj4;
        Activity activity = (Activity) obj3;
        Runnable[] runnableArr = (Runnable[]) obj2;
        TextView textView = (TextView) obj;
        linearLayout.removeAllViews();
        List<String> customDnsEntryPayloadsForType = customDNSInfo.getCustomDnsEntryPayloadsForType(customDNSInfo.getType(), z);
        Iterator<String> it = customDnsEntryPayloadsForType.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            String customDnsEntryAddress = CustomDNSInfo.getCustomDnsEntryAddress(next);
            String customDnsEntryTlsHost = CustomDNSInfo.getCustomDnsEntryTlsHost(next);
            String customDnsEntryLabel = CustomDNSInfo.getCustomDnsEntryLabel(next);
            View inflate = activity.getLayoutInflater().inflate(R.layout.item_dns_entry, (ViewGroup) linearLayout, false);
            StringBuilder sb = new StringBuilder();
            sb.append(activity.getString(R.string.label));
            sb.append(": ");
            if (TextUtils.isEmpty(customDnsEntryLabel)) {
                customDnsEntryLabel = activity.getString(R.string.agent_custom);
            }
            sb.append(customDnsEntryLabel);
            sb.append("\n");
            sb.append(activity.getString(R.string.host));
            sb.append(": ");
            sb.append(customDnsEntryAddress);
            if (customDNSInfo.getType() == 1 && !TextUtils.isEmpty(customDnsEntryTlsHost)) {
                sb.append("\n");
                sb.append(activity.getString(R.string.dns_tls_hostname));
                sb.append(": ");
                sb.append(customDnsEntryTlsHost);
            }
            ((TextView) inflate.findViewById(R.id.dns_entry_text)).setText(sb);
            inflate.findViewById(R.id.dns_entry_delete).setOnClickListener(new x30(customDNSInfo, z, customDnsEntryAddress, runnableArr));
            linearLayout.addView(inflate);
        }
        textView.setVisibility(customDnsEntryPayloadsForType.isEmpty() ? 0 : 8);
    }
}
