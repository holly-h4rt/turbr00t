package com.google.android.gms.common;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.os.RemoteException;
import android.os.StrictMode;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.internal.common.zzah;
import com.google.android.gms.internal.common.zzal;
import java.util.Arrays;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class GoogleSignatureVerifier {
    private static GoogleSignatureVerifier zza;
    private static volatile Set zzd;
    private static volatile Set zze;
    private final Context zzb;
    private volatile String zzc;

    public GoogleSignatureVerifier(Context context) {
        this.zzb = context.getApplicationContext();
    }

    public static GoogleSignatureVerifier getInstance(Context context) {
        GoogleSignatureVerifier googleSignatureVerifier;
        Preconditions.checkNotNull(context);
        synchronized (GoogleSignatureVerifier.class) {
            googleSignatureVerifier = zza;
            if (googleSignatureVerifier == null) {
                zzo.zza(context);
                googleSignatureVerifier = new GoogleSignatureVerifier(context);
                zza = googleSignatureVerifier;
            }
        }
        return googleSignatureVerifier;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0095, code lost:
    
        r5 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean zza(PackageInfo packageInfo, boolean z) {
        zzah zzahVar;
        zzah zzj;
        if (packageInfo == null) {
            return false;
        }
        if (z && ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName))) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            z = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
        }
        try {
            zzahVar = z ? zzn.zzc : zzn.zzb;
            com.google.android.gms.internal.common.zzr.zza(true);
            SigningInfo signingInfo = packageInfo.signingInfo;
            if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                zzj = zzah.zzj();
            } else {
                int i2 = zzah.zzd;
                com.google.android.gms.internal.common.zzad zzadVar = new com.google.android.gms.internal.common.zzad();
                for (Signature signature : signingInfo.getSigningCertificateHistory()) {
                    zzadVar.zzb(signature.toByteArray());
                }
                zzj = zzadVar.zzd();
            }
        } catch (IllegalArgumentException unused) {
            if ((z ? zzc(packageInfo, zzn.zza) : zzc(packageInfo, zzn.zza[0])) == null) {
                return false;
            }
        }
        if (zzj.isEmpty()) {
            throw new IllegalArgumentException("Unable to obtain package certificate history.");
        }
        zzah zzh = zzj.zzh();
        int size = zzh.size();
        int i3 = 0;
        while (i3 < size) {
            byte[] bArr = (byte[]) zzh.get(i3);
            zzal listIterator = zzahVar.listIterator(0);
            do {
                int i4 = i3 + 1;
                if (listIterator.hasNext()) {
                }
            } while (!Arrays.equals(bArr, (byte[]) listIterator.next()));
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final zzy zzb(String str, boolean z, boolean z2) {
        zzy zzc;
        ApplicationInfo applicationInfo;
        String str2 = "null pkg";
        if (str == null) {
            return zzy.zzc("null pkg");
        }
        if (str.equals(this.zzc)) {
            return zzy.zzb();
        }
        int i2 = zzo.zzh;
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            zzo.zzb();
        } catch (RemoteException | DynamiteModule.LoadingException unused) {
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
        try {
            if (zzo.zzg.zzg()) {
                zzv zzvVar = new zzv(null);
                zzvVar.zza(str);
                zzvVar.zzb(GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzb));
                zzvVar.zzc(true);
                zzc = zzo.zzc(zzvVar.zzd());
                if (zzc.zza) {
                    this.zzc = str;
                }
                return zzc;
            }
            PackageInfo packageInfo = this.zzb.getPackageManager().getPackageInfo(str, 134217792);
            boolean honorsDebugCertificates = GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzb);
            if (packageInfo != null) {
                Signature[] signatureArr = packageInfo.signatures;
                if (signatureArr == null || signatureArr.length != 1) {
                    str2 = "single cert required";
                } else {
                    zzk zzkVar = new zzk(packageInfo.signatures[0].toByteArray());
                    String str3 = packageInfo.packageName;
                    zzy zzd2 = zzo.zzd(str3, zzkVar, honorsDebugCertificates, false);
                    if (!zzd2.zza || (applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 2) == 0 || !zzo.zzd(str3, zzkVar, false, true).zza) {
                        zzc = zzd2;
                        if (zzc.zza) {
                        }
                        return zzc;
                    }
                    str2 = "debuggable release cert app rejected";
                }
            }
            zzc = zzy.zzc(str2);
            if (zzc.zza) {
            }
            return zzc;
        } catch (PackageManager.NameNotFoundException e) {
            return zzy.zzd("no pkg ".concat(str), e);
        }
    }

    private static zzj zzc(PackageInfo packageInfo, zzj... zzjVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        zzk zzkVar = new zzk(packageInfo.signatures[0].toByteArray());
        for (int i2 = 0; i2 < zzjVarArr.length; i2++) {
            if (zzjVarArr[i2].equals(zzkVar)) {
                return zzjVarArr[i2];
            }
        }
        return null;
    }

    public boolean isGooglePublicSignedPackage(PackageInfo packageInfo) {
        if (packageInfo != null) {
            return zza(packageInfo, false) || (zza(packageInfo, true) && GooglePlayServicesUtilLight.honorsDebugCertificates(this.zzb));
        }
        return false;
    }

    public boolean isPackageGoogleSigned(String str) {
        zzy zzb = zzb(str, false, false);
        zzb.zze();
        return zzb.zza;
    }

    public boolean isUidGoogleSigned(int i2) {
        zzy zzc;
        int length;
        String[] packagesForUid = this.zzb.getPackageManager().getPackagesForUid(i2);
        if (packagesForUid != null && (length = packagesForUid.length) != 0) {
            zzc = null;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    Preconditions.checkNotNull(zzc);
                    break;
                }
                zzc = zzb(packagesForUid[i3], false, false);
                if (zzc.zza) {
                    break;
                }
                i3++;
            }
        } else {
            zzc = zzy.zzc("no pkgs");
        }
        zzc.zze();
        return zzc.zza;
    }
}
