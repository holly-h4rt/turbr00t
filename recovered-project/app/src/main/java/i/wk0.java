package i;

import com.google.firebase.installations.FirebaseInstallations;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk0 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f15800;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ FirebaseInstallations f15801;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f15802;

    public /* synthetic */ wk0(FirebaseInstallations firebaseInstallations, boolean z, int i2) {
        this.f15800 = i2;
        this.f15801 = firebaseInstallations;
        this.f15802 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f15800;
        boolean z = this.f15802;
        FirebaseInstallations firebaseInstallations = this.f15801;
        if (i2 != 0) {
            FirebaseInstallations.m3175(firebaseInstallations, z);
        } else {
            FirebaseInstallations.m3177(firebaseInstallations, z);
        }
    }
}
