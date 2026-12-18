package i;

import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.turbr00t.idm.R;
import idm.internet.download.manager.ColorSelection;
import idm.internet.download.manager.CustomColor;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ls extends xg0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final String f9102;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final String f9103;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final String f9104;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final ei1 f9105;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public mi1 f9106;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public String f9107;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final mi1 f9108;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public Bitmap f9109;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public String f9110;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final boolean f9111;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final ArrayList f9112 = new ArrayList();

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final /* synthetic */ ColorSelection f9113;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final String f9114;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final String f9115;

    public ls(ColorSelection colorSelection, mi1 mi1Var, String str, String str2, String str3, String str4, String str5, boolean z) {
        this.f9113 = colorSelection;
        this.f9102 = str2;
        this.f9108 = mi1Var;
        this.f9103 = str;
        this.f9104 = str3;
        this.f9114 = str4;
        this.f9115 = str5;
        this.f9111 = z;
        this.f9105 = new ei1(colorSelection).autoDismiss(false).cancelable(false).progress(true, 0).title(colorSelection.getString(R.string.submitting)).content(colorSelection.getString(R.string.please_wait));
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0073, code lost:
    
        if (r17.f9109 != null) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0081, code lost:
    
        r17.f9109 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0083, code lost:
    
        r7 = new idm.internet.download.manager.UploadTheme("submit", r17.f9102, r17.f9104, r17.f9114, r17.f9115, r17.f9111 ? 1 : 0, r17.f9103, r17.f9110, i.d43.m4517(r2));
        r3 = new i.z42();
        r3.f17139 = new java.net.URL("https://www.apps2sd.info/theme");
        r3.m10306("Accept-Encoding", "gzip, deflate");
        r3.m10306("CONNECT_TIMEOUT", "60000");
        r3.m10306("READ_TIMEOUT", "60000");
        r3.m10309(i.i52.m6021(i.bk1.parse("application/json"), i.d43.f4186.m10100(r7)));
        r3 = i.d43.m4589(i.d43.m4567(r2.getApplicationContext()).m7973()).mo8060(r3.m10313()).execute();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f0, code lost:
    
        if (r3.mo8313() != 200) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00f2, code lost:
    
        r0 = new java.io.BufferedReader(new java.io.InputStreamReader(r3.mo8306()));
        r4 = new java.lang.StringBuilder();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0105, code lost:
    
        r7 = r0.readLine();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0109, code lost:
    
        if (r7 == null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x010b, code lost:
    
        r4.append(r7);
        r4.append("\n");
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0114, code lost:
    
        r0 = r4.toString().trim();
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0128, code lost:
    
        if (r0.toLowerCase(java.util.Locale.ROOT).contains("submit_success") != false) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x012a, code lost:
    
        r17.f9107 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x01da, code lost:
    
        r17.f9110 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x012d, code lost:
    
        r9 = i.d43.m4247(new org.json.JSONObject(r0).getString("id"), 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0140, code lost:
    
        if (r9 <= 0) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0142, code lost:
    
        r11 = "https://www.apps2sd.info/theme/id/" + r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0153, code lost:
    
        r0 = i.d43.m4566(r2.getApplicationContext());
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x015d, code lost:
    
        if (r2.f17594 == false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x015f, code lost:
    
        r4 = "theme_custom_dark_colors";
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0164, code lost:
    
        r0.m7590(r4, r17.f9103);
        i.d43.m4567(r2.getApplicationContext()).m7959(r17.f9102, r17.f9114 + " (You)", r17.f9104, r11, r2.f17594);
        i.d43.m4561(r2.getApplicationContext(), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0162, code lost:
    
        r4 = "theme_custom_light_colors";
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01b6, code lost:
    
        throw new java.lang.RuntimeException("Failed : HTTP error code : " + r3.mo8313());
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01c9, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01ca, code lost:
    
        i.d43.m4387(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01cd, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01b7, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01be, code lost:
    
        r17.f9107 = r0.getMessage();
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01c4, code lost:
    
        i.d43.m4387(r3);
        r11 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01bc, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01bd, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01b9, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ba, code lost:
    
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x007f, code lost:
    
        if (r17.f9109 != null) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01da  */
    @Override // i.xg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doInBackground() {
        String str;
        w52 w52Var;
        ColorSelection colorSelection = this.f9113;
        try {
            SystemClock.sleep(2000L);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            try {
                View rootView = colorSelection.getWindow().getDecorView().findViewById(android.R.id.content).getRootView();
                rootView.post(new o7(this, rootView, atomicBoolean, 18));
            } catch (Throwable unused) {
                atomicBoolean.set(true);
            }
            for (int i2 = 0; i2 < 50; i2++) {
                try {
                    if (!atomicBoolean.get()) {
                        SystemClock.sleep(200L);
                    }
                } catch (Throwable unused2) {
                }
            }
            try {
                try {
                    if (this.f9109 != null) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        this.f9109.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                        this.f9109.recycle();
                        this.f9109 = null;
                        this.f9110 = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                    }
                    try {
                        Bitmap bitmap = this.f9109;
                        if (bitmap != null) {
                            bitmap.recycle();
                        }
                    } catch (Throwable unused3) {
                    }
                } catch (Throwable unused4) {
                    Bitmap bitmap2 = this.f9109;
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                    }
                }
            } catch (Throwable unused5) {
            }
        } catch (Throwable th) {
            th = th;
            str = null;
        }
        str = null;
        try {
            d43.m4387(w52Var);
        } catch (Throwable th2) {
            th = th2;
            this.f9107 = th.getMessage();
            if (this.f9110 != null) {
            }
            return str;
        }
        if (this.f9110 != null) {
        }
        return str;
        d43.m4387(w52Var);
        if (this.f9110 != null) {
        }
        return str;
    }

    @Override // i.xg0
    public final void onPostExecute(Object obj) {
        ei1 positiveText;
        String str = (String) obj;
        this.f9106.dismiss();
        ColorSelection colorSelection = this.f9113;
        k9 k9Var = colorSelection.f17593;
        ArrayList arrayList = this.f9112;
        k9Var.replace(arrayList);
        arrayList.clear();
        if (d43.m4749(this.f9107)) {
            this.f9108.dismiss();
            positiveText = new ei1(colorSelection).cancelable(false).autoDismiss(false).title(colorSelection.getString(R.string.information)).content(!TextUtils.isEmpty(str) ? TextUtils.concat(colorSelection.getString(R.string.submit_theme_success), "\n\n", colorSelection.getString(R.string.theme_link), " - ", str) : colorSelection.getString(R.string.submit_theme_success)).neutralText(colorSelection.getString(R.string.dialog_copy_link), TextUtils.isEmpty(str)).positiveText(colorSelection.getString(R.string.action_ok)).onPositive(new jk(20)).onNeutral(new s4(10, this, str));
        } else {
            positiveText = new ei1(colorSelection).canceledOnTouchOutside(false).title(colorSelection.getString(R.string.title_error) + "!").content(this.f9107).positiveText(colorSelection.getString(R.string.action_ok));
        }
        positiveText.show();
    }

    @Override // i.xg0
    public final void onPreExecute() {
        this.f9106 = this.f9105.show();
        int i2 = 0;
        while (true) {
            ColorSelection colorSelection = this.f9113;
            int size = ((ArrayList) colorSelection.f17593.f8276).size();
            k9 k9Var = colorSelection.f17593;
            if (i2 >= size) {
                k9Var.replace(colorSelection.m10502());
                return;
            } else {
                this.f9112.add((CustomColor) ((ArrayList) k9Var.f8276).get(i2));
                i2++;
            }
        }
    }
}
