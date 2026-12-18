package i;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.widget.ImageView;
import com.aspsine.multithreaddownload.CustomDNSInfo;
import com.aspsine.multithreaddownload.core.TileInfo;
import com.rengwuxian.materialedittext.ESwitch;
import com.turbr00t.idm.R;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class b60 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f3000;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f3001;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f3002;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3003 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Activity f3004;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public Object f3005;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f3006;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ Object f3007;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ Object f3008;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b60(c01 c01Var, Activity activity, TileInfo tileInfo, Intent intent, AtomicReference atomicReference, Integer num, ImageView imageView, boolean z) {
        super(c01Var);
        this.f3004 = activity;
        this.f3000 = tileInfo;
        this.f3001 = intent;
        this.f3002 = atomicReference;
        this.f3007 = num;
        this.f3008 = imageView;
        this.f3006 = z;
        this.f3005 = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b60(mi1 mi1Var, boolean z, CustomDNSInfo customDNSInfo, Activity activity, ESwitch eSwitch, ESwitch eSwitch2, mi1 mi1Var2, n9 n9Var, CustomDNSInfo customDNSInfo2) {
        super(mi1Var);
        this.f3006 = z;
        this.f3005 = customDNSInfo;
        this.f3004 = activity;
        this.f3001 = eSwitch;
        this.f3002 = eSwitch2;
        this.f3007 = mi1Var2;
        this.f3008 = n9Var;
        this.f3000 = customDNSInfo2;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        String dnsServerIpv6;
        int i2 = this.f3003;
        Activity activity = this.f3004;
        FileOutputStream fileOutputStream = null;
        if (i2 == 0) {
            CustomDNSInfo customDNSInfo = (CustomDNSInfo) this.f3005;
            if (!this.f3006) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            if (customDNSInfo.getType() == 2) {
                pt0 dnsServerInfoForResolution = customDNSInfo.getDnsServerInfoForResolution(false, 0);
                if (!idm.internet.download.manager.a.m10873(dnsServerInfoForResolution != null ? dnsServerInfoForResolution.f11818 : customDNSInfo.getDnsServerIpv4())) {
                    dnsServerIpv6 = customDNSInfo.getDnsServerIpv4();
                    arrayList.add(dnsServerIpv6);
                }
            } else {
                try {
                    idm.internet.download.manager.a.m10857(customDNSInfo.getType(), customDNSInfo.getDnsServerInfo(false));
                } catch (Throwable unused) {
                    arrayList.add(customDNSInfo.getDnsServerIpv4());
                }
                try {
                    idm.internet.download.manager.a.m10857(customDNSInfo.getType(), customDNSInfo.getDnsServerInfo(true));
                } catch (Throwable unused2) {
                    dnsServerIpv6 = customDNSInfo.getDnsServerIpv6();
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return d43.m4451(activity, R.string.invalid_dns_servers_x, TextUtils.join(", ", arrayList));
        }
        try {
            lx0 lx0Var = new lx0(activity.getFilesDir(), "icons/.tmp");
            lx0Var.m7027();
            this.f3005 = new lx0(((TileInfo) this.f3000).getIconKey() + ".png", lx0Var);
            int m4435 = d43.m4435(24.0f);
            Bitmap m4436 = d43.m4436(MediaStore.Images.Media.getBitmap(activity.getContentResolver(), ((Intent) this.f3001).getData()), m4435, m4435);
            FileOutputStream m7025 = ((lx0) this.f3005).m7025(null);
            try {
                m4436.compress(Bitmap.CompressFormat.PNG, 100, m7025);
                ((AtomicReference) this.f3002).set(m4436);
                d43.m4387(m7025);
                return null;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = m7025;
                try {
                    d43.m4387(fileOutputStream);
                    d43.m4408((lx0) this.f3005);
                    throw th;
                } catch (Throwable th2) {
                    d43.m4387(fileOutputStream);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // i.xg0
    public void onCancelled(Object obj, Throwable th) {
        if (this.f3003 != 1) {
            super.onCancelled(obj, th);
        } else {
            d43.m4408((lx0) this.f3005);
        }
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        int i2 = this.f3003;
        Object obj2 = this.f3000;
        boolean z = this.f3006;
        Object obj3 = this.f3007;
        Object obj4 = this.f3002;
        Object obj5 = this.f3008;
        if (i2 != 0) {
            ImageView imageView = (ImageView) obj5;
            AtomicReference atomicReference = (AtomicReference) obj4;
            Integer num = (Integer) obj3;
            if (atomicReference.get() != null) {
                if (num != null) {
                    imageView.clearColorFilter();
                }
                imageView.setImageBitmap((Bitmap) atomicReference.get());
                return;
            } else {
                if (num != null) {
                    imageView.setColorFilter(num.intValue());
                }
                TileInfo tileInfo = (TileInfo) obj2;
                imageView.setImageResource(z ? tileInfo.getIconResDark() : tileInfo.getIconResLight());
                return;
            }
        }
        CharSequence charSequence = (CharSequence) obj;
        CustomDNSInfo customDNSInfo = (CustomDNSInfo) this.f3005;
        boolean m4747 = d43.m4747(charSequence);
        Activity activity = this.f3004;
        if (!m4747) {
            new ei1(activity).title(R.string.title_error).canceledOnTouchOutside(false).content(charSequence).positiveText(R.string.action_ok).show();
            return;
        }
        customDNSInfo.setEnabled(z);
        customDNSInfo.setAutoConnect(((ESwitch) this.f3001).isChecked());
        customDNSInfo.setDisconnectOnExit(((ESwitch) obj4).isChecked());
        ox0 m4567 = d43.m4567(activity);
        m4567.getClass();
        p7 m8078 = p7.m8078();
        m4567.f10934 = customDNSInfo;
        m4567.f10936 = ((y92) m8078.f11545).m10100(customDNSInfo);
        d43.m4566(d43.f4112).m7590("cusdnsi", m4567.f10936);
        ((mi1) obj3).dismiss();
        ((n9) obj5).mo1159(Boolean.valueOf(!customDNSInfo.equals((CustomDNSInfo) obj2)));
    }
}
