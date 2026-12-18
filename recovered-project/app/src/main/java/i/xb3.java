package i;

import android.os.Build;
import android.view.View;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class xb3 {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final ac3 f16184;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ac3 f16185;

    static {
        int i2 = Build.VERSION.SDK_INT;
        f16184 = (i2 >= 34 ? new pb3() : i2 >= 30 ? new ob3() : new nb3()).mo6747().f2670.mo9297().f2670.mo9124().f2670.mo9125();
    }

    public xb3(ac3 ac3Var) {
        this.f16185 = ac3Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xb3) {
            xb3 xb3Var = (xb3) obj;
            if (mo8814() == xb3Var.mo8814() && mo9122() == xb3Var.mo9122() && Objects.equals(mo8812(), xb3Var.mo8812()) && Objects.equals(mo9123(), xb3Var.mo9123()) && Objects.equals(mo9296(), xb3Var.mo9296())) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(mo8814()), Boolean.valueOf(mo9122()), mo8812(), mo9123(), mo9296());
    }

    /* renamed from: ۥۡ۬ۗ */
    public void mo8809(j21[] j21VarArr) {
    }

    /* renamed from: ۦۖۖ */
    public void mo8810(ac3 ac3Var) {
    }

    /* renamed from: ۦۖۗ */
    public void mo9121(j21 j21Var) {
    }

    /* renamed from: ۦۖۘ */
    public ac3 mo8811(int i2, int i3, int i4, int i5) {
        return f16184;
    }

    /* renamed from: ۦۖۙ */
    public boolean mo9122() {
        return false;
    }

    /* renamed from: ۦۖۚ */
    public j21 mo8812() {
        return j21.f7521;
    }

    /* renamed from: ۦۖۛ */
    public j21 mo9467() {
        return mo8812();
    }

    /* renamed from: ۦۖۜ */
    public boolean mo8813(int i2) {
        return true;
    }

    /* renamed from: ۦۖ۟ */
    public boolean mo8814() {
        return false;
    }

    /* renamed from: ۦۖ۠ */
    public v70 mo9296() {
        return null;
    }

    /* renamed from: ۦۖۡ */
    public j21 mo8815(int i2) {
        return j21.f7521;
    }

    /* renamed from: ۦۖۢ */
    public void mo8816(View view) {
    }

    /* renamed from: ۦۖۤ */
    public j21 mo9123() {
        return j21.f7521;
    }

    /* renamed from: ۦۖۥ */
    public j21 mo9468() {
        return mo8812();
    }

    /* renamed from: ۦۖۦ */
    public j21 mo8817(int i2) {
        if ((i2 & 8) == 0) {
            return j21.f7521;
        }
        jk.m6316("Unable to query the maximum insets for IME");
        return null;
    }

    /* renamed from: ۦۖۧ */
    public j21 mo9469() {
        return mo8812();
    }

    /* renamed from: ۦۖۨ */
    public ac3 mo9124() {
        return this.f16185;
    }

    /* renamed from: ۦۖ۫ */
    public ac3 mo9297() {
        return this.f16185;
    }

    /* renamed from: ۦۖ۬ */
    public ac3 mo9125() {
        return this.f16185;
    }

    /* renamed from: ۦۗ۫ */
    public void mo8821(int i2) {
    }
}
