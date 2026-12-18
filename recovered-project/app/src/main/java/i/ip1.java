package i;

import android.app.Notification;
import android.app.job.JobParameters;
import android.net.NetworkRequest;
import androidx.work.impl.background.systemjob.SystemJobService;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ip1 {
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static int[] m6136(NetworkRequest networkRequest) {
        networkRequest.getClass();
        int[] transportTypes = networkRequest.getTransportTypes();
        transportTypes.getClass();
        return transportTypes;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m6137(Notification.Builder builder, int i2) {
        builder.setForegroundServiceBehavior(i2);
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static int m6138(JobParameters jobParameters) {
        int stopReason = jobParameters.getStopReason();
        String str = SystemJobService.f1726;
        switch (stopReason) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return stopReason;
            default:
                return -512;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static int[] m6139(NetworkRequest networkRequest) {
        networkRequest.getClass();
        int[] capabilities = networkRequest.getCapabilities();
        capabilities.getClass();
        return capabilities;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static void m6140(Notification.Action.Builder builder) {
        builder.setAuthenticationRequired(false);
    }
}
