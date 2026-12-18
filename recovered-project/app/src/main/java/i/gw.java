package i;

import android.net.NetworkRequest;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gw {

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public static final gw f6351 = new gw();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final boolean f6352;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final boolean f6353;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean f6354;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final Set f6355;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final long f6356;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final long f6357;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final jp1 f6358;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final op1 f6359;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f6360;

    public gw() {
        this.f6358 = new jp1(null);
        this.f6359 = op1.f10838;
        this.f6360 = false;
        this.f6354 = false;
        this.f6352 = false;
        this.f6353 = false;
        this.f6356 = -1L;
        this.f6357 = -1L;
        this.f6355 = ag0.f2710;
    }

    public gw(gw gwVar) {
        gwVar.getClass();
        this.f6360 = gwVar.f6360;
        this.f6354 = gwVar.f6354;
        this.f6358 = gwVar.f6358;
        this.f6359 = gwVar.f6359;
        this.f6352 = gwVar.f6352;
        this.f6353 = gwVar.f6353;
        this.f6355 = gwVar.f6355;
        this.f6356 = gwVar.f6356;
        this.f6357 = gwVar.f6357;
    }

    public gw(jp1 jp1Var, op1 op1Var, boolean z, boolean z2, boolean z3, boolean z4, long j, long j2, Set set) {
        this.f6358 = jp1Var;
        this.f6359 = op1Var;
        this.f6360 = z;
        this.f6354 = z2;
        this.f6352 = z3;
        this.f6353 = z4;
        this.f6356 = j;
        this.f6357 = j2;
        this.f6355 = set;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && gw.class.equals(obj.getClass())) {
            gw gwVar = (gw) obj;
            if (this.f6360 == gwVar.f6360 && this.f6354 == gwVar.f6354 && this.f6352 == gwVar.f6352 && this.f6353 == gwVar.f6353 && this.f6356 == gwVar.f6356 && this.f6357 == gwVar.f6357 && y21.m9980(m5703(), gwVar.m5703()) && this.f6359 == gwVar.f6359) {
                return y21.m9980(this.f6355, gwVar.f6355);
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = ((((((((this.f6359.hashCode() * 31) + (this.f6360 ? 1 : 0)) * 31) + (this.f6354 ? 1 : 0)) * 31) + (this.f6352 ? 1 : 0)) * 31) + (this.f6353 ? 1 : 0)) * 31;
        long j = this.f6356;
        int i2 = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.f6357;
        int hashCode2 = (this.f6355.hashCode() + ((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31)) * 31;
        NetworkRequest m5703 = m5703();
        return hashCode2 + (m5703 != null ? m5703.hashCode() : 0);
    }

    public final String toString() {
        return "Constraints{requiredNetworkType=" + this.f6359 + ", requiresCharging=" + this.f6360 + ", requiresDeviceIdle=" + this.f6354 + ", requiresBatteryNotLow=" + this.f6352 + ", requiresStorageNotLow=" + this.f6353 + ", contentTriggerUpdateDelayMillis=" + this.f6356 + ", contentTriggerMaxDelayMillis=" + this.f6357 + ", contentUriTriggers=" + this.f6355 + ", }";
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final NetworkRequest m5703() {
        return (NetworkRequest) this.f6358.f7948;
    }
}
