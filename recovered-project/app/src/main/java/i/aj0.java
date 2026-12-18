package i;

import com.frostwire.jlibtorrent.TorrentInfo;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class aj0 implements xw0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final AtomicBoolean f2750;

    public aj0(int i2) {
        this.f2750 = i2 != 1 ? new AtomicBoolean(false) : new AtomicBoolean(false);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public void m3503() {
        if (this.f2750.compareAndSet(false, true)) {
            mo3509();
        }
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public void m3504(String str) {
        if (this.f2750.compareAndSet(false, true)) {
            if (isCancelled()) {
                mo3509();
            } else {
                mo3508(str);
            }
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public abstract void mo3505(Object obj);

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m3506(Object obj) {
        if (this.f2750.compareAndSet(false, true)) {
            if (isCancelled()) {
                mo3509();
            } else {
                mo3505(obj);
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public void m3507() {
        if (isCancelled()) {
            throw new CancellationException("Operation cancelled");
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public abstract void mo3508(String str);

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public abstract void mo3509();

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public abstract void mo3510(String str, String str2, TorrentInfo torrentInfo, String str3, long j, String[] strArr, int i2, String str4);
}
