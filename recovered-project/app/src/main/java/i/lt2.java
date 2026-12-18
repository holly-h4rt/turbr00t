package i;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Process;
import android.support.v4.media.MediaBrowserCompat;
import android.text.TextUtils;
import android.util.Property;
import android.util.TypedValue;
import android.view.View;
import androidx.transition.Visibility;
import com.dropbox.core.oauth.DbxCredential;
import com.turbr00t.idm.R;
import idm.internet.download.manager.backup.BackupScheduleConfig;
import idm.internet.download.manager.backup.BackupWorker;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import net.grandcentrix.tray.provider.TrayContentProvider;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class lt2 implements f83 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static String f9150;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final Object[] f9149 = new Object[0];

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Type[] f9151 = new Type[0];

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final int[] f9148 = {13, 15, 14};

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final Object f9147 = new Object();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, i.fn] */
    /* JADX WARN: Type inference failed for: r1v0, types: [i.n52, java.lang.Object] */
    public static in O(gn gnVar) {
        ?? obj = new Object();
        obj.f5678 = new Object();
        in inVar = new in(obj);
        obj.f5676 = inVar;
        obj.f5677 = gnVar.getClass();
        try {
            Object mo5681 = gnVar.mo5681(obj);
            if (mo5681 != null) {
                obj.f5677 = mo5681;
            }
        } catch (Exception e) {
            inVar.f7343.setException(e);
        }
        return inVar;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static ObjectAnimator m6859(View view, ft2 ft2Var, int i2, int i3, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, Visibility visibility) {
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) ft2Var.f5772.getTag(R.id.transition_position)) != null) {
            f = (r2[0] - i2) + translationX;
            f2 = (r2[1] - i3) + translationY;
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
        if (f == f3 && f2 == f4) {
            return null;
        }
        ObjectAnimator ofPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f2, f4));
        jt2 jt2Var = new jt2(view, ft2Var.f5772, translationX, translationY);
        visibility.addListener(jt2Var);
        ofPropertyValuesHolder.addListener(jt2Var);
        ofPropertyValuesHolder.setInterpolator(timeInterpolator);
        return ofPropertyValuesHolder;
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static int m6860(Context context, float f) {
        float applyDimension = TypedValue.applyDimension(1, f, context.getResources().getDisplayMetrics());
        int i2 = (int) (applyDimension + 0.5d);
        if (i2 != 0 || applyDimension <= 0.0f) {
            return i2;
        }
        return 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006d A[Catch: all -> 0x00a5, TryCatch #0 {all -> 0x00a5, blocks: (B:12:0x002f, B:14:0x0051, B:17:0x0065, B:19:0x006d, B:21:0x0073, B:23:0x0079, B:27:0x008c, B:28:0x0094, B:29:0x0095, B:30:0x009c, B:39:0x0042, B:42:0x004d), top: B:7:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /* JADX WARN: Type inference failed for: r0v1, types: [i.cx] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0087 -> B:13:0x0089). Please report as a decompilation issue!!! */
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6861(wl0 wl0Var, ep epVar, boolean z, cx cxVar) {
        zl0 zl0Var;
        int i2;
        dl dlVar;
        wl0 wl0Var2;
        dl dlVar2;
        Object m4851;
        try {
            if (cxVar instanceof zl0) {
                zl0 zl0Var2 = (zl0) cxVar;
                int i3 = zl0Var2.f17390;
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    zl0Var2.f17390 = i3 - Integer.MIN_VALUE;
                    zl0Var = zl0Var2;
                    Object obj = zl0Var.f17389;
                    i2 = zl0Var.f17390;
                    ux uxVar = ux.f14912;
                    if (i2 != 0) {
                        qk0.m8597(obj);
                        if (wl0Var instanceof wm2) {
                            throw ((wm2) wl0Var).f15837;
                        }
                        dlVar2 = epVar.iterator();
                        zl0Var.f17391 = wl0Var;
                        zl0Var.f17392 = epVar;
                        zl0Var.f17394 = dlVar2;
                        zl0Var.f17393 = z;
                        zl0Var.f17390 = 1;
                        m4851 = dlVar2.m4851(zl0Var);
                        if (m4851 != uxVar) {
                        }
                    } else if (i2 == 1) {
                        z = zl0Var.f17393;
                        dlVar = zl0Var.f17394;
                        epVar = zl0Var.f17392;
                        wl0 wl0Var3 = zl0Var.f17391;
                        qk0.m8597(obj);
                        wl0Var2 = wl0Var3;
                        if (!((Boolean) obj).booleanValue()) {
                        }
                    } else {
                        if (i2 != 2) {
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        z = zl0Var.f17393;
                        dlVar = zl0Var.f17394;
                        epVar = zl0Var.f17392;
                        wl0 wl0Var4 = zl0Var.f17391;
                        qk0.m8597(obj);
                        wl0 wl0Var5 = wl0Var4;
                        dlVar2 = dlVar;
                        wl0Var = wl0Var5;
                        zl0Var.f17391 = wl0Var;
                        zl0Var.f17392 = epVar;
                        zl0Var.f17394 = dlVar2;
                        zl0Var.f17393 = z;
                        zl0Var.f17390 = 1;
                        m4851 = dlVar2.m4851(zl0Var);
                        if (m4851 != uxVar) {
                            wl0Var2 = wl0Var;
                            dlVar = dlVar2;
                            obj = m4851;
                            if (!((Boolean) obj).booleanValue()) {
                                if (z) {
                                    epVar.mo5192(null);
                                }
                                return zw2.f17509;
                            }
                            Object obj2 = dlVar.f4512;
                            ne0 ne0Var = il.f7315;
                            if (obj2 == ne0Var) {
                                throw new IllegalStateException("`hasNext()` has not been invoked");
                            }
                            dlVar.f4512 = ne0Var;
                            if (obj2 == il.f7314) {
                                Throwable m5648 = dlVar.f4514.m5648();
                                int i4 = gh2.f6190;
                                throw m5648;
                            }
                            zl0Var.f17391 = wl0Var2;
                            zl0Var.f17392 = epVar;
                            zl0Var.f17394 = dlVar;
                            zl0Var.f17393 = z;
                            zl0Var.f17390 = 2;
                            Object mo3371 = wl0Var2.mo3371(obj2, zl0Var);
                            wl0Var5 = wl0Var2;
                            if (mo3371 == uxVar) {
                                return uxVar;
                            }
                            dlVar2 = dlVar;
                            wl0Var = wl0Var5;
                            zl0Var.f17391 = wl0Var;
                            zl0Var.f17392 = epVar;
                            zl0Var.f17394 = dlVar2;
                            zl0Var.f17393 = z;
                            zl0Var.f17390 = 1;
                            m4851 = dlVar2.m4851(zl0Var);
                            if (m4851 != uxVar) {
                                return uxVar;
                            }
                        }
                    }
                }
            }
            if (i2 != 0) {
            }
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z) {
                    CancellationException cancellationException = th instanceof CancellationException ? th : null;
                    if (cancellationException == null) {
                        cancellationException = new CancellationException("Channel was consumed, consumer had failed");
                        cancellationException.initCause(th);
                    }
                    epVar.mo5192(cancellationException);
                }
                throw th2;
            }
        }
        zl0Var = new cx(cxVar);
        Object obj3 = zl0Var.f17389;
        i2 = zl0Var.f17390;
        ux uxVar2 = ux.f14912;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static void m6862(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            jk.m6316("Primitive type is not allowed");
        }
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final void m6863(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException("size=" + j + " offset=" + j2 + " byteCount=" + j3);
        }
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static void m6864(int i2) {
        if (i2 < 0) {
            ab2.m3402();
        }
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static void m6865(Object obj, String str) {
        if (obj == null) {
            jk.m6313(str);
        }
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static boolean m6866(Collection collection, String str) {
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                if (str.equals(m6908((String) it.next()))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0270 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0244 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02b2 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02bd A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m6867(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "kotlin.Double.Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "kotlin.Int";
                }
                break;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "kotlin.Cloneable";
                }
                break;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "kotlin.Annotation";
                }
                break;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "kotlin.Comparable";
                }
                break;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "kotlin.collections.Map";
                }
                break;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "kotlin.collections.Set";
                }
                break;
            case -1325958191:
                if (str.equals("double")) {
                    return "kotlin.Double";
                }
                break;
            case -1182275604:
                if (str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                    return "kotlin.Byte.Companion";
                }
                break;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "kotlin.CharSequence";
                }
                break;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "kotlin.collections.Collection";
                }
                break;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "kotlin.Float";
                }
                break;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "kotlin.Short";
                }
                break;
            case -246476834:
                if (str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                    return "kotlin.Char.Companion";
                }
                break;
            case -207262728:
                if (str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                    return "kotlin.Long.Companion";
                }
                break;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "kotlin.collections.Map.Entry";
                }
                break;
            case 104431:
                if (!str.equals("int")) {
                }
                break;
            case 3039496:
                if (str.equals("byte")) {
                    return "kotlin.Byte";
                }
                break;
            case 3052374:
                if (str.equals("char")) {
                    return "kotlin.Char";
                }
                break;
            case 3327612:
                if (str.equals("long")) {
                    return "kotlin.Long";
                }
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    return "kotlin.Boolean";
                }
                break;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "kotlin.collections.List";
                }
                break;
            case 77230534:
                if (str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                    return "kotlin.Short.Companion";
                }
                break;
            case 97526364:
                if (!str.equals("float")) {
                }
                break;
            case 109413500:
                if (str.equals("short")) {
                    return "kotlin.Short";
                }
                break;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "kotlin.Char";
                }
                break;
            case 226173651:
                if (str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                    return "kotlin.Enum.Companion";
                }
                break;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "kotlin.Boolean";
                }
                break;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "kotlin.Byte";
                }
                break;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "kotlin.Enum";
                }
                break;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "kotlin.Long";
                }
                break;
            case 482629606:
                if (str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                    return "kotlin.Float.Companion";
                }
                break;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "kotlin.collections.Iterator";
                }
                break;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "kotlin.collections.ListIterator";
                }
                break;
            case 599019395:
                if (str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                    return "kotlin.String.Companion";
                }
                break;
            case 761287205:
                if (!str.equals("java.lang.Double")) {
                }
                break;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "kotlin.Number";
                }
                break;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "kotlin.Any";
                }
                break;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "kotlin.String";
                }
                break;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "kotlin.collections.Iterable";
                }
                break;
            case 1383693018:
                if (str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                    return "kotlin.Boolean.Companion";
                }
                break;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "kotlin.Throwable";
                }
                break;
            case 1877171123:
                if (str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                    return "kotlin.Int.Companion";
                }
                break;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "kotlin.Function10";
                        }
                        break;
                    case -1811142715:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "kotlin.Function11";
                        }
                        break;
                    case -1811142714:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "kotlin.Function12";
                        }
                        break;
                    case -1811142713:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "kotlin.Function13";
                        }
                        break;
                    case -1811142712:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "kotlin.Function14";
                        }
                        break;
                    case -1811142711:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "kotlin.Function15";
                        }
                        break;
                    case -1811142710:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "kotlin.Function16";
                        }
                        break;
                    case -1811142709:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "kotlin.Function17";
                        }
                        break;
                    case -1811142708:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "kotlin.Function18";
                        }
                        break;
                    case -1811142707:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "kotlin.Function19";
                        }
                        break;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                    return "kotlin.Function20";
                                }
                                break;
                            case -1811142684:
                                if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                    return "kotlin.Function21";
                                }
                                break;
                            case -1811142683:
                                if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                    return "kotlin.Function22";
                                }
                                break;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("i.lq0")) {
                                            return "kotlin.Function0";
                                        }
                                        break;
                                    case 80123372:
                                        if (str.equals("i.mq0")) {
                                            return "kotlin.Function1";
                                        }
                                        break;
                                    case 80123373:
                                        if (str.equals("i.oq0")) {
                                            return "kotlin.Function2";
                                        }
                                        break;
                                    case 80123374:
                                        if (str.equals("i.pq0")) {
                                            return "kotlin.Function3";
                                        }
                                        break;
                                    case 80123375:
                                        if (str.equals("i.qq0")) {
                                            return "kotlin.Function4";
                                        }
                                        break;
                                    case 80123376:
                                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                            return "kotlin.Function5";
                                        }
                                        break;
                                    case 80123377:
                                        if (str.equals("i.rq0")) {
                                            return "kotlin.Function6";
                                        }
                                        break;
                                    case 80123378:
                                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                            return "kotlin.Function7";
                                        }
                                        break;
                                    case 80123379:
                                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                            return "kotlin.Function8";
                                        }
                                        break;
                                    case 80123380:
                                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                            return "kotlin.Function9";
                                        }
                                        break;
                                }
                        }
                }
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static byte[] m6868(byte[] bArr, i31 i31Var, byte[] bArr2) {
        int i2 = i31Var.f7008;
        int i3 = i31Var.f7010;
        int i4 = i31Var.f7003;
        byte[] bArr3 = i31Var.f7001;
        byte[] bArr4 = i31Var.f7002;
        if (i2 != 17) {
            return null;
        }
        int i5 = i31Var.f7009;
        int i6 = i5 == 4 ? (bArr[0] & 15) << 2 : 0;
        int length = bArr2.length;
        if (i6 + length + 8 > 65535) {
            jk.m6316("UDP packet exceeds IP length field");
            return null;
        }
        if (i5 != 4) {
            if (i5 != 6) {
                return null;
            }
            int i7 = length + 8;
            int i8 = length + 48;
            byte[] bArr5 = new byte[i8];
            System.arraycopy(bArr, 0, bArr5, 0, 40);
            bArr5[0] = 96;
            bArr5[1] = 0;
            bArr5[2] = 0;
            bArr5[3] = 0;
            byte b = (byte) ((i7 >> 8) & 255);
            bArr5[4] = b;
            byte b2 = (byte) (i7 & 255);
            bArr5[5] = b2;
            bArr5[6] = 17;
            bArr5[7] = 64;
            System.arraycopy(bArr4, 0, bArr5, 8, 16);
            System.arraycopy(bArr3, 0, bArr5, 24, 16);
            bArr5[40] = (byte) ((i4 >> 8) & 255);
            bArr5[41] = (byte) (i4 & 255);
            bArr5[42] = (byte) ((i3 >> 8) & 255);
            bArr5[43] = (byte) (i3 & 255);
            bArr5[44] = b;
            bArr5[45] = b2;
            bArr5[46] = 0;
            bArr5[47] = 0;
            System.arraycopy(bArr2, 0, bArr5, 48, length);
            long j = 0;
            for (int i9 = 8; i9 < 24; i9 += 2) {
                j += ((bArr5[i9] & 255) << 8) | (bArr5[i9 + 1] & 255);
            }
            for (int i10 = 24; i10 < 40; i10 += 2) {
                j += ((bArr5[i10] & 255) << 8) | (bArr5[i10 + 1] & 255);
            }
            long j2 = j + i7 + 17;
            for (int i11 = 40; i11 < i8; i11 += 2) {
                int i12 = (bArr5[i11] & 255) << 8;
                int i13 = i11 + 1;
                if (i13 < i8) {
                    i12 |= bArr5[i13] & 255;
                }
                j2 += i12;
            }
            while (true) {
                long j3 = j2 >> 16;
                if (j3 <= 0) {
                    break;
                }
                j2 = (j2 & 65535) + j3;
            }
            int i14 = (int) ((~j2) & 65535);
            if (i14 == 0) {
                i14 = 65535;
            }
            bArr5[46] = (byte) ((i14 >> 8) & 255);
            bArr5[47] = (byte) (i14 & 255);
            return bArr5;
        }
        int i15 = (bArr[0] & 15) << 2;
        int i16 = i15 + 8;
        int i17 = length + i16;
        byte[] bArr6 = new byte[i17];
        System.arraycopy(bArr, 0, bArr6, 0, i15);
        bArr6[1] = 0;
        bArr6[2] = (byte) ((i17 >> 8) & 255);
        bArr6[3] = (byte) (i17 & 255);
        bArr6[4] = 0;
        bArr6[5] = 0;
        bArr6[6] = 64;
        bArr6[7] = 0;
        bArr6[8] = 64;
        System.arraycopy(bArr4, 0, bArr6, 12, 4);
        System.arraycopy(bArr3, 0, bArr6, 16, 4);
        bArr6[10] = 0;
        bArr6[11] = 0;
        int m6873 = m6873(i15, bArr6);
        bArr6[10] = (byte) ((m6873 >> 8) & 255);
        bArr6[11] = (byte) (m6873 & 255);
        int i18 = length + 8;
        bArr6[i15] = (byte) ((i4 >> 8) & 255);
        bArr6[i15 + 1] = (byte) (i4 & 255);
        bArr6[i15 + 2] = (byte) ((i3 >> 8) & 255);
        bArr6[i15 + 3] = (byte) (i3 & 255);
        bArr6[i15 + 4] = (byte) ((i18 >> 8) & 255);
        bArr6[i15 + 5] = (byte) (i18 & 255);
        int i19 = i15 + 6;
        bArr6[i19] = 0;
        int i20 = i15 + 7;
        bArr6[i20] = 0;
        System.arraycopy(bArr2, 0, bArr6, i16, length);
        long j4 = 0;
        for (int i21 = 12; i21 < 16; i21 += 2) {
            j4 += ((bArr6[i21] & 255) << 8) | (bArr6[i21 + 1] & 255);
        }
        for (int i22 = 16; i22 < 20; i22 += 2) {
            j4 += ((bArr6[i22] & 255) << 8) | (bArr6[i22 + 1] & 255);
        }
        long j5 = j4 + 17 + i18;
        int i23 = i15;
        while (true) {
            int i24 = i15 + i18;
            if (i23 >= i24) {
                break;
            }
            int i25 = (bArr6[i23] & 255) << 8;
            int i26 = i23 + 1;
            if (i26 < i24) {
                i25 |= bArr6[i26] & 255;
            }
            j5 += i25;
            i23 += 2;
        }
        while (true) {
            long j6 = j5 >> 16;
            if (j6 <= 0) {
                break;
            }
            j5 = (j5 & 65535) + j6;
        }
        int i27 = (int) ((~j5) & 65535);
        if (i27 == 0) {
            i27 = 65535;
        }
        bArr6[i19] = (byte) ((i27 >> 8) & 255);
        bArr6[i20] = (byte) (i27 & 255);
        return bArr6;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static byte[] m6869(i31 i31Var, long j, long j2, int i2, byte[] bArr) {
        int i3 = i31Var.f7008;
        byte[] bArr2 = i31Var.f7001;
        byte[] bArr3 = i31Var.f7002;
        if (i3 == 6) {
            byte[] bArr4 = bArr != null ? bArr : new byte[0];
            int length = bArr4.length;
            int i4 = i31Var.f7009;
            if ((i4 == 4 ? 40 : 20) + length > 65535) {
                jk.m6316("TCP segment exceeds IP length field");
            } else if (i4 == 4) {
                int i5 = length + 20;
                int i6 = 40 + length;
                byte[] bArr5 = new byte[i6];
                bArr5[0] = 69;
                bArr5[1] = 0;
                bArr5[2] = (byte) ((i6 >> 8) & 255);
                bArr5[3] = (byte) (i6 & 255);
                bArr5[4] = 0;
                bArr5[5] = 0;
                bArr5[6] = 64;
                bArr5[7] = 0;
                bArr5[8] = 64;
                bArr5[9] = 6;
                System.arraycopy(bArr3, 0, bArr5, 12, 4);
                System.arraycopy(bArr2, 0, bArr5, 16, 4);
                int m6873 = m6873(20, bArr5);
                bArr5[10] = (byte) ((m6873 >> 8) & 255);
                bArr5[11] = (byte) (m6873 & 255);
                m6914(bArr5, 20, i31Var, j, j2, i2, bArr4);
                long j3 = 0;
                for (int i7 = 12; i7 < 16; i7 += 2) {
                    j3 += ((bArr5[i7] & 255) << 8) | (bArr5[i7 + 1] & 255);
                }
                for (int i8 = 16; i8 < 20; i8 += 2) {
                    j3 += ((bArr5[i8] & 255) << 8) | (bArr5[i8 + 1] & 255);
                }
                long j4 = j3 + 6 + i5;
                for (int i9 = 20; i9 < i6; i9 += 2) {
                    int i10 = (bArr5[i9] & 255) << 8;
                    int i11 = i9 + 1;
                    if (i11 < i6) {
                        i10 |= bArr5[i11] & 255;
                    }
                    j4 += i10;
                }
                while (true) {
                    long j5 = j4 >> 16;
                    if (j5 <= 0) {
                        int i12 = (int) ((~j4) & 65535);
                        bArr5[36] = (byte) ((i12 >> 8) & 255);
                        bArr5[37] = (byte) (i12 & 255);
                        return bArr5;
                    }
                    j4 = (j4 & 65535) + j5;
                }
            } else if (i4 == 6) {
                int i13 = length + 20;
                int i14 = length + 60;
                byte[] bArr6 = new byte[i14];
                bArr6[0] = 96;
                bArr6[1] = 0;
                bArr6[2] = 0;
                bArr6[3] = 0;
                bArr6[4] = (byte) ((i13 >> 8) & 255);
                bArr6[5] = (byte) (i13 & 255);
                bArr6[6] = 6;
                bArr6[7] = 64;
                System.arraycopy(bArr3, 0, bArr6, 8, 16);
                System.arraycopy(bArr2, 0, bArr6, 24, 16);
                m6914(bArr6, 40, i31Var, j, j2, i2, bArr4);
                long j6 = 0;
                for (int i15 = 8; i15 < 24; i15 += 2) {
                    j6 += ((bArr6[i15] & 255) << 8) | (bArr6[i15 + 1] & 255);
                }
                for (int i16 = 24; i16 < 40; i16 += 2) {
                    j6 += ((bArr6[i16] & 255) << 8) | (bArr6[i16 + 1] & 255);
                }
                long j7 = j6 + ((i13 >> 16) & 65535) + (i13 & 65535) + 6;
                for (int i17 = 40; i17 < i14; i17 += 2) {
                    int i18 = (bArr6[i17] & 255) << 8;
                    int i19 = i17 + 1;
                    if (i19 < i14) {
                        i18 |= bArr6[i19] & 255;
                    }
                    j7 += i18;
                }
                while (true) {
                    long j8 = j7 >> 16;
                    if (j8 <= 0) {
                        int i20 = (int) ((~j7) & 65535);
                        bArr6[56] = (byte) ((i20 >> 8) & 255);
                        bArr6[57] = (byte) (i20 & 255);
                        return bArr6;
                    }
                    j7 = (j7 & 65535) + j8;
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final void m6870(t63 t63Var, lb2 lb2Var, e81 e81Var) {
        lb2Var.getClass();
        e81Var.getClass();
        fb2 fb2Var = (fb2) t63Var.m9239("androidx.lifecycle.savedstate.vm.tag");
        if (fb2Var == null || fb2Var.f5486) {
            return;
        }
        fb2Var.m5333(e81Var, lb2Var);
        d81 d81Var = ((n81) e81Var).f10101;
        if (d81Var == d81.f4274 || d81Var.compareTo(d81.f4275) >= 0) {
            lb2Var.m6740();
        } else {
            e81Var.mo5099(new c20(e81Var, lb2Var));
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static Type m6871(Type type) {
        Type os0Var;
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (!cls.isArray()) {
                return cls;
            }
            os0Var = new ms0(m6871(cls.getComponentType()));
        } else if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            os0Var = new ns0(parameterizedType.getOwnerType(), (Class) parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        } else if (type instanceof GenericArrayType) {
            os0Var = new ms0(((GenericArrayType) type).getGenericComponentType());
        } else {
            if (!(type instanceof WildcardType)) {
                return type;
            }
            WildcardType wildcardType = (WildcardType) type;
            os0Var = new os0(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
        }
        return os0Var;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static void m6872(boolean z, String str) {
        if (z) {
            return;
        }
        jk.m6316(str);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m6873(int i2, byte[] bArr) {
        long j = 0;
        for (int i3 = 0; i3 < i2; i3 += 2) {
            int i4 = (bArr[i3] & 255) << 8;
            int i5 = i3 + 1;
            if (i5 < i2) {
                i4 |= bArr[i5] & 255;
            }
            j += i4;
        }
        while (true) {
            long j2 = j >> 16;
            if (j2 <= 0) {
                return (int) ((~j) & 65535);
            }
            j = (j & 65535) + j2;
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static String m6874(String str) {
        tw0 tw0Var;
        if (str == null || str.isEmpty()) {
            return null;
        }
        if ((!str.startsWith("[") || !str.endsWith("]")) && str.indexOf(58) >= 0) {
            str = f30.m5288("[", str, "]");
        }
        String m5288 = f30.m5288("http://", str, "/");
        try {
            sw0 sw0Var = new sw0();
            sw0Var.m9195(null, m5288);
            tw0Var = sw0Var.m9194();
        } catch (IllegalArgumentException unused) {
            tw0Var = null;
        }
        if (tw0Var != null) {
            return m6902(tw0Var.f14279);
        }
        return null;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m6875(Bundle bundle, Bundle bundle2) {
        if (bundle == bundle2) {
            return true;
        }
        if (bundle == null) {
            if (bundle2.getInt(MediaBrowserCompat.EXTRA_PAGE, -1) == -1 && bundle2.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) == -1) {
                return true;
            }
        } else if (bundle2 == null) {
            if (bundle.getInt(MediaBrowserCompat.EXTRA_PAGE, -1) == -1 && bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) == -1) {
                return true;
            }
        } else if (bundle.getInt(MediaBrowserCompat.EXTRA_PAGE, -1) == bundle2.getInt(MediaBrowserCompat.EXTRA_PAGE, -1) && bundle.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1) == bundle2.getInt(MediaBrowserCompat.EXTRA_PAGE_SIZE, -1)) {
            return true;
        }
        return false;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static boolean m6876(Collection collection, String str, String str2) {
        String m6874 = m6874(str);
        if (m6874 == null || collection == null) {
            return false;
        }
        String m68742 = m6874(str2);
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String m6908 = m6908((String) it.next());
            if (m6908 != null && m6907(m6908, m6874, m68742)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final boolean m6877(byte[] bArr, int i2, int i3, byte[] bArr2, int i4) {
        bArr.getClass();
        bArr2.getClass();
        for (int i5 = 0; i5 < i4; i5++) {
            if (bArr[i5 + i2] != bArr2[i5 + i3]) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static String m6878(String str, Object... objArr) {
        int length = str.length();
        int length2 = objArr.length;
        StringBuilder sb = new StringBuilder((length2 << 4) + length);
        int i2 = 0;
        int i3 = 0;
        while (i2 < length2) {
            int indexOf = str.indexOf("%s", i3);
            if (indexOf == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, indexOf);
            sb.append(m6913(objArr[i2]));
            i3 = indexOf + 2;
            i2++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i2 < length2) {
            String str2 = " [";
            while (i2 < length2) {
                sb.append(str2);
                sb.append(m6913(objArr[i2]));
                i2++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static boolean m6879(Context context, BackupScheduleConfig backupScheduleConfig) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        return backupScheduleConfig.getProviderType() == 0 || ((connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.isConnected() && (!backupScheduleConfig.isWifiOnly() || d43.m4288(context)));
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static int m6880(int i2, int i3, int i4) {
        if ((i3 & 8) != 0) {
            i2--;
        }
        if (i4 <= i2) {
            return i2 - i4;
        }
        vk0.m9708(vs1.m9735(i4, i2, "PROTOCOL_ERROR padding ", " > remaining length "));
        return 0;
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final qc2 m6881(Object obj) {
        if (obj != uv2.f14904) {
            return (qc2) obj;
        }
        jk.m6318("Does not contain segment");
        return null;
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static Type m6882(Type type, Class cls, Class cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        if (cls2.isAssignableFrom(cls)) {
            return m6909(type, cls, m6891(type, cls, cls2), new HashMap());
        }
        throw new IllegalArgumentException(cls + " is not the same as or a subtype of " + cls2);
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static Class m6883(Type type) {
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) m6883(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return m6883(((WildcardType) type).getUpperBounds()[0]);
        }
        mw.m7328("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type == null ? "null" : type.getClass().getName());
        return null;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static int m6884(String str) {
        String m6889 = m6889(str);
        if (m6889 != null) {
            if ("*".equals(m6889) || "self".equals(m6889) || y11.m9967(m6889, null) != null) {
                return 0;
            }
            try {
                return new x21(m6889).m9873() == 0 ? 2 : 0;
            } catch (IllegalArgumentException unused) {
            }
        }
        return 1;
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static String m6885(String str) {
        tw0 tw0Var;
        if (str == null) {
            return null;
        }
        try {
            sw0 sw0Var = new sw0();
            sw0Var.m9195(null, str);
            tw0Var = sw0Var.m9194();
        } catch (IllegalArgumentException unused) {
            tw0Var = null;
        }
        if (tw0Var != null) {
            return tw0Var.f14279;
        }
        return null;
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static final boolean m6886(Object obj) {
        return obj == uv2.f14904;
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static final kx m6887(kx kxVar, kx kxVar2, boolean z) {
        Boolean bool = Boolean.FALSE;
        int i2 = 2;
        boolean booleanValue = ((Boolean) kxVar.mo6005(bool, new us(i2))).booleanValue();
        boolean booleanValue2 = ((Boolean) kxVar2.mo6005(bool, new us(i2))).booleanValue();
        kx kxVar3 = kxVar;
        kx kxVar4 = kxVar2;
        if (booleanValue || booleanValue2) {
            us usVar = new us(3);
            vf0 vf0Var = vf0.f15229;
            kx kxVar5 = (kx) kxVar.mo6005(vf0Var, usVar);
            Object obj = kxVar2;
            if (booleanValue2) {
                obj = kxVar2.mo6005(vf0Var, new us(4));
            }
            kxVar3 = kxVar5;
            kxVar4 = (kx) obj;
        }
        return kxVar3.mo5989(kxVar4);
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static Uri m6888(Context context, String str) {
        String str2;
        ProviderInfo next;
        synchronized (lt2.class) {
            str2 = f9150;
            if (str2 == null) {
                List<ProviderInfo> queryContentProviders = context.getPackageManager().queryContentProviders(context.getPackageName(), Process.myUid(), 0);
                if (queryContentProviders != null) {
                    Iterator<ProviderInfo> it = queryContentProviders.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next.name.equals(TrayContentProvider.class.getName())) {
                                break;
                            }
                        } else {
                            Iterator<ProviderInfo> it2 = queryContentProviders.iterator();
                            while (it2.hasNext()) {
                                next = it2.next();
                                if (next.name.endsWith("TrayContentProvider")) {
                                }
                            }
                        }
                    }
                    str2 = next.authority;
                    f9150 = str2;
                }
                str2 = context.getPackageName() + ".tray";
            }
        }
        return Uri.withAppendedPath(Uri.parse("content://" + str2), str);
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static String m6889(String str) {
        tw0 tw0Var;
        String str2 = null;
        if (str != null) {
            String lowerCase = str.trim().toLowerCase(Locale.ROOT);
            if (!lowerCase.isEmpty()) {
                if ("*".equals(lowerCase) || "self".equals(lowerCase)) {
                    return lowerCase;
                }
                int indexOf = lowerCase.indexOf("://");
                if (indexOf >= 0) {
                    lowerCase = lowerCase.substring(indexOf + 3);
                }
                int length = lowerCase.length();
                for (int i2 = 0; i2 < lowerCase.length(); i2++) {
                    char charAt = lowerCase.charAt(i2);
                    if (charAt == '/' || charAt == '?' || charAt == '#') {
                        length = i2;
                        break;
                    }
                }
                String substring = lowerCase.substring(0, length);
                int lastIndexOf = substring.lastIndexOf(64);
                if (lastIndexOf >= 0) {
                    substring = substring.substring(lastIndexOf + 1);
                }
                while (substring.startsWith("*.")) {
                    substring = substring.substring(2);
                }
                while (substring.startsWith(".")) {
                    substring = substring.substring(1);
                }
                if (!substring.isEmpty() && substring.indexOf(42) < 0) {
                    if (substring.startsWith("[")) {
                        int indexOf2 = substring.indexOf(93);
                        if (indexOf2 >= 0) {
                            substring = substring.substring(0, indexOf2 + 1);
                        }
                    } else if (substring.indexOf(58) != substring.lastIndexOf(58)) {
                        substring = f30.m5288("[", substring, "]");
                    } else {
                        int indexOf3 = substring.indexOf(58);
                        if (indexOf3 >= 0) {
                            substring = substring.substring(0, indexOf3);
                        }
                        while (substring.endsWith(".")) {
                            substring = f30.m5277(1, 0, substring);
                        }
                    }
                    if (!substring.isEmpty()) {
                        String m5288 = f30.m5288("http://", substring, "/");
                        try {
                            sw0 sw0Var = new sw0();
                            sw0Var.m9195(null, m5288);
                            tw0Var = sw0Var.m9194();
                        } catch (IllegalArgumentException unused) {
                            tw0Var = null;
                        }
                        if (tw0Var != null) {
                            str2 = m6902(tw0Var.f14279);
                        }
                    }
                }
            }
        }
        return str2;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static String m6890(Context context, int i2) {
        int i3;
        if (context == null) {
            return "";
        }
        if (i2 != 1) {
            if (i2 != 7) {
                switch (i2) {
                    case 9:
                        break;
                    case 10:
                        i3 = R.string.fingerprint_error_user_canceled;
                        break;
                    case 11:
                        i3 = R.string.fingerprint_error_no_fingerprints;
                        break;
                    case 12:
                        i3 = R.string.fingerprint_error_hw_not_present;
                        break;
                    default:
                        i3 = R.string.default_error_msg;
                        break;
                }
            }
            i3 = R.string.fingerprint_error_lockout;
        } else {
            i3 = R.string.fingerprint_error_hw_not_available;
        }
        return context.getString(i3);
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static Type m6891(Type type, Class cls, Class cls2) {
        Class<?> superclass;
        Type genericSuperclass;
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i2 = 0; i2 < length; i2++) {
                Class<?> cls3 = interfaces[i2];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i2];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    genericSuperclass = cls.getGenericInterfaces()[i2];
                    superclass = interfaces[i2];
                    break;
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    genericSuperclass = cls.getGenericSuperclass();
                    return m6891(genericSuperclass, superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static final xc3 m6892(jd3 jd3Var) {
        jd3Var.getClass();
        return new xc3(jd3Var.f7716, jd3Var.f7722);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
    
        return r2.f17500;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x001e, code lost:
    
        if (r2 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0015, code lost:
    
        if (r2 != null) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0023, code lost:
    
        i.y21.m10008("coroutineScope");
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0028, code lost:
    
        throw null;
     */
    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final kx m6893(a72 a72Var, cx cxVar) {
        zw zwVar;
        if (!a72Var.m3366()) {
            zwVar = a72Var.f2593;
        } else {
            if (cxVar.getContext().mo5993(ks2.f8568) != null) {
                mw.m7332();
                return null;
            }
            zwVar = a72Var.f2593;
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static boolean m6894(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (type2 instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                ParameterizedType parameterizedType2 = (ParameterizedType) type2;
                if (Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments())) {
                    return true;
                }
            }
        } else if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return m6894(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
        } else if (type instanceof WildcardType) {
            if (type2 instanceof WildcardType) {
                WildcardType wildcardType = (WildcardType) type;
                WildcardType wildcardType2 = (WildcardType) type2;
                if (Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds())) {
                    return true;
                }
            }
        } else if ((type instanceof TypeVariable) && (type2 instanceof TypeVariable)) {
            TypeVariable typeVariable = (TypeVariable) type;
            TypeVariable typeVariable2 = (TypeVariable) type2;
            if (Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static int m6895(List list, Set set, Set set2, String str, String str2) {
        boolean z;
        boolean z2;
        String m6874 = m6874(str);
        if (m6874 == null) {
            return 1;
        }
        String m68742 = m6874(str2);
        if (set2 != null) {
            Iterator it = set2.iterator();
            z = false;
            z2 = false;
            while (it.hasNext()) {
                String m6908 = m6908((String) it.next());
                if (m6908 != null) {
                    if ("*".equals(m6908)) {
                        z = true;
                    } else if ("self".equals(m6908)) {
                        z2 = true;
                    } else if (m6907(m6908, m6874, m68742)) {
                        return 2;
                    }
                }
            }
        } else {
            z = false;
            z2 = false;
        }
        if (set != null) {
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                String m69082 = m6908((String) it2.next());
                if (m69082 != null && m6907(m69082, m6874, m68742)) {
                    break;
                }
            }
        }
        if (list == null) {
            return 1;
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            String m69083 = m6908((String) it3.next());
            if (m69083 != null && (!z || !"*".equals(m69083))) {
                if (!z2 || !"self".equals(m69083)) {
                    if (m6907(m69083, m6874, m68742)) {
                        return 0;
                    }
                }
            }
        }
        return 1;
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static String m6896(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public static final tw2 m6897(bx bxVar, kx kxVar, Object obj) {
        tw2 tw2Var = null;
        if ((bxVar instanceof vx) && kxVar.mo5993(uw2.f14911) != null) {
            vx vxVar = (vx) bxVar;
            while (true) {
                if ((vxVar instanceof q70) || (vxVar = vxVar.getCallerFrame()) == null) {
                    break;
                }
                if (vxVar instanceof tw2) {
                    tw2Var = (tw2) vxVar;
                    break;
                }
            }
            if (tw2Var != null) {
                tw2Var.m9405(kxVar, obj);
            }
        }
        return tw2Var;
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static final String m6898(byte b) {
        char[] cArr = b23.f2968;
        return new String(new char[]{cArr[(b >> 4) & 15], cArr[b & 15]});
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static final String m6899(int i2) {
        if (i2 == 0) {
            return "0";
        }
        char[] cArr = b23.f2968;
        int i3 = 0;
        char[] cArr2 = {cArr[(i2 >> 28) & 15], cArr[(i2 >> 24) & 15], cArr[(i2 >> 20) & 15], cArr[(i2 >> 16) & 15], cArr[(i2 >> 12) & 15], cArr[(i2 >> 8) & 15], cArr[(i2 >> 4) & 15], cArr[i2 & 15]};
        while (i3 < 8 && cArr2[i3] == '0') {
            i3++;
        }
        if (i3 < 0) {
            l50.m6673(f30.m5269(i3, "startIndex: ", ", endIndex: 8, size: 8"));
            return null;
        }
        if (i3 <= 8) {
            return new String(cArr2, i3, 8 - i3);
        }
        jk.m6316(f30.m5269(i3, "startIndex: ", " > endIndex: 8"));
        return null;
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static void m6900(Context context, BackupScheduleConfig backupScheduleConfig) {
        long j;
        if (!backupScheduleConfig.isEnabled() || backupScheduleConfig.getIntervalHours() <= 0 || backupScheduleConfig.getAppAction() != 0) {
            context.getClass();
            zc3.m10348(context).m10350("idm_scheduled_backup");
            return;
        }
        long intervalHours = backupScheduleConfig.getIntervalHours();
        TimeUnit timeUnit = TimeUnit.HOURS;
        timeUnit.getClass();
        qs1 qs1Var = new qs1(1, BackupWorker.class);
        jd3 jd3Var = qs1Var.f12495;
        long millis = timeUnit.toMillis(intervalHours);
        jd3Var.getClass();
        long j2 = 900000;
        if (millis < 900000) {
            qb1.m8390().getClass();
            j = 900000;
        } else {
            j = millis;
        }
        if (j < 900000) {
            qb1.m8390().getClass();
        } else {
            j2 = j;
        }
        jd3Var.f7714 = j2;
        if (j < DbxCredential.EXPIRE_MARGIN) {
            qb1.m8390().getClass();
        }
        if (j > jd3Var.f7714) {
            qb1.m8390().getClass();
        }
        jd3Var.f7711 = b23.m3626(j, DbxCredential.EXPIRE_MARGIN, jd3Var.f7714);
        qs1Var.f12495.f7712 = new gw(new jp1(null), backupScheduleConfig.getProviderType() == 0 ? op1.f10838 : op1.f10839, false, false, true, false, -1L, -1L, lr.m6850(new LinkedHashSet()));
        qs1Var.f12497.add("idm_scheduled_backup");
        bv1 bv1Var = (bv1) qs1Var.m8696();
        context.getClass();
        zc3 m10348 = zc3.m10348(context);
        hq hqVar = m10348.f17251.f6306;
        id2 id2Var = (id2) m10348.f17246.f13004;
        id2Var.getClass();
        bd3.m3753(hqVar, "enqueueUniquePeriodic_idm_scheduled_backup", id2Var, new jg(7, m10348, bv1Var));
        backupScheduleConfig.getIntervalHours();
        backupScheduleConfig.getProviderType();
        backupScheduleConfig.isWifiOnly();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0266 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x023c A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02a8 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x02b3 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02b5 A[ORIG_RETURN, RETURN] */
    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m6901(String str) {
        int hashCode = str.hashCode();
        switch (hashCode) {
            case -2061550653:
                if (str.equals("kotlin.jvm.internal.DoubleCompanionObject")) {
                    return "Companion";
                }
                return null;
            case -2056817302:
                if (str.equals("java.lang.Integer")) {
                    return "Int";
                }
                break;
            case -2034166429:
                if (str.equals("java.lang.Cloneable")) {
                    return "Cloneable";
                }
                break;
            case -1979556166:
                if (str.equals("java.lang.annotation.Annotation")) {
                    return "Annotation";
                }
                break;
            case -1571515090:
                if (str.equals("java.lang.Comparable")) {
                    return "Comparable";
                }
                break;
            case -1383349348:
                if (str.equals("java.util.Map")) {
                    return "Map";
                }
                break;
            case -1383343454:
                if (str.equals("java.util.Set")) {
                    return "Set";
                }
                break;
            case -1325958191:
                if (str.equals("double")) {
                    return "Double";
                }
                break;
            case -1182275604:
                if (!str.equals("kotlin.jvm.internal.ByteCompanionObject")) {
                }
                break;
            case -1062240117:
                if (str.equals("java.lang.CharSequence")) {
                    return "CharSequence";
                }
                break;
            case -688322466:
                if (str.equals("java.util.Collection")) {
                    return "Collection";
                }
                break;
            case -527879800:
                if (str.equals("java.lang.Float")) {
                    return "Float";
                }
                break;
            case -515992664:
                if (str.equals("java.lang.Short")) {
                    return "Short";
                }
                break;
            case -246476834:
                if (!str.equals("kotlin.jvm.internal.CharCompanionObject")) {
                }
                break;
            case -207262728:
                if (!str.equals("kotlin.jvm.internal.LongCompanionObject")) {
                }
                break;
            case -165139126:
                if (str.equals("java.util.Map$Entry")) {
                    return "Entry";
                }
                break;
            case 104431:
                if (!str.equals("int")) {
                }
                break;
            case 3039496:
                if (str.equals("byte")) {
                    return "Byte";
                }
                break;
            case 3052374:
                if (str.equals("char")) {
                    return "Char";
                }
                break;
            case 3327612:
                if (str.equals("long")) {
                    return "Long";
                }
                break;
            case 64711720:
                if (str.equals("boolean")) {
                    return "Boolean";
                }
                break;
            case 65821278:
                if (str.equals("java.util.List")) {
                    return "List";
                }
                break;
            case 77230534:
                if (!str.equals("kotlin.jvm.internal.ShortCompanionObject")) {
                }
                break;
            case 97526364:
                if (!str.equals("float")) {
                }
                break;
            case 109413500:
                if (str.equals("short")) {
                    return "Short";
                }
                break;
            case 155276373:
                if (str.equals("java.lang.Character")) {
                    return "Char";
                }
                break;
            case 226173651:
                if (!str.equals("kotlin.jvm.internal.EnumCompanionObject")) {
                }
                break;
            case 344809556:
                if (str.equals("java.lang.Boolean")) {
                    return "Boolean";
                }
                break;
            case 398507100:
                if (str.equals("java.lang.Byte")) {
                    return "Byte";
                }
                break;
            case 398585941:
                if (str.equals("java.lang.Enum")) {
                    return "Enum";
                }
                break;
            case 398795216:
                if (str.equals("java.lang.Long")) {
                    return "Long";
                }
                break;
            case 482629606:
                if (!str.equals("kotlin.jvm.internal.FloatCompanionObject")) {
                }
                break;
            case 499831342:
                if (str.equals("java.util.Iterator")) {
                    return "Iterator";
                }
                break;
            case 577341676:
                if (str.equals("java.util.ListIterator")) {
                    return "ListIterator";
                }
                break;
            case 599019395:
                if (!str.equals("kotlin.jvm.internal.StringCompanionObject")) {
                }
                break;
            case 761287205:
                if (!str.equals("java.lang.Double")) {
                }
                break;
            case 1052881309:
                if (str.equals("java.lang.Number")) {
                    return "Number";
                }
                break;
            case 1063877011:
                if (str.equals("java.lang.Object")) {
                    return "Any";
                }
                break;
            case 1195259493:
                if (str.equals("java.lang.String")) {
                    return "String";
                }
                break;
            case 1275614662:
                if (str.equals("java.lang.Iterable")) {
                    return "Iterable";
                }
                break;
            case 1383693018:
                if (!str.equals("kotlin.jvm.internal.BooleanCompanionObject")) {
                }
                break;
            case 1630335596:
                if (str.equals("java.lang.Throwable")) {
                    return "Throwable";
                }
                break;
            case 1877171123:
                if (!str.equals("kotlin.jvm.internal.IntCompanionObject")) {
                }
                break;
            default:
                switch (hashCode) {
                    case -1811142716:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "Function10";
                        }
                        break;
                    case -1811142715:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "Function11";
                        }
                        break;
                    case -1811142714:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "Function12";
                        }
                        break;
                    case -1811142713:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "Function13";
                        }
                        break;
                    case -1811142712:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "Function14";
                        }
                        break;
                    case -1811142711:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "Function15";
                        }
                        break;
                    case -1811142710:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "Function16";
                        }
                        break;
                    case -1811142709:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "Function17";
                        }
                        break;
                    case -1811142708:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "Function18";
                        }
                        break;
                    case -1811142707:
                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                            return "Function19";
                        }
                        break;
                    default:
                        switch (hashCode) {
                            case -1811142685:
                                if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                    return "Function20";
                                }
                                break;
                            case -1811142684:
                                if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                    return "Function21";
                                }
                                break;
                            case -1811142683:
                                if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                    return "Function22";
                                }
                                break;
                            default:
                                switch (hashCode) {
                                    case 80123371:
                                        if (str.equals("i.lq0")) {
                                            return "Function0";
                                        }
                                        break;
                                    case 80123372:
                                        if (str.equals("i.mq0")) {
                                            return "Function1";
                                        }
                                        break;
                                    case 80123373:
                                        if (str.equals("i.oq0")) {
                                            return "Function2";
                                        }
                                        break;
                                    case 80123374:
                                        if (str.equals("i.pq0")) {
                                            return "Function3";
                                        }
                                        break;
                                    case 80123375:
                                        if (str.equals("i.qq0")) {
                                            return "Function4";
                                        }
                                        break;
                                    case 80123376:
                                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                            return "Function5";
                                        }
                                        break;
                                    case 80123377:
                                        if (str.equals("i.rq0")) {
                                            return "Function6";
                                        }
                                        break;
                                    case 80123378:
                                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                            return "Function7";
                                        }
                                        break;
                                    case 80123379:
                                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                            return "Function8";
                                        }
                                        break;
                                    case 80123380:
                                        if (str.equals("kotlin.reflect.jvm.internal.FunctionWithAllInvokes")) {
                                            return "Function9";
                                        }
                                        break;
                                }
                        }
                }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009d A[LOOP:1: B:11:0x0026->B:19:0x009d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0120 A[EDGE_INSN: B:20:0x0120->B:76:0x0120 BREAK  A[LOOP:1: B:11:0x0026->B:19:0x009d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093 A[SYNTHETIC] */
    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m6902(String str) {
        int i2;
        long j;
        long j2;
        long j3;
        int i3;
        long j4;
        String str2 = str;
        while (true) {
            i2 = 0;
            if (!str2.endsWith(".")) {
                break;
            }
            str2 = f30.m5277(1, 0, str2);
        }
        String str3 = null;
        if (!str2.isEmpty()) {
            String[] split = str2.split("\\.", -1);
            int length = split.length;
            if (length <= 4) {
                long[] jArr = new long[length];
                int i4 = 0;
                while (true) {
                    int i5 = 8;
                    int i6 = 2;
                    if (i4 < length) {
                        String str4 = split[i4];
                        long j5 = -1;
                        if (str4.isEmpty()) {
                            i3 = i2;
                        } else {
                            if (str4.length() > 1) {
                                i3 = i2;
                                if (str4.charAt(i2) == '0') {
                                    if (str4.charAt(1) != 'x' && str4.charAt(1) != 'X') {
                                        i6 = 1;
                                    } else if (str4.length() != 2) {
                                        i5 = 16;
                                    }
                                    long j6 = 0;
                                    while (true) {
                                        if (i6 < str4.length()) {
                                            j4 = 0;
                                            j5 = j6;
                                            break;
                                        }
                                        int digit = Character.digit(str4.charAt(i6), i5);
                                        if (digit < 0) {
                                            break;
                                        }
                                        j4 = 0;
                                        j6 = (j6 * i5) + digit;
                                        if (j6 > 4294967295L) {
                                            break;
                                        }
                                        i6++;
                                    }
                                    jArr[i4] = j5;
                                    if (j5 < j4) {
                                        break;
                                    }
                                    i4++;
                                    i2 = i3;
                                }
                            } else {
                                i3 = i2;
                            }
                            i5 = 10;
                            i6 = i3;
                            long j62 = 0;
                            while (true) {
                                if (i6 < str4.length()) {
                                }
                                i6++;
                            }
                            jArr[i4] = j5;
                            if (j5 < j4) {
                            }
                        }
                        j4 = 0;
                        jArr[i4] = j5;
                        if (j5 < j4) {
                        }
                    } else {
                        int i7 = i2;
                        if (length == 1) {
                            j = jArr[i7];
                        } else if (length == 2) {
                            long j7 = jArr[i7];
                            if (j7 <= 255) {
                                j2 = jArr[1];
                                if (j2 <= 16777215) {
                                    j3 = j7 << 24;
                                    j = j2 | j3;
                                }
                            }
                        } else if (length != 3) {
                            for (int i8 = i7; i8 < length; i8++) {
                                if (jArr[i8] > 255) {
                                    break;
                                }
                            }
                            j3 = (jArr[1] << 16) | (jArr[i7] << 24) | (jArr[2] << 8);
                            j2 = jArr[3];
                            j = j2 | j3;
                        } else {
                            long j8 = jArr[i7];
                            if (j8 <= 255) {
                                long j9 = jArr[1];
                                if (j9 <= 255) {
                                    long j10 = jArr[2];
                                    if (j10 <= 65535) {
                                        j = (j9 << 16) | (j8 << 24) | j10;
                                    }
                                }
                            }
                        }
                        str3 = ((j >> 24) & 255) + "." + ((j >> 16) & 255) + "." + ((j >> 8) & 255) + "." + (j & 255);
                    }
                }
            }
            if (str3 == null) {
                return str2;
            }
        }
        return str3;
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static final Object[] m6903(Collection collection, Object[] objArr) {
        Object[] objArr2;
        int size = collection.size();
        int i2 = 0;
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                if (size <= objArr.length) {
                    objArr2 = objArr;
                } else {
                    Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), size);
                    newInstance.getClass();
                    objArr2 = (Object[]) newInstance;
                }
                while (true) {
                    int i3 = i2 + 1;
                    objArr2[i2] = it.next();
                    if (i3 >= objArr2.length) {
                        if (!it.hasNext()) {
                            return objArr2;
                        }
                        int i4 = ((i3 * 3) + 1) >>> 1;
                        if (i4 <= i3) {
                            i4 = 2147483645;
                            if (i3 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr2 = Arrays.copyOf(objArr2, i4);
                    } else if (!it.hasNext()) {
                        if (objArr2 != objArr) {
                            return Arrays.copyOf(objArr2, i3);
                        }
                        objArr[i3] = null;
                    }
                    i2 = i3;
                }
            } else if (objArr.length > 0) {
                objArr[0] = null;
            }
        } else if (objArr.length > 0) {
            objArr[0] = null;
        }
        return objArr;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, i.dn2] */
    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static final i21 m6904(InputStream inputStream) {
        inputStream.getClass();
        return new i21(inputStream, new Object());
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static final Object[] m6905(Collection collection) {
        int size = collection.size();
        if (size != 0) {
            Iterator it = collection.iterator();
            if (it.hasNext()) {
                Object[] objArr = new Object[size];
                int i2 = 0;
                while (true) {
                    int i3 = i2 + 1;
                    objArr[i2] = it.next();
                    if (i3 >= objArr.length) {
                        if (!it.hasNext()) {
                            return objArr;
                        }
                        int i4 = ((i3 * 3) + 1) >>> 1;
                        if (i4 <= i3) {
                            i4 = 2147483645;
                            if (i3 >= 2147483645) {
                                throw new OutOfMemoryError();
                            }
                        }
                        objArr = Arrays.copyOf(objArr, i4);
                    } else if (!it.hasNext()) {
                        return Arrays.copyOf(objArr, i3);
                    }
                    i2 = i3;
                }
            }
        }
        return f9149;
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static final Object m6906(a72 a72Var, boolean z, boolean z2, mq0 mq0Var) {
        a72Var.getClass();
        a72Var.m3369();
        if (!a72Var.m3366() || a72Var.m3361() || a72Var.f2591.get() == null) {
            return m6910(new fz(null, mq0Var, a72Var, z, z2));
        }
        jk.m6318("Cannot access database on a different coroutine context inherited from a suspending transaction.");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0037 A[RETURN, SYNTHETIC] */
    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m6907(String str, String str2, String str3) {
        if (!"*".equals(str)) {
            if ("self".equals(str)) {
                if (str3 == null || !str3.equals(str2)) {
                    return false;
                }
            } else {
                if (y11.m9967(str, null) != null) {
                    return str.equals(str2);
                }
                if (str2.equals(str) || str2.endsWith(".".concat(str))) {
                }
            }
        }
        return true;
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static String m6908(String str) {
        String m6889 = m6889(str);
        if (m6889 == null || "*".equals(m6889) || "self".equals(m6889) || y11.m9967(m6889, null) != null) {
            return m6889;
        }
        try {
            if (new x21(m6889).m9873() != 0) {
                return m6889;
            }
        } catch (IllegalArgumentException unused) {
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x013c, code lost:
    
        r0 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x013d, code lost:
    
        if (r1 == null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x013f, code lost:
    
        r13.put(r1, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0142, code lost:
    
        return r0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013c A[EDGE_INSN: B:24:0x013c->B:25:0x013c BREAK  A[LOOP:0: B:2:0x0002->B:30:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[LOOP:0: B:2:0x0002->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r0v15, types: [java.lang.reflect.Type, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v12 */
    /* JADX WARN: Type inference failed for: r12v13 */
    /* JADX WARN: Type inference failed for: r12v15, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.HashMap] */
    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Type m6909(Type type, Class cls, Type type2, HashMap hashMap) {
        Type m6909;
        Type type3;
        ?? r0;
        TypeVariable typeVariable = null;
        while (true) {
            int i2 = 0;
            if (type2 instanceof TypeVariable) {
                TypeVariable typeVariable2 = type2;
                Type type4 = (Type) hashMap.get(typeVariable2);
                Class cls2 = Void.TYPE;
                if (type4 != null) {
                    return type4 == cls2 ? type2 : type4;
                }
                hashMap.put(typeVariable2, cls2);
                if (typeVariable == null) {
                    typeVariable = typeVariable2;
                }
                GenericDeclaration genericDeclaration = typeVariable2.getGenericDeclaration();
                Class cls3 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
                if (cls3 != null) {
                    Type m6891 = m6891(type, cls, cls3);
                    if (m6891 instanceof ParameterizedType) {
                        TypeVariable[] typeParameters = cls3.getTypeParameters();
                        int length = typeParameters.length;
                        while (i2 < length) {
                            if (typeVariable2.equals(typeParameters[i2])) {
                                type2 = ((ParameterizedType) m6891).getActualTypeArguments()[i2];
                                if (type2 != typeVariable2) {
                                    break;
                                }
                            } else {
                                i2++;
                            }
                        }
                        jw0.m6360();
                        return null;
                    }
                }
                type2 = typeVariable2;
                if (type2 != typeVariable2) {
                }
            } else {
                if (type2 instanceof Class) {
                    r0 = (Class) type2;
                    if (r0.isArray()) {
                        Class<?> componentType = r0.getComponentType();
                        Type m69092 = m6909(type, cls, componentType, hashMap);
                        if (!Objects.equals(componentType, m69092)) {
                            type3 = new ms0(m69092);
                            r0 = type3;
                        }
                    }
                }
                if (type2 instanceof GenericArrayType) {
                    type2 = (GenericArrayType) type2;
                    Type genericComponentType = type2.getGenericComponentType();
                    Type m69093 = m6909(type, cls, genericComponentType, hashMap);
                    if (!Objects.equals(genericComponentType, m69093)) {
                        type3 = new ms0(m69093);
                        r0 = type3;
                    }
                } else if (type2 instanceof ParameterizedType) {
                    type2 = (ParameterizedType) type2;
                    Type ownerType = type2.getOwnerType();
                    Type m69094 = m6909(type, cls, ownerType, hashMap);
                    boolean equals = Objects.equals(m69094, ownerType);
                    Type[] actualTypeArguments = type2.getActualTypeArguments();
                    int length2 = actualTypeArguments.length;
                    Type[] typeArr = actualTypeArguments;
                    boolean z = false;
                    while (i2 < length2) {
                        Type m69095 = m6909(type, cls, typeArr[i2], hashMap);
                        if (!Objects.equals(m69095, typeArr[i2])) {
                            if (!z) {
                                typeArr = (Type[]) typeArr.clone();
                                z = true;
                            }
                            typeArr[i2] = m69095;
                        }
                        i2++;
                    }
                    if (!equals || z) {
                        type3 = new ns0(m69094, (Class) type2.getRawType(), typeArr);
                        r0 = type3;
                    }
                } else if (type2 instanceof WildcardType) {
                    type2 = (WildcardType) type2;
                    Type[] lowerBounds = type2.getLowerBounds();
                    Type[] upperBounds = type2.getUpperBounds();
                    if (lowerBounds.length == 1) {
                        Type m69096 = m6909(type, cls, lowerBounds[0], hashMap);
                        if (m69096 != lowerBounds[0]) {
                            type3 = new os0(new Type[]{Object.class}, m69096 instanceof WildcardType ? ((WildcardType) m69096).getLowerBounds() : new Type[]{m69096});
                            r0 = type3;
                        }
                    } else if (upperBounds.length == 1 && (m6909 = m6909(type, cls, upperBounds[0], hashMap)) != upperBounds[0]) {
                        type3 = new os0(m6909 instanceof WildcardType ? ((WildcardType) m6909).getUpperBounds() : new Type[]{m6909}, f9151);
                        r0 = type3;
                    }
                }
            }
        }
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static final Object m6910(oq0 oq0Var) {
        Thread.interrupted();
        return qe3.m8523(vf0.f15229, new wz(oq0Var, null, 2));
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x006e, code lost:
    
        if (r10 != r2) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m6911(a72 a72Var, boolean z, lx lxVar, cx cxVar) {
        hz hzVar;
        int i2;
        Object obj;
        a72 a72Var2;
        Object m8536;
        if (cxVar instanceof hz) {
            hz hzVar2 = (hz) cxVar;
            int i3 = hzVar2.f6930;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                hzVar2.f6930 = i3 - Integer.MIN_VALUE;
                hzVar = hzVar2;
                Object obj2 = hzVar.f6933;
                i2 = hzVar.f6930;
                obj = ux.f14912;
                if (i2 == 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            z = hzVar.f6934;
                            lxVar = hzVar.f6932;
                            a72 a72Var3 = hzVar.f6931;
                            qk0.m8597(obj2);
                            a72Var2 = a72Var3;
                        } else if (i2 != 3) {
                            jk.m6318("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                    }
                    qk0.m8597(obj2);
                    return obj2;
                }
                qk0.m8597(obj2);
                if (a72Var.m3366() && a72Var.m3359() && a72Var.m3361()) {
                    oq0 izVar = new iz(null, lxVar, a72Var, z);
                    hzVar.f6930 = 1;
                    Object m3358 = a72Var.m3358(z, izVar, hzVar);
                    if (m3358 != obj) {
                        return m3358;
                    }
                } else {
                    hzVar.f6931 = a72Var;
                    hzVar.f6932 = lxVar;
                    hzVar.f6934 = z;
                    hzVar.f6930 = 2;
                    obj2 = m6893(a72Var, hzVar);
                    a72Var2 = a72Var;
                }
                return obj;
                gz gzVar = new gz(null, lxVar, a72Var2, z);
                hzVar.f6931 = null;
                hzVar.f6932 = null;
                hzVar.f6930 = 3;
                m8536 = qe3.m8536((kx) obj2, gzVar, hzVar);
                if (m8536 != obj) {
                    return m8536;
                }
                return obj;
            }
        }
        hzVar = new cx(cxVar);
        Object obj22 = hzVar.f6933;
        i2 = hzVar.f6930;
        obj = ux.f14912;
        if (i2 == 0) {
        }
        gz gzVar2 = new gz(null, lxVar, a72Var2, z);
        hzVar.f6931 = null;
        hzVar.f6932 = null;
        hzVar.f6930 = 3;
        m8536 = qe3.m8536((kx) obj22, gzVar2, hzVar);
        if (m8536 != obj) {
        }
        return obj;
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static BackupScheduleConfig m6912(Context context) {
        String str = d43.m4567(context).f11169;
        if (!TextUtils.isEmpty(str)) {
            try {
                return (BackupScheduleConfig) d43.f4186.m10087(BackupScheduleConfig.class, str);
            } catch (Exception unused) {
            }
        }
        return new BackupScheduleConfig();
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static String m6913(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e) {
            String str = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
            Logger logger = Logger.getLogger("i.lt2");
            Level level = Level.WARNING;
            "Exception during lenientFormat for ".concat(str);
            logger.getClass();
            StringBuilder m9758 = vs1.m9758("<", str, " threw ");
            m9758.append(e.getClass().getName());
            m9758.append(">");
            return m9758.toString();
        }
    }

    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public static void m6914(byte[] bArr, int i2, i31 i31Var, long j, long j2, int i3, byte[] bArr2) {
        int i4 = i31Var.f7003;
        bArr[i2] = (byte) ((i4 >> 8) & 255);
        bArr[i2 + 1] = (byte) (i4 & 255);
        int i5 = i31Var.f7010;
        bArr[i2 + 2] = (byte) ((i5 >> 8) & 255);
        bArr[i2 + 3] = (byte) (i5 & 255);
        m6915(j, i2 + 4, bArr);
        m6915(j2, i2 + 8, bArr);
        bArr[i2 + 12] = 80;
        bArr[i2 + 13] = (byte) (i3 & 255);
        bArr[i2 + 14] = -1;
        bArr[i2 + 15] = -1;
        bArr[i2 + 16] = 0;
        bArr[i2 + 17] = 0;
        bArr[i2 + 18] = 0;
        bArr[i2 + 19] = 0;
        int length = bArr2.length;
        if (length > 0) {
            System.arraycopy(bArr2, 0, bArr, i2 + 20, length);
        }
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static void m6915(long j, int i2, byte[] bArr) {
        long j2 = 4294967295L & j;
        bArr[i2] = (byte) ((j2 >> 24) & 255);
        bArr[i2 + 1] = (byte) ((j2 >> 16) & 255);
        bArr[i2 + 2] = (byte) ((j2 >> 8) & 255);
        bArr[i2 + 3] = (byte) (j & 255);
    }

    @Override // i.f83
    public void onAnimationCancel(View view) {
    }

    @Override // i.f83
    public void onAnimationStart(View view) {
    }
}
