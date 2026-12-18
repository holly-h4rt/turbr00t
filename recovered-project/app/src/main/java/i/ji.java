package i;

import android.R;
import android.app.AppOpsManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Matrix;
import android.os.Binder;
import android.os.Bundle;
import android.os.Process;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatEditText;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.TreeSet;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ji implements qf2 {

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static boolean f7819 = true;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static long f7820;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final ne0 f7832;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final ne0 f7833;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static Method f7837;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static Method f7838;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static Method f7839;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final int[] f7835 = {R.attr.name, R.attr.tint, R.attr.height, R.attr.width, R.attr.alpha, R.attr.autoMirrored, R.attr.tintMode, R.attr.viewportWidth, R.attr.viewportHeight};

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final int[] f7834 = {R.attr.name, R.attr.pivotX, R.attr.pivotY, R.attr.scaleX, R.attr.scaleY, R.attr.rotation, R.attr.translateX, R.attr.translateY};

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final int[] f7836 = {R.attr.name, R.attr.fillColor, R.attr.pathData, R.attr.strokeColor, R.attr.strokeWidth, R.attr.trimPathStart, R.attr.trimPathEnd, R.attr.trimPathOffset, R.attr.strokeLineCap, R.attr.strokeLineJoin, R.attr.strokeMiterLimit, R.attr.strokeAlpha, R.attr.fillAlpha, R.attr.fillType};

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final int[] f7829 = {R.attr.name, R.attr.pathData, R.attr.fillType};

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final int[] f7827 = {R.attr.drawable};

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final int[] f7828 = {R.attr.name, R.attr.animation};

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final Object f7830 = new Object();

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final byte[] f7831 = {48, 49, 53, 0};

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final byte[] f7823 = {48, 49, 48, 0};

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static final byte[] f7824 = {48, 48, 57, 0};

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static final byte[] f7821 = {48, 48, 53, 0};

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final byte[] f7822 = {48, 48, 49, 0};

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final byte[] f7826 = {48, 48, 49, 0};

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final byte[] f7825 = {48, 48, 50, 0};

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final fc2 f7818 = new fc2(17);

    static {
        int i2 = 6;
        f7832 = new ne0("UNDEFINED", i2);
        f7833 = new ne0("REUSABLE_CLAIMED", i2);
    }

    public static int O(b22 b22Var) {
        try {
            zk zkVar = b22Var.f2955;
            b22Var.mo3612(1L);
            long j = 0;
            while (true) {
                long j2 = j + 1;
                if (!b22Var.m3610(j2)) {
                    break;
                }
                byte m10394 = zkVar.m10394(j);
                if (m10394 < 48 || m10394 > 57) {
                    if (j != 0) {
                        break;
                    }
                    if (m10394 != 45) {
                        y21.m9977(16);
                        String num = Integer.toString(m10394, 16);
                        num.getClass();
                        throw new NumberFormatException("Expected a digit or '-' but was 0x".concat(num));
                    }
                }
                j = j2;
            }
            long m10400 = zkVar.m10400();
            String mo3609 = b22Var.mo3609(Long.MAX_VALUE);
            if (m10400 >= 0 && m10400 <= 2147483647L && mo3609.length() <= 0) {
                return (int) m10400;
            }
            throw new IOException("expected an int but was \"" + m10400 + mo3609 + '\"');
        } catch (NumberFormatException e) {
            vk0.m9708(e.getMessage());
            return 0;
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static yq1 m6266(float f, float f2, View view) {
        l71 l71Var = new l71(0.0f, 1.0f);
        l71 l71Var2 = new l71(0.275f, f);
        l71 l71Var3 = new l71(0.69f, f2);
        l71 l71Var4 = new l71(1.0f, 1.0f);
        jz1 m6383 = jz1.m6383("scaleX", l71Var, l71Var2, l71Var3, l71Var4);
        jz1 m63832 = jz1.m6383("scaleY", l71Var, l71Var2, l71Var3, l71Var4);
        Object obj = view;
        if (b7.f3011) {
            obj = b7.m3677(view);
        }
        yq1 m10174 = yq1.m10174(obj, m6383, m63832);
        m10174.m10176(544L);
        return m10174;
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static final Bundle m6267(Bundle bundle, String str) {
        Bundle bundle2 = bundle.getBundle(str);
        if (bundle2 != null) {
            return bundle2;
        }
        jk.m6316(f30.m5288("No valid saved state was found for the key '", str, "'. It may be missing, null, or not of the expected type. This can occur if the value was saved with a different type or if the saved state was modified unexpectedly."));
        return null;
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final List m6268(b30 b30Var, String str) {
        b30Var.getClass();
        str.getClass();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        List m3660 = b30Var.m3660(str);
        m3660.getClass();
        ArrayList arrayList = new ArrayList(m3660);
        while (!arrayList.isEmpty()) {
            String str2 = (String) lr.m6839(arrayList);
            linkedHashSet.add(str2);
            arrayList.addAll(b30Var.m3660(str2));
        }
        return lr.m6836(linkedHashSet);
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final float m6269(yi0 yi0Var, yi0 yi0Var2) {
        yi0Var.getClass();
        List list = yi0Var.f16769;
        yi0Var2.getClass();
        List list2 = yi0Var2.f16769;
        if ((yi0Var instanceof wi0) && (yi0Var2 instanceof wi0) && ((wi0) yi0Var).f15788 != ((wi0) yi0Var2).f15788) {
            return Float.MAX_VALUE;
        }
        float m8286 = (((py) lr.m6846(list)).m8286() + ((py) lr.m6823(list)).f11894[0]) / 2.0f;
        float m8285 = (((py) lr.m6846(list)).m8285() + ((py) lr.m6823(list)).f11894[1]) / 2.0f;
        float m82862 = (((py) lr.m6846(list2)).m8286() + ((py) lr.m6823(list2)).f11894[0]) / 2.0f;
        float f = m8286 - m82862;
        float m82852 = m8285 - ((((py) lr.m6846(list2)).m8285() + ((py) lr.m6823(list2)).f11894[1]) / 2.0f);
        return (m82852 * m82852) + (f * f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000f, code lost:
    
        if (r0 != r3) goto L10;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [i.wa3, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v3 */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.lang.Object, i.wa3] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static wa3 m6270(dw dwVar, int i2, ArrayList arrayList, wa3 wa3Var) {
        dv dvVar;
        int i3;
        wa3 wa3Var2;
        int i4 = i2 == 0 ? dwVar.f4687 : dwVar.f4688;
        if (i4 != -1) {
            if (wa3Var != 0) {
                int i5 = wa3Var.f15684;
                wa3Var2 = wa3Var;
            }
            int i6 = 0;
            while (true) {
                if (i6 >= arrayList.size()) {
                    break;
                }
                wa3 wa3Var3 = (wa3) arrayList.get(i6);
                if (wa3Var3.f15684 == i4) {
                    if (wa3Var != 0) {
                        wa3Var.m9789(i2, wa3Var3);
                        arrayList.remove((Object) wa3Var);
                    }
                    wa3Var = wa3Var3;
                } else {
                    i6++;
                }
            }
        }
        wa3 wa3Var4 = wa3Var;
        if (wa3Var == 0) {
            if (dwVar instanceof kt0) {
                kt0 kt0Var = (kt0) dwVar;
                int i7 = 0;
                while (true) {
                    if (i7 >= kt0Var.f8571) {
                        i3 = -1;
                        break;
                    }
                    dw dwVar2 = kt0Var.f8570[i7];
                    if ((i2 == 0 && (i3 = dwVar2.f4687) != -1) || (i2 == 1 && (i3 = dwVar2.f4688) != -1)) {
                        break;
                    }
                    i7++;
                }
                if (i3 != -1) {
                    int i8 = 0;
                    while (true) {
                        if (i8 >= arrayList.size()) {
                            break;
                        }
                        wa3 wa3Var5 = (wa3) arrayList.get(i8);
                        if (wa3Var5.f15684 == i3) {
                            wa3Var = wa3Var5;
                            break;
                        }
                        i8++;
                    }
                }
            }
            if (wa3Var == 0) {
                wa3Var = new Object();
                wa3Var.f15685 = new ArrayList();
                wa3Var.f15683 = null;
                wa3Var.f15682 = -1;
                int i9 = wa3.f15681;
                wa3.f15681 = i9 + 1;
                wa3Var.f15684 = i9;
                wa3Var.f15686 = i2;
            }
            arrayList.add(wa3Var);
            wa3Var4 = wa3Var;
        }
        ArrayList arrayList2 = wa3Var4.f15685;
        wa3Var2 = wa3Var4;
        if (!arrayList2.contains(dwVar)) {
            arrayList2.add(dwVar);
            if (dwVar instanceof ps0) {
                ps0 ps0Var = (ps0) dwVar;
                ps0Var.f11807.m4935(ps0Var.f11808 == 0 ? 1 : 0, wa3Var4, arrayList);
            }
            int i10 = wa3Var4.f15684;
            if (i2 == 0) {
                dwVar.f4687 = i10;
                dwVar.f4651.m4935(i2, wa3Var4, arrayList);
                dvVar = dwVar.f4650;
            } else {
                dwVar.f4688 = i10;
                dwVar.f4652.m4935(i2, wa3Var4, arrayList);
                dwVar.f4684.m4935(i2, wa3Var4, arrayList);
                dvVar = dwVar.f4685;
            }
            dvVar.m4935(i2, wa3Var4, arrayList);
            dwVar.f4678.m4935(i2, wa3Var4, arrayList);
            wa3Var2 = wa3Var4;
        }
        return wa3Var2;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static int m6271(int i2, int i3) {
        switch (i2) {
            case 0:
            case 2:
            case 4:
            case 6:
            case 7:
            case 9:
            case 11:
                return 31;
            case 1:
                return ((i3 % 4 != 0 || i3 % 100 == 0) && i3 % 400 != 0) ? 28 : 29;
            case 3:
            case 5:
            case 8:
            case 10:
                return 30;
            default:
                jk.m6316("Invalid Month");
                return 0;
        }
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static void m6272(ImageView imageView, Matrix matrix) {
        e11.m5058(imageView, matrix);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static Object m6273(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(ji.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final py m6274(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        return new py(new float[]{f, f2, f3, f4, f5, f6, f7, f8});
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static t63 m6275(Class cls) {
        try {
            Constructor declaredConstructor = cls.getDeclaredConstructor(null);
            if (Modifier.isPublic(declaredConstructor.getModifiers())) {
                Object newInstance = declaredConstructor.newInstance(null);
                newInstance.getClass();
                return (t63) newInstance;
            }
            throw new RuntimeException("Cannot create an instance of " + cls);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException e) {
            jk.m6319("Cannot create an instance of ", cls, e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final ArrayList m6276(da1 da1Var, da1 da1Var2) {
        q21 q21Var = (q21) new p21(0, da1Var2.size() - 1, 1).iterator();
        if (q21Var.f11955) {
            int nextInt = q21Var.nextInt();
            if (q21Var.f11955) {
                float m6269 = m6269(((vy1) da1Var.get(0)).f15487, ((vy1) da1Var2.get(nextInt)).f15487);
                do {
                    int nextInt2 = q21Var.nextInt();
                    float m62692 = m6269(((vy1) da1Var.get(0)).f15487, ((vy1) da1Var2.get(nextInt2)).f15487);
                    if (Float.compare(m6269, m62692) > 0) {
                        nextInt = nextInt2;
                        m6269 = m62692;
                    }
                } while (q21Var.f11955);
            }
            int mo3951 = da1Var.mo3951();
            int mo39512 = da1Var2.mo3951();
            ArrayList m7315 = mr.m7315(da1Var2.get(nextInt));
            int i2 = nextInt;
            for (int i3 = 1; i3 < mo3951; i3++) {
                int i4 = nextInt - (mo3951 - i3);
                if (i4 <= i2) {
                    i4 += mo39512;
                }
                q21 q21Var2 = (q21) new p21(i2 + 1, i4, 1).iterator();
                if (q21Var2.f11955) {
                    int nextInt3 = q21Var2.nextInt();
                    if (q21Var2.f11955) {
                        float m62693 = m6269(((vy1) da1Var.get(i3)).f15487, ((vy1) da1Var2.get(nextInt3 % mo39512)).f15487);
                        do {
                            int nextInt4 = q21Var2.nextInt();
                            float m62694 = m6269(((vy1) da1Var.get(i3)).f15487, ((vy1) da1Var2.get(nextInt4 % mo39512)).f15487);
                            if (Float.compare(m62693, m62694) > 0) {
                                nextInt3 = nextInt4;
                                m62693 = m62694;
                            }
                        } while (q21Var2.f11955);
                    }
                    i2 = nextInt3;
                    m7315.add(da1Var2.get(i2 % mo39512));
                }
            }
            return m7315;
        }
        jw0.m6360();
        return null;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m6277(Context context, String str) {
        int noteProxyOpNoThrow;
        int myPid = Process.myPid();
        int myUid = Process.myUid();
        String packageName = context.getPackageName();
        if (context.checkPermission(str, myPid, myUid) == -1) {
            return -1;
        }
        String permissionToOp = AppOpsManager.permissionToOp(str);
        if (permissionToOp != null) {
            if (packageName == null) {
                String[] packagesForUid = context.getPackageManager().getPackagesForUid(myUid);
                if (packagesForUid == null || packagesForUid.length <= 0) {
                    return -1;
                }
                packageName = packagesForUid[0];
            }
            int myUid2 = Process.myUid();
            String packageName2 = context.getPackageName();
            if (myUid2 == myUid && Objects.equals(packageName2, packageName)) {
                AppOpsManager appOpsManager = (AppOpsManager) context.getSystemService(AppOpsManager.class);
                noteProxyOpNoThrow = appOpsManager == null ? 1 : appOpsManager.checkOpNoThrow(permissionToOp, Binder.getCallingUid(), packageName);
                if (noteProxyOpNoThrow == 0) {
                    noteProxyOpNoThrow = appOpsManager != null ? appOpsManager.checkOpNoThrow(permissionToOp, myUid, n7.m7479(context)) : 1;
                }
            } else {
                noteProxyOpNoThrow = ((AppOpsManager) context.getSystemService(AppOpsManager.class)).noteProxyOpNoThrow(permissionToOp, packageName);
            }
            if (noteProxyOpNoThrow != 0) {
                return -2;
            }
        }
        return 0;
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static byte[] m6278(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } finally {
            }
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.xs, i.i51] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static xs m6279() {
        ?? i51Var = new i51(true);
        i51Var.m6001(null);
        return i51Var;
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static String m6280(String str) {
        return str.length() > 127 ? str.substring(0, 127) : str;
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static int m6281(int i2, int i3, String str) {
        return (int) m6288(i2, 1L, (i3 & 8) != 0 ? Integer.MAX_VALUE : 2097150, str);
    }

    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static String m6282(String str) {
        int length = str.length();
        int i2 = 0;
        while (i2 < length) {
            char charAt = str.charAt(i2);
            if (charAt >= 'A' && charAt <= 'Z') {
                char[] charArray = str.toCharArray();
                while (i2 < length) {
                    char c = charArray[i2];
                    if (c >= 'A' && c <= 'Z') {
                        charArray[i2] = (char) (c ^ ' ');
                    }
                    i2++;
                }
                return String.valueOf(charArray);
            }
            i2++;
        }
        return str;
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final boolean m6283(nx nxVar, kx kxVar) {
        try {
            return nxVar.mo7588(kxVar);
        } catch (Throwable th) {
            throw new o70(th, nxVar, kxVar);
        }
    }

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static void m6284(EditText editText, int i2) {
        Context context = editText.getContext();
        ColorStateList colorStateList = new ColorStateList(new int[][]{new int[]{-16842910}, new int[]{-16842919, -16842908}, new int[0]}, new int[]{qk0.m8594(context, com.turbr00t.idm.R.attr.colorControlNormal, 0), qk0.m8594(context, com.turbr00t.idm.R.attr.colorControlNormal, 0), i2});
        if (editText instanceof AppCompatEditText) {
            ((AppCompatEditText) editText).setSupportBackgroundTintList(colorStateList);
        } else {
            editText.setBackgroundTintList(colorStateList);
        }
        d43.m4226(editText, i2);
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final void m6285(bx bxVar, Object obj) {
        if (!(bxVar instanceof p70)) {
            bxVar.resumeWith(obj);
            return;
        }
        p70 p70Var = (p70) bxVar;
        nx nxVar = p70Var.f11555;
        cx cxVar = p70Var.f11552;
        Throwable m3675 = b62.m3675(obj);
        Object atVar = m3675 == null ? obj : new at(false, m3675);
        if (m6283(nxVar, cxVar.getContext())) {
            p70Var.f11553 = atVar;
            p70Var.f12778 = 1;
            m6286(nxVar, cxVar.getContext(), p70Var);
            return;
        }
        ah0 m8840 = rm2.m8840();
        if (m8840.f2723 >= 4294967296L) {
            p70Var.f11553 = atVar;
            p70Var.f12778 = 1;
            m8840.m3480(p70Var);
            return;
        }
        m8840.m3476(true);
        try {
            a51 a51Var = (a51) cxVar.getContext().mo5993(p12.f11460);
            if (a51Var == null || a51Var.isActive()) {
                Object obj2 = p70Var.f11554;
                kx context = cxVar.getContext();
                Object m8543 = qe3.m8543(context, obj2);
                tw2 m6897 = m8543 != qe3.f12270 ? lt2.m6897(cxVar, context, m8543) : null;
                try {
                    cxVar.resumeWith(obj);
                } finally {
                    if (m6897 == null || m6897.m9404()) {
                        qe3.m8522(context, m8543);
                    }
                }
            } else {
                p70Var.resumeWith(qk0.m8561(a51Var.mo3329()));
            }
            do {
            } while (m8840.m3478());
        } finally {
            try {
            } finally {
            }
        }
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final void m6286(nx nxVar, kx kxVar, Runnable runnable) {
        try {
            nxVar.mo4124(kxVar, runnable);
        } catch (Throwable th) {
            throw new o70(th, nxVar, kxVar);
        }
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static final v52 m6287(v52 v52Var) {
        v52Var.getClass();
        u52 m9611 = v52Var.m9611();
        y52 y52Var = v52Var.f15009;
        m9611.f14457 = new fx2(y52Var.mo5455(), y52Var.mo5456());
        return m9611.m9449();
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static final long m6288(long j, long j2, long j3, String str) {
        String str2;
        boolean z;
        int i2 = kl2.f8456;
        Long l = null;
        try {
            str2 = System.getProperty(str);
        } catch (SecurityException unused) {
            str2 = null;
        }
        if (str2 == null) {
            return j;
        }
        int i3 = 10;
        y21.m9977(10);
        int length = str2.length();
        if (length != 0) {
            int i4 = 0;
            char charAt = str2.charAt(0);
            long j4 = -9223372036854775807L;
            if (y21.m10004(charAt, 48) < 0) {
                z = true;
                if (length != 1) {
                    if (charAt == '+') {
                        z = false;
                        i4 = 1;
                    } else if (charAt == '-') {
                        j4 = Long.MIN_VALUE;
                        i4 = 1;
                    }
                }
            } else {
                z = false;
            }
            long j5 = 0;
            long j6 = -256204778801521550L;
            while (true) {
                if (i4 < length) {
                    int digit = Character.digit((int) str2.charAt(i4), i3);
                    if (digit >= 0) {
                        if (j5 < j6) {
                            if (j6 != -256204778801521550L) {
                                break;
                            }
                            j6 = j4 / 10;
                            if (j5 < j6) {
                                break;
                            }
                        }
                        long j7 = j5 * 10;
                        int i5 = length;
                        long j8 = digit;
                        if (j7 < j4 + j8) {
                            break;
                        }
                        j5 = j7 - j8;
                        i4++;
                        length = i5;
                        i3 = 10;
                    } else {
                        break;
                    }
                } else {
                    l = z ? Long.valueOf(j5) : Long.valueOf(-j5);
                }
            }
        }
        if (l == null) {
            throw new IllegalStateException(("System property '" + str + "' has unrecognized value '" + str2 + '\'').toString());
        }
        long longValue = l.longValue();
        if (j2 <= longValue && longValue <= j3) {
            return longValue;
        }
        throw new IllegalStateException(("System property '" + str + "' should be in range " + j2 + ".." + j3 + ", but is '" + longValue + '\'').toString());
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static boolean m6289(MotionEvent motionEvent, int i2) {
        return (motionEvent.getSource() & i2) == i2;
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static boolean m6290() {
        return gs2.m5699();
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        if (r0.finished() == false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0060, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0068, code lost:
    
        throw new java.lang.IllegalStateException("Inflater did not finish");
     */
    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m6291(FileInputStream fileInputStream, int i2, int i3) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i3];
            byte[] bArr2 = new byte[2048];
            int i4 = 0;
            int i5 = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i4 < i2) {
                int read = fileInputStream.read(bArr2);
                if (read < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i2 + " bytes");
                }
                inflater.setInput(bArr2, 0, read);
                try {
                    i5 += inflater.inflate(bArr, i5, i3 - i5);
                    i4 += read;
                } catch (DataFormatException e) {
                    throw new IllegalStateException(e.getMessage());
                }
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i2 + " actual=" + i4);
        } finally {
            inflater.end();
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static long m6292(InputStream inputStream, int i2) {
        byte[] m6294 = m6294(inputStream, i2);
        long j = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            j += (m6294[i3] & 255) << (i3 << 3);
        }
        return j;
    }

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public static String m6293(tw0 tw0Var) {
        tw0Var.getClass();
        xl xlVar = xl.f16322;
        return p12.m8025(tw0Var.f14281).mo9139("MD5").mo9132();
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static byte[] m6294(InputStream inputStream, int i2) {
        byte[] bArr = new byte[i2];
        int i3 = 0;
        while (i3 < i2) {
            int read = inputStream.read(bArr, i3, i2 - i3);
            if (read < 0) {
                jk.m6318(f30.m5276(i2, "Not enough bytes to read: "));
                return null;
            }
            i3 += read;
        }
        return bArr;
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static void m6295(Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            jw0.m6359(cause);
        }
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static int m6296(int i2) {
        int i3 = 1;
        if (i2 == 1) {
            return 0;
        }
        int i4 = 2;
        if (i2 != 2) {
            i3 = 4;
            if (i2 != 4) {
                i4 = 8;
                if (i2 == 8) {
                    return 3;
                }
                if (i2 != 16) {
                    if (i2 == 32) {
                        return 5;
                    }
                    if (i2 == 64) {
                        return 6;
                    }
                    if (i2 == 128) {
                        return 7;
                    }
                    if (i2 != 256) {
                        if (i2 == 512) {
                            return 9;
                        }
                        jk.m6316(f30.m5276(i2, "type needs to be >= FIRST and <= LAST, type="));
                        return 0;
                    }
                }
            }
            return i4;
        }
        return i3;
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static void m6297(ByteArrayOutputStream byteArrayOutputStream, long j, int i2) {
        byte[] bArr = new byte[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            bArr[i3] = (byte) ((j >> (i3 << 3)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static Set m6298(it0 it0Var) {
        int size = it0Var.size();
        TreeSet treeSet = null;
        for (int i2 = 0; i2 < size; i2++) {
            if ("Vary".equalsIgnoreCase(it0Var.m6155(i2))) {
                String m6152 = it0Var.m6152(i2);
                if (treeSet == null) {
                    Comparator comparator = String.CASE_INSENSITIVE_ORDER;
                    comparator.getClass();
                    treeSet = new TreeSet(comparator);
                }
                Iterator it = cj2.m3999(m6152, new char[]{','}).iterator();
                while (it.hasNext()) {
                    treeSet.add(cj2.m3992((String) it.next()).toString());
                }
            }
        }
        return treeSet == null ? ag0.f2710 : treeSet;
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static final Object m6299(kx kxVar, Object obj, Object obj2, oq0 oq0Var, bx bxVar) {
        Object invoke;
        Object m8543 = qe3.m8543(kxVar, obj2);
        try {
            fh2 fh2Var = new fh2(bxVar, kxVar);
            if (oq0Var == null) {
                invoke = y21.m10023(oq0Var, obj, fh2Var);
            } else {
                uv2.m9564(2, oq0Var);
                invoke = oq0Var.invoke(obj, fh2Var);
            }
            qe3.m8522(kxVar, m8543);
            if (invoke == ux.f14912) {
                bxVar.getClass();
            }
            return invoke;
        } catch (Throwable th) {
            qe3.m8522(kxVar, m8543);
            throw th;
        }
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static void m6300(int i2, ByteArrayOutputStream byteArrayOutputStream) {
        m6297(byteArrayOutputStream, i2, 2);
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static boolean m6301(cw cwVar, cw cwVar2, cw cwVar3, cw cwVar4) {
        cw cwVar5 = cw.f3900;
        cw cwVar6 = cw.f3899;
        cw cwVar7 = cw.f3898;
        return (cwVar3 == cwVar7 || cwVar3 == cwVar6 || (cwVar3 == cwVar5 && cwVar != cwVar6)) || (cwVar4 == cwVar7 || cwVar4 == cwVar6 || (cwVar4 == cwVar5 && cwVar2 != cwVar6));
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static void m6302(View view, CharSequence charSequence) {
        if (view == null || charSequence == null) {
            return;
        }
        view.announceForAccessibility(charSequence);
    }

    /* renamed from: ۦۖۖ */
    public abstract String[] mo3908(Class cls);

    /* renamed from: ۦۖۘ */
    public abstract Method mo3909(Class cls, Field field);

    /* renamed from: ۦۖ۟ */
    public abstract Constructor mo3910(Class cls);

    @Override // i.qf2
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public float mo6303(ViewGroup viewGroup, View view) {
        return view.getTranslationX();
    }

    /* renamed from: ۦۗۢ */
    public abstract boolean mo3911(Class cls);
}
