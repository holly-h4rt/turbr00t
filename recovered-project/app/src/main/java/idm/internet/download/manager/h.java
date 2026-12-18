package idm.internet.download.manager;

import android.app.Activity;
import android.content.Context;
import com.turbr00t.idm.R;
import i.bb1;
import i.c01;
import i.d43;
import i.ma0;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class h extends bb1 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ Context f18177;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ Activity f18178;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(c01 c01Var, Context context, Activity activity) {
        super(c01Var, true);
        this.f18177 = context;
        this.f18178 = activity;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        ZipOutputStream zipOutputStream;
        File file;
        Object obj = ma0.f9498;
        Context context = this.f18177;
        File file2 = new File(context.getNoBackupFilesDir(), "download-service-diagnostics");
        int i2 = 0;
        int i3 = 0;
        File file3 = null;
        for (int i4 = 0; i4 < 4; i4++) {
            File m7201 = ma0.m7201(file2, i4);
            if (m7201.length() > 0) {
                i3++;
                file3 = m7201;
            }
        }
        if (i3 <= 1) {
            return file3;
        }
        File file4 = new File(context.getCacheDir(), "download-diagnostics");
        File[] listFiles = file4.listFiles();
        if (listFiles != null) {
            for (File file5 : listFiles) {
                file5.delete();
            }
        }
        file4.mkdirs();
        File file6 = new File(file4, "1DMP_download_diagnostics_" + System.currentTimeMillis() + ".zip");
        try {
            byte[] bArr = new byte[8192];
            int i5 = 3;
            long j = 0;
            ZipOutputStream zipOutputStream2 = null;
            while (i5 >= 0) {
                try {
                    if (isCancelled()) {
                        break;
                    }
                    File m72012 = ma0.m7201(file2, i5);
                    try {
                        FileInputStream fileInputStream = new FileInputStream(m72012);
                        if (zipOutputStream2 == null) {
                            try {
                                zipOutputStream2 = new ZipOutputStream(new FileOutputStream(file6));
                            } catch (Throwable th) {
                                zipOutputStream = zipOutputStream2;
                                try {
                                    try {
                                        fileInputStream.close();
                                        throw th;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        d43.m4387(zipOutputStream);
                                        file6.delete();
                                        throw th;
                                    }
                                } catch (Throwable th3) {
                                    th.addSuppressed(th3);
                                    throw th;
                                }
                            }
                        }
                        zipOutputStream2.putNextEntry(new ZipEntry(m72012.getName()));
                        int i6 = 524288;
                        while (i6 > 0 && !isCancelled()) {
                            int read = fileInputStream.read(bArr, i2, Math.min(8192, i6));
                            if (read == -1) {
                                break;
                            }
                            zipOutputStream2.write(bArr, i2, read);
                            j += read;
                            i6 -= read;
                            i2 = 0;
                        }
                        zipOutputStream2.closeEntry();
                        fileInputStream.close();
                    } catch (FileNotFoundException unused) {
                    }
                    i5--;
                    i2 = 0;
                } catch (Throwable th4) {
                    th = th4;
                    zipOutputStream = zipOutputStream2;
                }
            }
            if (zipOutputStream2 != null) {
                zipOutputStream2.close();
            }
            if (j > 0) {
                if (!isCancelled()) {
                    file = file6;
                    return file;
                }
            }
            d43.m4387(zipOutputStream2);
            file6.delete();
            file = null;
            return file;
        } catch (Throwable th5) {
            th = th5;
            zipOutputStream = null;
        }
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        File file = (File) obj;
        Activity activity = this.f18178;
        if (activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        if (file == null) {
            d43.m4315(activity, activity.getString(R.string.no_logs_found), 1);
        } else {
            d43.m4236(activity, activity.getString(R.string.download_diagnostics), null, file.getAbsolutePath());
        }
    }
}
