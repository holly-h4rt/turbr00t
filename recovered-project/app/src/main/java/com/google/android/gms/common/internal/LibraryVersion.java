package com.google.android.gms.common.internal;

import com.google.android.gms.common.util.IOUtils;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class LibraryVersion {
    private static final GmsLogger zza = new GmsLogger("LibraryVersion", "");
    private static final LibraryVersion zzb = new LibraryVersion();
    private final ConcurrentHashMap zzc = new ConcurrentHashMap();

    public static LibraryVersion getInstance() {
        return zzb;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getVersion(String str) {
        IOException e;
        String str2;
        InputStream inputStream;
        GmsLogger gmsLogger;
        String str3;
        Preconditions.checkNotEmpty(str, "Please provide a valid libraryName");
        ConcurrentHashMap concurrentHashMap = this.zzc;
        if (concurrentHashMap.containsKey(str)) {
            return (String) concurrentHashMap.get(str);
        }
        Properties properties = new Properties();
        String str4 = null;
        try {
            try {
                inputStream = LibraryVersion.class.getResourceAsStream("/" + str + ".properties");
            } catch (Throwable th) {
                th = th;
                inputStream = str4;
            }
        } catch (IOException e2) {
            e = e2;
            str2 = null;
        }
        try {
            if (inputStream != null) {
                properties.load(inputStream);
                str4 = properties.getProperty("version", null);
                gmsLogger = zza;
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 12 + String.valueOf(str4).length());
                sb.append(str);
                sb.append(" version is ");
                sb.append(str4);
                gmsLogger.v("LibraryVersion", sb.toString());
            } else {
                gmsLogger = zza;
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 43);
                sb2.append("Failed to get app version for libraryName: ");
                sb2.append(str);
                gmsLogger.w("LibraryVersion", sb2.toString());
            }
        } catch (IOException e3) {
            e = e3;
            String str5 = str4;
            str4 = inputStream;
            str2 = str5;
            gmsLogger = zza;
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 43);
            sb3.append("Failed to get app version for libraryName: ");
            sb3.append(str);
            gmsLogger.e("LibraryVersion", sb3.toString(), e);
            InputStream inputStream2 = str4;
            str4 = str2;
            inputStream = inputStream2;
            if (inputStream != null) {
            }
            if (str4 != null) {
            }
            this.zzc.put(str, str3);
            return str3;
        } catch (Throwable th2) {
            th = th2;
            if (inputStream != null) {
                IOUtils.closeQuietly(inputStream);
            }
            throw th;
        }
        if (inputStream != null) {
            IOUtils.closeQuietly(inputStream);
        }
        if (str4 != null) {
            gmsLogger.d("LibraryVersion", ".properties file is dropped during release process. Failure to read app version is expected during Google internal testing where locally-built libraries are used");
            str3 = "UNKNOWN";
        } else {
            str3 = str4;
        }
        this.zzc.put(str, str3);
        return str3;
    }
}
