package i;

import android.app.ActivityOptions;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.text.TextUtils;
import com.aspsine.multithreaddownload.DownloadInfo;
import java.io.ByteArrayOutputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qm {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public Object f12391;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public boolean f12392;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public Object f12393;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Object f12394;

    public qm() {
        this.f12394 = new Intent("android.intent.action.VIEW");
        this.f12393 = new hq(6);
        this.f12392 = true;
    }

    public qm(int i2) {
        this.f12394 = new ReentrantLock();
        this.f12393 = new long[i2];
        this.f12391 = new boolean[i2];
    }

    public qm(n70 n70Var, j70 j70Var) {
        boolean[] zArr;
        this.f12391 = n70Var;
        this.f12394 = j70Var;
        if (j70Var.f7620) {
            zArr = null;
        } else {
            n70Var.getClass();
            zArr = new boolean[2];
        }
        this.f12393 = zArr;
    }

    public qm(String str, String str2, String str3, boolean z) {
        this.f12393 = str;
        this.f12394 = str2;
        this.f12391 = str3;
        this.f12392 = z;
    }

    public qm(HttpURLConnection httpURLConnection, aj0 aj0Var) {
        this.f12394 = httpURLConnection;
        this.f12391 = aj0Var;
    }

    public qm(boolean z, xw0 xw0Var) {
        this.f12392 = z;
        this.f12394 = xw0Var;
        this.f12393 = new ArrayList(451);
        this.f12391 = new ArrayList(d43.f4072 * 902);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qm(boolean z, String... strArr) {
        Object obj;
        this.f12392 = z;
        Object obj2 = new Object();
        int i2 = 1;
        for (String str : strArr) {
            if (str != null && str.length() != 0) {
                int length = z ? str.length() - 1 : 0;
                dl0 dl0Var = obj2;
                while (true) {
                    if (z) {
                        if (length < 0) {
                            break;
                        }
                        if (dl0Var.f4516 == null) {
                            dl0Var.f4516 = new TreeMap();
                        }
                        char charAt = str.charAt(length);
                        obj = (dl0) dl0Var.f4516.get(Character.valueOf(charAt));
                        if (obj == null) {
                            obj = new Object();
                            dl0Var.f4516.put(Character.valueOf(charAt), obj);
                            i2++;
                        }
                        dl0Var = obj;
                        length += !z ? -1 : 1;
                    } else {
                        if (length >= str.length()) {
                            break;
                        }
                        if (dl0Var.f4516 == null) {
                        }
                        char charAt2 = str.charAt(length);
                        obj = (dl0) dl0Var.f4516.get(Character.valueOf(charAt2));
                        if (obj == null) {
                        }
                        dl0Var = obj;
                        length += !z ? -1 : 1;
                    }
                }
                dl0Var.f4515 = true;
            }
        }
        this.f12394 = new int[i2 + 1];
        this.f12393 = new char[i2 - 1];
        this.f12391 = new boolean[i2];
        ArrayList arrayList = new ArrayList(i2);
        arrayList.add(obj2);
        int i3 = 0;
        for (int i4 = 0; i4 < arrayList.size(); i4++) {
            dl0 dl0Var2 = (dl0) arrayList.get(i4);
            ((int[]) this.f12394)[i4] = i3;
            ((boolean[]) this.f12391)[i4] = dl0Var2.f4515;
            TreeMap treeMap = dl0Var2.f4516;
            if (treeMap != null) {
                for (Map.Entry entry : treeMap.entrySet()) {
                    ((char[]) this.f12393)[i3] = ((Character) entry.getKey()).charValue();
                    arrayList.add((dl0) entry.getValue());
                    i3++;
                }
            }
        }
        ((int[]) this.f12394)[i2] = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v15, types: [i.nf2] */
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public nf2 m8644(int i2) {
        Object obj;
        n70 n70Var = (n70) this.f12391;
        synchronized (n70Var) {
            if (this.f12392) {
                throw new IllegalStateException("Check failed.");
            }
            if (y21.m9980(((j70) this.f12394).f7625, this)) {
                int i3 = 1;
                if (!((j70) this.f12394).f7620) {
                    boolean[] zArr = (boolean[]) this.f12393;
                    zArr.getClass();
                    zArr[i2] = true;
                }
                zu1 zu1Var = (zu1) ((j70) this.f12394).f7622.get(i2);
                try {
                    m70 m70Var = n70Var.f10031;
                    m70Var.getClass();
                    zu1Var.getClass();
                    return new ui0(m70Var.mo7190(zu1Var), new z20(i3, n70Var, this));
                } catch (FileNotFoundException unused) {
                    obj = new Object();
                }
            } else {
                obj = new Object();
            }
            return obj;
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public void m8645(boolean z) {
        boolean z2 = this.f12392;
        ArrayList arrayList = (ArrayList) this.f12391;
        xw0 xw0Var = (xw0) this.f12394;
        ArrayList arrayList2 = (ArrayList) this.f12393;
        if (z) {
            mz m9257 = t80.m9252().m9257();
            synchronized (m9257) {
                ((om2) m9257.f9939).m7724(arrayList2, z2, xw0Var);
            }
            arrayList2.clear();
            mz m92572 = t80.m9252().m9257();
            synchronized (m92572) {
                ((om2) m92572.f9939).O(arrayList, xw0Var);
            }
            arrayList.clear();
            return;
        }
        if (arrayList2.size() > 450) {
            List subList = arrayList2.subList(0, 450);
            mz m92573 = t80.m9252().m9257();
            synchronized (m92573) {
                ((om2) m92573.f9939).m7724(subList, z2, xw0Var);
            }
            subList.clear();
        }
        if (arrayList.size() > 450) {
            List subList2 = arrayList.subList(0, 450);
            mz m92574 = t80.m9252().m9257();
            synchronized (m92574) {
                ((om2) m92574.f9939).O(subList2, xw0Var);
            }
            subList2.clear();
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean m8646(int i2, int i3, String str) {
        boolean z = this.f12392;
        if (i2 < 0 || i3 < i2 || i3 > str.length()) {
            return false;
        }
        int i4 = z ? i3 - 1 : i2;
        int i5 = 0;
        while (true) {
            if (z) {
                if (i4 < i2) {
                    return false;
                }
            } else if (i4 >= i3) {
                return false;
            }
            i5 = m8653(str.charAt(i4), i5);
            int i6 = -1;
            if (i5 == -1) {
                return false;
            }
            if (((boolean[]) this.f12391)[i5]) {
                return true;
            }
            if (!z) {
                i6 = 1;
            }
            i4 += i6;
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean m8647(int i2, String str, String str2) {
        if (this.f12392 || str == null || str.isEmpty()) {
            return false;
        }
        int length = str2.length();
        if (i2 < 0 || length < i2 || length > str2.length()) {
            return false;
        }
        int i3 = 0;
        for (int i4 = 0; i4 < str.length(); i4++) {
            i3 = m8653(str.charAt(i4), i3);
            if (i3 == -1) {
                return false;
            }
        }
        int m8653 = m8653('/', i3);
        if (m8653 == -1) {
            return false;
        }
        while (i2 < str2.length() && (m8653 = m8653(str2.charAt(i2), m8653)) != -1) {
            if (((boolean[]) this.f12391)[m8653] && (i2 == str2.length() - 1 || str2.charAt(i2) == '/')) {
                return true;
            }
            i2++;
        }
        return false;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public void m8648(byte[] bArr) {
        m8652();
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f12394;
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        OutputStream outputStream = httpURLConnection.getOutputStream();
        try {
            m8652();
            outputStream.write(bArr);
            m8652();
            outputStream.flush();
            outputStream.close();
        } catch (Throwable th) {
            if (outputStream != null) {
                try {
                    outputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public String m8649() {
        m8652();
        String str = "";
        if (this.f12392) {
            String str2 = (String) this.f12393;
            return str2 != null ? str2 : "";
        }
        InputStream inputStream = null;
        try {
            int m8654 = m8654();
            HttpURLConnection httpURLConnection = (HttpURLConnection) this.f12394;
            InputStream errorStream = m8654 >= 400 ? httpURLConnection.getErrorStream() : httpURLConnection.getInputStream();
            m8652();
            if (errorStream == null) {
                this.f12393 = "";
                this.f12392 = true;
                if (errorStream == null) {
                    return "";
                }
            } else {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(4096);
                byte[] bArr = new byte[4096];
                while (true) {
                    m8652();
                    int read = errorStream.read(bArr);
                    m8652();
                    if (read < 0) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                }
                str = byteArrayOutputStream.toString("UTF-8");
                this.f12393 = str;
                this.f12392 = true;
            }
            try {
                errorStream.close();
                return str;
            } catch (Throwable unused) {
                return str;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                try {
                    inputStream.close();
                } catch (Throwable unused2) {
                }
            }
            throw th;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m8650() {
        try {
            ((ArrayList) this.f12393).clear();
        } catch (Throwable unused) {
        }
        try {
            ((ArrayList) this.f12391).clear();
        } catch (Throwable unused2) {
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m8651() {
        HttpURLConnection httpURLConnection = (HttpURLConnection) this.f12394;
        HashMap hashMap = d43.O;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public void m8652() {
        aj0 aj0Var = (aj0) this.f12391;
        if (aj0Var != null) {
            aj0Var.m3507();
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int m8653(char c, int i2) {
        int[] iArr = (int[]) this.f12394;
        int i3 = iArr[i2];
        int i4 = iArr[i2 + 1] - 1;
        while (i3 <= i4) {
            int i5 = (i3 + i4) >>> 1;
            char c2 = ((char[]) this.f12393)[i5];
            if (c2 < c) {
                i3 = i5 + 1;
            } else {
                if (c2 <= c) {
                    return i5 + 1;
                }
                i4 = i5 - 1;
            }
        }
        return -1;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public int m8654() {
        m8652();
        int responseCode = ((HttpURLConnection) this.f12394).getResponseCode();
        m8652();
        return responseCode;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m8655() {
        n70 n70Var = (n70) this.f12391;
        synchronized (n70Var) {
            if (this.f12392) {
                throw new IllegalStateException("Check failed.");
            }
            if (y21.m9980(((j70) this.f12394).f7625, this)) {
                n70Var.m7484(this, true);
            }
            this.f12392 = true;
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public void m8656() {
        j70 j70Var = (j70) this.f12394;
        if (y21.m9980(j70Var.f7625, this)) {
            n70 n70Var = (n70) this.f12391;
            if (n70Var.f10037) {
                n70Var.m7484(this, false);
            } else {
                j70Var.f7621 = true;
            }
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void m8657(s80 s80Var) {
        DownloadInfo downloadInfo = s80Var.f13383;
        if (downloadInfo != null) {
            ((ArrayList) this.f12393).add(downloadInfo);
        }
        List list = s80Var.f13385;
        if (list != null) {
            ((ArrayList) this.f12391).addAll(list);
        }
        m8645(false);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public void m8658() {
        n70 n70Var = (n70) this.f12391;
        synchronized (n70Var) {
            if (this.f12392) {
                throw new IllegalStateException("Check failed.");
            }
            if (y21.m9980(((j70) this.f12394).f7625, this)) {
                n70Var.m7484(this, false);
            }
            this.f12392 = true;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public yy m8659() {
        Intent intent = (Intent) this.f12394;
        if (!intent.hasExtra("android.support.customtabs.extra.SESSION")) {
            Bundle bundle = new Bundle();
            bundle.putBinder("android.support.customtabs.extra.SESSION", null);
            intent.putExtras(bundle);
        }
        intent.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", this.f12392);
        ((hq) this.f12393).getClass();
        intent.putExtras(new Bundle());
        boolean z = false;
        intent.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
        LocaleList adjustedDefault = LocaleList.getAdjustedDefault();
        String languageTag = adjustedDefault.size() > 0 ? adjustedDefault.get(0).toLanguageTag() : null;
        if (!TextUtils.isEmpty(languageTag)) {
            Bundle bundleExtra = intent.hasExtra("com.android.browser.headers") ? intent.getBundleExtra("com.android.browser.headers") : new Bundle();
            if (!bundleExtra.containsKey("Accept-Language")) {
                bundleExtra.putString("Accept-Language", languageTag);
                intent.putExtra("com.android.browser.headers", bundleExtra);
            }
        }
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 34) {
            if (((ActivityOptions) this.f12391) == null) {
                this.f12391 = ActivityOptions.makeBasic();
            }
            d1.m4164((ActivityOptions) this.f12391);
        }
        if (i2 >= 36) {
            if (((ActivityOptions) this.f12391) == null) {
                this.f12391 = ActivityOptions.makeBasic();
            }
            zy.m10460((ActivityOptions) this.f12391, !intent.getBooleanExtra("androidx.browser.customtabs.extra.DISABLE_BACKGROUND_INTERACTION", false));
        }
        ActivityOptions activityOptions = (ActivityOptions) this.f12391;
        return new yy(intent, activityOptions != null ? activityOptions.toBundle() : null, z);
    }
}
