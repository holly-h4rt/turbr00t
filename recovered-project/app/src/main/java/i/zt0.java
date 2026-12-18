package i;

import acr.browser.lightning.utils.Utils;
import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import com.aspsine.multithreaddownload.HostSource;
import com.turbr00t.idm.R;
import idm.internet.download.manager.HostsSourceManagement;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.Serializable;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zt0 extends kr0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f17469;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ Object f17470;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ Object f17471;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17472 = 1;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ String f17473;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final Serializable f17474;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Object f17475;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt0(Activity activity, Activity activity2, String str, String str2, String str3) {
        super(activity, true, -1);
        this.f17469 = activity2;
        this.f17473 = str;
        this.f17470 = str2;
        this.f17471 = str3;
        this.f17474 = new AtomicReference();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt0(au0 au0Var, Activity activity, HashSet hashSet, String str, mi1 mi1Var) {
        super(activity, false, -1);
        this.f17471 = au0Var;
        this.f17469 = hashSet;
        this.f17473 = str;
        this.f17470 = mi1Var;
        this.f17475 = null;
        this.f17474 = new ArrayList();
    }

    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Throwable, i.q80, java.lang.Exception] */
    @Override // i.xg0
    public final Object doInBackground() {
        FileOutputStream fileOutputStream;
        InputStream inputStream;
        Throwable th;
        w52 w52Var;
        if (this.f17472 == 0) {
            try {
                HostSource hostSource = ((au0) this.f17471).f2848;
                if (hostSource == null) {
                    Iterator it = ((HashSet) this.f17469).iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        fu0 fu0Var = ((au0) this.f17471).f2849.f17831;
                        synchronized (fu0Var) {
                            try {
                                if (!d43.m4749(str)) {
                                    for (int i2 = 0; i2 < fu0Var.f5778.size(); i2++) {
                                        if (!d43.m4431(((HostSource) fu0Var.f5778.get(i2)).getUrl(), str)) {
                                        }
                                    }
                                    HostSource hostSource2 = new HostSource(-1, str, true);
                                    hostSource2.setId(mz.m7342(((au0) this.f17471).f2849.getApplicationContext()).m7351(str));
                                    ((ArrayList) this.f17474).add(hostSource2);
                                }
                                break;
                            } finally {
                            }
                        }
                    }
                }
                hostSource.setUrl(this.f17473);
                mz.m7342(((au0) this.f17471).f2849.getApplicationContext()).m7452(((au0) this.f17471).f2848);
            } catch (Throwable th2) {
                this.f17475 = th2;
            }
            return null;
        }
        String str2 = (String) this.f17470;
        String str3 = this.f17473;
        StringBuilder sb = new StringBuilder();
        Activity activity = (Activity) this.f17469;
        sb.append(d43.m4567(activity).m7897());
        sb.append("/.tmp");
        lx0 lx0Var = new lx0(sb.toString(), "images");
        lx0Var.m7027();
        try {
            String lowerCase = str3.toLowerCase(Locale.ROOT);
            if (lowerCase.startsWith("data:")) {
                int indexOf = str3.indexOf(",");
                if (indexOf != -1) {
                    str3 = str3.substring(indexOf + 1);
                }
                byte[] decode = Base64.decode(str3, 0);
                String str4 = ".jpg";
                if (lowerCase.contains("image/png")) {
                    str4 = ".png";
                } else if (lowerCase.contains("image/bmp")) {
                    str4 = ".bmp";
                } else if (lowerCase.contains("image/gif")) {
                    str4 = ".gif";
                } else if (lowerCase.contains("image/x-icon")) {
                    str4 = ".ico";
                } else if (lowerCase.contains("image/tiff")) {
                    str4 = ".tiff";
                } else if (lowerCase.contains("image/webp")) {
                    str4 = ".webp";
                } else if (lowerCase.contains("image/avif")) {
                    str4 = ".avif";
                } else if (lowerCase.contains("image/heic")) {
                    str4 = ".heic";
                } else if (lowerCase.contains("image/heif")) {
                    str4 = ".heif";
                } else if (lowerCase.contains("image/jxl")) {
                    str4 = ".jxl";
                }
                lx0 lx0Var2 = new lx0("image_" + System.currentTimeMillis() + str4, lx0Var);
                this.f17475 = lx0Var2;
                if (!lx0Var2.m7041(decode)) {
                    throw new Exception(activity.getString(R.string.some_error_occurred));
                }
                w52Var = null;
                fileOutputStream = null;
                inputStream = null;
            } else {
                URL url = new URL(str3);
                z42 z42Var = new z42();
                z42Var.f17139 = url;
                z42Var.m10306("CONNECT_TIMEOUT", "30000");
                z42Var.m10306("READ_TIMEOUT", "30000");
                z42Var.m10306("Accept", "*/*");
                String m4480 = d43.m4480(str3);
                if (!TextUtils.isEmpty(m4480)) {
                    z42Var.m10306("Cookie", m4480);
                }
                z42Var.m10306("Accept-Encoding", "gzip, deflate");
                if (!d43.m4323(str2)) {
                    z42Var.m10306("User-agent", str2);
                }
                xm mo8060 = d43.m4589(d43.m4567(activity).f11258).mo8060(z42Var.m10313());
                ((AtomicReference) this.f17474).set(mo8060);
                w52Var = mo8060.execute();
                try {
                    String m4471 = d43.m4471(d43.m4429(w52Var.mo8325(), w52Var.mo8315()), w52Var, d43.m4484(w52Var, w52Var.mo8313() == 206), 0);
                    if (m4471.contains("text/html")) {
                        String string = activity.getString(R.string.web_page_received);
                        ?? exc = new Exception(string);
                        exc.f12081 = string;
                        throw exc;
                    }
                    lx0 lx0Var3 = new lx0(d43.m4536(d43.m4429(w52Var.mo8325(), w52Var.mo8315()), w52Var.header("Content-Disposition"), m4471, null), lx0Var);
                    this.f17475 = lx0Var3;
                    if (lx0Var3.m7014()) {
                        this.f17475 = new lx0(d43.m4545(((lx0) this.f17475).f9191.getParentFile().getAbsolutePath(), ((lx0) this.f17475).f9191.getName()), lx0Var);
                    }
                    fileOutputStream = ((lx0) this.f17475).m7025(null);
                    try {
                        byte[] bArr = new byte[8192];
                        inputStream = w52Var.body().mo8306();
                        while (true) {
                            try {
                                int read = inputStream.read(bArr);
                                if (read == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, read);
                            } catch (Throwable th3) {
                                th = th3;
                                try {
                                    d43.m4408((lx0) this.f17475);
                                    throw th;
                                } finally {
                                    Utils.close(inputStream);
                                    Utils.close(fileOutputStream);
                                    Utils.close(w52Var);
                                }
                            }
                        }
                        fileOutputStream.flush();
                    } catch (Throwable th4) {
                        th = th4;
                        inputStream = null;
                        th = th;
                        d43.m4408((lx0) this.f17475);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    fileOutputStream = null;
                }
            }
            return null;
        } catch (Throwable th6) {
            fileOutputStream = null;
            inputStream = null;
            th = th6;
            w52Var = null;
        }
    }

    @Override // i.kr0
    public void onCancelled2() {
        if (this.f17472 != 1) {
            super.onCancelled2();
            return;
        }
        AtomicReference atomicReference = (AtomicReference) this.f17474;
        super.onCancelled2();
        try {
            if (atomicReference.get() != null) {
                ((xm) atomicReference.get()).cancel();
                atomicReference.set(null);
            }
        } catch (Throwable unused) {
        }
        try {
            d43.m4408((lx0) this.f17475);
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [android.content.Context, android.app.Activity] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r0v8, types: [android.content.Context] */
    @Override // i.kr0, i.xg0
    public final void onPostExecute(Void r7) {
        ?? applicationContext;
        Throwable th;
        Intent addFlags;
        int i2 = this.f17472;
        Object obj = this.f17471;
        super.onPostExecute(r7);
        if (i2 != 0) {
            applicationContext = (Activity) this.f17469;
            lx0 lx0Var = (lx0) this.f17475;
            String str = (String) obj;
            HashMap hashMap = d43.O;
            try {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType(d43.m4429(d43.m4572(applicationContext, lx0Var.m7017(), lx0Var.f9191.getName(), 0), "image/jpeg"));
                intent.putExtra("android.intent.extra.STREAM", lx0Var.m7017());
                if (TextUtils.isEmpty(str)) {
                    addFlags = Intent.createChooser(intent, "Share").addFlags(268435459);
                } else {
                    intent.setPackage(str);
                    addFlags = intent.addFlags(268435459);
                }
                applicationContext.startActivity(addFlags);
                return;
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            Throwable th3 = (Throwable) this.f17475;
            au0 au0Var = (au0) obj;
            HostsSourceManagement hostsSourceManagement = au0Var.f2849;
            if (th3 == null) {
                if (au0Var.f2848 == null) {
                    hostsSourceManagement.f17831.addAll((ArrayList) this.f17474);
                } else {
                    hostsSourceManagement.f17831.notifyItemChanged(au0Var.f2850);
                }
                d43.m4244(hostsSourceManagement.getApplicationContext(), hostsSourceManagement.getString(R.string.success_action), 1);
                ((mi1) this.f17470).dismiss();
                return;
            }
            applicationContext = hostsSourceManagement.getApplicationContext();
            th = (Throwable) this.f17475;
        }
        d43.m4315(applicationContext, th.getMessage(), 1);
    }
}
