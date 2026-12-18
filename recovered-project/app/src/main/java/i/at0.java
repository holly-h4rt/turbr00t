package i;

import java.security.MessageDigest;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class at0 extends co0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final MessageDigest f2843;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public at0(xh xhVar) {
        super(xhVar);
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        messageDigest.getClass();
        this.f2843 = messageDigest;
    }

    @Override // i.co0, i.nf2
    public final void write(zk zkVar, long j) {
        zkVar.getClass();
        lt2.m6863(zkVar.f17356, 0L, j);
        pc2 pc2Var = zkVar.f17355;
        pc2Var.getClass();
        long j2 = 0;
        while (j2 < j) {
            int min = (int) Math.min(j - j2, pc2Var.f11639 - pc2Var.f11637);
            MessageDigest messageDigest = this.f2843;
            messageDigest.getClass();
            messageDigest.update(pc2Var.f11638, pc2Var.f11637, min);
            j2 += min;
            pc2Var = pc2Var.f11634;
            pc2Var.getClass();
        }
        super.write(zkVar, j);
    }
}
