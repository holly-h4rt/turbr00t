package i;

import android.support.v4.media.session.PlaybackStateCompat;
import j$.util.DesugarTimeZone;
import java.io.InterruptedIOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ve3 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String f15212;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final TimeZone f15213;

    static {
        TimeZone timeZone = DesugarTimeZone.getTimeZone("GMT");
        timeZone.getClass();
        f15213 = timeZone;
        f15212 = cj2.m4001(cj2.m4000(rr1.class.getName(), "okhttp3."), "Client");
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final long m9663(v52 v52Var) {
        String m6156 = v52Var.f15008.m6156("Content-Length");
        if (m6156 != null) {
            byte[] bArr = te3.f14049;
            try {
                return Long.parseLong(m6156);
            } catch (NumberFormatException unused) {
            }
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v3, types: [i.zk, java.lang.Object] */
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public static final boolean m9664(fg2 fg2Var, int i2) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        timeUnit.getClass();
        long nanoTime = System.nanoTime();
        long mo4871 = fg2Var.timeout().mo4868() ? fg2Var.timeout().mo4871() - nanoTime : Long.MAX_VALUE;
        fg2Var.timeout().mo4016(Math.min(mo4871, timeUnit.toNanos(i2)) + nanoTime);
        try {
            ?? obj = new Object();
            while (fg2Var.mo3602(obj, PlaybackStateCompat.ACTION_PLAY_FROM_URI) != -1) {
                obj.skip(obj.f17356);
            }
            dn2 timeout = fg2Var.timeout();
            if (mo4871 == Long.MAX_VALUE) {
                timeout.mo4870();
                return true;
            }
            timeout.mo4016(nanoTime + mo4871);
            return true;
        } catch (InterruptedIOException unused) {
            dn2 timeout2 = fg2Var.timeout();
            if (mo4871 == Long.MAX_VALUE) {
                timeout2.mo4870();
            } else {
                timeout2.mo4016(nanoTime + mo4871);
            }
            return false;
        } catch (Throwable th) {
            dn2 timeout3 = fg2Var.timeout();
            if (mo4871 == Long.MAX_VALUE) {
                timeout3.mo4870();
            } else {
                timeout3.mo4016(nanoTime + mo4871);
            }
            throw th;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final String m9665(String str, Object... objArr) {
        Locale locale = Locale.US;
        Object[] copyOf = Arrays.copyOf(objArr, objArr.length);
        return String.format(locale, str, Arrays.copyOf(copyOf, copyOf.length));
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public static final List m9666(List list) {
        List unmodifiableList;
        list.getClass();
        if (list.isEmpty()) {
            return xf0.f16260;
        }
        if (list.size() == 1) {
            unmodifiableList = Collections.singletonList(list.get(0));
        } else {
            Object[] array = list.toArray();
            array.getClass();
            List asList = Arrays.asList(array);
            asList.getClass();
            unmodifiableList = Collections.unmodifiableList(asList);
        }
        unmodifiableList.getClass();
        return unmodifiableList;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final List m9667(Object[] objArr) {
        int length;
        List unmodifiableList;
        if (objArr == null || (length = objArr.length) == 0) {
            return xf0.f16260;
        }
        if (length == 1) {
            unmodifiableList = Collections.singletonList(objArr[0]);
        } else {
            Object[] objArr2 = (Object[]) objArr.clone();
            objArr2.getClass();
            List asList = Arrays.asList(objArr2);
            asList.getClass();
            unmodifiableList = Collections.unmodifiableList(asList);
        }
        unmodifiableList.getClass();
        return unmodifiableList;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static final it0 m9668(List list) {
        ArrayList arrayList = new ArrayList(20);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bt0 bt0Var = (bt0) it.next();
            xl xlVar = bt0Var.f3417;
            xl xlVar2 = bt0Var.f3416;
            String m9928 = xlVar.m9928();
            String m99282 = xlVar2.m9928();
            arrayList.add(m9928);
            arrayList.add(cj2.m3992(m99282).toString());
        }
        return new it0((String[]) arrayList.toArray(new String[0]));
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public static final String m9669(tw0 tw0Var, boolean z) {
        tw0Var.getClass();
        int i2 = tw0Var.f14277;
        String str = tw0Var.f14279;
        if (cj2.m3985(":", str)) {
            str = "[" + str + ']';
        }
        if (!z) {
            String str2 = tw0Var.f14283;
            str2.getClass();
            if (i2 == (str2.equals("http") ? 80 : str2.equals("https") ? 443 : -1)) {
                return str;
            }
        }
        return str + ':' + i2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final int m9670(String str, long j, TimeUnit timeUnit) {
        String str2;
        timeUnit.getClass();
        if (j < 0) {
            throw new IllegalStateException(str.concat(" < 0").toString());
        }
        long millis = timeUnit.toMillis(j);
        if (millis > 2147483647L) {
            str2 = " too large";
        } else {
            if (millis != 0 || j <= 0) {
                return (int) millis;
            }
            str2 = " too small";
        }
        jk.m6317(str.concat(str2));
        return 0;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final boolean m9671(tw0 tw0Var, tw0 tw0Var2) {
        tw0Var.getClass();
        tw0Var2.getClass();
        return y21.m9980(tw0Var.f14279, tw0Var2.f14279) && tw0Var.f14277 == tw0Var2.f14277 && y21.m9980(tw0Var.f14283, tw0Var2.f14283);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final void m9672(Socket socket) {
        socket.getClass();
        try {
            socket.close();
        } catch (AssertionError e) {
            throw e;
        } catch (RuntimeException e2) {
            if (!y21.m9980(e2.getMessage(), "bio == null")) {
                throw e2;
            }
        } catch (Exception unused) {
        }
    }
}
