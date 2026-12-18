package i;

import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fn1 extends pa0 {

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final mz f5681;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public int f5682;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public long f5683;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final int f5684;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public int f5685;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public boolean f5686;

    public fn1(Context context, DownloadInfo downloadInfo, int i2, ThreadInfo threadInfo, mz mzVar, qc0 qc0Var, String str) {
        super(context, downloadInfo, i2, threadInfo, qc0Var, str);
        this.f5686 = false;
        this.f5685 = 0;
        this.f5681 = mzVar;
        this.f5684 = threadInfo.f1790;
        this.f5683 = threadInfo.f1788;
        this.f5682 = 0;
    }

    @Override // i.pa0
    public final boolean O() {
        int i2 = this.f5682 + 1;
        this.f5682 = i2;
        return i2 <= 2;
    }

    @Override // i.pa0
    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void mo5401(DownloadInfo downloadInfo, ThreadInfo threadInfo) {
        mz mzVar = this.f5681;
        String str = threadInfo.f1791;
        if (((om2) mzVar.f9939).m7711(threadInfo.f1790, str)) {
            return;
        }
        synchronized (mzVar) {
            ((om2) mzVar.f9939).m7726(downloadInfo, threadInfo);
        }
        this.f11612.m8458();
    }

    @Override // i.pa0
    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final boolean mo5402() {
        return this.f5686;
    }

    @Override // i.pa0
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int mo5403() {
        return this.f5685;
    }

    @Override // i.pa0
    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final int mo5404() {
        return 206;
    }

    @Override // i.pa0
    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final int mo5405() {
        return this.f5684;
    }

    @Override // i.pa0
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final pa0 mo5406() {
        ThreadInfo m7401;
        DownloadInfo downloadInfo = this.f11593;
        if (downloadInfo.isAudioVideo()) {
            m7401 = this.f11611.m2657();
        } else {
            String uuid = downloadInfo.getUUID();
            m7401 = this.f5681.m7401(this.f5684, uuid);
        }
        Context m8151 = m8151();
        qc0 qc0Var = this.f11612;
        String str = this.f11592;
        fn1 fn1Var = new fn1(m8151, this.f11593, this.f11594, m7401, this.f5681, qc0Var, str);
        fn1Var.f5682 = this.f5682;
        return fn1Var;
    }

    @Override // i.pa0
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final long mo5407() {
        return this.f5683;
    }

    @Override // i.pa0
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final HashMap mo5408(ThreadInfo threadInfo, boolean z) {
        StringBuilder sb;
        HashMap hashMap = new HashMap();
        long j = threadInfo.f1793 + threadInfo.f1787;
        long j2 = threadInfo.f1792;
        if (j > 0 || j2 > 0) {
            if (z && j2 > 0) {
                sb = new StringBuilder("bytes=");
                sb.append(j);
                sb.append("-");
                sb.append(j2);
            } else if (j > 0 || !this.f5686) {
                sb = new StringBuilder("bytes=");
                sb.append(j);
                sb.append("-");
            }
            hashMap.put("Range", sb.toString());
        }
        hashMap.put("Accept-Encoding", "identity");
        return hashMap;
    }

    @Override // i.pa0
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo5409(DownloadInfo downloadInfo, ThreadInfo threadInfo) {
        throw null;
    }

    @Override // i.pa0
    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public final void mo5410(DownloadInfo downloadInfo, ThreadInfo threadInfo) {
        mz mzVar = this.f5681;
        String str = threadInfo.f1791;
        int i2 = threadInfo.f1790;
        long j = threadInfo.f1787;
        long activeTimeRaw = downloadInfo != null ? downloadInfo.getActiveTimeRaw() : 0L;
        synchronized (mzVar) {
            ((om2) mzVar.f9939).m7731(j, activeTimeRaw, str, i2);
        }
        this.f11612.m8458();
    }

    @Override // i.pa0
    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final pa0 mo5411(int i2) {
        this.f5685 = i2;
        return this;
    }

    @Override // i.pa0
    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final pa0 mo5412(long j) {
        this.f5683 = j;
        return this;
    }
}
