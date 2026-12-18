package i;

import java.io.File;
import java.util.LinkedHashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uz extends p71 implements lq0 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ int f14926;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ l00 f14927;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uz(l00 l00Var, int i2) {
        super(0);
        this.f14926 = i2;
        this.f14927 = l00Var;
    }

    @Override // i.lq0
    public final Object invoke() {
        int i2 = this.f14926;
        l00 l00Var = this.f14927;
        if (i2 == 0) {
            return ((vj0) l00Var.f8727.getValue()).f15272;
        }
        sj0 sj0Var = l00Var.f8731;
        File canonicalFile = ((File) sj0Var.f13500.invoke()).getCanonicalFile();
        synchronized (sj0.f13498) {
            String absolutePath = canonicalFile.getAbsolutePath();
            LinkedHashSet linkedHashSet = sj0.f13499;
            if (linkedHashSet.contains(absolutePath)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + absolutePath + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            absolutePath.getClass();
            linkedHashSet.add(absolutePath);
        }
        return new vj0(canonicalFile, (mf2) sj0Var.f13501.invoke(canonicalFile), new rj0(0, canonicalFile));
    }
}
