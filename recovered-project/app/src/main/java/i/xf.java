package i;

import android.system.ErrnoException;
import android.system.OsConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.util.zip.ZipException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class xf {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final File f16259;

    public xf(File file) {
        this.f16259 = file;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static IOException m9915(IOException iOException) {
        for (Throwable th = iOException; th != null; th = th.getCause()) {
            if ((th instanceof ErrnoException) && ((ErrnoException) th).errno == OsConstants.ENOSPC) {
                return new IOException("Not enough available storage to restore backup", iOException);
            }
        }
        return iOException;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [i.wf, java.io.FilterOutputStream] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final wf m9916(lx0 lx0Var) {
        try {
            FileOutputStream m7025 = lx0Var.m7025(null);
            if (m7025 != null) {
                return new FilterOutputStream(m7025);
            }
            vk0.m9708("Unable to open backup destination");
            return null;
        } catch (IOException e) {
            throw m9915(e);
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final lx0 m9917(String str) {
        zf.m10352(str);
        File file = this.f16259;
        File file2 = new File(file, str);
        if (!file.equals(file2.getCanonicalFile().getParentFile())) {
            throw new ZipException("Backup file escapes destination");
        }
        if (file.equals(new File(file, str.concat(".bin")).getCanonicalFile().getParentFile())) {
            return new lx0(file2);
        }
        throw new ZipException("Backup file escapes destination");
    }
}
