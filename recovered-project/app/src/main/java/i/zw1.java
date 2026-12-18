package i;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.fragment.app.FragmentManager;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.MalformedJsonException;
import idm.internet.download.manager.DownloadService;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.xml.sax.Attributes;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class zw1 {
    /* renamed from: ۥۡ۬ۗ */
    public static /* synthetic */ void m10433(AutoCloseable autoCloseable) {
        boolean isTerminated;
        if (autoCloseable != null) {
            autoCloseable.close();
            return;
        }
        if (!(autoCloseable instanceof ExecutorService)) {
            if (autoCloseable instanceof TypedArray) {
                ((TypedArray) autoCloseable).recycle();
                return;
            }
            if (autoCloseable instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) autoCloseable).release();
                return;
            } else if (autoCloseable instanceof MediaDrm) {
                ((MediaDrm) autoCloseable).release();
                return;
            } else {
                ab2.m3402();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) autoCloseable;
        if (executorService == ForkJoinPool.commonPool() || (isTerminated = executorService.isTerminated())) {
            return;
        }
        executorService.shutdown();
        boolean z = false;
        while (!isTerminated) {
            try {
                isTerminated = executorService.awaitTermination(1L, TimeUnit.DAYS);
            } catch (InterruptedException unused) {
                if (!z) {
                    executorService.shutdownNow();
                    z = true;
                }
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
    }

    /* renamed from: ۦۖۖ */
    public static void m10434(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    /* renamed from: ۦۖۗ */
    public static boolean m10435(DownloadService downloadService, boolean z) {
        return d43.m4625(downloadService.getApplicationContext(), z).isNotificationDisabled();
    }

    /* renamed from: ۦۖۘ */
    public static StringBuilder m10436(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        return sb;
    }

    /* renamed from: ۦۖۙ */
    public static StringBuilder m10437(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    /* renamed from: ۦۖۚ */
    public static String m10438(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    /* renamed from: ۦۖۛ */
    public static StringBuilder m10439(int i2, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i2);
        sb.append(str2);
        return sb;
    }

    /* renamed from: ۦۖۜ */
    public static void m10440(int i2, HashMap hashMap, String str, int i3, String str2) {
        hashMap.put(str, Integer.valueOf(i2));
        hashMap.put(str2, Integer.valueOf(i3));
    }

    /* renamed from: ۦۖ۟ */
    public static FqName m10441(String str, FqName fqName) {
        Name identifier = Name.identifier(str);
        identifier.getClass();
        return fqName.child(identifier);
    }

    /* renamed from: ۦۖ۠ */
    public static View m10442(ViewGroup viewGroup, int i2, ViewGroup viewGroup2, boolean z) {
        return LayoutInflater.from(viewGroup.getContext()).inflate(i2, viewGroup2, z);
    }

    /* renamed from: ۦۖۡ */
    public static StoneSerializer m10443(StoneSerializer stoneSerializer, String str, w51 w51Var, String str2) {
        stoneSerializer.serialize((StoneSerializer) str, w51Var);
        w51Var.mo5803(str2);
        return StoneSerializers.boolean_();
    }

    /* renamed from: ۦۖۢ */
    public static int m10444(Attributes attributes, int i2) {
        return fa2.m5331(attributes.getLocalName(i2)).ordinal();
    }

    /* renamed from: ۦۖۤ */
    public static String m10445(String str, String str2, String str3, int i2) {
        return str + str2 + str3 + i2;
    }

    /* renamed from: ۦۖۥ */
    public static String m10446(StringBuilder sb, String str, char c) {
        sb.append(str);
        sb.append(c);
        return sb.toString();
    }

    /* renamed from: ۦۖۦ */
    public static StoneSerializer m10447(String str, w51 w51Var) {
        w51Var.mo5803(str);
        return StoneSerializers.nullable(StoneSerializers.string());
    }

    /* renamed from: ۦۖۧ */
    public static Object m10448(f61 f61Var) {
        return StoneSerializers.nullable(StoneSerializers.string()).deserialize(f61Var);
    }

    /* renamed from: ۦۖۨ */
    public static Number m10449(int i2, JsonReader jsonReader) {
        if (i2 == 1) {
            return Double.valueOf(jsonReader.nextDouble());
        }
        if (i2 == 2) {
            return new r71(jsonReader.nextString());
        }
        if (i2 == 3) {
            String nextString = jsonReader.nextString();
            if (nextString.indexOf(46) < 0) {
                try {
                    return Long.valueOf(Long.parseLong(nextString));
                } catch (NumberFormatException unused) {
                }
            }
            return m10451(jsonReader, nextString);
        }
        String nextString2 = jsonReader.nextString();
        try {
            return y21.m10020(nextString2);
        } catch (NumberFormatException e) {
            StringBuilder m9758 = vs1.m9758("Cannot parse ", nextString2, "; at path ");
            m9758.append(jsonReader.getPreviousPath());
            throw new RuntimeException(m9758.toString(), e);
        }
    }

    /* renamed from: ۦۖ۫ */
    public static final void m10450(int i2, View view) {
        int i3;
        view.getClass();
        int m9748 = vs1.m9748(i2);
        if (m9748 == 0) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    view.toString();
                    viewGroup.toString();
                }
                viewGroup.removeView(view);
                return;
            }
            return;
        }
        if (m9748 == 1) {
            if (FragmentManager.isLoggingEnabled(2)) {
                view.toString();
            }
            i3 = 0;
        } else if (m9748 == 2) {
            if (FragmentManager.isLoggingEnabled(2)) {
                view.toString();
            }
            i3 = 8;
        } else {
            if (m9748 != 3) {
                return;
            }
            if (FragmentManager.isLoggingEnabled(2)) {
                view.toString();
            }
            i3 = 4;
        }
        view.setVisibility(i3);
    }

    /* renamed from: ۦۖ۬ */
    public static Double m10451(JsonReader jsonReader, String str) {
        try {
            Double valueOf = Double.valueOf(str);
            if ((!valueOf.isInfinite() && !valueOf.isNaN()) || jsonReader.isLenient()) {
                return valueOf;
            }
            throw new MalformedJsonException("JSON forbids NaN and infinities: " + valueOf + "; at path " + jsonReader.getPreviousPath());
        } catch (NumberFormatException e) {
            StringBuilder m9758 = vs1.m9758("Cannot parse ", str, "; at path ");
            m9758.append(jsonReader.getPreviousPath());
            throw new RuntimeException(m9758.toString(), e);
        }
    }

    /* renamed from: ۦۗۡ */
    public static Object m10452(f61 f61Var) {
        return StoneSerializers.nullable(StoneSerializers.list(StoneSerializers.string())).deserialize(f61Var);
    }

    /* renamed from: ۦۗۢ */
    public static StoneSerializer m10453(String str, w51 w51Var) {
        w51Var.mo5803(str);
        return StoneSerializers.nullable(StoneSerializers.boolean_());
    }

    /* renamed from: ۦۗۤ */
    public static StoneSerializer m10454(String str, w51 w51Var) {
        w51Var.mo5803(str);
        return StoneSerializers.nullable(StoneSerializers.list(StoneSerializers.string()));
    }

    /* renamed from: ۦۗۥ */
    public static /* synthetic */ int m10455(String str) {
        if (str == null) {
            jk.m6313("Name is null");
            return 0;
        }
        if (str.equals("px")) {
            return 1;
        }
        if (str.equals("em")) {
            return 2;
        }
        if (str.equals("ex")) {
            return 3;
        }
        if (str.equals("in")) {
            return 4;
        }
        if (str.equals("cm")) {
            return 5;
        }
        if (str.equals("mm")) {
            return 6;
        }
        if (str.equals("pt")) {
            return 7;
        }
        if (str.equals("pc")) {
            return 8;
        }
        if (str.equals("percent")) {
            return 9;
        }
        jk.m6316("No enum constant com.caverock.androidsvg.SVG.Unit.".concat(str));
        return 0;
    }

    /* renamed from: ۦۗۧ */
    public static Object m10456(f61 f61Var) {
        return StoneSerializers.nullable(StoneSerializers.boolean_()).deserialize(f61Var);
    }

    /* renamed from: ۦۗۨ */
    public static /* synthetic */ String m10457(int i2) {
        return i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? "null" : "COMPLETED" : "FAILED" : "RUNNING" : "CREATED";
    }

    /* renamed from: ۦۗ۫ */
    public static boolean m10458(String str, f61 f61Var) {
        String mo4081 = f61Var.mo4081();
        f61Var.mo5318();
        return str.equals(mo4081);
    }

    /* renamed from: ۦۗ۬ */
    public static StoneSerializer m10459(StoneSerializer stoneSerializer, String str, w51 w51Var, String str2) {
        stoneSerializer.serialize((StoneSerializer) str, w51Var);
        w51Var.mo5803(str2);
        return StoneSerializers.string();
    }
}
