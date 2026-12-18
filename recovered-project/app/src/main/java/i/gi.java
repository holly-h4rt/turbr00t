package i;

import android.graphics.Path;
import android.hardware.biometrics.BiometricPrompt;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.security.identity.IdentityCredential;
import android.security.identity.PresentationSession;
import android.security.keystore.KeyGenParameterSpec;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Size;
import android.util.SizeF;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import javax.crypto.Cipher;
import javax.crypto.KeyAgreement;
import javax.crypto.KeyGenerator;
import javax.crypto.Mac;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.SecretKey;
import kotlin.reflect.KClass;
import me.zhanghai.android.materialprogressbar.R;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class gi implements qf2 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final bx[] f6195 = new bx[0];

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final rg f6194 = new Object();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final Object f6196 = new Object();

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final byte[] f6193 = {112, 114, 111, 0};

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final byte[] f6191 = {112, 114, 109, 0};

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final fc2 f6192 = new fc2(2);

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static final Class O(KClass kClass) {
        kClass.getClass();
        Class jClass = ((rq) kClass).getJClass();
        if (jClass.isPrimitive()) {
            return jClass;
        }
        String name = jClass.getName();
        switch (name.hashCode()) {
            case -2056817302:
                if (name.equals("java.lang.Integer")) {
                    return Integer.TYPE;
                }
                return null;
            case -527879800:
                if (name.equals("java.lang.Float")) {
                    return Float.TYPE;
                }
                return null;
            case -515992664:
                if (name.equals("java.lang.Short")) {
                    return Short.TYPE;
                }
                return null;
            case 155276373:
                if (name.equals("java.lang.Character")) {
                    return Character.TYPE;
                }
                return null;
            case 344809556:
                if (name.equals("java.lang.Boolean")) {
                    return Boolean.TYPE;
                }
                return null;
            case 398507100:
                if (name.equals("java.lang.Byte")) {
                    return Byte.TYPE;
                }
                return null;
            case 398795216:
                if (name.equals("java.lang.Long")) {
                    return Long.TYPE;
                }
                return null;
            case 399092968:
                if (name.equals("java.lang.Void")) {
                    return Void.TYPE;
                }
                return null;
            case 761287205:
                if (name.equals("java.lang.Double")) {
                    return Double.TYPE;
                }
                return null;
            default:
                return null;
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final Object m5574(long j, uk2 uk2Var) {
        if (j > 0) {
            qn qnVar = new qn(1, y21.m9996(uk2Var));
            qnVar.m8683();
            if (j < Long.MAX_VALUE) {
                m5599(qnVar.f12411).mo5374(j, qnVar);
            }
            Object m8664 = qnVar.m8664();
            if (m8664 == ux.f14912) {
                return m8664;
            }
        }
        return zw2.f17509;
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static th m5575() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            KeyGenParameterSpec.Builder builder = new KeyGenParameterSpec.Builder("androidxBiometric", 3);
            builder.setBlockModes("CBC");
            builder.setEncryptionPaddings("PKCS7Padding");
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(builder.build());
            keyGenerator.generateKey();
            SecretKey secretKey = (SecretKey) keyStore.getKey("androidxBiometric", null);
            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS7Padding");
            cipher.init(1, secretKey);
            return new th(cipher);
        } catch (IOException | InvalidAlgorithmParameterException | InvalidKeyException | KeyStoreException | NoSuchAlgorithmException | NoSuchProviderException | UnrecoverableKeyException | CertificateException | NoSuchPaddingException unused) {
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object, i.eb2] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object, i.eb2] */
    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static eb2 m5576(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            bundle = bundle2;
        }
        if (bundle == null) {
            ?? obj = new Object();
            new LinkedHashMap();
            obj.f4976 = new rr(yf0.f16742);
            return obj;
        }
        ClassLoader classLoader = eb2.class.getClassLoader();
        classLoader.getClass();
        bundle.setClassLoader(classLoader);
        dh1 dh1Var = new dh1(bundle.size());
        for (String str : bundle.keySet()) {
            str.getClass();
            dh1Var.put(str, bundle.get(str));
        }
        dh1 m4843 = dh1Var.m4843();
        ?? obj2 = new Object();
        new LinkedHashMap();
        obj2.f4976 = new rr(m4843);
        return obj2;
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static final void m5577(int i2, int i3) {
        if (i2 <= i3) {
            return;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i2 + ") is greater than size (" + i3 + ").");
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static byte[] m5578(j30[] j30VarArr, byte[] bArr) {
        int length = j30VarArr.length;
        int i2 = 0;
        int i3 = 0;
        for (j30 j30Var : j30VarArr) {
            i3 += ((((j30Var.f7546 << 1) + 7) & (-8)) / 8) + (j30Var.f7542 << 1) + m5603(bArr, j30Var.f7549, j30Var.f7548).getBytes(StandardCharsets.UTF_8).length + 16 + j30Var.f7543;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i3);
        if (Arrays.equals(bArr, ji.f7824)) {
            while (i2 < length) {
                j30 j30Var2 = j30VarArr[i2];
                m5626(byteArrayOutputStream, j30Var2, m5603(bArr, j30Var2.f7549, j30Var2.f7548));
                m5625(byteArrayOutputStream, j30Var2);
                i2++;
            }
        } else {
            for (j30 j30Var3 : j30VarArr) {
                m5626(byteArrayOutputStream, j30Var3, m5603(bArr, j30Var3.f7549, j30Var3.f7548));
            }
            while (i2 < length) {
                m5625(byteArrayOutputStream, j30VarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == i3) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + i3);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static Path m5579(String str) {
        Path path = new Path();
        try {
            m5591(m5580(str), path);
            return path;
        } catch (RuntimeException e) {
            jk.m6320("Error in parsing ".concat(str), e);
            return null;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x0081, code lost:
    
        if (r16 == 0) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008d A[Catch: NumberFormatException -> 0x00ad, LOOP:3: B:25:0x0065->B:35:0x008d, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00ad, blocks: (B:22:0x0051, B:25:0x0065, B:27:0x006b, B:31:0x0077, B:35:0x008d, B:38:0x0092, B:40:0x00a1, B:53:0x00a6), top: B:21:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092 A[Catch: NumberFormatException -> 0x00ad, TryCatch #0 {NumberFormatException -> 0x00ad, blocks: (B:22:0x0051, B:25:0x0065, B:27:0x006b, B:31:0x0077, B:35:0x008d, B:38:0x0092, B:40:0x00a1, B:53:0x00a6), top: B:21:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1 A[Catch: NumberFormatException -> 0x00ad, TryCatch #0 {NumberFormatException -> 0x00ad, blocks: (B:22:0x0051, B:25:0x0065, B:27:0x006b, B:31:0x0077, B:35:0x008d, B:38:0x0092, B:40:0x00a1, B:53:0x00a6), top: B:21:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c9 A[SYNTHETIC] */
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static av1[] m5580(String str) {
        int i2;
        String trim;
        float[] fArr;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i5 < str.length()) {
            while (i5 < str.length()) {
                char charAt = str.charAt(i5);
                if ((charAt - 'Z') * (charAt - 'A') > 0) {
                    if ((charAt - 'z') * (charAt - 'a') > 0) {
                        continue;
                        i5++;
                    }
                }
                if (charAt != 'e' && charAt != 'E') {
                    trim = str.substring(i4, i5).trim();
                    if (!trim.isEmpty()) {
                        if (trim.charAt(i3) == 'z' || trim.charAt(i3) == 'Z') {
                            fArr = new float[i3];
                        } else {
                            try {
                                float[] fArr2 = new float[trim.length()];
                                int length = trim.length();
                                int i6 = i3;
                                int i7 = 1;
                                while (i7 < length) {
                                    int i8 = i3;
                                    int i9 = i8;
                                    int i10 = i9;
                                    int i11 = i10;
                                    int i12 = i7;
                                    while (i12 < trim.length()) {
                                        char charAt2 = trim.charAt(i12);
                                        if (charAt2 != ' ') {
                                            if (charAt2 == 'E' || charAt2 == 'e') {
                                                i11 = 1;
                                                if (i8 != 0) {
                                                    i12++;
                                                } else {
                                                    if (i7 < i12) {
                                                        fArr2[i6] = Float.parseFloat(trim.substring(i7, i12));
                                                        i6++;
                                                    }
                                                    if (i9 != 0) {
                                                        i12++;
                                                    }
                                                    i7 = i12;
                                                    i3 = 0;
                                                }
                                            } else {
                                                switch (charAt2) {
                                                    case '-':
                                                        if (i12 != i7) {
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i10 == 0) {
                                                            i10 = 1;
                                                            break;
                                                        }
                                                        break;
                                                }
                                                i9 = 1;
                                            }
                                        }
                                        i8 = 1;
                                        i11 = 0;
                                        if (i8 != 0) {
                                        }
                                    }
                                    if (i7 < i12) {
                                    }
                                    if (i9 != 0) {
                                    }
                                    i7 = i12;
                                    i3 = 0;
                                }
                                fArr = m5585(i6, fArr2);
                                i3 = 0;
                            } catch (NumberFormatException e) {
                                jk.m6320(f30.m5288("error in parsing \"", trim, "\""), e);
                                return null;
                            }
                        }
                        arrayList.add(new av1(trim.charAt(i3), fArr));
                    }
                    i4 = i5;
                    i5++;
                    i3 = 0;
                }
                i5++;
            }
            trim = str.substring(i4, i5).trim();
            if (!trim.isEmpty()) {
            }
            i4 = i5;
            i5++;
            i3 = 0;
        }
        if (i5 - i4 != 1 || i4 >= str.length()) {
            i2 = 0;
        } else {
            i2 = 0;
            arrayList.add(new av1(str.charAt(i4), new float[0]));
        }
        return (av1[]) arrayList.toArray(new av1[i2]);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final Object m5581(la1 la1Var, uk2 uk2Var) {
        try {
            if (la1Var.isDone()) {
                return s0.getUninterruptibly(la1Var);
            }
            qn qnVar = new qn(1, y21.m9996(uk2Var));
            la1Var.addListener(new in2(la1Var, qnVar, 1), g70.f5975);
            qnVar.m8677(new i00(la1Var, 2));
            return qnVar.m8664();
        } catch (ExecutionException e) {
            Throwable cause = e.getCause();
            if (cause != null) {
                throw cause;
            }
            NullPointerException nullPointerException = new NullPointerException();
            y21.m10011(nullPointerException, y21.class.getName());
            throw nullPointerException;
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final Bundle m5582(ut1... ut1VarArr) {
        String canonicalName;
        String str;
        Bundle bundle = new Bundle(ut1VarArr.length);
        for (ut1 ut1Var : ut1VarArr) {
            String str2 = (String) ut1Var.f14851;
            Object obj = ut1Var.f14852;
            if (obj == null) {
                bundle.putString(str2, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str2, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str2, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str2, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str2, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str2, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str2, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str2, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str2, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str2, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str2, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str2, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str2, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str2, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str2, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str2, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str2, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str2, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str2, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str2, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str2, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str2, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str2, (CharSequence[]) obj);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        canonicalName = componentType.getCanonicalName();
                        str = "Illegal value array type ";
                        jk.m6321(34, canonicalName, " for key \"", str2, str);
                        return null;
                    }
                    bundle.putSerializable(str2, (Serializable) obj);
                }
            } else {
                if (!(obj instanceof Serializable)) {
                    if (obj instanceof IBinder) {
                        bundle.putBinder(str2, (IBinder) obj);
                    } else if (obj instanceof Size) {
                        bundle.putSize(str2, (Size) obj);
                    } else {
                        if (!(obj instanceof SizeF)) {
                            canonicalName = obj.getClass().getCanonicalName();
                            str = "Illegal value type ";
                            jk.m6321(34, canonicalName, " for key \"", str2, str);
                            return null;
                        }
                        bundle.putSizeF(str2, (SizeF) obj);
                    }
                }
                bundle.putSerializable(str2, (Serializable) obj);
            }
        }
        return bundle;
    }

    /* JADX WARN: Code restructure failed: missing block: B:150:0x025a, code lost:
    
        if (r8.f4622 == r6) goto L173;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00f4, code lost:
    
        if (r4.f4622 == r12) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0648  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x065c  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0673  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x065f  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0656  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x04d9  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x04e7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00fd A[SYNTHETIC] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m5583(ew ewVar, r91 r91Var, ArrayList arrayList, int i2) {
        int i3;
        mo[] moVarArr;
        int i4;
        int i5;
        float f;
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i6;
        dw dwVar;
        r91 r91Var2;
        dw dwVar2;
        dw dwVar3;
        dw dwVar4;
        eg2 eg2Var;
        dv dvVar;
        eg2 eg2Var2;
        int i7;
        dv dvVar2;
        dv dvVar3;
        dv[] dvVarArr;
        eg2 eg2Var3;
        dw dwVar5;
        dv[] dvVarArr2;
        int i8;
        dw dwVar6;
        dv dvVar4;
        dv[] dvVarArr3;
        int i9;
        dv dvVar5;
        eg2 eg2Var4;
        eg2 eg2Var5;
        int size;
        ArrayList arrayList2;
        int i10;
        dw dwVar7;
        float f2;
        float f3;
        float f4;
        int i11;
        int i12;
        dw dwVar8;
        int i13;
        int i14;
        int i15;
        dw dwVar9;
        dv dvVar6;
        dw dwVar10;
        float f5;
        ew ewVar2 = ewVar;
        r91 r91Var3 = r91Var;
        ArrayList arrayList3 = arrayList;
        if (i2 == 0) {
            i3 = ewVar2.f5235;
            moVarArr = ewVar2.f5236;
            i4 = 0;
        } else {
            i3 = ewVar2.f5234;
            moVarArr = ewVar2.f5238;
            i4 = 2;
        }
        int i16 = i3;
        mo[] moVarArr2 = moVarArr;
        int i17 = 0;
        while (i17 < i16) {
            mo moVar = moVarArr2[i17];
            boolean z5 = moVar.f9720;
            dw dwVar11 = moVar.f9735;
            dv[] dvVarArr4 = dwVar11.f4683;
            cw cwVar = cw.f3901;
            int i18 = 8;
            if (z5) {
                i5 = i17;
                f = 0.0f;
            } else {
                int i19 = moVar.f9724;
                int i20 = i19 << 1;
                dw dwVar12 = dwVar11;
                dw dwVar13 = dwVar12;
                boolean z6 = false;
                f = 0.0f;
                while (!z6) {
                    moVar.f9730++;
                    dw[] dwVarArr = dwVar12.f4691;
                    dv[] dvVarArr5 = dwVar12.f4683;
                    dwVarArr[i19] = null;
                    dwVar12.f4694[i19] = null;
                    if (dwVar12.f4695 != i18) {
                        dwVar12.m4944(i19);
                        dvVarArr5[i20].m4926();
                        int i21 = i20 + 1;
                        dvVarArr5[i21].m4926();
                        dvVarArr5[i20].m4926();
                        dvVarArr5[i21].m4926();
                        if (moVar.f9734 == null) {
                            moVar.f9734 = dwVar12;
                        }
                        moVar.f9729 = dwVar12;
                        cw cwVar2 = dwVar12.f4674[i19];
                        if (cwVar2 == cwVar) {
                            int i22 = dwVar12.f4666[i19];
                            i14 = i17;
                            if (i22 == 0 || i22 == 3 || i22 == 2) {
                                moVar.f9731++;
                                float f6 = dwVar12.f4693[i19];
                                if (f6 > 0.0f) {
                                    f5 = f6;
                                    moVar.f9723 += f5;
                                } else {
                                    f5 = f6;
                                }
                                i15 = i19;
                                if (dwVar12.f4695 != 8 && cwVar2 == cwVar && (i22 == 0 || i22 == 3)) {
                                    if (f5 < 0.0f) {
                                        moVar.f9722 = true;
                                    } else {
                                        moVar.f9726 = true;
                                    }
                                    ArrayList arrayList4 = moVar.f9733;
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                        moVar.f9733 = arrayList4;
                                    }
                                    arrayList4.add(dwVar12);
                                }
                                if (moVar.f9728 == null) {
                                    moVar.f9728 = dwVar12;
                                }
                                dw dwVar14 = moVar.f9732;
                                if (dwVar14 != null) {
                                    dwVar14.f4694[i15] = dwVar12;
                                }
                                moVar.f9732 = dwVar12;
                                dwVar9 = dwVar13;
                                if (dwVar9 != dwVar12) {
                                    dwVar9.f4691[i15] = dwVar12;
                                }
                                dvVar6 = dvVarArr5[i20 + 1].f4621;
                                if (dvVar6 != null) {
                                    dwVar10 = dvVar6.f4622;
                                    dv dvVar7 = dwVar10.f4683[i20].f4621;
                                    if (dvVar7 != null) {
                                    }
                                }
                                dwVar10 = null;
                                if (dwVar10 == null) {
                                    dwVar10 = dwVar12;
                                    z6 = true;
                                }
                                dwVar13 = dwVar12;
                                i19 = i15;
                                i18 = 8;
                                dwVar12 = dwVar10;
                                i17 = i14;
                            }
                            i15 = i19;
                            dwVar9 = dwVar13;
                            if (dwVar9 != dwVar12) {
                            }
                            dvVar6 = dvVarArr5[i20 + 1].f4621;
                            if (dvVar6 != null) {
                            }
                            dwVar10 = null;
                            if (dwVar10 == null) {
                            }
                            dwVar13 = dwVar12;
                            i19 = i15;
                            i18 = 8;
                            dwVar12 = dwVar10;
                            i17 = i14;
                        }
                    }
                    i14 = i17;
                    i15 = i19;
                    dwVar9 = dwVar13;
                    if (dwVar9 != dwVar12) {
                    }
                    dvVar6 = dvVarArr5[i20 + 1].f4621;
                    if (dvVar6 != null) {
                    }
                    dwVar10 = null;
                    if (dwVar10 == null) {
                    }
                    dwVar13 = dwVar12;
                    i19 = i15;
                    i18 = 8;
                    dwVar12 = dwVar10;
                    i17 = i14;
                }
                i5 = i17;
                int i23 = i19;
                dw dwVar15 = moVar.f9734;
                if (dwVar15 != null) {
                    dwVar15.f4683[i20].m4926();
                }
                dw dwVar16 = moVar.f9729;
                if (dwVar16 != null) {
                    dwVar16.f4683[i20 + 1].m4926();
                }
                moVar.f9736 = dwVar12;
                if (i23 == 0 && moVar.f9721) {
                    moVar.f9727 = dwVar12;
                } else {
                    moVar.f9727 = dwVar11;
                }
                moVar.f9725 = moVar.f9726 && moVar.f9722;
            }
            moVar.f9720 = true;
            if (arrayList3 == null || arrayList3.contains(dwVar11)) {
                dw dwVar17 = moVar.f9736;
                dw dwVar18 = moVar.f9734;
                dw dwVar19 = moVar.f9729;
                dw dwVar20 = moVar.f9727;
                float f7 = moVar.f9723;
                cw[] cwVarArr = ewVar2.f4674;
                dv[] dvVarArr6 = dvVarArr4;
                dv[] dvVarArr7 = ewVar2.f4683;
                boolean z7 = cwVarArr[i2] == cw.f3899;
                if (i2 == 0) {
                    int i24 = dwVar20.f4689;
                    boolean z8 = i24 == 0;
                    z = z7;
                    z3 = i24 == 1;
                    z4 = i24 == 2;
                    z2 = z8;
                } else {
                    z = z7;
                    int i25 = dwVar20.f4690;
                    z2 = i25 == 0;
                    z3 = i25 == 1;
                    z4 = i25 == 2;
                }
                dw dwVar21 = dwVar11;
                boolean z9 = false;
                while (!z9) {
                    dv[] dvVarArr8 = dwVar21.f4683;
                    dv dvVar8 = dvVarArr8[i4];
                    int i26 = z4 ? 1 : 4;
                    int m4926 = dvVar8.m4926();
                    boolean z10 = z4;
                    boolean z11 = dwVar21.f4674[i2] == cwVar && dwVar21.f4666[i2] == 0;
                    dv dvVar9 = dvVar8.f4621;
                    if (dvVar9 != null && dwVar21 != dwVar11) {
                        m4926 = dvVar9.m4926() + m4926;
                    }
                    int i27 = m4926;
                    if (z10 && dwVar21 != dwVar11 && dwVar21 != dwVar18) {
                        i26 = 8;
                    }
                    dw dwVar22 = dwVar11;
                    dv dvVar10 = dvVar8.f4621;
                    if (dvVar10 != null) {
                        i12 = i16;
                        r91Var3.m8784(dvVar8.f4623, dvVar10.f4623, i27, dwVar21 == dwVar18 ? 6 : 8);
                        if (z11 && !z10) {
                            i26 = 5;
                        }
                        r91Var3.m8783(dvVar8.f4623, dvVar8.f4621.f4623, i27, (dwVar21 == dwVar18 && z10 && dwVar21.f4682[i2]) ? 5 : i26);
                    } else {
                        i12 = i16;
                    }
                    if (z) {
                        if (dwVar21.f4695 == 8 || dwVar21.f4674[i2] != cwVar) {
                            i13 = 0;
                        } else {
                            i13 = 0;
                            r91Var3.m8784(dvVarArr8[i4 + 1].f4623, dvVarArr8[i4].f4623, 0, 5);
                        }
                        r91Var3.m8784(dvVarArr8[i4].f4623, dvVarArr7[i4].f4623, i13, 8);
                    }
                    dv dvVar11 = dvVarArr8[i4 + 1].f4621;
                    if (dvVar11 != null) {
                        dwVar8 = dvVar11.f4622;
                        dv dvVar12 = dwVar8.f4683[i4].f4621;
                        if (dvVar12 != null) {
                        }
                    }
                    dwVar8 = null;
                    if (dwVar8 != null) {
                        dwVar21 = dwVar8;
                    } else {
                        z9 = true;
                    }
                    dwVar11 = dwVar22;
                    z4 = z10;
                    i16 = i12;
                }
                boolean z12 = z4;
                i6 = i16;
                if (dwVar19 != null) {
                    int i28 = i4 + 1;
                    if (dwVar17.f4683[i28].f4621 != null) {
                        dv dvVar13 = dwVar19.f4683[i28];
                        if (dwVar19.f4674[i2] == cwVar && dwVar19.f4666[i2] == 0 && !z12) {
                            dv dvVar14 = dvVar13.f4621;
                            if (dvVar14.f4622 == ewVar2) {
                                r91Var3.m8783(dvVar13.f4623, dvVar14.f4623, -dvVar13.m4926(), 5);
                                r91Var3.m8788(dvVar13.f4623, dwVar17.f4683[i28].f4621.f4623, -dvVar13.m4926(), 6);
                            }
                        }
                        if (z12) {
                            dv dvVar15 = dvVar13.f4621;
                            if (dvVar15.f4622 == ewVar2) {
                                r91Var3.m8783(dvVar13.f4623, dvVar15.f4623, -dvVar13.m4926(), 4);
                            }
                        }
                        r91Var3.m8788(dvVar13.f4623, dwVar17.f4683[i28].f4621.f4623, -dvVar13.m4926(), 6);
                    }
                }
                if (z) {
                    int i29 = i4 + 1;
                    eg2 eg2Var6 = dvVarArr7[i29].f4623;
                    dv dvVar16 = dwVar17.f4683[i29];
                    r91Var3.m8784(eg2Var6, dvVar16.f4623, dvVar16.m4926(), 8);
                }
                ArrayList arrayList5 = moVar.f9733;
                if (arrayList5 != null && (size = arrayList5.size()) > 1) {
                    float f8 = (!moVar.f9722 || moVar.f9725) ? f7 : moVar.f9731;
                    dw dwVar23 = null;
                    float f9 = f;
                    int i30 = 0;
                    while (i30 < size) {
                        dw dwVar24 = (dw) arrayList5.get(i30);
                        float[] fArr = dwVar24.f4693;
                        dv[] dvVarArr9 = dwVar24.f4683;
                        float f10 = fArr[i2];
                        if (f10 < f) {
                            if (moVar.f9725) {
                                arrayList2 = arrayList5;
                                r91Var3.m8783(dvVarArr9[i4 + 1].f4623, dvVarArr9[i4].f4623, 0, 4);
                                i10 = size;
                                f2 = f8;
                                f4 = f;
                                i11 = i30;
                                i30 = i11 + 1;
                                arrayList5 = arrayList2;
                                f8 = f2;
                                size = i10;
                                f = f4;
                            } else {
                                f10 = 1.0f;
                            }
                        }
                        arrayList2 = arrayList5;
                        if (f10 == f) {
                            r91Var3.m8783(dvVarArr9[i4 + 1].f4623, dvVarArr9[i4].f4623, 0, 8);
                            i10 = size;
                            f2 = f8;
                            f4 = f;
                            i11 = i30;
                            i30 = i11 + 1;
                            arrayList5 = arrayList2;
                            f8 = f2;
                            size = i10;
                            f = f4;
                        } else {
                            if (dwVar23 != null) {
                                dv[] dvVarArr10 = dwVar23.f4683;
                                eg2 eg2Var7 = dvVarArr10[i4].f4623;
                                int i31 = i4 + 1;
                                eg2 eg2Var8 = dvVarArr10[i31].f4623;
                                eg2 eg2Var9 = dvVarArr9[i4].f4623;
                                i10 = size;
                                eg2 eg2Var10 = dvVarArr9[i31].f4623;
                                dwVar7 = dwVar24;
                                ba m8780 = r91Var3.m8780();
                                f2 = f8;
                                float f11 = f;
                                m8780.f3094 = f11;
                                f4 = f11;
                                if (f2 == f11 || f9 == f10) {
                                    i11 = i30;
                                    f3 = f10;
                                    m8780.f3093.m9457(eg2Var7, 1.0f);
                                    m8780.f3093.m9457(eg2Var8, -1.0f);
                                    m8780.f3093.m9457(eg2Var10, 1.0f);
                                    m8780.f3093.m9457(eg2Var9, -1.0f);
                                } else {
                                    u9 u9Var = m8780.f3093;
                                    if (f9 == f4) {
                                        i11 = i30;
                                        u9Var.m9457(eg2Var7, 1.0f);
                                        m8780.f3093.m9457(eg2Var8, -1.0f);
                                        f3 = f10;
                                    } else {
                                        i11 = i30;
                                        f3 = f10;
                                        if (f10 == f) {
                                            u9Var.m9457(eg2Var9, 1.0f);
                                            m8780.f3093.m9457(eg2Var10, -1.0f);
                                        } else {
                                            float f12 = (f9 / f2) / (f3 / f2);
                                            u9Var.m9457(eg2Var7, 1.0f);
                                            m8780.f3093.m9457(eg2Var8, -1.0f);
                                            m8780.f3093.m9457(eg2Var10, f12);
                                            m8780.f3093.m9457(eg2Var9, -f12);
                                        }
                                    }
                                }
                                r91Var3.m8792(m8780);
                            } else {
                                i10 = size;
                                dwVar7 = dwVar24;
                                f2 = f8;
                                f3 = f10;
                                f4 = f;
                                i11 = i30;
                            }
                            dwVar23 = dwVar7;
                            f9 = f3;
                            i30 = i11 + 1;
                            arrayList5 = arrayList2;
                            f8 = f2;
                            size = i10;
                            f = f4;
                        }
                    }
                }
                if (dwVar18 == null || !(dwVar18 == dwVar19 || z12)) {
                    dwVar = dwVar19;
                    if (z2 && dwVar18 != null) {
                        int i32 = moVar.f9731;
                        boolean z13 = i32 > 0 && moVar.f9730 == i32;
                        dw dwVar25 = dwVar18;
                        dw dwVar26 = dwVar25;
                        while (true) {
                            dv[] dvVarArr11 = dwVar25.f4683;
                            if (dwVar26 == null) {
                                break;
                            }
                            dv[] dvVarArr12 = dwVar26.f4683;
                            dw dwVar27 = dwVar26.f4691[i2];
                            while (true) {
                                if (dwVar27 == null) {
                                    i7 = 8;
                                    break;
                                }
                                i7 = 8;
                                if (dwVar27.f4695 != 8) {
                                    break;
                                } else {
                                    dwVar27 = dwVar27.f4691[i2];
                                }
                            }
                            if (dwVar27 != null || dwVar26 == dwVar) {
                                dv dvVar17 = dvVarArr12[i4];
                                eg2 eg2Var11 = dvVar17.f4623;
                                dv dvVar18 = dvVar17.f4621;
                                eg2 eg2Var12 = dvVar18 != null ? dvVar18.f4623 : null;
                                if (dwVar25 != dwVar26) {
                                    dvVar2 = dvVarArr11[i4 + 1];
                                } else {
                                    if (dwVar26 == dwVar18) {
                                        dvVar2 = dvVarArr6[i4].f4621;
                                        if (dvVar2 == null) {
                                            eg2Var12 = null;
                                        }
                                    }
                                    int m49262 = dvVar17.m4926();
                                    int i33 = i4 + 1;
                                    int m49263 = dvVarArr12[i33].m4926();
                                    if (dwVar27 == null) {
                                        dvVar3 = dwVar27.f4683[i4];
                                        dvVarArr = dvVarArr11;
                                    } else {
                                        dvVar3 = dwVar17.f4683[i33].f4621;
                                        dvVarArr = dvVarArr11;
                                        if (dvVar3 == null) {
                                            eg2Var3 = null;
                                            eg2 eg2Var13 = dvVarArr12[i33].f4623;
                                            if (dvVar3 != null) {
                                                m49263 += dvVar3.m4926();
                                            }
                                            int m49264 = dvVarArr[i33].m4926() + m49262;
                                            if (eg2Var11 != null || eg2Var12 == null || eg2Var3 == null || eg2Var13 == null) {
                                                dwVar5 = dwVar25;
                                                dvVarArr2 = dvVarArr6;
                                                i8 = 8;
                                                dwVar6 = dwVar27;
                                            } else {
                                                if (dwVar26 == dwVar18) {
                                                    m49264 = dwVar18.f4683[i4].m4926();
                                                }
                                                int i34 = m49264;
                                                if (dwVar26 == dwVar) {
                                                    m49263 = dwVar.f4683[i33].m4926();
                                                }
                                                dwVar5 = dwVar25;
                                                dvVarArr2 = dvVarArr6;
                                                i8 = 8;
                                                dwVar6 = dwVar27;
                                                r91Var.m8790(eg2Var11, eg2Var12, i34, 0.5f, eg2Var3, eg2Var13, m49263, z13 ? 8 : 5);
                                            }
                                        }
                                    }
                                    eg2Var3 = dvVar3.f4623;
                                    eg2 eg2Var132 = dvVarArr12[i33].f4623;
                                    if (dvVar3 != null) {
                                    }
                                    int m492642 = dvVarArr[i33].m4926() + m49262;
                                    if (eg2Var11 != null) {
                                    }
                                    dwVar5 = dwVar25;
                                    dvVarArr2 = dvVarArr6;
                                    i8 = 8;
                                    dwVar6 = dwVar27;
                                }
                                eg2Var12 = dvVar2.f4623;
                                int m492622 = dvVar17.m4926();
                                int i332 = i4 + 1;
                                int m492632 = dvVarArr12[i332].m4926();
                                if (dwVar27 == null) {
                                }
                                eg2Var3 = dvVar3.f4623;
                                eg2 eg2Var1322 = dvVarArr12[i332].f4623;
                                if (dvVar3 != null) {
                                }
                                int m4926422 = dvVarArr[i332].m4926() + m492622;
                                if (eg2Var11 != null) {
                                }
                                dwVar5 = dwVar25;
                                dvVarArr2 = dvVarArr6;
                                i8 = 8;
                                dwVar6 = dwVar27;
                            } else {
                                dwVar5 = dwVar25;
                                dvVarArr2 = dvVarArr6;
                                dwVar6 = dwVar27;
                                i8 = i7;
                            }
                            if (dwVar26.f4695 == i8) {
                                dwVar26 = dwVar5;
                            }
                            dwVar25 = dwVar26;
                            dwVar26 = dwVar6;
                            dvVarArr6 = dvVarArr2;
                        }
                    } else {
                        int i35 = 8;
                        if (z3 && dwVar18 != null) {
                            int i36 = moVar.f9731;
                            int i37 = (i36 <= 0 || moVar.f9730 != i36) ? 0 : 1;
                            dw dwVar28 = dwVar18;
                            dw dwVar29 = dwVar28;
                            while (true) {
                                dv[] dvVarArr13 = dwVar29.f4683;
                                if (dwVar28 == null) {
                                    break;
                                }
                                dv[] dvVarArr14 = dwVar28.f4683;
                                dw dwVar30 = dwVar28.f4691[i2];
                                while (dwVar30 != null && dwVar30.f4695 == i35) {
                                    dwVar30 = dwVar30.f4691[i2];
                                }
                                if (dwVar28 == dwVar18 || dwVar28 == dwVar || dwVar30 == null) {
                                    dwVar2 = dwVar28;
                                    dwVar3 = dwVar30;
                                } else {
                                    if (dwVar30 == dwVar) {
                                        dwVar30 = null;
                                    }
                                    dv dvVar19 = dvVarArr14[i4];
                                    eg2 eg2Var14 = dvVar19.f4623;
                                    int i38 = i4 + 1;
                                    eg2 eg2Var15 = dvVarArr13[i38].f4623;
                                    int m49265 = dvVar19.m4926();
                                    int m49266 = dvVarArr14[i38].m4926();
                                    if (dwVar30 != null) {
                                        dvVar = dwVar30.f4683[i4];
                                        eg2Var = dvVar.f4623;
                                        dwVar4 = dwVar28;
                                        dv dvVar20 = dvVar.f4621;
                                        eg2Var2 = dvVar20 != null ? dvVar20.f4623 : null;
                                    } else {
                                        dwVar4 = dwVar28;
                                        dv dvVar21 = dwVar.f4683[i4];
                                        eg2Var = dvVar21 != null ? dvVar21.f4623 : null;
                                        eg2 eg2Var16 = dvVarArr14[i38].f4623;
                                        dvVar = dvVar21;
                                        eg2Var2 = eg2Var16;
                                    }
                                    if (dvVar != null) {
                                        m49266 += dvVar.m4926();
                                    }
                                    int m49267 = dvVarArr13[i38].m4926() + m49265;
                                    dw dwVar31 = dwVar30;
                                    int i39 = m49266;
                                    int i40 = 4 << i37;
                                    if (eg2Var14 == null || eg2Var15 == null || eg2Var == null || eg2Var2 == null) {
                                        dwVar2 = dwVar4;
                                        dwVar3 = dwVar31;
                                    } else {
                                        dw dwVar32 = dwVar4;
                                        dwVar3 = dwVar31;
                                        eg2 eg2Var17 = eg2Var;
                                        dwVar2 = dwVar32;
                                        r91Var.m8790(eg2Var14, eg2Var15, m49267, 0.5f, eg2Var17, eg2Var2, i39, i40);
                                    }
                                }
                                if (dwVar2.f4695 != 8) {
                                    dwVar29 = dwVar2;
                                }
                                i35 = 8;
                                dwVar28 = dwVar3;
                            }
                            r91Var2 = r91Var;
                            dv dvVar22 = dwVar18.f4683[i4];
                            dv dvVar23 = dvVarArr6[i4].f4621;
                            int i41 = i4 + 1;
                            dv dvVar24 = dwVar.f4683[i41];
                            dv dvVar25 = dwVar17.f4683[i41].f4621;
                            if (dvVar23 != null) {
                                if (dwVar18 != dwVar) {
                                    r91Var2.m8783(dvVar22.f4623, dvVar23.f4623, dvVar22.m4926(), 5);
                                } else if (dvVar25 != null) {
                                    r91Var2.m8790(dvVar22.f4623, dvVar23.f4623, dvVar22.m4926(), 0.5f, dvVar24.f4623, dvVar25.f4623, dvVar24.m4926(), 5);
                                }
                            }
                            if (dvVar25 != null && dwVar18 != dwVar) {
                                r91Var2.m8783(dvVar24.f4623, dvVar25.f4623, -dvVar24.m4926(), 5);
                            }
                            if ((!z2 || z3) && dwVar18 != null && dwVar18 != dwVar) {
                                dv[] dvVarArr15 = dwVar18.f4683;
                                dvVar4 = dvVarArr15[i4];
                                if (dwVar == null) {
                                    dwVar = dwVar18;
                                }
                                dvVarArr3 = dwVar.f4683;
                                i9 = i4 + 1;
                                dvVar5 = dvVarArr3[i9];
                                dv dvVar26 = dvVar4.f4621;
                                eg2Var4 = dvVar26 == null ? dvVar26.f4623 : null;
                                dv dvVar27 = dvVar5.f4621;
                                eg2Var5 = dvVar27 == null ? dvVar27.f4623 : null;
                                if (dwVar17 != dwVar) {
                                    dv dvVar28 = dwVar17.f4683[i9].f4621;
                                    eg2Var5 = dvVar28 != null ? dvVar28.f4623 : null;
                                }
                                if (dwVar18 == dwVar) {
                                    dvVar5 = dvVarArr15[i9];
                                }
                                if (eg2Var4 != null && eg2Var5 != null) {
                                    r91Var2.m8790(dvVar4.f4623, eg2Var4, dvVar4.m4926(), 0.5f, eg2Var5, dvVar5.f4623, dvVarArr3[i9].m4926(), 5);
                                }
                            }
                        }
                    }
                } else {
                    dv dvVar29 = dvVarArr6[i4];
                    int i42 = i4 + 1;
                    dv dvVar30 = dwVar17.f4683[i42];
                    dv dvVar31 = dvVar29.f4621;
                    eg2 eg2Var18 = dvVar31 != null ? dvVar31.f4623 : null;
                    dv dvVar32 = dvVar30.f4621;
                    eg2 eg2Var19 = dvVar32 != null ? dvVar32.f4623 : null;
                    dv dvVar33 = dwVar18.f4683[i4];
                    if (dwVar19 != null) {
                        dvVar30 = dwVar19.f4683[i42];
                    }
                    if (eg2Var18 == null || eg2Var19 == null) {
                        dwVar = dwVar19;
                    } else {
                        float f13 = i2 == 0 ? dwVar20.f4701 : dwVar20.f4696;
                        int m49268 = dvVar33.m4926();
                        int m49269 = dvVar30.m4926();
                        eg2 eg2Var20 = dvVar33.f4623;
                        eg2 eg2Var21 = dvVar30.f4623;
                        eg2 eg2Var22 = eg2Var18;
                        dwVar = dwVar19;
                        r91Var3.m8790(eg2Var20, eg2Var22, m49268, f13, eg2Var19, eg2Var21, m49269, 7);
                    }
                }
                r91Var2 = r91Var;
                if (!z2) {
                }
                dv[] dvVarArr152 = dwVar18.f4683;
                dvVar4 = dvVarArr152[i4];
                if (dwVar == null) {
                }
                dvVarArr3 = dwVar.f4683;
                i9 = i4 + 1;
                dvVar5 = dvVarArr3[i9];
                dv dvVar262 = dvVar4.f4621;
                if (dvVar262 == null) {
                }
                dv dvVar272 = dvVar5.f4621;
                if (dvVar272 == null) {
                }
                if (dwVar17 != dwVar) {
                }
                if (dwVar18 == dwVar) {
                }
                if (eg2Var4 != null) {
                    r91Var2.m8790(dvVar4.f4623, eg2Var4, dvVar4.m4926(), 0.5f, eg2Var5, dvVar5.f4623, dvVarArr3[i9].m4926(), 5);
                }
            } else {
                i6 = i16;
            }
            i17 = i5 + 1;
            ewVar2 = ewVar;
            r91Var3 = r91Var;
            arrayList3 = arrayList;
            i16 = i6;
        }
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static int m5584(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static float[] m5585(int i2, float[] fArr) {
        if (i2 < 0) {
            ab2.m3402();
            return null;
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int min = Math.min(i2, length);
        float[] fArr2 = new float[i2];
        System.arraycopy(fArr, 0, fArr2, 0, min);
        return fArr2;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static boolean m5586(dw dwVar) {
        cw[] cwVarArr = dwVar.f4674;
        cw cwVar = cwVarArr[0];
        cw cwVar2 = cwVarArr[1];
        dw dwVar2 = dwVar.f4672;
        ew ewVar = dwVar2 != null ? (ew) dwVar2 : null;
        cw cwVar3 = cw.f3898;
        if (ewVar != null) {
            cw[] cwVarArr2 = ewVar.f4674;
            cw cwVar4 = cwVarArr2[0];
            cw cwVar5 = cwVarArr2[1];
        }
        cw cwVar6 = cw.f3901;
        cw cwVar7 = cw.f3899;
        boolean z = cwVar == cwVar3 || dwVar.O() || cwVar == cwVar7 || (cwVar == cwVar6 && dwVar.f4632 == 0 && dwVar.f4677 == 0.0f && dwVar.m4972(0)) || (cwVar == cwVar6 && dwVar.f4632 == 1 && dwVar.m4966(0, dwVar.m4940()));
        boolean z2 = cwVar2 == cwVar3 || dwVar.mo4968() || cwVar2 == cwVar7 || (cwVar2 == cwVar6 && dwVar.f4633 == 0 && dwVar.f4677 == 0.0f && dwVar.m4972(1)) || (cwVar2 == cwVar6 && dwVar.f4633 == 1 && dwVar.m4966(1, dwVar.m4945()));
        return (dwVar.f4677 > 0.0f && (z || z2)) || (z && z2);
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final void m5587(em emVar, String str, String str2) {
        str.getClass();
        str2.getClass();
        ArrayList arrayList = emVar.f5091;
        arrayList.add(str);
        arrayList.add(cj2.m3992(str2).toString());
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.c51, i.ek2] */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static ek2 m5588() {
        return new c51(null);
    }

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public static final int m5589(int i2, String str) {
        return (str.charAt(i2) << 7) + str.charAt(i2 + 1);
    }

    /* renamed from: ۦۗۗ, reason: contains not printable characters */
    public static final boolean m5590(x00 x00Var, int i2, int i3) {
        x00Var.getClass();
        if (i2 > i3 && x00Var.f15969) {
            return false;
        }
        Set set = x00Var.f15970;
        if (x00Var.f15977) {
            return set == null || !set.contains(Integer.valueOf(i2));
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: ۦۗۘ, reason: contains not printable characters */
    public static void m5591(av1[] av1VarArr, Path path) {
        int i2;
        float[] fArr;
        int i3;
        av1 av1Var;
        int i4;
        char c;
        float f;
        float f2;
        av1 av1Var2;
        boolean z;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        av1[] av1VarArr2 = av1VarArr;
        Path path2 = path;
        float[] fArr2 = new float[6];
        int length = av1VarArr2.length;
        int i5 = 0;
        int i6 = 0;
        char c2 = 'm';
        while (i6 < length) {
            av1 av1Var3 = av1VarArr2[i6];
            char c3 = av1Var3.f2868;
            float[] fArr3 = av1Var3.f2867;
            float f9 = fArr2[i5];
            float f10 = fArr2[1];
            float f11 = fArr2[2];
            float f12 = fArr2[3];
            float f13 = fArr2[4];
            int i7 = i5;
            float f14 = fArr2[5];
            switch (c3) {
                case 'A':
                case 'a':
                    i2 = 7;
                    break;
                case 'C':
                case 'c':
                    i2 = 6;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case R.styleable.AppCompatTheme_windowActionBarOverlay /* 118 */:
                    i2 = 1;
                    break;
                case 'Q':
                case 'S':
                case R.styleable.AppCompatTheme_toolbarStyle /* 113 */:
                case R.styleable.AppCompatTheme_tooltipFrameBackground /* 115 */:
                    i2 = 4;
                    break;
                case 'Z':
                case R.styleable.AppCompatTheme_windowFixedWidthMajor /* 122 */:
                    path2.close();
                    path2.moveTo(f13, f14);
                    f9 = f13;
                    f11 = f9;
                    f10 = f14;
                    f12 = f10;
                    break;
            }
            i2 = 2;
            float f15 = f13;
            float f16 = f14;
            float f17 = f9;
            float f18 = f10;
            int i8 = i7;
            while (i8 < fArr3.length) {
                if (c3 == 'A') {
                    fArr = fArr3;
                    i3 = i8;
                    av1Var = av1Var3;
                    float f19 = f17;
                    float f20 = f18;
                    i4 = i6;
                    c = c3;
                    int i9 = i3 + 5;
                    int i10 = i3 + 6;
                    av1.m3550(path, f19, f20, fArr[i9], fArr[i10], fArr[i3], fArr[i3 + 1], fArr[i3 + 2], fArr[i3 + 3] != 0.0f ? 1 : i7, fArr[i3 + 4] != 0.0f ? 1 : i7);
                    f11 = fArr[i9];
                    f = fArr[i10];
                    f12 = f;
                    f2 = f11;
                } else if (c3 == 'C') {
                    fArr = fArr3;
                    i3 = i8;
                    i4 = i6;
                    av1Var = av1Var3;
                    c = c3;
                    int i11 = i3 + 2;
                    int i12 = i3 + 3;
                    int i13 = i3 + 4;
                    int i14 = i3 + 5;
                    path2.cubicTo(fArr[i3], fArr[i3 + 1], fArr[i11], fArr[i12], fArr[i13], fArr[i14]);
                    float f21 = fArr[i13];
                    float f22 = fArr[i14];
                    f11 = fArr[i11];
                    f12 = fArr[i12];
                    f = f22;
                    f2 = f21;
                } else if (c3 == 'H') {
                    fArr = fArr3;
                    i3 = i8;
                    av1Var = av1Var3;
                    c = c3;
                    f = f18;
                    i4 = i6;
                    path2.lineTo(fArr[i3], f);
                    f2 = fArr[i3];
                } else if (c3 == 'Q') {
                    fArr = fArr3;
                    i3 = i8;
                    i4 = i6;
                    av1Var = av1Var3;
                    c = c3;
                    int i15 = i3 + 1;
                    int i16 = i3 + 2;
                    int i17 = i3 + 3;
                    path2.quadTo(fArr[i3], fArr[i15], fArr[i16], fArr[i17]);
                    float f23 = fArr[i3];
                    float f24 = fArr[i15];
                    float f25 = fArr[i16];
                    float f26 = fArr[i17];
                    f11 = f23;
                    f12 = f24;
                    f2 = f25;
                    f = f26;
                } else if (c3 == 'V') {
                    fArr = fArr3;
                    i3 = i8;
                    i4 = i6;
                    av1Var = av1Var3;
                    f2 = f17;
                    c = c3;
                    path2.lineTo(f2, fArr[i3]);
                    f = fArr[i3];
                } else if (c3 != 'a') {
                    if (c3 == 'c') {
                        fArr = fArr3;
                        i3 = i8;
                        int i18 = i3 + 2;
                        int i19 = i3 + 3;
                        int i20 = i3 + 4;
                        int i21 = i3 + 5;
                        path2.rCubicTo(fArr[i3], fArr[i3 + 1], fArr[i18], fArr[i19], fArr[i20], fArr[i21]);
                        f11 = fArr[i18] + f17;
                        f12 = fArr[i19] + f18;
                        f17 += fArr[i20];
                        f18 += fArr[i21];
                    } else if (c3 != 'h') {
                        if (c3 != 'q') {
                            if (c3 != 'v') {
                                if (c3 == 'L') {
                                    fArr = fArr3;
                                    i3 = i8;
                                    int i22 = i3 + 1;
                                    path2.lineTo(fArr[i3], fArr[i22]);
                                    f2 = fArr[i3];
                                    f = fArr[i22];
                                } else if (c3 == 'M') {
                                    fArr = fArr3;
                                    i3 = i8;
                                    f2 = fArr[i3];
                                    f = fArr[i3 + 1];
                                    if (i3 > 0) {
                                        path2.lineTo(f2, f);
                                    } else {
                                        path2.moveTo(f2, f);
                                        f15 = f2;
                                        f16 = f;
                                    }
                                } else if (c3 == 'S') {
                                    fArr = fArr3;
                                    i3 = i8;
                                    if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                        f17 = (f17 * 2.0f) - f11;
                                        f18 = (f18 * 2.0f) - f12;
                                    }
                                    int i23 = i3 + 1;
                                    int i24 = i3 + 2;
                                    int i25 = i3 + 3;
                                    path2.cubicTo(f17, f18, fArr[i3], fArr[i23], fArr[i24], fArr[i25]);
                                    f11 = fArr[i3];
                                    f12 = fArr[i23];
                                    f2 = fArr[i24];
                                    f = fArr[i25];
                                } else if (c3 == 'T') {
                                    fArr = fArr3;
                                    i3 = i8;
                                    if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                        f17 = (f17 * 2.0f) - f11;
                                        f18 = (f18 * 2.0f) - f12;
                                    }
                                    int i26 = i3 + 1;
                                    path2.quadTo(f17, f18, fArr[i3], fArr[i26]);
                                    f11 = f17;
                                    f12 = f18;
                                    f17 = fArr[i3];
                                    f18 = fArr[i26];
                                } else if (c3 == 'l') {
                                    fArr = fArr3;
                                    i3 = i8;
                                    int i27 = i3 + 1;
                                    path2.rLineTo(fArr[i3], fArr[i27]);
                                    f17 += fArr[i3];
                                    f4 = fArr[i27];
                                } else if (c3 == 'm') {
                                    fArr = fArr3;
                                    i3 = i8;
                                    float f27 = fArr[i3];
                                    f17 += f27;
                                    float f28 = fArr[i3 + 1];
                                    f18 += f28;
                                    if (i3 > 0) {
                                        path2.rLineTo(f27, f28);
                                    } else {
                                        path2.rMoveTo(f27, f28);
                                        f15 = f17;
                                        f16 = f18;
                                    }
                                } else if (c3 != 's') {
                                    if (c3 == 't') {
                                        if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                            f7 = f17 - f11;
                                            f8 = f18 - f12;
                                        } else {
                                            f8 = 0.0f;
                                            f7 = 0.0f;
                                        }
                                        int i28 = i8 + 1;
                                        path2.rQuadTo(f7, f8, fArr3[i8], fArr3[i28]);
                                        float f29 = f7 + f17;
                                        f12 = f8 + f18;
                                        f17 += fArr3[i8];
                                        f18 += fArr3[i28];
                                        f11 = f29;
                                    }
                                    fArr = fArr3;
                                    i3 = i8;
                                } else {
                                    if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                        f5 = f18 - f12;
                                        f6 = f17 - f11;
                                    } else {
                                        f6 = 0.0f;
                                        f5 = 0.0f;
                                    }
                                    int i29 = i8;
                                    int i30 = i29 + 1;
                                    int i31 = i29 + 2;
                                    int i32 = i29 + 3;
                                    float f30 = f5;
                                    fArr = fArr3;
                                    i3 = i29;
                                    path2.rCubicTo(f6, f30, fArr3[i29], fArr3[i30], fArr3[i31], fArr3[i32]);
                                    float f31 = fArr[i3] + f17;
                                    float f32 = fArr[i30] + f18;
                                    f17 += fArr[i31];
                                    f3 = fArr[i32];
                                    f11 = f31;
                                    f12 = f32;
                                }
                                i4 = i6;
                                av1Var = av1Var3;
                                c = c3;
                            } else {
                                fArr = fArr3;
                                i3 = i8;
                                path2.rLineTo(0.0f, fArr[i3]);
                                f4 = fArr[i3];
                            }
                            f18 += f4;
                        } else {
                            fArr = fArr3;
                            i3 = i8;
                            int i33 = i3 + 1;
                            int i34 = i3 + 2;
                            int i35 = i3 + 3;
                            path2.rQuadTo(fArr[i3], fArr[i33], fArr[i34], fArr[i35]);
                            float f33 = fArr[i3] + f17;
                            float f34 = fArr[i33] + f18;
                            f17 += fArr[i34];
                            f3 = fArr[i35];
                            f11 = f33;
                            f12 = f34;
                        }
                        f18 += f3;
                    } else {
                        fArr = fArr3;
                        i3 = i8;
                        path2.rLineTo(fArr[i3], 0.0f);
                        f17 += fArr[i3];
                    }
                    f2 = f17;
                    f = f18;
                    i4 = i6;
                    av1Var = av1Var3;
                    c = c3;
                } else {
                    fArr = fArr3;
                    i3 = i8;
                    int i36 = i3 + 5;
                    float f35 = fArr[i36] + f17;
                    int i37 = i3 + 6;
                    float f36 = fArr[i37] + f18;
                    float f37 = fArr[i3];
                    float f38 = fArr[i3 + 1];
                    float f39 = fArr[i3 + 2];
                    if (fArr[i3 + 3] != 0.0f) {
                        av1Var2 = av1Var3;
                        z = 1;
                    } else {
                        av1Var2 = av1Var3;
                        z = i7;
                    }
                    av1Var = av1Var2;
                    float f40 = f17;
                    c = c3;
                    float f41 = f18;
                    i4 = i6;
                    av1.m3550(path, f40, f41, f35, f36, f37, f38, f39, z, fArr[i3 + 4] != 0.0f ? 1 : i7);
                    f2 = f40 + fArr[i36];
                    f = f41 + fArr[i37];
                    f11 = f2;
                    f12 = f;
                }
                i8 = i3 + i2;
                path2 = path;
                av1Var3 = av1Var;
                c3 = c;
                i6 = i4;
                f17 = f2;
                f18 = f;
                c2 = c3;
                fArr3 = fArr;
            }
            fArr2[i7] = f17;
            fArr2[1] = f18;
            fArr2[2] = f11;
            fArr2[3] = f12;
            fArr2[4] = f15;
            fArr2[5] = f16;
            c2 = av1Var3.f2868;
            i6++;
            av1VarArr2 = av1VarArr;
            path2 = path;
            i5 = i7;
        }
    }

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public static final void m5592(String str, String str2) {
        str.getClass();
        str2.getClass();
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt != '\t' && (' ' > charAt || charAt >= 127)) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                y21.m9977(16);
                String num = Integer.toString(charAt, 16);
                num.getClass();
                if (num.length() < 2) {
                    num = "0".concat(num);
                }
                sb.append(num);
                sb.append(" at ");
                sb.append(i2);
                sb.append(" in ");
                sb.append(str2);
                sb.append(" value");
                sb.append(te3.m9311(str2) ? "" : ": ".concat(str));
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v8, types: [java.lang.Object, i.rg] */
    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object, i.rg] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Object, i.rg] */
    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public static void m5593(int i2, sg sgVar, dw dwVar, boolean z) {
        dv dvVar;
        dv dvVar2;
        boolean z2;
        dv dvVar3;
        dv dvVar4;
        if (dwVar.f4634) {
            return;
        }
        if (!(dwVar instanceof ew) && dwVar.m4967() && m5586(dwVar)) {
            ew.m5212(dwVar, sgVar, new Object());
        }
        dv mo4951 = dwVar.mo4951(2);
        dv mo49512 = dwVar.mo4951(4);
        int m4928 = mo4951.m4928();
        int m49282 = mo49512.m4928();
        HashSet hashSet = mo4951.f4627;
        cw cwVar = cw.f3901;
        if (hashSet != null && mo4951.f4628) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                dv dvVar5 = (dv) it.next();
                dw dwVar2 = dvVar5.f4622;
                int i3 = i2 + 1;
                boolean m5586 = m5586(dwVar2);
                dv dvVar6 = dwVar2.f4651;
                dv dvVar7 = dwVar2.f4650;
                if (dwVar2.m4967() && m5586) {
                    z2 = true;
                    ew.m5212(dwVar2, sgVar, new Object());
                } else {
                    z2 = true;
                }
                boolean z3 = ((dvVar5 == dvVar6 && (dvVar4 = dvVar7.f4621) != null && dvVar4.f4628) || (dvVar5 == dvVar7 && (dvVar3 = dvVar6.f4621) != null && dvVar3.f4628)) ? z2 : false;
                cw cwVar2 = dwVar2.f4674[0];
                if (cwVar2 != cwVar || m5586) {
                    if (!dwVar2.m4967()) {
                        if (dvVar5 == dvVar6 && dvVar7.f4621 == null) {
                            int m4926 = dvVar6.m4926() + m4928;
                            dwVar2.m4959(m4926, dwVar2.m4940() + m4926);
                        } else if (dvVar5 == dvVar7 && dvVar6.f4621 == null) {
                            int m49262 = m4928 - dvVar7.m4926();
                            dwVar2.m4959(m49262 - dwVar2.m4940(), m49262);
                        } else if (z3 && !dwVar2.m4969()) {
                            m5609(i3, sgVar, dwVar2, z);
                        }
                        m5593(i3, sgVar, dwVar2, z);
                    }
                } else if (cwVar2 == cwVar && dwVar2.f4661 >= 0 && dwVar2.f4667 >= 0 && (dwVar2.f4695 == 8 || (dwVar2.f4632 == 0 && dwVar2.f4677 == 0.0f))) {
                    if (!dwVar2.m4969() && !dwVar2.f4654 && z3 && !dwVar2.m4969()) {
                        m5610(i3, dwVar, sgVar, dwVar2, z);
                    }
                }
            }
        }
        if (dwVar instanceof ps0) {
            return;
        }
        HashSet hashSet2 = mo49512.f4627;
        if (hashSet2 != null && mo49512.f4628) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                dv dvVar8 = (dv) it2.next();
                dw dwVar3 = dvVar8.f4622;
                int i4 = i2 + 1;
                boolean m55862 = m5586(dwVar3);
                dv dvVar9 = dwVar3.f4651;
                dv dvVar10 = dwVar3.f4650;
                if (dwVar3.m4967() && m55862) {
                    ew.m5212(dwVar3, sgVar, new Object());
                }
                boolean z4 = (dvVar8 == dvVar9 && (dvVar2 = dvVar10.f4621) != null && dvVar2.f4628) || (dvVar8 == dvVar10 && (dvVar = dvVar9.f4621) != null && dvVar.f4628);
                cw cwVar3 = dwVar3.f4674[0];
                if (cwVar3 != cwVar || m55862) {
                    if (!dwVar3.m4967()) {
                        if (dvVar8 == dvVar9 && dvVar10.f4621 == null) {
                            int m49263 = dvVar9.m4926() + m49282;
                            dwVar3.m4959(m49263, dwVar3.m4940() + m49263);
                        } else if (dvVar8 == dvVar10 && dvVar9.f4621 == null) {
                            int m49264 = m49282 - dvVar10.m4926();
                            dwVar3.m4959(m49264 - dwVar3.m4940(), m49264);
                        } else if (z4 && !dwVar3.m4969()) {
                            m5609(i4, sgVar, dwVar3, z);
                        }
                        m5593(i4, sgVar, dwVar3, z);
                    }
                } else if (cwVar3 == cwVar && dwVar3.f4661 >= 0 && dwVar3.f4667 >= 0 && (dwVar3.f4695 == 8 || (dwVar3.f4632 == 0 && dwVar3.f4677 == 0.0f))) {
                    if (!dwVar3.m4969() && !dwVar3.f4654 && z4 && !dwVar3.m4969()) {
                        m5610(i4, dwVar, sgVar, dwVar3, z);
                    }
                }
            }
        }
        dwVar.f4634 = true;
    }

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public static final zq m5594(zb zbVar) {
        zq zqVar;
        synchronized (f6192) {
            zqVar = (zq) zbVar.m9239("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY");
            if (zqVar == null) {
                kx kxVar = vf0.f15229;
                try {
                    e20 e20Var = u70.f14475;
                    kxVar = vg1.f15251.f14236;
                } catch (dq1 | IllegalStateException unused) {
                }
                zq zqVar2 = new zq(kxVar.mo5989(m5588()));
                zbVar.m9238("androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY", zqVar2);
                zqVar = zqVar2;
            }
        }
        return zqVar;
    }

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final void m5595(String str) {
        str.getClass();
        if (str.length() <= 0) {
            jk.m6316("name is empty");
            return;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if ('!' > charAt || charAt >= 127) {
                StringBuilder sb = new StringBuilder("Unexpected char 0x");
                y21.m9977(16);
                String num = Integer.toString(charAt, 16);
                num.getClass();
                if (num.length() < 2) {
                    num = "0".concat(num);
                }
                sb.append(num);
                sb.append(" at ");
                sb.append(i2);
                sb.append(" in header name: ");
                sb.append(str);
                throw new IllegalArgumentException(sb.toString().toString());
            }
        }
    }

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public static boolean m5596(char c) {
        return ((char) (c + 65488)) < '\n';
    }

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public static Object m5597(Future future) {
        Object obj;
        if (!future.isDone()) {
            jk.m6318(lt2.m6878("Future was expected to be done: %s", future));
            return null;
        }
        boolean z = false;
        while (true) {
            try {
                obj = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (!z) {
            return obj;
        }
        Thread.currentThread().interrupt();
        return obj;
    }

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public static void m5598(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            it.next().getClass();
            mw.m7332();
        }
    }

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public static final r20 m5599(kx kxVar) {
        ix mo5993 = kxVar.mo5993(p12.f11452);
        r20 r20Var = mo5993 instanceof r20 ? (r20) mo5993 : null;
        return r20Var == null ? n10.f9962 : r20Var;
    }

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public static final Class m5600(KClass kClass) {
        kClass.getClass();
        Class jClass = ((rq) kClass).getJClass();
        if (!jClass.isPrimitive()) {
            return jClass;
        }
        String name = jClass.getName();
        switch (name.hashCode()) {
            case -1325958191:
                return name.equals("double") ? Double.class : jClass;
            case 104431:
                return name.equals("int") ? Integer.class : jClass;
            case 3039496:
                return name.equals("byte") ? Byte.class : jClass;
            case 3052374:
                return name.equals("char") ? Character.class : jClass;
            case 3327612:
                return name.equals("long") ? Long.class : jClass;
            case 3625364:
                return name.equals("void") ? Void.class : jClass;
            case 64711720:
                return name.equals("boolean") ? Boolean.class : jClass;
            case 97526364:
                return name.equals("float") ? Float.class : jClass;
            case 109413500:
                return name.equals("short") ? Short.class : jClass;
            default:
                return jClass;
        }
    }

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public static final KClass m5601(Class cls) {
        cls.getClass();
        return a42.f2510.getOrCreateKotlinClass(cls);
    }

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public static final Class m5602(KClass kClass) {
        kClass.getClass();
        Class jClass = ((rq) kClass).getJClass();
        jClass.getClass();
        return jClass;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        if (":".equals(r2) != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:?, code lost:
    
        return r8.replace("!", ":");
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x006b, code lost:
    
        if (":".equals(r2) != false) goto L34;
     */
    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m5603(byte[] bArr, String str, String str2) {
        byte[] bArr2 = ji.f7821;
        byte[] bArr3 = ji.f7822;
        String str3 = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if (!"!".equals(str3)) {
            }
            return str2.replace(":", "!");
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            if (!"!".equals(str3)) {
            }
            return str2.replace(":", "!");
        }
        if (!str2.endsWith(".apk")) {
            return vs1.m9757(zw1.m10436(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
        }
        return str2;
    }

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public static final KClass m5604(Annotation annotation) {
        annotation.getClass();
        Class<? extends Annotation> annotationType = annotation.annotationType();
        annotationType.getClass();
        KClass orCreateKotlinClass = a42.f2510.getOrCreateKotlinClass(annotationType);
        orCreateKotlinClass.getClass();
        return orCreateKotlinClass;
    }

    /* renamed from: ۦۘۖ, reason: contains not printable characters */
    public static long m5605(long j) {
        long j2 = j - 13511005043687472L;
        long j3 = (j - (-9207186978729525190L)) & (-9223231297218904064L);
        if (j3 != ((j - (-9196209287131529119L)) & (-9223231297218904064L) & ((9223231297218904063L ^ j2) + 15481359945891895L))) {
            return -1L;
        }
        long j4 = (j3 >>> 15) * 65535;
        long j5 = ((~j4) & j2) | (j2 - (j4 & 10977691597996071L));
        long j6 = j5 | (j5 >>> 12);
        return 65535 & (j6 | (j6 >>> 24));
    }

    /* renamed from: ۦۘۗ, reason: contains not printable characters */
    public static int m5606(CharSequence charSequence, int i2, int i3) {
        int i4 = 0;
        boolean z = true;
        while (i2 < i3) {
            char charAt = charSequence.charAt(i2);
            z &= m5596(charAt);
            i4 = ((i4 * 10) + charAt) - 48;
            i2++;
        }
        if (z) {
            return i4;
        }
        return -1;
    }

    /* renamed from: ۦۘۘ, reason: contains not printable characters */
    public static boolean m5607(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, j30[] j30VarArr) {
        long j;
        int length;
        byte[] bArr2 = ji.f7822;
        byte[] bArr3 = ji.f7821;
        byte[] bArr4 = ji.f7831;
        int i2 = 0;
        if (Arrays.equals(bArr, bArr4)) {
            ArrayList arrayList = new ArrayList(3);
            ArrayList arrayList2 = new ArrayList(3);
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                ji.m6300(j30VarArr.length, byteArrayOutputStream2);
                int i3 = 2;
                for (j30 j30Var : j30VarArr) {
                    ji.m6297(byteArrayOutputStream2, j30Var.f7550, 4);
                    ji.m6297(byteArrayOutputStream2, j30Var.f7544, 4);
                    ji.m6297(byteArrayOutputStream2, j30Var.f7546, 4);
                    String m5603 = m5603(bArr4, j30Var.f7549, j30Var.f7548);
                    Charset charset = StandardCharsets.UTF_8;
                    int length2 = m5603.getBytes(charset).length;
                    ji.m6300(length2, byteArrayOutputStream2);
                    i3 = i3 + 14 + length2;
                    byteArrayOutputStream2.write(m5603.getBytes(charset));
                }
                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                if (i3 != byteArray.length) {
                    throw new IllegalStateException("Expected size " + i3 + ", does not match actual size " + byteArray.length);
                }
                ge3 ge3Var = new ge3(1, byteArray, false);
                byteArrayOutputStream2.close();
                arrayList.add(ge3Var);
                byteArrayOutputStream2 = new ByteArrayOutputStream();
                int i4 = 0;
                int i5 = 0;
                while (i4 < j30VarArr.length) {
                    try {
                        j30 j30Var2 = j30VarArr[i4];
                        ji.m6300(i4, byteArrayOutputStream2);
                        ji.m6300(j30Var2.f7542, byteArrayOutputStream2);
                        i5 = i5 + 4 + (j30Var2.f7542 << 1);
                        int[] iArr = j30Var2.f7547;
                        int length3 = iArr.length;
                        int i6 = i2;
                        while (i2 < length3) {
                            int i7 = iArr[i2];
                            ji.m6300(i7 - i6, byteArrayOutputStream2);
                            i2++;
                            i6 = i7;
                        }
                        i4++;
                        i2 = 0;
                    } finally {
                    }
                }
                int i8 = 2;
                byte[] byteArray2 = byteArrayOutputStream2.toByteArray();
                if (i5 != byteArray2.length) {
                    throw new IllegalStateException("Expected size " + i5 + ", does not match actual size " + byteArray2.length);
                }
                ge3 ge3Var2 = new ge3(3, byteArray2, true);
                byteArrayOutputStream2.close();
                arrayList.add(ge3Var2);
                byteArrayOutputStream2 = new ByteArrayOutputStream();
                int i9 = 0;
                int i10 = 0;
                while (i9 < j30VarArr.length) {
                    try {
                        j30 j30Var3 = j30VarArr[i9];
                        Iterator it = j30Var3.f7545.entrySet().iterator();
                        int i11 = 0;
                        while (it.hasNext()) {
                            i11 |= ((Integer) ((Map.Entry) it.next()).getValue()).intValue();
                        }
                        ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                        try {
                            m5621(byteArrayOutputStream3, i11, j30Var3);
                            byte[] byteArray3 = byteArrayOutputStream3.toByteArray();
                            byteArrayOutputStream3.close();
                            byteArrayOutputStream3 = new ByteArrayOutputStream();
                            try {
                                m5622(byteArrayOutputStream3, j30Var3);
                                byte[] byteArray4 = byteArrayOutputStream3.toByteArray();
                                byteArrayOutputStream3.close();
                                ji.m6300(i9, byteArrayOutputStream2);
                                int length4 = byteArray3.length + 2 + byteArray4.length;
                                int i12 = i10 + 6;
                                int i13 = i9;
                                ji.m6297(byteArrayOutputStream2, length4, 4);
                                ji.m6300(i11, byteArrayOutputStream2);
                                byteArrayOutputStream2.write(byteArray3);
                                byteArrayOutputStream2.write(byteArray4);
                                i10 = i12 + length4;
                                i9 = i13 + 1;
                            } finally {
                            }
                        } finally {
                        }
                    } finally {
                    }
                }
                byte[] byteArray5 = byteArrayOutputStream2.toByteArray();
                if (i10 != byteArray5.length) {
                    throw new IllegalStateException("Expected size " + i10 + ", does not match actual size " + byteArray5.length);
                }
                ge3 ge3Var3 = new ge3(4, byteArray5, true);
                byteArrayOutputStream2.close();
                arrayList.add(ge3Var3);
                long size = (arrayList.size() << 4) + 12;
                ji.m6297(byteArrayOutputStream, arrayList.size(), 4);
                int i14 = 0;
                while (i14 < arrayList.size()) {
                    ge3 ge3Var4 = (ge3) arrayList.get(i14);
                    int i15 = ge3Var4.f6156;
                    byte[] bArr5 = ge3Var4.f6155;
                    if (i15 == 1) {
                        j = 0;
                    } else if (i15 == i8) {
                        j = 1;
                    } else if (i15 == 3) {
                        j = 2;
                    } else if (i15 == 4) {
                        j = 3;
                    } else {
                        if (i15 != 5) {
                            throw null;
                        }
                        j = 4;
                    }
                    ji.m6297(byteArrayOutputStream, j, 4);
                    ji.m6297(byteArrayOutputStream, size, 4);
                    if (ge3Var4.f6157) {
                        long length5 = bArr5.length;
                        byte[] m6278 = ji.m6278(bArr5);
                        arrayList2.add(m6278);
                        length = m6278.length;
                        ji.m6297(byteArrayOutputStream, length, 4);
                        ji.m6297(byteArrayOutputStream, length5, 4);
                    } else {
                        arrayList2.add(bArr5);
                        length = bArr5.length;
                        ji.m6297(byteArrayOutputStream, length, 4);
                        ji.m6297(byteArrayOutputStream, 0L, 4);
                    }
                    size += length;
                    i14++;
                    i8 = 2;
                }
                for (int i16 = 0; i16 < arrayList2.size(); i16++) {
                    byteArrayOutputStream.write((byte[]) arrayList2.get(i16));
                }
            } finally {
                try {
                    byteArrayOutputStream2.close();
                    throw th;
                } catch (Throwable th) {
                    th.addSuppressed(th);
                }
            }
        } else {
            byte[] bArr6 = ji.f7823;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] m5578 = m5578(j30VarArr, bArr6);
                ji.m6297(byteArrayOutputStream, j30VarArr.length, 1);
                ji.m6297(byteArrayOutputStream, m5578.length, 4);
                byte[] m62782 = ji.m6278(m5578);
                ji.m6297(byteArrayOutputStream, m62782.length, 4);
                byteArrayOutputStream.write(m62782);
            } else if (Arrays.equals(bArr, bArr3)) {
                ji.m6297(byteArrayOutputStream, j30VarArr.length, 1);
                for (j30 j30Var4 : j30VarArr) {
                    int size2 = j30Var4.f7545.size() << 2;
                    String m56032 = m5603(bArr3, j30Var4.f7549, j30Var4.f7548);
                    Charset charset2 = StandardCharsets.UTF_8;
                    ji.m6300(m56032.getBytes(charset2).length, byteArrayOutputStream);
                    ji.m6300(j30Var4.f7547.length, byteArrayOutputStream);
                    ji.m6297(byteArrayOutputStream, size2, 4);
                    ji.m6297(byteArrayOutputStream, j30Var4.f7550, 4);
                    byteArrayOutputStream.write(m56032.getBytes(charset2));
                    Iterator it2 = j30Var4.f7545.keySet().iterator();
                    while (it2.hasNext()) {
                        ji.m6300(((Integer) it2.next()).intValue(), byteArrayOutputStream);
                        ji.m6300(0, byteArrayOutputStream);
                    }
                    for (int i17 : j30Var4.f7547) {
                        ji.m6300(i17, byteArrayOutputStream);
                    }
                }
            } else {
                byte[] bArr7 = ji.f7824;
                if (Arrays.equals(bArr, bArr7)) {
                    byte[] m55782 = m5578(j30VarArr, bArr7);
                    ji.m6297(byteArrayOutputStream, j30VarArr.length, 1);
                    ji.m6297(byteArrayOutputStream, m55782.length, 4);
                    byte[] m62783 = ji.m6278(m55782);
                    ji.m6297(byteArrayOutputStream, m62783.length, 4);
                    byteArrayOutputStream.write(m62783);
                } else {
                    if (!Arrays.equals(bArr, bArr2)) {
                        return false;
                    }
                    ji.m6300(j30VarArr.length, byteArrayOutputStream);
                    for (j30 j30Var5 : j30VarArr) {
                        String str = j30Var5.f7549;
                        TreeMap treeMap = j30Var5.f7545;
                        String m56033 = m5603(bArr2, str, j30Var5.f7548);
                        Charset charset3 = StandardCharsets.UTF_8;
                        ji.m6300(m56033.getBytes(charset3).length, byteArrayOutputStream);
                        ji.m6300(treeMap.size(), byteArrayOutputStream);
                        ji.m6300(j30Var5.f7547.length, byteArrayOutputStream);
                        ji.m6297(byteArrayOutputStream, j30Var5.f7550, 4);
                        byteArrayOutputStream.write(m56033.getBytes(charset3));
                        Iterator it3 = treeMap.keySet().iterator();
                        while (it3.hasNext()) {
                            ji.m6300(((Integer) it3.next()).intValue(), byteArrayOutputStream);
                        }
                        for (int i18 : j30Var5.f7547) {
                            ji.m6300(i18, byteArrayOutputStream);
                        }
                    }
                }
            }
        }
        return true;
    }

    /* renamed from: ۦۘۙ, reason: contains not printable characters */
    public static int m5608(int i2, CharSequence charSequence) {
        long charAt = charSequence.charAt(i2) | (charSequence.charAt(i2 + 1) << 16) | (charSequence.charAt(i2 + 2) << 32) | (charSequence.charAt(i2 + 3) << 48);
        long charAt2 = (charSequence.charAt(i2 + 7) << 48) | charSequence.charAt(i2 + 4) | (charSequence.charAt(i2 + 5) << 16) | (charSequence.charAt(i2 + 6) << 32);
        long j = charAt - 13511005043687472L;
        long j2 = charAt2 - 13511005043687472L;
        if ((((charAt2 + 19703549022044230L) | j2 | (charAt + 19703549022044230L) | j) & (-35747867511423104L)) != 0) {
            return -1;
        }
        return (((int) ((j * 281475406208040961L) >>> 48)) * 10000) + ((int) ((j2 * 281475406208040961L) >>> 48));
    }

    /* renamed from: ۦۘۚ, reason: contains not printable characters */
    public static void m5609(int i2, sg sgVar, dw dwVar, boolean z) {
        float f = dwVar.f4701;
        dv dvVar = dwVar.f4651;
        int m4928 = dvVar.f4621.m4928();
        dv dvVar2 = dwVar.f4650;
        int m49282 = dvVar2.f4621.m4928();
        int m4926 = dvVar.m4926() + m4928;
        int m49262 = m49282 - dvVar2.m4926();
        if (m4928 == m49282) {
            f = 0.5f;
        } else {
            m4928 = m4926;
            m49282 = m49262;
        }
        int m4940 = dwVar.m4940();
        int i3 = (m49282 - m4928) - m4940;
        if (m4928 > m49282) {
            i3 = (m4928 - m49282) - m4940;
        }
        int i4 = ((int) (i3 > 0 ? (f * i3) + 0.5f : f * i3)) + m4928;
        int i5 = i4 + m4940;
        if (m4928 > m49282) {
            i5 = i4 - m4940;
        }
        dwVar.m4959(i4, i5);
        m5593(i2 + 1, sgVar, dwVar, z);
    }

    /* renamed from: ۦۘۛ, reason: contains not printable characters */
    public static void m5610(int i2, dw dwVar, sg sgVar, dw dwVar2, boolean z) {
        float f = dwVar2.f4701;
        dv dvVar = dwVar2.f4651;
        int m4926 = dvVar.m4926() + dvVar.f4621.m4928();
        dv dvVar2 = dwVar2.f4650;
        int m4928 = dvVar2.f4621.m4928() - dvVar2.m4926();
        if (m4928 >= m4926) {
            int m4940 = dwVar2.m4940();
            if (dwVar2.f4695 != 8) {
                int i3 = dwVar2.f4632;
                if (i3 == 2) {
                    if (!(dwVar instanceof ew)) {
                        dwVar = dwVar.f4672;
                    }
                    m4940 = (int) (dwVar2.f4701 * 0.5f * dwVar.m4940());
                } else if (i3 == 0) {
                    m4940 = m4928 - m4926;
                }
                m4940 = Math.max(dwVar2.f4667, m4940);
                int i4 = dwVar2.f4661;
                if (i4 > 0) {
                    m4940 = Math.min(i4, m4940);
                }
            }
            int i5 = m4926 + ((int) ((f * ((m4928 - m4926) - m4940)) + 0.5f));
            dwVar2.m4959(i5, m4940 + i5);
            m5593(i2 + 1, sgVar, dwVar2, z);
        }
    }

    /* renamed from: ۦۘ۟, reason: contains not printable characters */
    public static final Object m5611(ac2 ac2Var, boolean z, ac2 ac2Var2, oq0 oq0Var) {
        Object atVar;
        Object m5995;
        try {
            uv2.m9564(2, oq0Var);
            atVar = oq0Var.invoke(ac2Var2, ac2Var);
        } catch (o70 e) {
            Throwable th = e.f10596;
            ac2Var.m5996(new at(false, th));
            throw th;
        } catch (Throwable th2) {
            atVar = new at(false, th2);
        }
        ux uxVar = ux.f14912;
        if (atVar == uxVar || (m5995 = ac2Var.m5995(atVar)) == b23.f2962) {
            return uxVar;
        }
        ac2Var.mo3440();
        if (m5995 instanceof at) {
            if (!z) {
                Throwable th3 = ((at) m5995).f2842;
                if ((th3 instanceof en2) && ((en2) th3).f5159 == ac2Var) {
                    if (atVar instanceof at) {
                        throw ((at) atVar).f2842;
                    }
                }
            }
            throw ((at) m5995).f2842;
        }
        atVar = b23.m3653(m5995);
        return atVar;
    }

    /* renamed from: ۦۘ۠, reason: contains not printable characters */
    public static void m5612(int i2, sg sgVar, dw dwVar) {
        float f = dwVar.f4696;
        dv dvVar = dwVar.f4652;
        int m4928 = dvVar.f4621.m4928();
        dv dvVar2 = dwVar.f4685;
        int m49282 = dvVar2.f4621.m4928();
        int m4926 = dvVar.m4926() + m4928;
        int m49262 = m49282 - dvVar2.m4926();
        if (m4928 == m49282) {
            f = 0.5f;
        } else {
            m4928 = m4926;
            m49282 = m49262;
        }
        int m4945 = dwVar.m4945();
        int i3 = (m49282 - m4928) - m4945;
        if (m4928 > m49282) {
            i3 = (m4928 - m49282) - m4945;
        }
        int i4 = (int) (i3 > 0 ? (f * i3) + 0.5f : f * i3);
        int i5 = m4928 + i4;
        int i6 = i5 + m4945;
        if (m4928 > m49282) {
            i5 = m4928 - i4;
            i6 = i5 - m4945;
        }
        dwVar.m4957(i5, i6);
        m5627(i2 + 1, sgVar, dwVar);
    }

    /* renamed from: ۦۘۡ, reason: contains not printable characters */
    public static void m5613(int i2, dw dwVar, sg sgVar, dw dwVar2) {
        float f = dwVar2.f4696;
        dv dvVar = dwVar2.f4652;
        int m4926 = dvVar.m4926() + dvVar.f4621.m4928();
        dv dvVar2 = dwVar2.f4685;
        int m4928 = dvVar2.f4621.m4928() - dvVar2.m4926();
        if (m4928 >= m4926) {
            int m4945 = dwVar2.m4945();
            if (dwVar2.f4695 != 8) {
                int i3 = dwVar2.f4633;
                if (i3 == 2) {
                    if (!(dwVar instanceof ew)) {
                        dwVar = dwVar.f4672;
                    }
                    m4945 = (int) (f * 0.5f * dwVar.m4945());
                } else if (i3 == 0) {
                    m4945 = m4928 - m4926;
                }
                m4945 = Math.max(dwVar2.f4660, m4945);
                int i4 = dwVar2.f4664;
                if (i4 > 0) {
                    m4945 = Math.min(i4, m4945);
                }
            }
            int i5 = m4926 + ((int) ((f * ((m4928 - m4926) - m4945)) + 0.5f));
            dwVar2.m4957(i5, m4945 + i5);
            m5627(i2 + 1, sgVar, dwVar2);
        }
    }

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public static j30[] m5614(FileInputStream fileInputStream, byte[] bArr, String str) {
        String str2;
        if (Arrays.equals(bArr, ji.f7823)) {
            int m6292 = (int) ji.m6292(fileInputStream, 1);
            byte[] m6291 = ji.m6291(fileInputStream, (int) ji.m6292(fileInputStream, 4), (int) ji.m6292(fileInputStream, 4));
            if (fileInputStream.read() <= 0) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m6291);
                try {
                    j30[] m5618 = m5618(byteArrayInputStream, str, m6292);
                    byteArrayInputStream.close();
                    return m5618;
                } catch (Throwable th) {
                    try {
                        byteArrayInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            str2 = "Content found after the end of file";
        } else {
            str2 = "Unsupported version";
        }
        jk.m6318(str2);
        return null;
    }

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public static j30[] m5615(ByteArrayInputStream byteArrayInputStream, int i2, j30[] j30VarArr) {
        String str;
        if (byteArrayInputStream.available() == 0) {
            return new j30[0];
        }
        if (i2 == j30VarArr.length) {
            String[] strArr = new String[i2];
            int[] iArr = new int[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                int m6292 = (int) ji.m6292(byteArrayInputStream, 2);
                iArr[i3] = (int) ji.m6292(byteArrayInputStream, 2);
                strArr[i3] = new String(ji.m6294(byteArrayInputStream, m6292), StandardCharsets.UTF_8);
            }
            for (int i4 = 0; i4 < i2; i4++) {
                j30 j30Var = j30VarArr[i4];
                if (j30Var.f7548.equals(strArr[i4])) {
                    int i5 = iArr[i4];
                    j30Var.f7542 = i5;
                    j30Var.f7547 = m5620(byteArrayInputStream, i5);
                } else {
                    str = "Order of dexfiles in metadata did not match baseline";
                }
            }
            return j30VarArr;
        }
        str = "Mismatched number of dex files found in metadata";
        jk.m6318(str);
        return null;
    }

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public static j30[] m5616(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, j30[] j30VarArr) {
        String str;
        j30 j30Var;
        if (byteArrayInputStream.available() == 0) {
            return new j30[0];
        }
        int length = j30VarArr.length;
        if (i2 == length) {
            for (int i3 = 0; i3 < i2; i3++) {
                ji.m6292(byteArrayInputStream, 2);
                String str2 = new String(ji.m6294(byteArrayInputStream, (int) ji.m6292(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
                long m6292 = ji.m6292(byteArrayInputStream, 4);
                int m62922 = (int) ji.m6292(byteArrayInputStream, 2);
                if (length > 0) {
                    int indexOf = str2.indexOf("!");
                    if (indexOf < 0) {
                        indexOf = str2.indexOf(":");
                    }
                    String substring = indexOf > 0 ? str2.substring(indexOf + 1) : str2;
                    for (int i4 = 0; i4 < length; i4++) {
                        if (j30VarArr[i4].f7548.equals(substring)) {
                            j30Var = j30VarArr[i4];
                            break;
                        }
                    }
                }
                j30Var = null;
                if (j30Var != null) {
                    j30Var.f7544 = m6292;
                    int[] m5620 = m5620(byteArrayInputStream, m62922);
                    if (Arrays.equals(bArr, ji.f7822)) {
                        j30Var.f7542 = m62922;
                        j30Var.f7547 = m5620;
                    }
                } else {
                    str = "Missing profile key: ".concat(str2);
                }
            }
            return j30VarArr;
        }
        str = "Mismatched number of dex files found in metadata";
        jk.m6318(str);
        return null;
    }

    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public static void m5617(Window window, boolean z) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            b1.m3580(window, z);
        } else {
            if (i2 >= 30) {
                b1.m3579(window, z);
                return;
            }
            View decorView = window.getDecorView();
            int systemUiVisibility = decorView.getSystemUiVisibility();
            decorView.setSystemUiVisibility(z ? systemUiVisibility & (-1793) : systemUiVisibility | 1792);
        }
    }

    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public static j30[] m5618(ByteArrayInputStream byteArrayInputStream, String str, int i2) {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new j30[0];
        }
        j30[] j30VarArr = new j30[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int m6292 = (int) ji.m6292(byteArrayInputStream, 2);
            int m62922 = (int) ji.m6292(byteArrayInputStream, 2);
            j30VarArr[i4] = new j30(str, new String(ji.m6294(byteArrayInputStream, m6292), StandardCharsets.UTF_8), ji.m6292(byteArrayInputStream, 4), m62922, (int) ji.m6292(byteArrayInputStream, 4), (int) ji.m6292(byteArrayInputStream, 4), new int[m62922], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i2) {
            j30 j30Var = j30VarArr[i5];
            int available = byteArrayInputStream.available();
            int i6 = j30Var.f7543;
            int i7 = j30Var.f7546;
            TreeMap treeMap = j30Var.f7545;
            int i8 = available - i6;
            int i9 = i3;
            while (byteArrayInputStream.available() > i8) {
                i9 += (int) ji.m6292(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(i9), 1);
                int m62923 = (int) ji.m6292(byteArrayInputStream, 2);
                while (m62923 > 0) {
                    ji.m6292(byteArrayInputStream, 2);
                    int m62924 = (int) ji.m6292(byteArrayInputStream, 1);
                    if (m62924 != 6 && m62924 != 7) {
                        while (m62924 > 0) {
                            ji.m6292(byteArrayInputStream, 1);
                            int i10 = i3;
                            int i11 = i5;
                            for (int m62925 = (int) ji.m6292(byteArrayInputStream, 1); m62925 > 0; m62925--) {
                                ji.m6292(byteArrayInputStream, 2);
                            }
                            m62924--;
                            i3 = i10;
                            i5 = i11;
                        }
                    }
                    m62923--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i12 = i3;
            int i13 = i5;
            if (byteArrayInputStream.available() != i8) {
                jk.m6318("Read too much data during profile line parse");
                return null;
            }
            j30Var.f7547 = m5620(byteArrayInputStream, j30Var.f7542);
            BitSet valueOf = BitSet.valueOf(ji.m6294(byteArrayInputStream, (((i7 << 1) + 7) & (-8)) / 8));
            for (int i14 = i12; i14 < i7; i14++) {
                int i15 = valueOf.get(i14) ? 2 : i12;
                if (valueOf.get(i14 + i7)) {
                    i15 |= 4;
                }
                if (i15 != 0) {
                    Integer num = (Integer) treeMap.get(Integer.valueOf(i14));
                    if (num == null) {
                        num = Integer.valueOf(i12);
                    }
                    treeMap.put(Integer.valueOf(i14), Integer.valueOf(i15 | num.intValue()));
                }
            }
            i5 = i13 + 1;
            i3 = i12;
        }
        return j30VarArr;
    }

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public static j30[] m5619(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, j30[] j30VarArr) {
        String str;
        byte[] bArr3 = ji.f7826;
        if (!Arrays.equals(bArr, bArr3)) {
            if (Arrays.equals(bArr, ji.f7825)) {
                int m6292 = (int) ji.m6292(fileInputStream, 2);
                byte[] m6291 = ji.m6291(fileInputStream, (int) ji.m6292(fileInputStream, 4), (int) ji.m6292(fileInputStream, 4));
                if (fileInputStream.read() <= 0) {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(m6291);
                    try {
                        j30[] m5616 = m5616(byteArrayInputStream, bArr2, m6292, j30VarArr);
                        byteArrayInputStream.close();
                        return m5616;
                    } catch (Throwable th) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                str = "Content found after the end of file";
            }
            str = "Unsupported meta version";
        } else if (Arrays.equals(ji.f7831, bArr2)) {
            str = "Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher";
        } else {
            if (Arrays.equals(bArr, bArr3)) {
                int m62922 = (int) ji.m6292(fileInputStream, 1);
                byte[] m62912 = ji.m6291(fileInputStream, (int) ji.m6292(fileInputStream, 4), (int) ji.m6292(fileInputStream, 4));
                if (fileInputStream.read() <= 0) {
                    ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(m62912);
                    try {
                        j30[] m5615 = m5615(byteArrayInputStream2, m62922, j30VarArr);
                        byteArrayInputStream2.close();
                        return m5615;
                    } catch (Throwable th3) {
                        try {
                            byteArrayInputStream2.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                str = "Content found after the end of file";
            }
            str = "Unsupported meta version";
        }
        jk.m6318(str);
        return null;
    }

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public static int[] m5620(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += (int) ji.m6292(byteArrayInputStream, 2);
            iArr[i4] = i3;
        }
        return iArr;
    }

    /* renamed from: ۦۙۛ, reason: contains not printable characters */
    public static void m5621(ByteArrayOutputStream byteArrayOutputStream, int i2, j30 j30Var) {
        int i3 = j30Var.f7546;
        byte[] bArr = new byte[(((Integer.bitCount(i2 & (-2)) * i3) + 7) & (-8)) / 8];
        for (Map.Entry entry : j30Var.f7545.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (i5 != 1 && (i5 & i2) != 0) {
                    if ((i5 & intValue2) == i5) {
                        int i6 = (i4 * i3) + intValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public static void m5622(ByteArrayOutputStream byteArrayOutputStream, j30 j30Var) {
        int i2 = 0;
        for (Map.Entry entry : j30Var.f7545.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                ji.m6300(intValue - i2, byteArrayOutputStream);
                ji.m6300(0, byteArrayOutputStream);
                i2 = intValue;
            }
        }
    }

    /* renamed from: ۦۙۥ, reason: contains not printable characters */
    public static final Object m5623(long j, fp fpVar, tu tuVar) {
        long j2;
        long m5529;
        long m3626;
        hq hqVar = gd0.f6101;
        boolean z = j > 0;
        if (z) {
            long m9586 = uv2.m9586(999999L, id0.NANOSECONDS);
            int i2 = ((int) j) & 1;
            if (i2 == (((int) m9586) & 1)) {
                long j3 = j >> 1;
                long j4 = m9586 >> 1;
                if (i2 == 0) {
                    long j5 = j3 + j4;
                    if (-4611686018426999999L > j5 || j5 >= 4611686018427000000L) {
                        m3626 = j5 / 1000000;
                        m5529 = uv2.m9553(m3626);
                    } else {
                        m5529 = j5 << 1;
                        int i3 = hd0.f6588;
                    }
                } else {
                    long m9567 = uv2.m9567(j3, j4);
                    if (m9567 == 9223372036854759646L) {
                        jk.m6316("Summing infinite durations of different signs yields an undefined result.");
                        return null;
                    }
                    if (m9567 == 4611686018427387903L || m9567 == -4611686018427387903L) {
                        m5529 = uv2.m9553(m9567);
                    } else if (-4611686018426L > m9567 || m9567 >= 4611686018427L) {
                        m3626 = b23.m3626(m9567, -4611686018427387903L, 4611686018427387903L);
                        m5529 = uv2.m9553(m3626);
                    } else {
                        m5529 = (m9567 * 1000000) << 1;
                        int i32 = hd0.f6588;
                    }
                }
            } else {
                m5529 = i2 == 1 ? gd0.m5529(j >> 1, m9586 >> 1) : gd0.m5529(m9586 >> 1, j >> 1);
            }
            j2 = ((((int) m5529) & 1) != 1 || m5529 == gd0.f6102 || m5529 == gd0.f6103) ? gd0.m5528(m5529, id0.MILLISECONDS) : m5529 >> 1;
        } else {
            if (z) {
                jw0.m6365();
                return null;
            }
            j2 = 0;
        }
        if (j2 <= 0) {
            throw new en2("Timed out immediately", null);
        }
        fn2 fn2Var = new fn2(j2, tuVar);
        bd3.m3755(fn2Var, true, new y70(m5599(fn2Var.f2668.getContext()).mo5375(fn2Var.f5687, fn2Var, fn2Var.f14319)));
        return m5611(fn2Var, false, fn2Var, fpVar);
    }

    /* renamed from: ۦۙۦ, reason: contains not printable characters */
    public static BiometricPrompt.CryptoObject m5624(th thVar) {
        KeyAgreement keyAgreement;
        PresentationSession presentationSession;
        IdentityCredential identityCredential;
        if (thVar != null) {
            Cipher cipher = thVar.f14077;
            if (cipher != null) {
                return i7.m6057(cipher);
            }
            Signature signature = thVar.f14078;
            if (signature != null) {
                return i7.m6058(signature);
            }
            Mac mac = thVar.f14079;
            if (mac != null) {
                return i7.m6059(mac);
            }
            int i2 = Build.VERSION.SDK_INT;
            if (i2 >= 30 && (identityCredential = thVar.f14073) != null) {
                return b1.m3593(identityCredential);
            }
            if (i2 >= 33 && (presentationSession = thVar.f14074) != null) {
                return c1.m3892(presentationSession);
            }
            if (i2 >= 36 && ky.m6639() >= 3600001 && (keyAgreement = thVar.f14075) != null) {
                return my.m7336(keyAgreement);
            }
            if (i2 >= 35) {
                long j = thVar.f14076;
                if (j != 0) {
                    return ly.m7046(j);
                }
            }
        }
        return null;
    }

    /* renamed from: ۦۙۧ, reason: contains not printable characters */
    public static void m5625(ByteArrayOutputStream byteArrayOutputStream, j30 j30Var) {
        m5622(byteArrayOutputStream, j30Var);
        int i2 = j30Var.f7546;
        int[] iArr = j30Var.f7547;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            ji.m6300(i5 - i4, byteArrayOutputStream);
            i3++;
            i4 = i5;
        }
        byte[] bArr = new byte[(((i2 << 1) + 7) & (-8)) / 8];
        for (Map.Entry entry : j30Var.f7545.entrySet()) {
            int intValue = ((Integer) entry.getKey()).intValue();
            int intValue2 = ((Integer) entry.getValue()).intValue();
            if ((intValue2 & 2) != 0) {
                int i6 = intValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (intValue % 8)));
            }
            if ((intValue2 & 4) != 0) {
                int i7 = intValue + i2;
                int i8 = i7 / 8;
                bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    /* renamed from: ۦۙۨ, reason: contains not printable characters */
    public static void m5626(ByteArrayOutputStream byteArrayOutputStream, j30 j30Var, String str) {
        Charset charset = StandardCharsets.UTF_8;
        ji.m6300(str.getBytes(charset).length, byteArrayOutputStream);
        ji.m6300(j30Var.f7542, byteArrayOutputStream);
        ji.m6297(byteArrayOutputStream, j30Var.f7543, 4);
        ji.m6297(byteArrayOutputStream, j30Var.f7550, 4);
        ji.m6297(byteArrayOutputStream, j30Var.f7546, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    /* JADX WARN: Type inference failed for: r12v8, types: [java.lang.Object, i.rg] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.lang.Object, i.rg] */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.lang.Object, i.rg] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.lang.Object, i.rg] */
    /* renamed from: ۦۙ۫, reason: contains not printable characters */
    public static void m5627(int i2, sg sgVar, dw dwVar) {
        boolean z;
        dv dvVar;
        dv dvVar2;
        float f;
        dv dvVar3;
        dv dvVar4;
        if (dwVar.f4635) {
            return;
        }
        if (!(dwVar instanceof ew) && dwVar.m4967() && m5586(dwVar)) {
            ew.m5212(dwVar, sgVar, new Object());
        }
        dv mo4951 = dwVar.mo4951(3);
        dv mo49512 = dwVar.mo4951(5);
        int m4928 = mo4951.m4928();
        int m49282 = mo49512.m4928();
        HashSet hashSet = mo4951.f4627;
        cw cwVar = cw.f3901;
        if (hashSet != null && mo4951.f4628) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                dv dvVar5 = (dv) it.next();
                dw dwVar2 = dvVar5.f4622;
                int i3 = i2 + 1;
                boolean m5586 = m5586(dwVar2);
                dv dvVar6 = dwVar2.f4652;
                dv dvVar7 = dwVar2.f4685;
                if (dwVar2.m4967() && m5586) {
                    f = 0.0f;
                    ew.m5212(dwVar2, sgVar, new Object());
                } else {
                    f = 0.0f;
                }
                boolean z2 = (dvVar5 == dvVar6 && (dvVar4 = dvVar7.f4621) != null && dvVar4.f4628) || (dvVar5 == dvVar7 && (dvVar3 = dvVar6.f4621) != null && dvVar3.f4628);
                cw cwVar2 = dwVar2.f4674[1];
                if (cwVar2 != cwVar || m5586) {
                    if (!dwVar2.m4967()) {
                        if (dvVar5 == dvVar6 && dvVar7.f4621 == null) {
                            int m4926 = dvVar6.m4926() + m4928;
                            dwVar2.m4957(m4926, dwVar2.m4945() + m4926);
                        } else if (dvVar5 == dvVar7 && dvVar6.f4621 == null) {
                            int m49262 = m4928 - dvVar7.m4926();
                            dwVar2.m4957(m49262 - dwVar2.m4945(), m49262);
                        } else if (z2 && !dwVar2.m4970()) {
                            m5612(i3, sgVar, dwVar2);
                        }
                        m5627(i3, sgVar, dwVar2);
                    }
                } else if (cwVar2 == cwVar && dwVar2.f4664 >= 0 && dwVar2.f4660 >= 0 && (dwVar2.f4695 == 8 || (dwVar2.f4633 == 0 && dwVar2.f4677 == f))) {
                    if (!dwVar2.m4970() && !dwVar2.f4654 && z2 && !dwVar2.m4970()) {
                        m5613(i3, dwVar, sgVar, dwVar2);
                    }
                }
            }
        }
        boolean z3 = true;
        z3 = true;
        z3 = true;
        if (dwVar instanceof ps0) {
            return;
        }
        HashSet hashSet2 = mo49512.f4627;
        if (hashSet2 != null && mo49512.f4628) {
            Iterator it2 = hashSet2.iterator();
            while (it2.hasNext()) {
                dv dvVar8 = (dv) it2.next();
                dw dwVar3 = dvVar8.f4622;
                int i4 = i2 + 1;
                boolean m55862 = m5586(dwVar3);
                dv dvVar9 = dwVar3.f4652;
                dv dvVar10 = dwVar3.f4685;
                if (dwVar3.m4967() && m55862) {
                    ew.m5212(dwVar3, sgVar, new Object());
                }
                boolean z4 = (dvVar8 == dvVar9 && (dvVar2 = dvVar10.f4621) != null && dvVar2.f4628) || (dvVar8 == dvVar10 && (dvVar = dvVar9.f4621) != null && dvVar.f4628);
                cw cwVar3 = dwVar3.f4674[1];
                if (cwVar3 != cwVar || m55862) {
                    if (!dwVar3.m4967()) {
                        if (dvVar8 == dvVar9 && dvVar10.f4621 == null) {
                            int m49263 = dvVar9.m4926() + m49282;
                            dwVar3.m4957(m49263, dwVar3.m4945() + m49263);
                        } else if (dvVar8 == dvVar10 && dvVar9.f4621 == null) {
                            int m49264 = m49282 - dvVar10.m4926();
                            dwVar3.m4957(m49264 - dwVar3.m4945(), m49264);
                        } else if (z4 && !dwVar3.m4970()) {
                            m5612(i4, sgVar, dwVar3);
                        }
                        m5627(i4, sgVar, dwVar3);
                    }
                } else if (cwVar3 == cwVar && dwVar3.f4664 >= 0 && dwVar3.f4660 >= 0 && (dwVar3.f4695 == 8 || (dwVar3.f4633 == 0 && dwVar3.f4677 == 0.0f))) {
                    if (!dwVar3.m4970() && !dwVar3.f4654 && z4 && !dwVar3.m4970()) {
                        m5613(i4, dwVar, sgVar, dwVar3);
                    }
                }
            }
        }
        dv mo49513 = dwVar.mo4951(6);
        if (mo49513.f4627 != null && mo49513.f4628) {
            int m49283 = mo49513.m4928();
            Iterator it3 = mo49513.f4627.iterator();
            while (it3.hasNext()) {
                dv dvVar11 = (dv) it3.next();
                dw dwVar4 = dvVar11.f4622;
                int i5 = i2 + 1;
                boolean m55863 = m5586(dwVar4);
                dv dvVar12 = dwVar4.f4684;
                if (dwVar4.m4967() && m55863) {
                    ew.m5212(dwVar4, sgVar, new Object());
                }
                if ((dwVar4.f4674[z3 ? 1 : 0] != cwVar || m55863) && !dwVar4.m4967() && dvVar11 == dvVar12) {
                    int m49265 = dvVar11.m4926() + m49283;
                    if (dwVar4.f4656) {
                        int i6 = m49265 - dwVar4.f4668;
                        int i7 = dwVar4.f4676 + i6;
                        dwVar4.f4671 = i6;
                        dwVar4.f4652.m4925(i6);
                        dwVar4.f4685.m4925(i7);
                        dvVar12.m4925(m49265);
                        z = z3 ? 1 : 0;
                        dwVar4.f4637 = z;
                    } else {
                        z = z3 ? 1 : 0;
                    }
                    m5627(i5, sgVar, dwVar4);
                } else {
                    z = z3 ? 1 : 0;
                }
                z3 = z;
            }
        }
        dwVar.f4635 = z3;
    }

    /* renamed from: ۦۙ۬, reason: contains not printable characters */
    public static void m5628(String str, String str2) {
        synchronized (f6196) {
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public abstract String mo5629(byte[] bArr, int i2, int i3);

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public abstract int mo5630(String str, byte[] bArr, int i2, int i3);

    @Override // i.qf2
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public float mo5631(ViewGroup viewGroup, View view) {
        return view.getTranslationY();
    }

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public abstract boolean mo5632();

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public abstract InputFilter[] mo5633(InputFilter[] inputFilterArr);

    /* renamed from: ۦۘۜ, reason: contains not printable characters */
    public abstract void mo5634(boolean z);

    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public abstract void mo5635(boolean z);

    /* renamed from: ۦۙۤ, reason: contains not printable characters */
    public abstract TransformationMethod mo5636(TransformationMethod transformationMethod);
}
