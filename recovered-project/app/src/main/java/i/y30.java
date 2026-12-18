package i;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.widget.ImageView;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.aspsine.multithreaddownload.core.TileInfo;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class y30 implements y2, li1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f16521;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f16522;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f16523;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Activity f16524;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ boolean f16525;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Object f16526;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Object f16527;

    public /* synthetic */ y30(Activity activity, ImageView imageView, TileInfo tileInfo, c01 c01Var, Integer num, AtomicReference atomicReference, boolean z) {
        this.f16527 = c01Var;
        this.f16524 = activity;
        this.f16526 = tileInfo;
        this.f16521 = atomicReference;
        this.f16522 = num;
        this.f16523 = imageView;
        this.f16525 = z;
    }

    public /* synthetic */ y30(MaterialEditText materialEditText, Activity activity, CustomDNSInfo customDNSInfo, boolean z, MaterialEditText materialEditText2, MaterialEditText materialEditText3, qi qiVar) {
        this.f16527 = materialEditText;
        this.f16524 = activity;
        this.f16526 = customDNSInfo;
        this.f16525 = z;
        this.f16521 = materialEditText2;
        this.f16522 = materialEditText3;
        this.f16523 = qiVar;
    }

    @Override // i.y2
    public boolean onActivityResult(int i2, int i3, Intent intent) {
        c01 c01Var = (c01) this.f16527;
        TileInfo tileInfo = (TileInfo) this.f16526;
        AtomicReference atomicReference = (AtomicReference) this.f16521;
        Integer num = (Integer) this.f16522;
        ImageView imageView = (ImageView) this.f16523;
        if (i2 != 147) {
            return false;
        }
        if (i3 == -1) {
            new b60(c01Var, this.f16524, tileInfo, intent, atomicReference, num, imageView, this.f16525).execute();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    @Override // i.li1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onClick(mi1 mi1Var, m30 m30Var) {
        String string;
        int i2;
        String string2;
        boolean z;
        MaterialEditText materialEditText = (MaterialEditText) this.f16527;
        CustomDNSInfo customDNSInfo = (CustomDNSInfo) this.f16526;
        MaterialEditText materialEditText2 = (MaterialEditText) this.f16521;
        MaterialEditText materialEditText3 = (MaterialEditText) this.f16522;
        qi qiVar = (qi) this.f16523;
        String m4649 = d43.m4649(materialEditText);
        String m46492 = d43.m4649(materialEditText);
        boolean isEmpty = TextUtils.isEmpty(m46492);
        Activity activity = this.f16524;
        if (isEmpty) {
            i2 = R.string.enter_dns_server;
        } else {
            int type = customDNSInfo.getType();
            boolean isEmpty2 = TextUtils.isEmpty(m46492);
            boolean z2 = this.f16525;
            boolean z3 = false;
            if (!isEmpty2) {
                if (type == 2) {
                    z3 = idm.internet.download.manager.a.m10873(m46492);
                } else {
                    pt0 extractHost = CustomDNSInfo.extractHost(m46492);
                    if (extractHost != null) {
                        String str = extractHost.f11818;
                        if (!TextUtils.isEmpty(str)) {
                            String trim = str.trim();
                            x11 x11Var = x11.f16020;
                            if (!trim.startsWith("[") || !trim.endsWith("]")) {
                                z = x11Var.m9868(trim) ? z2 ? x11Var.m9869(trim) : x11Var.m9867(trim) : d43.m4292(trim);
                            } else if (z2 && x11Var.m9869(trim.substring(1, trim.length() - 1))) {
                                z = true;
                            }
                            if (z) {
                                z3 = true;
                            }
                        }
                        z = false;
                        if (z) {
                        }
                    }
                }
            }
            if (!z3) {
                string2 = activity.getString(R.string.enter_valid_x, activity.getString(R.string.dns_servers).toLowerCase(activity.getResources().getConfiguration().locale));
                materialEditText.setError(string2);
            }
            if (!customDNSInfo.isDuplicateDnsEntry(z2, type, m46492)) {
                String str2 = null;
                materialEditText.setError(null);
                if (customDNSInfo.getType() == 1) {
                    String m46493 = d43.m4649(materialEditText2);
                    if (TextUtils.isEmpty(m46493)) {
                        pt0 extractHost2 = CustomDNSInfo.extractHost(m4649);
                        String str3 = extractHost2 != null ? extractHost2.f11818 : null;
                        if (idm.internet.download.manager.a.m10871(str3)) {
                            m46493 = str3;
                        }
                    }
                    String m46494 = d43.m4649(materialEditText2);
                    if (!idm.internet.download.manager.a.m10871(m46494)) {
                        if (TextUtils.isEmpty(m46494)) {
                            pt0 extractHost3 = CustomDNSInfo.extractHost(d43.m4649(materialEditText));
                            if (!idm.internet.download.manager.a.m10871(extractHost3 != null ? extractHost3.f11818 : null)) {
                                string = activity.getString(R.string.enter_x, activity.getString(R.string.dns_tls_hostname).toLowerCase(activity.getResources().getConfiguration().locale));
                            }
                        } else {
                            string = activity.getString(R.string.enter_valid_x, activity.getString(R.string.dns_tls_hostname).toLowerCase(activity.getResources().getConfiguration().locale));
                        }
                        materialEditText2.setError(string);
                        return;
                    }
                    materialEditText2.setError(null);
                    str2 = m46493;
                }
                customDNSInfo.addCustomDnsEntry(z2, customDNSInfo.getType(), m4649, str2, d43.m4649(materialEditText3));
                qiVar.mo1159(m4649);
                mi1Var.dismiss();
                return;
            }
            i2 = R.string.record_already_exists;
        }
        string2 = activity.getString(i2);
        materialEditText.setError(string2);
    }
}
