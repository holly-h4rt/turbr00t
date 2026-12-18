package i;

import java.nio.ByteBuffer;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class fw2 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final ThreadLocal f5789 = new ThreadLocal();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final p7 f5790;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int f5791;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public volatile int f5792 = 0;

    public fw2(p7 p7Var, int i2) {
        this.f5790 = p7Var;
        this.f5791 = i2;
    }

    public final String toString() {
        int i2;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(", id:");
        sl1 m5452 = m5452();
        int m3971 = m5452.m3971(4);
        sb.append(Integer.toHexString(m3971 != 0 ? ((ByteBuffer) m5452.f3721).getInt(m3971 + m5452.f3719) : 0));
        sb.append(", codepoints:");
        sl1 m54522 = m5452();
        int m39712 = m54522.m3971(16);
        if (m39712 != 0) {
            int i3 = m39712 + m54522.f3719;
            i2 = ((ByteBuffer) m54522.f3721).getInt(((ByteBuffer) m54522.f3721).getInt(i3) + i3);
        } else {
            i2 = 0;
        }
        for (int i4 = 0; i4 < i2; i4++) {
            sb.append(Integer.toHexString(m5453(i4)));
            sb.append(" ");
        }
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [i.ch1, java.lang.Object] */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final sl1 m5452() {
        short s;
        ThreadLocal threadLocal = f5789;
        sl1 sl1Var = (sl1) threadLocal.get();
        sl1 sl1Var2 = sl1Var;
        if (sl1Var == null) {
            ?? ch1Var = new ch1();
            threadLocal.set(ch1Var);
            sl1Var2 = ch1Var;
        }
        tl1 tl1Var = (tl1) this.f5790.f11547;
        int m3971 = tl1Var.m3971(6);
        if (m3971 != 0) {
            int i2 = m3971 + tl1Var.f3719;
            int i3 = (this.f5791 << 2) + ((ByteBuffer) tl1Var.f3721).getInt(i2) + i2 + 4;
            int i4 = ((ByteBuffer) tl1Var.f3721).getInt(i3) + i3;
            ByteBuffer byteBuffer = (ByteBuffer) tl1Var.f3721;
            sl1Var2.f3721 = byteBuffer;
            if (byteBuffer != null) {
                sl1Var2.f3719 = i4;
                int i5 = i4 - byteBuffer.getInt(i4);
                sl1Var2.f3720 = i5;
                s = ((ByteBuffer) sl1Var2.f3721).getShort(i5);
            } else {
                s = 0;
                sl1Var2.f3719 = 0;
                sl1Var2.f3720 = 0;
            }
            sl1Var2.f3722 = s;
        }
        return sl1Var2;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final int m5453(int i2) {
        sl1 m5452 = m5452();
        int m3971 = m5452.m3971(16);
        if (m3971 == 0) {
            return 0;
        }
        ByteBuffer byteBuffer = (ByteBuffer) m5452.f3721;
        int i3 = m3971 + m5452.f3719;
        return byteBuffer.getInt((i2 << 2) + byteBuffer.getInt(i3) + i3 + 4);
    }
}
