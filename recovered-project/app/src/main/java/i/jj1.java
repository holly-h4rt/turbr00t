package i;

import com.arthenica.ffmpegkit.FFmpegKitConfig;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jj1 extends t0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public fd1 f7855;

    public final String toString() {
        StringBuilder sb = new StringBuilder("MediaInformationSession{sessionId=");
        sb.append(this.f13708);
        sb.append(", createTime=");
        sb.append(this.f13707);
        sb.append(", startTime=");
        sb.append(this.f13709);
        sb.append(", endTime=");
        sb.append(this.f13702);
        sb.append(", arguments=");
        sb.append(FFmpegKitConfig.m2640(this.f13700));
        sb.append(", logs=");
        sb.append(m9221());
        sb.append(", state=");
        sb.append(zw1.m10457(this.f13706));
        sb.append(", returnCode=");
        sb.append(this.f13703);
        sb.append(", failStackTrace='");
        return vs1.m9757(sb, this.f13704, "'}");
    }

    @Override // i.t0
    /* renamed from: ۦۖۢ */
    public final boolean mo4846() {
        return false;
    }
}
