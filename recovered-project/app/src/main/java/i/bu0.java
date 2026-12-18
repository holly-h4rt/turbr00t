package i;

import android.os.Bundle;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class bu0 implements li1, hi1, tv2, ji1, ki1, sy1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f3424;

    public bu0(int i2) {
        this.f3424 = 6;
    }

    public /* synthetic */ bu0(int i2, byte b) {
        this.f3424 = i2;
    }

    public bu0(l12 l12Var) {
        this.f3424 = 24;
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    private final void m3832(mi1 mi1Var, CharSequence charSequence) {
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    private final void m3833(int i2, Object obj) {
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public static String m3834(StackTraceElement stackTraceElement) {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(stackTraceElement.getClassName());
        sb.append(".");
        sb.append(stackTraceElement.getMethodName());
        if (stackTraceElement.isNativeMethod()) {
            str = "(Native Method)";
        } else if (stackTraceElement.getFileName() == null || stackTraceElement.getFileName().length() <= 0) {
            str = "(Unknown Source)";
        } else {
            sb.append("(");
            sb.append(stackTraceElement.getFileName());
            if (stackTraceElement.getLineNumber() >= 0) {
                sb.append(":");
                sb.append(stackTraceElement.getLineNumber());
            }
            str = ")";
        }
        sb.append(str);
        return sb.toString();
    }

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public static zu1 m3835(File file) {
        String str = zu1.f17489;
        String file2 = file.toString();
        file2.getClass();
        return m3837(file2);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    private final void m3836(mi1 mi1Var, m30 m30Var) {
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public static zu1 m3837(String str) {
        str.getClass();
        xl xlVar = c.f3509;
        ?? obj = new Object();
        obj.m10406(str);
        return c.m3877(obj, false);
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public static qz1 m3838(String str) {
        if (str.equals("http/1.0")) {
            return qz1.HTTP_1_0;
        }
        if (str.equals("http/1.1")) {
            return qz1.HTTP_1_1;
        }
        if (str.equals("h2_prior_knowledge")) {
            return qz1.H2_PRIOR_KNOWLEDGE;
        }
        if (str.equals("h2")) {
            return qz1.HTTP_2;
        }
        if (str.equals("spdy/3.1")) {
            return qz1.SPDY_3;
        }
        if (str.equals("quic")) {
            return qz1.QUIC;
        }
        if (jj2.m6307(str, "h3", false)) {
            return qz1.HTTP_3;
        }
        vk0.m9708("Unexpected protocol: ".concat(str));
        return null;
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    private final void m3839(mi1 mi1Var, CharSequence charSequence) {
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    private final void m3840(mi1 mi1Var, CharSequence charSequence) {
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final boolean m3841(zu1 zu1Var) {
        zu1 zu1Var2 = p52.f11500;
        xl xlVar = zu1Var.f17490;
        int m9925 = xl.m9925(xlVar, c.f3512);
        if (m9925 == -1) {
            m9925 = xl.m9925(zu1Var.f17490, c.f3511);
        }
        if (m9925 != -1) {
            xlVar = xl.m9926(xlVar, m9925 + 1, 0, 2);
        } else if (zu1Var.m10426() != null && xlVar.mo9134() == 2) {
            xlVar = xl.f16322;
        }
        return !jj2.m6306(xlVar.m9928(), ".class", true);
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final void m3842(List list, StringBuilder sb) {
        p21 m3651 = b23.m3651(b23.m3648(0, list.size()), 2);
        int i2 = m3651.f11475;
        int i3 = m3651.f11476;
        int i4 = m3651.f11477;
        if ((i4 <= 0 || i2 > i3) && (i4 >= 0 || i3 > i2)) {
            return;
        }
        while (true) {
            String str = (String) list.get(i2);
            String str2 = (String) list.get(i2 + 1);
            if (i2 > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i2 == i3) {
                return;
            } else {
                i2 += i4;
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static byte[] m3843(List list) {
        list.getClass();
        ?? obj = new Object();
        Iterator it = m3845(list).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            obj.m10413(str.length());
            obj.m10406(str);
        }
        return obj.m10401(obj.f17356);
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static bu0 m3844(d41[] d41VarArr) {
        int length = d41VarArr.length;
        if (length > 31) {
            throw new IllegalArgumentException(String.format("Can not use type `%s` with JacksonFeatureSet: too many entries (%d > 31)", d41VarArr[0].getClass().getName(), Integer.valueOf(length)));
        }
        int i2 = 0;
        for (d41 d41Var : d41VarArr) {
            if (d41Var.mo4201()) {
                i2 |= d41Var.mo4200();
            }
        }
        return new bu0(i2);
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static ArrayList m3845(List list) {
        list.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((qz1) obj) != qz1.HTTP_1_0) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(nr.m7566(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((qz1) it.next()).f12625);
        }
        return arrayList2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String m3846(xl xlVar, xl[] xlVarArr, int i2) {
        int i3;
        boolean z;
        int i4;
        int i5;
        sz1 sz1Var = sz1.f13682;
        int mo9134 = xlVar.mo9134();
        int i6 = 0;
        while (i6 < mo9134) {
            int i7 = (i6 + mo9134) / 2;
            while (i7 > -1 && xlVar.mo9135(i7) != 10) {
                i7--;
            }
            int i8 = i7 + 1;
            int i9 = 1;
            while (true) {
                i3 = i8 + i9;
                if (xlVar.mo9135(i3) == 10) {
                    break;
                }
                i9++;
            }
            int i10 = i3 - i8;
            int i11 = i2;
            boolean z2 = false;
            int i12 = 0;
            int i13 = 0;
            while (true) {
                if (z2) {
                    i4 = 46;
                    z = false;
                } else {
                    byte mo9135 = xlVarArr[i11].mo9135(i12);
                    byte[] bArr = te3.f14049;
                    int i14 = mo9135 & 255;
                    z = z2;
                    i4 = i14;
                }
                byte mo91352 = xlVar.mo9135(i8 + i13);
                byte[] bArr2 = te3.f14049;
                i5 = i4 - (mo91352 & 255);
                if (i5 != 0) {
                    break;
                }
                i13++;
                i12++;
                if (i13 == i10) {
                    break;
                }
                if (xlVarArr[i11].mo9134() != i12) {
                    z2 = z;
                } else {
                    if (i11 == xlVarArr.length - 1) {
                        break;
                    }
                    i11++;
                    i12 = -1;
                    z2 = true;
                }
            }
            if (i5 >= 0) {
                if (i5 <= 0) {
                    int i15 = i10 - i13;
                    int mo91342 = xlVarArr[i11].mo9134() - i12;
                    int length = xlVarArr.length;
                    for (int i16 = i11 + 1; i16 < length; i16++) {
                        mo91342 += xlVarArr[i16].mo9134();
                    }
                    if (mo91342 >= i15) {
                        if (mo91342 <= i15) {
                            return xlVar.mo9131(i8, i10 + i8).mo9129(yp.f16917);
                        }
                    }
                }
                i6 = i3 + 1;
            }
            mo9134 = i7;
        }
        return null;
    }

    @Override // i.li1
    public void onClick(mi1 mi1Var, m30 m30Var) {
        int i2 = this.f3424;
        if (i2 == 0 || i2 == 8) {
            mi1Var.dismiss();
        }
    }

    @Override // i.hi1
    public void onInput(mi1 mi1Var, CharSequence charSequence) {
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0004. Please report as an issue. */
    public String toString() {
        String num;
        Class cls;
        switch (this.f3424) {
            case 27:
                int hashCode = hashCode();
                y21.m9977(16);
                num = Integer.toString(hashCode, 16);
                num.getClass();
                cls = ob2.class;
                return vs1.m9730("CreationExtras.Key@", num, "<", a42.f2510.getOrCreateKotlinClass(cls).getSimpleName(), ">");
            case 28:
                int hashCode2 = hashCode();
                y21.m9977(16);
                num = Integer.toString(hashCode2, 16);
                num.getClass();
                cls = z63.class;
                return vs1.m9730("CreationExtras.Key@", num, "<", a42.f2510.getOrCreateKotlinClass(cls).getSimpleName(), ">");
            case 29:
                int hashCode3 = hashCode();
                y21.m9977(16);
                num = Integer.toString(hashCode3, 16);
                num.getClass();
                cls = Bundle.class;
                return vs1.m9730("CreationExtras.Key@", num, "<", a42.f2510.getOrCreateKotlinClass(cls).getSimpleName(), ">");
            default:
                return super.toString();
        }
    }

    @Override // i.ji1
    /* renamed from: ۦۖۢ */
    public boolean mo2111(mi1 mi1Var, Integer[] numArr, CharSequence[] charSequenceArr) {
        return false;
    }

    @Override // i.tv2
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public Object mo3847(float f, Number number, Number number2) {
        return Integer.valueOf((int) ((f * (((Integer) number2).intValue() - r0)) + ((Integer) number).intValue()));
    }

    @Override // i.sy1
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public void mo3848(int i2, Object obj) {
        if (this.f3424 != 18) {
            if (i2 == 6 || i2 == 7 || i2 == 8) {
            }
        }
    }

    @Override // i.ki1
    /* renamed from: ۦۖ۬ */
    public boolean mo1157(mi1 mi1Var, View view, int i2, CharSequence charSequence) {
        return false;
    }
}
