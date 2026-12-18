package i;

import acr.browser.lightning.view.Barcode;
import androidx.work.OverwritingInputMerger;
import com.dropbox.core.util.IOUtil;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jd3 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f7699;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final xs1 f7700;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final int f7701;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final long f7702;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public long f7703;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final int f7704;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final gc f7705;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final long f7706;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final long f7707;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final kz f7708;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final kz f7709;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f7710;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public long f7711;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public gw f7712;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final long f7713;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public long f7714;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public yc3 f7715;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f7716;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f7717;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final int f7718;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public String f7719;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public int f7720;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final Boolean f7721;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final int f7722;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public long f7723;

    static {
        qb1.m8389("WorkSpec");
    }

    public jd3(String str, yc3 yc3Var, String str2, String str3, kz kzVar, kz kzVar2, long j, long j2, long j3, gw gwVar, int i2, gc gcVar, long j4, long j5, long j6, long j7, boolean z, xs1 xs1Var, int i3, int i4, long j8, int i5, int i6, String str4, Boolean bool) {
        str.getClass();
        yc3Var.getClass();
        str2.getClass();
        str3.getClass();
        kzVar.getClass();
        kzVar2.getClass();
        gwVar.getClass();
        gcVar.getClass();
        xs1Var.getClass();
        this.f7716 = str;
        this.f7715 = yc3Var;
        this.f7717 = str2;
        this.f7710 = str3;
        this.f7708 = kzVar;
        this.f7709 = kzVar2;
        this.f7713 = j;
        this.f7714 = j2;
        this.f7711 = j3;
        this.f7712 = gwVar;
        this.f7704 = i2;
        this.f7705 = gcVar;
        this.f7702 = j4;
        this.f7703 = j5;
        this.f7707 = j6;
        this.f7706 = j7;
        this.f7699 = z;
        this.f7700 = xs1Var;
        this.f7701 = i3;
        this.f7722 = i4;
        this.f7723 = j8;
        this.f7720 = i5;
        this.f7718 = i6;
        this.f7719 = str4;
        this.f7721 = bool;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ jd3(String str, yc3 yc3Var, String str2, String str3, kz kzVar, kz kzVar2, long j, long j2, long j3, gw gwVar, int i2, gc gcVar, long j4, long j5, long j6, long j7, boolean z, xs1 xs1Var, int i3, long j8, int i4, int i5, String str4, Boolean bool, int i6) {
        this(str, r2, str2, r4, r5, r6, r9, r11, r13, r1, r3, (i6 & 2048) != 0 ? gc.f6090 : gcVar, (i6 & 4096) != 0 ? 30000L : j4, (i6 & 8192) != 0 ? -1L : j5, (i6 & IOUtil.DEFAULT_COPY_BUFFER_SIZE) != 0 ? 0L : j6, (32768 & i6) == 0 ? j7 : -1L, (65536 & i6) != 0 ? false : z, (131072 & i6) != 0 ? xs1.f16376 : xs1Var, (262144 & i6) != 0 ? 0 : i3, 0, (1048576 & i6) != 0 ? Long.MAX_VALUE : j8, (2097152 & i6) != 0 ? 0 : i4, (4194304 & i6) != 0 ? -256 : i5, (8388608 & i6) != 0 ? null : str4, (i6 & 16777216) != 0 ? Boolean.FALSE : bool);
        yc3 yc3Var2 = (i6 & 2) != 0 ? yc3.f16702 : yc3Var;
        String name = (i6 & 8) != 0 ? OverwritingInputMerger.class.getName() : str3;
        kz kzVar3 = (i6 & 16) != 0 ? kz.f8713 : kzVar;
        kz kzVar4 = (i6 & 32) != 0 ? kz.f8713 : kzVar2;
        long j9 = (i6 & 64) != 0 ? 0L : j;
        long j10 = (i6 & 128) != 0 ? 0L : j2;
        long j11 = (i6 & Barcode.QR_CODE) != 0 ? 0L : j3;
        gw gwVar2 = (i6 & 512) != 0 ? gw.f6351 : gwVar;
        int i7 = (i6 & Barcode.UPC_E) != 0 ? 0 : i2;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static jd3 m6241(jd3 jd3Var, String str, yc3 yc3Var, String str2, kz kzVar, int i2, long j, int i3, int i4, long j2, int i5, int i6) {
        String str3 = (i6 & 1) != 0 ? jd3Var.f7716 : str;
        yc3 yc3Var2 = (i6 & 2) != 0 ? jd3Var.f7715 : yc3Var;
        String str4 = (i6 & 4) != 0 ? jd3Var.f7717 : str2;
        String str5 = jd3Var.f7710;
        kz kzVar2 = (i6 & 16) != 0 ? jd3Var.f7708 : kzVar;
        kz kzVar3 = jd3Var.f7709;
        String str6 = str3;
        yc3 yc3Var3 = yc3Var2;
        String str7 = str4;
        kz kzVar4 = kzVar2;
        long j3 = jd3Var.f7713;
        long j4 = jd3Var.f7714;
        long j5 = jd3Var.f7711;
        gw gwVar = jd3Var.f7712;
        int i7 = (i6 & Barcode.UPC_E) != 0 ? jd3Var.f7704 : i2;
        gc gcVar = jd3Var.f7705;
        long j6 = jd3Var.f7702;
        long j7 = (i6 & 8192) != 0 ? jd3Var.f7703 : j;
        long j8 = jd3Var.f7707;
        long j9 = jd3Var.f7706;
        boolean z = jd3Var.f7699;
        xs1 xs1Var = jd3Var.f7700;
        int i8 = (i6 & 262144) != 0 ? jd3Var.f7701 : i3;
        int i9 = (i6 & 524288) != 0 ? jd3Var.f7722 : i4;
        long j10 = (i6 & 1048576) != 0 ? jd3Var.f7723 : j2;
        int i10 = (i6 & 2097152) != 0 ? jd3Var.f7720 : i5;
        int i11 = jd3Var.f7718;
        String str8 = jd3Var.f7719;
        Boolean bool = jd3Var.f7721;
        str6.getClass();
        yc3Var3.getClass();
        str7.getClass();
        str5.getClass();
        kzVar4.getClass();
        kzVar3.getClass();
        gwVar.getClass();
        gcVar.getClass();
        xs1Var.getClass();
        return new jd3(str6, yc3Var3, str7, str5, kzVar4, kzVar3, j3, j4, j5, gwVar, i7, gcVar, j6, j7, j8, j9, z, xs1Var, i8, i9, j10, i10, i11, str8, bool);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof jd3) {
            jd3 jd3Var = (jd3) obj;
            if (y21.m9980(this.f7716, jd3Var.f7716) && this.f7715 == jd3Var.f7715 && y21.m9980(this.f7717, jd3Var.f7717) && y21.m9980(this.f7710, jd3Var.f7710) && y21.m9980(this.f7708, jd3Var.f7708) && y21.m9980(this.f7709, jd3Var.f7709) && this.f7713 == jd3Var.f7713 && this.f7714 == jd3Var.f7714 && this.f7711 == jd3Var.f7711 && y21.m9980(this.f7712, jd3Var.f7712) && this.f7704 == jd3Var.f7704 && this.f7705 == jd3Var.f7705 && this.f7702 == jd3Var.f7702 && this.f7703 == jd3Var.f7703 && this.f7707 == jd3Var.f7707 && this.f7706 == jd3Var.f7706 && this.f7699 == jd3Var.f7699 && this.f7700 == jd3Var.f7700 && this.f7701 == jd3Var.f7701 && this.f7722 == jd3Var.f7722 && this.f7723 == jd3Var.f7723 && this.f7720 == jd3Var.f7720 && this.f7718 == jd3Var.f7718 && y21.m9980(this.f7719, jd3Var.f7719) && y21.m9980(this.f7721, jd3Var.f7721)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (Integer.hashCode(this.f7718) + ((Integer.hashCode(this.f7720) + ((Long.hashCode(this.f7723) + ((Integer.hashCode(this.f7722) + ((Integer.hashCode(this.f7701) + ((this.f7700.hashCode() + ((Boolean.hashCode(this.f7699) + ((Long.hashCode(this.f7706) + ((Long.hashCode(this.f7707) + ((Long.hashCode(this.f7703) + ((Long.hashCode(this.f7702) + ((this.f7705.hashCode() + ((Integer.hashCode(this.f7704) + ((this.f7712.hashCode() + ((Long.hashCode(this.f7711) + ((Long.hashCode(this.f7714) + ((Long.hashCode(this.f7713) + ((this.f7709.hashCode() + ((this.f7708.hashCode() + vs1.m9747(vs1.m9747((this.f7715.hashCode() + (this.f7716.hashCode() * 31)) * 31, 31, this.f7717), 31, this.f7710)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        String str = this.f7719;
        int hashCode2 = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.f7721;
        return hashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        return f30.m5288("{WorkSpec: ", this.f7716, "}");
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final long m6242() {
        return y21.m9982(this.f7715 == yc3.f16702 && this.f7704 > 0, this.f7704, this.f7705, this.f7702, this.f7703, this.f7701, m6243(), this.f7713, this.f7711, this.f7714, this.f7723);
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean m6243() {
        return this.f7714 != 0;
    }
}
