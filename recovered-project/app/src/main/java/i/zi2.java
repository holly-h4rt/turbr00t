package i;

import com.aspsine.multithreaddownload.DownloadInfo;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class zi2 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public String f17335;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public String f17336;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public long f17337;

    public zi2() {
        this.f17336 = "";
        this.f17337 = 0L;
    }

    public zi2(String str, long j) {
        this.f17336 = str;
        this.f17337 = j;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean m10369(DownloadInfo downloadInfo, long j) {
        if (d43.m4749(this.f17336)) {
            return false;
        }
        long j2 = this.f17337;
        if (j2 <= 0 || j <= 0) {
            return false;
        }
        if (downloadInfo != null) {
            if (j2 != j || j2 != downloadInfo.getLength()) {
                return false;
            }
        } else if (j2 != j) {
            return false;
        }
        return true;
    }
}
