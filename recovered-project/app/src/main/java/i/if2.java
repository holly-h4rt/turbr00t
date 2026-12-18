package i;

import android.content.Context;
import com.aspsine.multithreaddownload.DownloadInfo;
import com.aspsine.multithreaddownload.db.ThreadInfo;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class if2 extends pa0 {

    /* renamed from: ۦۗۖ, reason: contains not printable characters */
    public final mz f7241;

    /* renamed from: ۦۘۢ, reason: contains not printable characters */
    public int f7242;

    /* renamed from: ۦۘۤ, reason: contains not printable characters */
    public long f7243;

    /* renamed from: ۦۘۥ, reason: contains not printable characters */
    public final int f7244;

    /* renamed from: ۦۘ۫, reason: contains not printable characters */
    public int f7245;

    /* renamed from: ۦۘ۬, reason: contains not printable characters */
    public boolean f7246;

    public if2(Context context, DownloadInfo downloadInfo, int i2, ThreadInfo threadInfo, mz mzVar, qc0 qc0Var, String str) {
        super(context, downloadInfo, i2, threadInfo, qc0Var, str);
        this.f7246 = false;
        this.f7245 = 0;
        this.f7241 = mzVar;
        this.f7244 = threadInfo.f1790;
        this.f7243 = threadInfo.f1788;
        this.f7242 = 0;
    }

    @Override // i.pa0
    public final boolean O() {
        int i2 = this.f7242 + 1;
        this.f7242 = i2;
        return i2 <= 2;
    }

    @Override // i.pa0
    /* renamed from: ۥۡ۬ۗ */
    public final void mo5401(DownloadInfo downloadInfo, ThreadInfo threadInfo) {
        mz mzVar = this.f7241;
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
    /* renamed from: ۦۖۗ */
    public final boolean mo5402() {
        return this.f7246;
    }

    @Override // i.pa0
    /* renamed from: ۦۖۘ */
    public final int mo5403() {
        return this.f7245;
    }

    @Override // i.pa0
    /* renamed from: ۦۖۛ */
    public final int mo5404() {
        return m31.DEFAULT_DRAG_ANIMATION_DURATION;
    }

    @Override // i.pa0
    /* renamed from: ۦۖ۟ */
    public final int mo5405() {
        return this.f7244;
    }

    @Override // i.pa0
    /* renamed from: ۦۖۢ */
    public final pa0 mo5406() {
        Context m8151 = m8151();
        DownloadInfo downloadInfo = this.f11593;
        String uuid = downloadInfo.getUUID();
        if2 if2Var = new if2(m8151, downloadInfo, this.f11594, this.f7241.m7401(this.f7244, uuid), this.f7241, this.f11612, this.f11592);
        if2Var.f7242 = this.f7242;
        return if2Var;
    }

    @Override // i.pa0
    /* renamed from: ۦۖۤ */
    public final long mo5407() {
        return this.f7243;
    }

    @Override // i.pa0
    /* renamed from: ۦۖۧ */
    public final HashMap mo5408(ThreadInfo threadInfo, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put("Accept-Encoding", "identity");
        return hashMap;
    }

    @Override // i.pa0
    /* renamed from: ۦۖ۫ */
    public final void mo5409(DownloadInfo downloadInfo, ThreadInfo threadInfo) {
        mz mzVar = this.f7241;
        boolean m7711 = ((om2) mzVar.f9939).m7711(threadInfo.f1790, threadInfo.f1791);
        mz mzVar2 = this.f7241;
        if (!m7711) {
            synchronized (mzVar2) {
                ((om2) mzVar2.f9939).m7726(downloadInfo, threadInfo);
            }
            this.f11612.m8458();
        }
        String str = threadInfo.f1791;
        int i2 = threadInfo.f1790;
        long j = threadInfo.f1787;
        long j2 = threadInfo.f1792;
        long j3 = threadInfo.f1788;
        String m2646 = threadInfo.m2646();
        String m2650 = threadInfo.m2650();
        long j4 = threadInfo.f1789;
        String m2653 = threadInfo.m2653();
        String m2652 = threadInfo.m2652();
        int i3 = threadInfo.f1796;
        boolean z = threadInfo.f1798;
        String m2656 = threadInfo.m2656();
        long activeTimeRaw = downloadInfo != null ? downloadInfo.getActiveTimeRaw() : 0L;
        int i4 = threadInfo.f1799;
        String m2647 = threadInfo.m2647();
        synchronized (mzVar2) {
            ((om2) mzVar2.f9939).m7735(str, i2, j, j2, j3, m2646, m2650, j4, m2653, m2652, i3, z, m2656, activeTimeRaw, i4, m2647);
        }
        this.f11612.m8458();
    }

    @Override // i.pa0
    /* renamed from: ۦۗۚ */
    public final void mo5410(DownloadInfo downloadInfo, ThreadInfo threadInfo) {
        mz mzVar = this.f7241;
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
    /* renamed from: ۦۗۥ */
    public final pa0 mo5411(int i2) {
        this.f7245 = i2;
        return this;
    }

    @Override // i.pa0
    /* renamed from: ۦۗۨ */
    public final pa0 mo5412(long j) {
        this.f7243 = j;
        return this;
    }
}
