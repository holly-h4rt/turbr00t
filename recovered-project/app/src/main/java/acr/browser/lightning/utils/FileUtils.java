package acr.browser.lightning.utils;

import android.app.Application;
import android.os.Bundle;
import android.os.Environment;
import android.os.Parcel;
import i.d43;
import i.lx0;
import i.o7;
import i.p7;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintStream;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class FileUtils {
    public static void deleteBundleInStorage(Application application, String str) {
        d43.m4408(new lx0(application.getFilesDir(), str));
    }

    public static /* synthetic */ void lambda$writeBundleToStorage$0(Application application, String str, Bundle bundle) {
        File file = new File(application.getFilesDir(), str);
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                Parcel obtain = Parcel.obtain();
                obtain.writeBundle(bundle);
                fileOutputStream2.write(obtain.marshall());
                fileOutputStream2.flush();
                obtain.recycle();
                Utils.close(fileOutputStream2);
            } catch (Exception unused) {
                fileOutputStream = fileOutputStream2;
                Utils.close(fileOutputStream);
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                Utils.close(fileOutputStream);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0064, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004d, code lost:
    
        if (r1 == null) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Bundle readBundleFromStorage(Application application, String str) {
        Throwable th;
        FileInputStream fileInputStream;
        File file;
        try {
            file = new File(application.getFilesDir(), str);
            try {
                fileInputStream = new FileInputStream(file);
            } catch (FileNotFoundException unused) {
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
        } catch (FileNotFoundException unused2) {
            fileInputStream = null;
            file = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
            file = null;
        }
        try {
            Parcel obtain = Parcel.obtain();
            int size = (int) fileInputStream.getChannel().size();
            byte[] bArr = new byte[size];
            fileInputStream.read(bArr, 0, size);
            obtain.unmarshall(bArr, 0, size);
            obtain.setDataPosition(0);
            Bundle readBundle = obtain.readBundle(ClassLoader.getSystemClassLoader());
            readBundle.putAll(readBundle);
            obtain.recycle();
            file.delete();
            Utils.close(fileInputStream);
            return readBundle;
        } catch (FileNotFoundException unused3) {
        } catch (Throwable th4) {
            th = th4;
            try {
                th.printStackTrace();
            } finally {
                if (file != null) {
                    file.delete();
                }
                Utils.close(fileInputStream);
            }
        }
    }

    public static String readStringFromFile(InputStream inputStream, String str) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, str));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return sb.toString();
            }
            sb.append(readLine);
        }
    }

    public static void writeBundleToStorage(Application application, Bundle bundle, String str) {
        p7.m8078().m8122(new o7(application, str, bundle, 25));
    }

    public static void writeCrashToStorage(Throwable th) {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOWNLOADS), th.getClass().getSimpleName() + '_' + System.currentTimeMillis() + ".txt"));
            try {
                th.printStackTrace(new PrintStream(fileOutputStream2));
                fileOutputStream2.flush();
                Utils.close(fileOutputStream2);
            } catch (Exception unused) {
                fileOutputStream = fileOutputStream2;
                Utils.close(fileOutputStream);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream = fileOutputStream2;
                Utils.close(fileOutputStream);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: ۦۖ۫ */
    public static /* synthetic */ void m1721(Application application, String str, Bundle bundle) {
        lambda$writeBundleToStorage$0(application, str, bundle);
    }
}
