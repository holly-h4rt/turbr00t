package i;

import java.util.concurrent.Executor;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gu {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final hq f6306;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final boolean f6307;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final int f6308;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final boolean f6309;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final p12 f6310;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final p12 f6311;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final fc2 f6312;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final int f6313;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final int f6314;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final mz f6315;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int f6316;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final e20 f6317;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Executor f6318;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Executor f6319;

    public gu(hq hqVar) {
        Executor mo5059;
        e20 e20Var = u70.f14475;
        nx mo4122 = e20Var.mo4122(Math.max(1, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)));
        sh0 sh0Var = mo4122 instanceof sh0 ? (sh0) mo4122 : null;
        this.f6318 = (sh0Var == null || (mo5059 = sh0Var.mo5059()) == null) ? new t70(mo4122) : mo5059;
        this.f6317 = e20Var;
        Executor mo50592 = e20Var.mo5059();
        this.f6319 = mo50592 == null ? new t70(e20Var) : mo50592;
        this.f6312 = new fc2(3);
        this.f6310 = p12.f11447;
        this.f6311 = p12.f11453;
        this.f6315 = new mz(14, (byte) 0);
        this.f6316 = 4;
        this.f6313 = Integer.MAX_VALUE;
        this.f6308 = 20;
        this.f6314 = 8;
        this.f6309 = true;
        this.f6306 = new hq(2);
        this.f6307 = true;
    }
}
