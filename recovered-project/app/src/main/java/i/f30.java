package i;

import acr.browser.lightning.view.Barcode;
import acr.browser.lightning.view.IDMDownloadListener;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.dropbox.core.util.IOUtil;
import com.dropbox.core.v2.teamlog.EventDetails;
import com.dropbox.core.v2.teamlog.EventType;
import i.ab2;
import idm.internet.download.manager.DownloadService;
import java.io.File;
import java.util.List;
import kotlin.reflect.KProperty1;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class f30 {
    public static KProperty1 O(Class cls, String str, String str2, int i2, b42 b42Var) {
        return b42Var.property1(new dz1(cls, str, str2, i2));
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static String m5269(int i2, String str, String str2) {
        return str + i2 + str2;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static String m5270(long j, String str) {
        return str + j;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static String m5271(IDMDownloadListener iDMDownloadListener, int i2) {
        return iDMDownloadListener.mLightningView.getAppActivity().getString(i2);
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static Object m5272(f61 f61Var) {
        return StoneSerializers.list(StoneSerializers.nullable(StoneSerializers.uInt64())).deserialize(f61Var);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static Object m5273(String str, f61 f61Var, f61 f61Var2) {
        StoneSerializer.expectField(str, f61Var);
        return StoneSerializers.string().deserialize(f61Var2);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static StoneSerializer m5274(StoneSerializer stoneSerializer, List list, w51 w51Var, String str) {
        stoneSerializer.serialize((StoneSerializer) list, w51Var);
        w51Var.mo5803(str);
        return StoneSerializers.list(StoneSerializers.nullable(StoneSerializers.uInt64()));
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static ox0 m5275(IDMDownloadListener iDMDownloadListener) {
        return d43.m4567(iDMDownloadListener.mLightningView.getAppActivity());
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static String m5276(int i2, String str) {
        return str + i2;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static String m5277(int i2, int i3, String str) {
        return str.substring(i3, str.length() - i2);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static String m5278(char c, String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (Character.isUpperCase(charAt) && sb.length() != 0) {
                sb.append(c);
            }
            sb.append(charAt);
        }
        return sb.toString();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static String m5279(String str) {
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (Character.isLetter(charAt)) {
                if (Character.isUpperCase(charAt)) {
                    return str;
                }
                char upperCase = Character.toUpperCase(charAt);
                if (i2 == 0) {
                    return upperCase + str.substring(1);
                }
                return str.substring(0, i2) + upperCase + str.substring(i2 + 1);
            }
        }
        return str;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final int m5280(int i2) {
        return m5281(i2);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static /* synthetic */ int m5281(int i2) {
        switch (i2) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 8;
            case 5:
                return 16;
            case 6:
                return 32;
            case 7:
                return 64;
            case 8:
                return 128;
            case 9:
                return Barcode.QR_CODE;
            case 10:
                return 512;
            case 11:
                return Barcode.UPC_E;
            case 12:
                return 2048;
            case 13:
                return 4096;
            case 14:
                return 8192;
            case 15:
                return IOUtil.DEFAULT_COPY_BUFFER_SIZE;
            case 16:
                return 32768;
            case 17:
                return 65536;
            case 18:
                return 131072;
            case 19:
                return 262144;
            case 20:
                return 524288;
            case 21:
                return 1048576;
            case 22:
                return 2097152;
            case 23:
                return 4194304;
            case 24:
                return 8388608;
            case 25:
                return 16777216;
            case 26:
                return 33554432;
            case 27:
                return 67108864;
            case 28:
                return 134217728;
            case 29:
                return 268435456;
            case 30:
                return 536870912;
            case 31:
                return 1073741824;
            case 32:
                return Integer.MIN_VALUE;
            default:
                throw null;
        }
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static float m5282(float f, float f2, float f3, float f4) {
        return ((f - f2) * f3) + f4;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m5283(String str) {
        if (str == null) {
            jk.m6313("Name is null");
            return 0;
        }
        if (str.equals("SUGGESTION_GOOGLE")) {
            return 1;
        }
        if (str.equals("SUGGESTION_DUCK")) {
            return 2;
        }
        if (str.equals("SUGGESTION_BAIDU")) {
            return 3;
        }
        if (str.equals("SUGGESTION_YAHOO")) {
            return 4;
        }
        if (str.equals("SUGGESTION_YAHOO_JAPAN")) {
            return 5;
        }
        if (str.equals("SUGGESTION_AOL")) {
            return 6;
        }
        if (str.equals("SUGGESTION_BRAVE")) {
            return 7;
        }
        if (str.equals("SUGGESTION_NONE")) {
            return 8;
        }
        jk.m6316("No enum constant com.aspsine.multithreaddownload.util.IDMSettings.Suggestion.".concat(str));
        return 0;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static /* synthetic */ int m5284(int i2) {
        switch (i2) {
            case 1:
                return -16;
            case 2:
                return -8;
            case 3:
                return 0;
            case 4:
                return 8;
            case 5:
                return 16;
            case 6:
                return 24;
            case 7:
                return 32;
            case 8:
                return 40;
            case 9:
                return 48;
            case 10:
                return 56;
            default:
                throw null;
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m5285(int i2) {
        if (i2 == -16) {
            return 1;
        }
        if (i2 == -8) {
            return 2;
        }
        if (i2 == 0) {
            return 3;
        }
        if (i2 == 8) {
            return 4;
        }
        if (i2 == 16) {
            return 5;
        }
        if (i2 == 24) {
            return 6;
        }
        if (i2 == 32) {
            return 7;
        }
        if (i2 == 40) {
            return 8;
        }
        return i2 == 48 ? 9 : 10;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final boolean m5286(int i2, int i3) {
        return (m5287(i2) & i3) != 0;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final int m5287(int i2) {
        return 1 << vs1.m9748(i2);
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static String m5288(String str, String str2, String str3) {
        return ab2.AnonymousClass0.m(str, str2, str3);
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static void m5289(StringBuilder sb, String str, Context context, int i2, String str2) {
        sb.append(str);
        sb.append(context.getString(i2));
        sb.append(str2);
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static boolean m5290(DownloadService downloadService, boolean z) {
        return d43.m4567(downloadService.getApplicationContext()).m7982(z);
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static String m5291(String str, Fragment fragment, String str2) {
        return str + fragment + str2;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static String m5292(String str, String str2) {
        return str + str2;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static String m5293(File file, StringBuilder sb) {
        sb.append(file.getAbsolutePath());
        return sb.toString();
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static StringBuilder m5294(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        return sb;
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static /* synthetic */ void m5295(Object obj) {
        if (obj != null) {
            mw.m7332();
        }
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static String m5296(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static String m5297(StringBuilder sb, int i2, char c) {
        sb.append(i2);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static String m5298(EventDetails.Tag tag, StringBuilder sb) {
        sb.append(tag.name());
        return sb.toString();
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static String m5299(EventType.Tag tag, StringBuilder sb) {
        sb.append(tag.name());
        return sb.toString();
    }
}
