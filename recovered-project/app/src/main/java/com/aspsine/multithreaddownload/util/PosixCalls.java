package com.aspsine.multithreaddownload.util;

import android.system.OsConstants;
import com.frostwire.jlibtorrent.swig.posix_stat_t;
import com.frostwire.jlibtorrent.swig.posix_wrapper;
import i.lx0;
import java.io.File;
import java.nio.charset.StandardCharsets;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class PosixCalls extends posix_wrapper {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static volatile boolean f1806;

    private static native void releaseFopen(byte[] bArr);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static void m2665(String str) {
        if (!f1806 || str == null) {
            return;
        }
        try {
            releaseFopen(str.getBytes(StandardCharsets.UTF_8));
        } catch (Throwable unused) {
        }
    }

    @Override // com.frostwire.jlibtorrent.swig.posix_wrapper
    public final int mkdir(String str, int i2) {
        try {
            if (new lx0(str).m7027()) {
                return 0;
            }
        } catch (Throwable unused) {
        }
        return super.mkdir(str, i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0035, code lost:
    
        if ((android.system.OsConstants.O_EXCL & r5) != 0) goto L21;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:15:? A[RETURN, SYNTHETIC] */
    @Override // com.frostwire.jlibtorrent.swig.posix_wrapper
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int open(String str, int i2, int i3) {
        int i4;
        lx0 lx0Var;
        String str2;
        try {
            String parent = new lx0(str).f9191.getParent();
            if (parent != null) {
                new lx0(parent).m7027();
            }
        } catch (Throwable unused) {
        }
        try {
            lx0Var = new lx0(str);
        } catch (Throwable unused2) {
        }
        if ((OsConstants.O_ACCMODE & i2) == OsConstants.O_RDONLY) {
            str2 = "r";
        } else {
            boolean m7014 = lx0Var.m7014();
            if ((OsConstants.O_CREAT & i2) == 0) {
                if (!m7014) {
                    i4 = -1;
                    return i4 >= 0 ? super.open(str, i2, i3) : i4;
                }
            } else if (m7014) {
            }
            str2 = (OsConstants.O_TRUNC & i2) != 0 ? "rwt" : "rw";
        }
        i4 = lx0Var.m7026(str2);
        if (i4 >= 0) {
        }
    }

    @Override // com.frostwire.jlibtorrent.swig.posix_wrapper
    public final int remove(String str) {
        boolean z;
        m2665(str);
        int i2 = 0;
        try {
            z = new lx0(str).m7002();
        } catch (Throwable unused) {
            z = false;
        }
        if (!z) {
            try {
                i2 = super.remove(str);
            } finally {
                m2665(str);
            }
        }
        return i2;
    }

    @Override // com.frostwire.jlibtorrent.swig.posix_wrapper
    public final int rename(String str, String str2) {
        int rename;
        lx0 lx0Var;
        lx0 lx0Var2;
        File file;
        m2665(str);
        m2665(str2);
        try {
            lx0Var = new lx0(str);
            lx0Var2 = new lx0(str2);
            file = lx0Var2.f9191;
        } catch (Throwable unused) {
        }
        if (!lx0Var.m7037(file.getAbsolutePath())) {
            boolean m7014 = lx0Var2.m7014();
            if (!lx0Var.m7004(file)) {
                if (!m7014) {
                    lx0Var2.m7000();
                }
                try {
                    rename = super.rename(str, str2);
                    return rename;
                } finally {
                    m2665(str);
                    m2665(str2);
                }
            }
            if (!lx0Var.m7000()) {
                rename = super.rename(str, str2);
                return rename;
            }
        }
        rename = 0;
        return rename;
    }

    @Override // com.frostwire.jlibtorrent.swig.posix_wrapper
    public final int stat(String str, posix_stat_t posix_stat_tVar) {
        try {
            lx0 lx0Var = new lx0(str);
            if (lx0Var.m7014()) {
                boolean m7023 = lx0Var.m7023();
                posix_stat_tVar.setMode(m7023 ? OsConstants.S_IFDIR : OsConstants.S_IFREG);
                posix_stat_tVar.setSize(m7023 ? 0L : lx0Var.m7021(false));
                long m7020 = lx0Var.m7020() / 1000;
                posix_stat_tVar.setAtime(m7020);
                posix_stat_tVar.setMtime(m7020);
                posix_stat_tVar.setCtime(m7020);
                return 0;
            }
        } catch (Throwable unused) {
        }
        return super.stat(str, posix_stat_tVar);
    }
}
