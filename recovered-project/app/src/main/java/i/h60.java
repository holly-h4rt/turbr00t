package i;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.turbr00t.idm.R;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h60 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6479;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f6480;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ String f6481;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ boolean f6482;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ AtomicReference f6483;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ View f6484;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ Activity f6485;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final /* synthetic */ mi1 f6486;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final /* synthetic */ String f6487;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ String f6488;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final /* synthetic */ String f6489;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h60(mi1 mi1Var, boolean z, AtomicReference atomicReference, Activity activity, View view, boolean z2, AtomicReference atomicReference2, String str, String str2, String str3, String str4, mi1 mi1Var2) {
        super(mi1Var);
        this.f6482 = z;
        this.f6483 = atomicReference;
        this.f6485 = activity;
        this.f6484 = view;
        this.f6479 = z2;
        this.f6480 = atomicReference2;
        this.f6481 = str;
        this.f6488 = str2;
        this.f6489 = str3;
        this.f6487 = str4;
        this.f6486 = mi1Var2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0098, code lost:
    
        if (r7.startsWith("192.168.") == false) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023 A[DONT_GENERATE] */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        Bitmap bitmap;
        boolean z;
        String str;
        String trim;
        int i2;
        Throwable th;
        String host;
        boolean z2 = this.f6482;
        Activity activity = this.f6485;
        InputStream inputStream = null;
        try {
            if (z2) {
                bitmap = (Bitmap) this.f6483.get();
                if (bitmap == null) {
                    bitmap = idm.internet.download.manager.a.m10860(activity, this.f6484);
                    z = true;
                    String m10861 = idm.internet.download.manager.a.m10861(activity, bitmap);
                    if (this.f6479) {
                        str = null;
                    } else {
                        AtomicReference atomicReference = this.f6480;
                        str = (String) atomicReference.get();
                        if (TextUtils.isEmpty(str)) {
                            str = idm.internet.download.manager.a.m10856(activity);
                            atomicReference.set(str);
                        }
                    }
                    trim = d43.m4567(activity).f10932.trim();
                    if (TextUtils.isEmpty(trim)) {
                        URL url = new URL(trim);
                        if (!"https".equalsIgnoreCase(url.getProtocol())) {
                            if ("http".equalsIgnoreCase(url.getProtocol()) && (host = url.getHost()) != null) {
                                String lowerCase = host.toLowerCase(Locale.ROOT);
                                if (!"localhost".equals(lowerCase)) {
                                    if (!"127.0.0.1".equals(lowerCase)) {
                                        if (!"10.0.2.2".equals(lowerCase)) {
                                        }
                                    }
                                }
                            }
                            i2 = R.string.feedback_endpoint_insecure;
                        }
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("category", this.f6481);
                        jSONObject.put("message", this.f6487);
                        if (!TextUtils.isEmpty(str)) {
                            jSONObject.put("device_info", str);
                        }
                        String str2 = this.f6488;
                        if (!TextUtils.isEmpty(str2)) {
                            jSONObject.put("page_url", str2);
                        }
                        String str3 = this.f6489;
                        if (!TextUtils.isEmpty(str3)) {
                            jSONObject.put("secondary_url", str3);
                        }
                        if (!TextUtils.isEmpty(m10861)) {
                            jSONObject.put("screenshot", m10861);
                        }
                        try {
                            z42 z42Var = new z42();
                            z42Var.f17139 = new URL(trim);
                            z42Var.m10306("Accept-Encoding", "gzip, deflate");
                            z42Var.m10306("Accept", "application/json");
                            z42Var.m10306("CONNECT_TIMEOUT", "30000");
                            z42Var.m10306("READ_TIMEOUT", "60000");
                            z42Var.m10309(i52.m6021(bk1.parse("application/json; charset=utf-8"), jSONObject.toString()));
                            w52 execute = d43.m4589(d43.m4567(activity).f11258).mo8060(z42Var.m10313()).execute();
                            try {
                                int mo8313 = execute.mo8313();
                                try {
                                    inputStream = execute.mo8306();
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    byte[] bArr = new byte[4096];
                                    int i3 = 0;
                                    while (true) {
                                        int read = inputStream.read(bArr);
                                        if (read == -1 || (i3 = i3 + read) > 65536) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, read);
                                    }
                                    String str4 = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                                    d43.m4387(inputStream);
                                    if (mo8313 < 200 || mo8313 >= 300) {
                                        throw new IOException(idm.internet.download.manager.a.m10847(mo8313, activity, str4));
                                    }
                                    if (TextUtils.isEmpty(str4)) {
                                        d43.m4387(execute);
                                        return "";
                                    }
                                    JSONObject jSONObject2 = new JSONObject(str4);
                                    if (!jSONObject2.optBoolean("ok", true)) {
                                        throw new IOException(idm.internet.download.manager.a.m10847(mo8313, activity, str4));
                                    }
                                    String optString = jSONObject2.optString("id", "");
                                    d43.m4387(execute);
                                    return optString;
                                } finally {
                                    d43.m4387(inputStream);
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                inputStream = execute;
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } else {
                        i2 = R.string.feedback_endpoint_not_configured;
                    }
                    vk0.m9708(activity.getString(i2));
                    return null;
                }
            } else {
                bitmap = null;
            }
            String m108612 = idm.internet.download.manager.a.m10861(activity, bitmap);
            if (this.f6479) {
            }
            trim = d43.m4567(activity).f10932.trim();
            if (TextUtils.isEmpty(trim)) {
            }
            vk0.m9708(activity.getString(i2));
            return null;
        } finally {
            if (z) {
                idm.internet.download.manager.a.O(bitmap);
            }
        }
        z = false;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        this.f6486.dismiss();
        Activity activity = this.f6485;
        d43.m4244(activity, activity.getString(R.string.feedback_submitted_success), 1);
    }
}
