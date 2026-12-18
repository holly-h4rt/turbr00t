package i;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.os.Build;
import android.text.TextUtils;
import com.turbr00t.idm.R;
import java.io.ByteArrayInputStream;
import java.security.MessageDigest;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import org.jsoup.nodes.DocumentType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h30 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final String f6432;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final String f6433;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final String f6434;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final String f6435;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f6436;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final int f6437;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f6438;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int f6439;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final String f6440;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final String f6441;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int f6442;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f6443;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f6444;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f6445;

    public h30(Context context) {
        CertificateFactory certificateFactory;
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            int i2 = packageInfo.applicationInfo.flags;
            this.f6440 = (i2 & 128) != 0 ? "UPDATED" : (i2 & 1) != 0 ? DocumentType.SYSTEM_KEY : "USER";
            Signature[] signatureArr = packageInfo.signatures;
            HashSet hashSet = new HashSet(signatureArr.length);
            for (Signature signature : signatureArr) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(signature.toByteArray());
                X509Certificate x509Certificate = null;
                try {
                    certificateFactory = CertificateFactory.getInstance("X509");
                } catch (Exception unused) {
                    certificateFactory = null;
                }
                try {
                    x509Certificate = (X509Certificate) certificateFactory.generateCertificate(byteArrayInputStream);
                } catch (Exception unused2) {
                }
                String str = "";
                try {
                    str = d43.m4329(MessageDigest.getInstance("SHA1").digest(x509Certificate.getEncoded()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
                if (!TextUtils.isEmpty(str)) {
                    hashSet.add(str);
                }
            }
            this.f6435 = TextUtils.join(", ", hashSet);
        } catch (Throwable th) {
            if (TextUtils.isEmpty(this.f6440)) {
                this.f6440 = "NONE";
            }
            this.f6435 = "Error: " + th.getMessage();
        }
        this.f6434 = context.getString(R.string.my_app_name);
        HashMap hashMap = d43.O;
        this.f6444 = TextUtils.join(",", Build.SUPPORTED_ABIS).toLowerCase(Locale.ROOT);
        this.f6433 = Build.DISPLAY;
        this.f6443 = Build.MANUFACTURER;
        this.f6445 = Build.BRAND;
        this.f6438 = Build.PRODUCT;
        this.f6436 = Build.MODEL;
        this.f6437 = Build.VERSION.SDK_INT;
        this.f6441 = "20.0";
        this.f6442 = 30257;
        this.f6439 = 81;
        this.f6432 = d43.m4429(d43.m4680(context, false), "-");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String m5714(boolean z) {
        StringBuilder sb = new StringBuilder("App name: ");
        sb.append(this.f6434);
        sb.append("\nApp type: ");
        sb.append(this.f6440);
        sb.append("\nApp version: ");
        sb.append(this.f6441);
        sb.append("\nApp version code: ");
        sb.append(this.f6442);
        sb.append("\nApp DB version: ");
        sb.append(this.f6439);
        sb.append("\nApp signature: ");
        sb.append(this.f6435);
        sb.append("\nAndroid version: ");
        sb.append(this.f6437);
        sb.append("\nCPU type: ");
        sb.append(this.f6444);
        sb.append("\nDevice manufacturer: ");
        sb.append(this.f6443);
        sb.append("\nDevice brand: ");
        sb.append(this.f6445);
        sb.append("\nDevice product: ");
        sb.append(this.f6438);
        sb.append("\nDevice model: ");
        sb.append(this.f6436);
        sb.append("\nDevice ROM: ");
        sb.append(d43.m4429(this.f6433, "-"));
        sb.append("\nWebview: ");
        sb.append(this.f6432);
        sb.append("\nBattery Optimization: ");
        return vs1.m9757(sb, z ? "Enabled" : "Disabled", "\n");
    }
}
