package i;

import android.content.Context;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class td extends aj0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ yy f13970;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ aj0 f13971;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ cr f13972;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ lx0 f13973;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(yy yyVar, aj0 aj0Var, lx0 lx0Var, cr crVar) {
        super(1);
        this.f13970 = yyVar;
        this.f13971 = aj0Var;
        this.f13973 = lx0Var;
        this.f13972 = crVar;
    }

    @Override // i.xw0
    public final boolean isCancelled() {
        return this.f13971.isCancelled();
    }

    @Override // i.aj0
    /* renamed from: ۦۖۢ */
    public final void mo3505(Object obj) {
        String str = (String) obj;
        yy.m10229(this.f13973);
        Context context = (Context) this.f13970.f17017;
        try {
            ox0 m4567 = d43.m4567(context);
            long currentTimeMillis = System.currentTimeMillis();
            m4567.f11173 = currentTimeMillis;
            d43.m4566(d43.f4112).m7590("last_backup_timestamp", String.valueOf(currentTimeMillis));
            ox0 m45672 = d43.m4567(context);
            String mo4053 = this.f13972.mo4053();
            m45672.f11170 = mo4053;
            nx0 m4566 = d43.m4566(d43.f4112);
            if (mo4053 == null) {
                mo4053 = "";
            }
            m4566.m7590("last_backup_provider", mo4053);
            d43.m4567(context).m7965(null);
        } catch (Exception unused) {
        }
        this.f13971.m3506(str);
    }

    @Override // i.aj0
    /* renamed from: ۦۖۨ */
    public final void mo3508(String str) {
        yy yyVar = this.f13970;
        yy.m10229(this.f13973);
        try {
            d43.m4567((Context) yyVar.f17017).m7965(str);
        } catch (Exception unused) {
        }
        this.f13971.m3504(str);
    }

    @Override // i.aj0
    /* renamed from: ۦۖ۫ */
    public final void mo3509() {
        yy.m10229(this.f13973);
        this.f13971.mo3509();
    }
}
