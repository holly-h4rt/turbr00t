package i;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ob1 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f10648;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final long f10649;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f10650;

    public ob1(String str, int i2, long j) {
        this.f10649 = j;
        this.f10648 = i2;
        this.f10650 = str;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Log{sessionId=");
        sb.append(this.f10649);
        sb.append(", level=");
        switch (this.f10648) {
            case 1:
                str = "AV_LOG_STDERR";
                break;
            case 2:
                str = "AV_LOG_QUIET";
                break;
            case 3:
                str = "AV_LOG_PANIC";
                break;
            case 4:
                str = "AV_LOG_FATAL";
                break;
            case 5:
                str = "AV_LOG_ERROR";
                break;
            case 6:
                str = "AV_LOG_WARNING";
                break;
            case 7:
                str = "AV_LOG_INFO";
                break;
            case 8:
                str = "AV_LOG_VERBOSE";
                break;
            case 9:
                str = "AV_LOG_DEBUG";
                break;
            case 10:
                str = "AV_LOG_TRACE";
                break;
            default:
                str = "null";
                break;
        }
        sb.append(str);
        sb.append(", message='");
        return vs1.m9757(sb, this.f10650, "'}");
    }
}
