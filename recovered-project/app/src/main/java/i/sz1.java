package i;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.IDN;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class sz1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ma f13685;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final xl f13683 = new xl(Arrays.copyOf(new byte[]{42}, 1));

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final List f13684 = qe3.m8502("*");

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final sz1 f13682 = new sz1(new ma());

    public sz1(ma maVar) {
        this.f13685 = maVar;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static List m9209(String str) {
        List m3999 = cj2.m3999(str, new char[]{'.'});
        return y21.m9980(lr.m6846(m3999), "") ? lr.m6822(m3999) : m3999;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0023, code lost:
    
        if (r1 != false) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0144  */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m9210(String str) {
        String str2;
        String str3;
        String str4;
        List m3999;
        String unicode = IDN.toUnicode(str);
        unicode.getClass();
        List m9209 = m9209(unicode);
        ma maVar = this.f13685;
        AtomicBoolean atomicBoolean = (AtomicBoolean) maVar.f9495;
        if (atomicBoolean.get() || !atomicBoolean.compareAndSet(false, true)) {
            try {
                ((CountDownLatch) maVar.f9497).await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                if (((xl) maVar.f9496) != null) {
                }
            }
            if (((xl) maVar.f9496) != null) {
                StringBuilder sb = new StringBuilder("Unable to load ");
                sb.append(maVar.f9493);
                sb.append(" resource.");
                IllegalStateException illegalStateException = new IllegalStateException(sb.toString());
                illegalStateException.initCause((IOException) maVar.f9492);
                throw illegalStateException;
            }
            int size = m9209.size();
            xl[] xlVarArr = new xl[size];
            for (int i2 = 0; i2 < size; i2++) {
                xl xlVar = xl.f16322;
                xlVarArr[i2] = p12.m8025((String) m9209.get(i2));
            }
            int i3 = 0;
            while (true) {
                if (i3 >= size) {
                    str2 = null;
                    break;
                }
                xl xlVar2 = (xl) maVar.f9496;
                if (xlVar2 == null) {
                    break;
                }
                str2 = bu0.m3846(xlVar2, xlVarArr, i3);
                if (str2 != null) {
                    break;
                }
                i3++;
            }
            if (size > 1) {
                xl[] xlVarArr2 = (xl[]) xlVarArr.clone();
                int length = xlVarArr2.length - 1;
                for (int i4 = 0; i4 < length; i4++) {
                    xlVarArr2[i4] = f13683;
                    xl xlVar3 = (xl) maVar.f9496;
                    if (xlVar3 == null) {
                        y21.m10008("bytes");
                        throw null;
                    }
                    str3 = bu0.m3846(xlVar3, xlVarArr2, i4);
                    if (str3 != null) {
                        break;
                    }
                }
            }
            str3 = null;
            if (str3 != null) {
                int i5 = size - 1;
                for (int i6 = 0; i6 < i5; i6++) {
                    xl xlVar4 = (xl) maVar.f9491;
                    if (xlVar4 == null) {
                        y21.m10008("exceptionBytes");
                        throw null;
                    }
                    str4 = bu0.m3846(xlVar4, xlVarArr, i6);
                    if (str4 != null) {
                        break;
                    }
                }
            }
            str4 = null;
            if (str4 != null) {
                m3999 = cj2.m3999("!".concat(str4), new char[]{'.'});
            } else if (str2 == null && str3 == null) {
                m3999 = f13684;
            } else {
                xf0 xf0Var = xf0.f16260;
                List m39992 = str2 != null ? cj2.m3999(str2, new char[]{'.'}) : xf0Var;
                m3999 = str3 != null ? cj2.m3999(str3, new char[]{'.'}) : xf0Var;
                if (m39992.size() > m3999.size()) {
                    m3999 = m39992;
                }
            }
            if (m9209.size() == m3999.size() && ((String) m3999.get(0)).charAt(0) != '!') {
                return null;
            }
            char charAt = ((String) m3999.get(0)).charAt(0);
            int size2 = m9209.size();
            int size3 = m3999.size();
            if (charAt != '!') {
                size3++;
            }
            return ed2.m5115(ed2.m5119(new ia(m9209(str), 1), size2 - size3), ".");
        }
        boolean z = false;
        while (true) {
            try {
                try {
                    try {
                        maVar.m7200();
                        break;
                    } catch (Throwable th) {
                        if (z) {
                            Thread.currentThread().interrupt();
                        }
                        throw th;
                    }
                } catch (IOException e) {
                    maVar.f9492 = e;
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                }
            } catch (InterruptedIOException unused2) {
                Thread.interrupted();
                z = true;
            }
        }
    }
}
