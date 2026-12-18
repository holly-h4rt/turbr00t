package i;

import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class mp1 {

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static final String f9743 = qb1.m8389("NetworkStateTracker");

    /* JADX WARN: Can't wrap try/catch for region: R(14:2|3|4|(4:(3:38|39|(13:41|7|8|(10:10|11|12|(2:14|(6:16|17|18|19|20|22))|33|17|18|19|20|22)|35|12|(0)|33|17|18|19|20|22))|19|20|22)|6|7|8|(0)|35|12|(0)|33|17|18) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0028, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0029, code lost:
    
        i.qb1.m8390().m8393(r1, "Unable to validate active network", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[Catch: SecurityException -> 0x0028, TRY_LEAVE, TryCatch #1 {SecurityException -> 0x0028, blocks: (B:8:0x0016, B:10:0x0020), top: B:7:0x0016, outer: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0039 A[Catch: SecurityException -> 0x0041, TRY_ENTER, TRY_LEAVE, TryCatch #0 {SecurityException -> 0x0041, blocks: (B:39:0x000d, B:14:0x0039), top: B:38:0x000d }] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final lp1 m7310(ConnectivityManager connectivityManager, boolean z) {
        boolean z2;
        SecurityException securityException;
        boolean z3;
        boolean z4;
        boolean z5;
        NetworkCapabilities networkCapabilities;
        String str = f9743;
        connectivityManager.getClass();
        try {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            try {
                if (activeNetworkInfo != null) {
                    try {
                        if (activeNetworkInfo.isConnected()) {
                            z3 = true;
                            networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                            if (networkCapabilities != null) {
                                z4 = networkCapabilities.hasCapability(16);
                                boolean isActiveNetworkMetered = connectivityManager.isActiveNetworkMetered();
                                if (activeNetworkInfo != null) {
                                    if (!activeNetworkInfo.isRoaming()) {
                                        z5 = true;
                                        return new lp1(z3, z4, isActiveNetworkMetered, z5, z);
                                    }
                                }
                                z5 = false;
                                return new lp1(z3, z4, isActiveNetworkMetered, z5, z);
                            }
                            z4 = false;
                            boolean isActiveNetworkMetered2 = connectivityManager.isActiveNetworkMetered();
                            if (activeNetworkInfo != null) {
                            }
                            z5 = false;
                            return new lp1(z3, z4, isActiveNetworkMetered2, z5, z);
                        }
                    } catch (SecurityException e) {
                        securityException = e;
                        z2 = z;
                        qb1.m8390().m8393(str, "Unable to get active network state", securityException);
                        return new lp1(false, false, false, true, z2);
                    }
                }
                return new lp1(z3, z4, isActiveNetworkMetered2, z5, z);
            } catch (SecurityException e2) {
                e = e2;
                z2 = z;
                securityException = e;
                qb1.m8390().m8393(str, "Unable to get active network state", securityException);
                return new lp1(false, false, false, true, z2);
            }
            z3 = false;
            networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities != null) {
            }
            z4 = false;
            boolean isActiveNetworkMetered22 = connectivityManager.isActiveNetworkMetered();
            if (activeNetworkInfo != null) {
            }
            z5 = false;
        } catch (SecurityException e3) {
            e = e3;
            z2 = z;
            securityException = e;
            qb1.m8390().m8393(str, "Unable to get active network state", securityException);
            return new lp1(false, false, false, true, z2);
        }
    }
}
