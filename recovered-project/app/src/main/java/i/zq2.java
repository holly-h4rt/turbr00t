package i;

import com.frostwire.jlibtorrent.TorrentHandle;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final /* synthetic */ class zq2 implements Runnable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f17439;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ kr2 f17440;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ er2 f17441;

    public /* synthetic */ zq2(kr2 kr2Var, er2 er2Var, int i2) {
        this.f17439 = i2;
        this.f17440 = kr2Var;
        this.f17441 = er2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.f17439;
        kr2 kr2Var = this.f17440;
        er2 er2Var = this.f17441;
        if (i2 != 0) {
            kr2.m6592(new zq2(kr2Var, er2Var, 0));
            return;
        }
        yq2 yq2Var = er2Var.f5200;
        String hash = yq2Var.f16933.getHash();
        if (kr2Var.f8538.m6132(er2Var, hash) && kr2Var.f8542.m8088(hash)) {
            try {
                TorrentHandle torrentHandle = yq2Var.f16940;
                if (kr2Var.f8549.m6134(hash) == yq2Var && !yq2Var.f16929 && !yq2Var.f16930 && torrentHandle != null && torrentHandle.isValid()) {
                    yq2Var.f16933.incrementRetries();
                    yq2Var.m10182(true);
                }
            } finally {
                kr2Var.f8542.m8084(hash);
            }
        }
    }
}
