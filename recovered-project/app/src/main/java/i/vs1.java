package i;

import android.content.res.TypedArray;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.view.Menu;
import android.view.MenuItem;
import androidx.recyclerview.widget.RecyclerView;
import com.dropbox.core.DbxWrappedException;
import com.dropbox.core.stone.StoneSerializer;
import com.dropbox.core.stone.StoneSerializers;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.proto.AtProtobuf;
import com.rengwuxian.materialedittext.MaterialEditText;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ForkJoinPool;
import java.util.concurrent.TimeUnit;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.jvm.internal.impl.types.model.TypeConstructorMarker;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class vs1 implements gn {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final /* synthetic */ int[] f15422 = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32};

    public static Object O(f61 f61Var) {
        return StoneSerializers.list(StoneSerializers.string()).deserialize(f61Var);
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static String m9730(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static String m9731(StringBuilder sb, int i2, String str) {
        sb.append(i2);
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static String m9732(StringBuilder sb, String str, int i2) {
        sb.append(str);
        sb.append(i2);
        return sb.toString();
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static String m9733(DbxWrappedException dbxWrappedException, StringBuilder sb) {
        sb.append(dbxWrappedException.getErrorValue());
        return sb.toString();
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static String m9734(MaterialEditText materialEditText) {
        return materialEditText.getText().toString().trim();
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static String m9735(int i2, int i3, String str, String str2) {
        return str + i2 + str2 + i3;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static String m9736(RecyclerView recyclerView, StringBuilder sb) {
        sb.append(recyclerView.exceptionLabel());
        return sb.toString();
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static String m9737(String str, String str2) {
        return str + str2;
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static String m9738(b42 b42Var, Class cls, StringBuilder sb) {
        sb.append(b42Var.getOrCreateKotlinClass(cls));
        return sb.toString();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static StoneSerializer m9739(StoneSerializer stoneSerializer, List list, w51 w51Var, String str) {
        stoneSerializer.serialize((StoneSerializer) list, w51Var);
        w51Var.mo5803(str);
        return StoneSerializers.boolean_();
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static StoneSerializer m9740(String str, w51 w51Var) {
        w51Var.mo5803(str);
        return StoneSerializers.nullable(StoneSerializers.timestamp());
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static MenuItem m9741(Integer num, MenuItem menuItem, Menu menu, int i2) {
        rz0.m9062(menuItem, num.intValue());
        return menu.findItem(i2);
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static Object m9742(int i2, ArrayList arrayList) {
        return arrayList.get(arrayList.size() - i2);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static Object m9743(f61 f61Var) {
        return StoneSerializers.nullable(StoneSerializers.timestamp()).deserialize(f61Var);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static StoneSerializer m9744(boolean z, StoneSerializer stoneSerializer, w51 w51Var, String str) {
        stoneSerializer.serialize((StoneSerializer) Boolean.valueOf(z), w51Var);
        w51Var.mo5803(str);
        return StoneSerializers.boolean_();
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static FieldDescriptor m9745(int i2, FieldDescriptor.Builder builder) {
        return builder.withProperty(AtProtobuf.builder().tag(i2).build()).build();
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static /* synthetic */ boolean m9746(int i2, int i3) {
        if (i2 != 0) {
            return i2 == i3;
        }
        throw null;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static int m9747(int i2, int i3, String str) {
        return (str.hashCode() + i2) * i3;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static /* synthetic */ int m9748(int i2) {
        if (i2 != 0) {
            return i2 - 1;
        }
        throw null;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static /* synthetic */ int[] m9749(int i2) {
        int[] iArr = new int[i2];
        System.arraycopy(f15422, 0, iArr, 0, i2);
        return iArr;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static KMutableProperty1 m9750(Class cls, String str, String str2, int i2, b42 b42Var) {
        return b42Var.mutableProperty1(new vn1(cls, str, str2, i2));
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static void m9751(int i2, int i3, int i4, int i5, int i6) {
        q23.m8333(i2);
        q23.m8333(i3);
        q23.m8333(i4);
        q23.m8333(i5);
        q23.m8333(i6);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static StringBuilder m9752(String str, TypeConstructorMarker typeConstructorMarker, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(typeConstructorMarker);
        sb.append(str2);
        return sb;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static StoneSerializer m9753(String str, w51 w51Var) {
        w51Var.mo5803(str);
        return StoneSerializers.list(StoneSerializers.string());
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static /* synthetic */ String m9754(int i2) {
        switch (i2) {
            case 1:
                return "NONE";
            case 2:
                return "LEFT";
            case 3:
                return "TOP";
            case 4:
                return "RIGHT";
            case 5:
                return "BOTTOM";
            case 6:
                return "BASELINE";
            case 7:
                return "CENTER";
            case 8:
                return "CENTER_X";
            case 9:
                return "CENTER_Y";
            default:
                throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static /* synthetic */ void m9755(p72 p72Var) {
        boolean isTerminated;
        if (p72Var != 0) {
            p72Var.close();
            return;
        }
        if (!(p72Var instanceof ExecutorService)) {
            if (p72Var instanceof TypedArray) {
                ((TypedArray) p72Var).recycle();
                return;
            }
            if (p72Var instanceof MediaMetadataRetriever) {
                ((MediaMetadataRetriever) p72Var).release();
                return;
            } else if (p72Var instanceof MediaDrm) {
                ((MediaDrm) p72Var).release();
                return;
            } else {
                ab2.m3402();
                return;
            }
        }
        ExecutorService executorService = (ExecutorService) p72Var;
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

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static void m9756(StringBuilder sb, String str, String str2, String str3) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static String m9757(StringBuilder sb, String str, String str2) {
        sb.append(str);
        sb.append(str2);
        return sb.toString();
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static StringBuilder m9758(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }
}
