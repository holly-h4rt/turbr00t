package i;

import java.io.Closeable;
import java.io.Flushable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class w51 implements Closeable, Flushable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public d20 f15573;

    static {
        bu0.m3844(ui2.values());
        ui2.CAN_WRITE_FORMATTED_NUMBERS.mo4200();
        ui2.CAN_WRITE_BINARY_NATIVELY.mo4200();
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static void m9771(String str) {
        throw new h61(str, null, null);
    }

    /* renamed from: ۦۖۖ */
    public abstract void mo5798();

    /* renamed from: ۦۖۛ */
    public abstract void mo5799(boolean z);

    /* renamed from: ۦۖ۟ */
    public abstract void mo5800();

    /* renamed from: ۦۖ۠ */
    public abstract void mo5801(hg hgVar, byte[] bArr, int i2);

    /* renamed from: ۦۗۖ */
    public abstract void mo5802(float f);

    /* renamed from: ۦۗۢ */
    public abstract void mo5803(String str);

    /* renamed from: ۦۗۦ */
    public abstract void mo5804(double d);

    /* renamed from: ۦۗۧ */
    public abstract void mo5805();

    /* renamed from: ۦۘۧ */
    public abstract void mo5806(long j);

    /* renamed from: ۦۘ۬ */
    public abstract void mo5807(int i2);

    /* renamed from: ۦۙۛ */
    public abstract void mo5811(String str);

    /* renamed from: ۦۙۜ, reason: contains not printable characters */
    public final void m9772(String str, String str2) {
        mo5803(str);
        mo5811(str2);
    }

    /* renamed from: ۦۙۤ */
    public abstract void mo5812(char[] cArr, int i2);

    /* renamed from: ۦۙۥ */
    public abstract void mo5813(nd2 nd2Var);

    /* renamed from: ۦۙۦ */
    public abstract void mo5814(String str);

    /* renamed from: ۦۙۧ */
    public abstract void mo5815();

    /* renamed from: ۦۙۨ */
    public abstract void mo5816();

    /* renamed from: ۦۙ۬ */
    public abstract void mo5817(char c);
}
