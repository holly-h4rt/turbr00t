package i;

import android.app.Application;
import android.app.Notification;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.drawable.Icon;
import android.hardware.biometrics.BiometricPrompt;
import android.icu.text.DecimalFormatSymbols;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.PrecomputedText;
import android.view.DisplayCutout;
import android.view.ViewConfiguration;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import java.security.Signature;
import java.util.concurrent.Executor;
import javax.crypto.Cipher;
import javax.crypto.Mac;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class i7 {
    public static boolean O(NetworkRequest networkRequest, int i2) {
        networkRequest.getClass();
        return networkRequest.hasCapability(i2);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static String m6041(Object obj) {
        return ((Icon) obj).getResPackage();
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static int m6042(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetBottom();
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static int m6043(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetLeft();
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static Executor m6044(Context context) {
        return context.getMainExecutor();
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static void m6045(JobParameters jobParameters) {
        jobParameters.getNetwork();
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static long m6046(PackageInfo packageInfo) {
        return packageInfo.getLongVersionCode();
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static Mac m6047(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getMac();
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static int m6048(Object obj) {
        return ((Icon) obj).getResId();
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static String m6049() {
        String processName = Application.getProcessName();
        processName.getClass();
        return processName;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static Handler m6050(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static Handler m6051(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static Handler m6052(Looper looper) {
        return Handler.createAsync(looper);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static BiometricPrompt.CryptoObject m6053(BiometricPrompt.AuthenticationResult authenticationResult) {
        return authenticationResult.getCryptoObject();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static String[] m6054(DecimalFormatSymbols decimalFormatSymbols) {
        return decimalFormatSymbols.getDigitStrings();
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static jp1 m6055(int[] iArr, int[] iArr2) {
        NetworkRequest.Builder builder = new NetworkRequest.Builder();
        int length = iArr.length;
        for (int i2 : iArr) {
            try {
                builder.addCapability(i2);
            } catch (IllegalArgumentException unused) {
                qb1 m8390 = qb1.m8390();
                int i3 = jp1.f7947;
                int i4 = jp1.f7947;
                m8390.getClass();
            }
        }
        int[] iArr3 = lt2.f9148;
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr3[i5];
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    i7 = -1;
                    break;
                }
                if (i6 == iArr[i7]) {
                    break;
                }
                i7++;
            }
            if (i7 < 0) {
                try {
                    builder.removeCapability(i6);
                } catch (IllegalArgumentException unused2) {
                    qb1 m83902 = qb1.m8390();
                    int i8 = jp1.f7947;
                    int i9 = jp1.f7947;
                    m83902.getClass();
                }
            }
        }
        for (int i10 : iArr2) {
            builder.addTransportType(i10);
        }
        NetworkRequest build = builder.build();
        build.getClass();
        return new jp1(build);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static Cipher m6056(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getCipher();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static BiometricPrompt.CryptoObject m6057(Cipher cipher) {
        return new BiometricPrompt.CryptoObject(cipher);
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static BiometricPrompt.CryptoObject m6058(Signature signature) {
        return new BiometricPrompt.CryptoObject(signature);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static BiometricPrompt.CryptoObject m6059(Mac mac) {
        return new BiometricPrompt.CryptoObject(mac);
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static boolean m6060(ViewConfiguration viewConfiguration) {
        return viewConfiguration.shouldShowMenuShortcutsWhenKeyboardPresent();
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static void m6061(TextView textView, int i2) {
        textView.setFirstBaselineToTopHeight(i2);
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static void m6062(Notification.Action.Builder builder) {
        builder.setSemanticAction(0);
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static Signature m6063(BiometricPrompt.CryptoObject cryptoObject) {
        return cryptoObject.getSignature();
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static PrecomputedText.Params m6064(AppCompatTextView appCompatTextView) {
        return appCompatTextView.getTextMetricsParams();
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static int m6065(ViewConfiguration viewConfiguration) {
        return viewConfiguration.getScaledHoverSlop();
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static ClassLoader m6066() {
        return WebView.getWebViewClassLoader();
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static boolean m6067(NetworkRequest networkRequest, int i2) {
        networkRequest.getClass();
        return networkRequest.hasTransport(i2);
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static int m6068(Object obj) {
        return ((Icon) obj).getType();
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static Uri m6069(Object obj) {
        return ((Icon) obj).getUri();
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static int m6070(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetRight();
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static int m6071(DisplayCutout displayCutout) {
        return displayCutout.getSafeInsetTop();
    }
}
