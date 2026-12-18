package i;

import android.graphics.Rect;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hm1 implements Comparable {

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f6739;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f6736 = 0.0f;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f6737 = 0;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final LinkedHashMap f6738 = new LinkedHashMap();

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f6733 = 1.0f;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f6734 = 0.0f;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f6735 = 0.0f;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public float f6747 = 0.0f;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public float f6748 = 1.0f;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public float f6742 = 1.0f;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public float f6740 = Float.NaN;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public float f6741 = Float.NaN;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public float f6745 = 0.0f;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public float f6746 = 0.0f;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public float f6743 = 0.0f;
    public float O = Float.NaN;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public float f6744 = Float.NaN;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static boolean m5862(float f, float f2) {
        return Float.isNaN(f) || Float.isNaN(f2) ? Float.isNaN(f) != Float.isNaN(f2) : Math.abs(f - f2) > 1.0E-6f;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((hm1) obj).getClass();
        return 0;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:8:0x0023. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:14:0x016a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x013e A[SYNTHETIC] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m5863(HashMap hashMap, int i2) {
        float f;
        for (String str : hashMap.keySet()) {
            o83 o83Var = (o83) hashMap.get(str);
            if (o83Var != null) {
                str.getClass();
                switch (str.hashCode()) {
                    case -1249320806:
                        if (str.equals("rotationX")) {
                            if (!Float.isNaN(this.f6747)) {
                                f = this.f6747;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 0.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                            String str2 = str.split(",")[1];
                            LinkedHashMap linkedHashMap = this.f6738;
                            if (linkedHashMap.containsKey(str2)) {
                                ev evVar = (ev) linkedHashMap.get(str2);
                                if (o83Var instanceof l83) {
                                    ((l83) o83Var).f8869.append(i2, evVar);
                                    break;
                                } else {
                                    evVar.m5210();
                                    o83Var.toString();
                                    break;
                                }
                            } else {
                                break;
                            }
                        } else {
                            "UNKNOWN spline ".concat(str);
                            break;
                        }
                    case -1249320805:
                        if (str.equals("rotationY")) {
                            if (!Float.isNaN(this.f6736)) {
                                f = this.f6736;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 0.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case -1225497657:
                        if (str.equals("translationX")) {
                            if (!Float.isNaN(this.f6745)) {
                                f = this.f6745;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 0.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case -1225497656:
                        if (str.equals("translationY")) {
                            if (!Float.isNaN(this.f6746)) {
                                f = this.f6746;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 0.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case -1225497655:
                        if (str.equals("translationZ")) {
                            if (!Float.isNaN(this.f6743)) {
                                f = this.f6743;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 0.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case -1001078227:
                        if (str.equals("progress")) {
                            if (!Float.isNaN(this.f6744)) {
                                f = this.f6744;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 0.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case -908189618:
                        if (str.equals("scaleX")) {
                            if (!Float.isNaN(this.f6748)) {
                                f = this.f6748;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 1.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case -908189617:
                        if (str.equals("scaleY")) {
                            if (!Float.isNaN(this.f6742)) {
                                f = this.f6742;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 1.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case -760884510:
                        if (str.equals("transformPivotX")) {
                            if (!Float.isNaN(this.f6740)) {
                                f = this.f6740;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 0.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case -760884509:
                        if (str.equals("transformPivotY")) {
                            if (!Float.isNaN(this.f6741)) {
                                f = this.f6741;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 0.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case -40300674:
                        if (str.equals("rotation")) {
                            if (!Float.isNaN(this.f6735)) {
                                f = this.f6735;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 0.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            if (!Float.isNaN(this.f6734)) {
                                f = this.f6734;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 0.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            if (!Float.isNaN(this.O)) {
                                f = this.O;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 0.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            if (!Float.isNaN(this.f6733)) {
                                f = this.f6733;
                                o83Var.mo6722(f, i2);
                                break;
                            }
                            f = 1.0f;
                            o83Var.mo6722(f, i2);
                        } else if (str.startsWith("CUSTOM")) {
                        }
                        break;
                    default:
                        if (str.startsWith("CUSTOM")) {
                        }
                        break;
                }
            }
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final void m5864(Rect rect, androidx.constraintlayout.widget.e eVar, int i2, int i3) {
        float f;
        rect.width();
        rect.height();
        androidx.constraintlayout.widget.d m2222 = eVar.m2222(i3);
        mv mvVar = m2222.f985;
        lv lvVar = m2222.f980;
        int i4 = mvVar.f9859;
        this.f6737 = i4;
        int i5 = mvVar.f9857;
        this.f6739 = i5;
        this.f6733 = (i5 == 0 || i4 != 0) ? mvVar.f9856 : 0.0f;
        nv nvVar = m2222.f979;
        boolean z = nvVar.f10380;
        this.f6734 = nvVar.f10381;
        this.f6735 = nvVar.f10391;
        this.f6747 = nvVar.f10393;
        this.f6736 = nvVar.f10386;
        this.f6748 = nvVar.f10384;
        this.f6742 = nvVar.f10385;
        this.f6740 = nvVar.f10389;
        this.f6741 = nvVar.f10390;
        this.f6745 = nvVar.f10388;
        this.f6746 = nvVar.f10382;
        this.f6743 = nvVar.f10383;
        ne0.m7539(lvVar.f9160);
        this.O = lvVar.f9164;
        this.f6744 = m2222.f985.f9855;
        for (String str : m2222.f981.keySet()) {
            ev evVar = (ev) m2222.f981.get(str);
            int m9748 = vs1.m9748(evVar.f5222);
            if (m9748 != 4 && m9748 != 5 && m9748 != 7) {
                this.f6738.put(str, evVar);
            }
        }
        float f2 = 90.0f;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        return;
                    }
                }
            }
            f = this.f6735 + 90.0f;
            this.f6735 = f;
            if (f > 180.0f) {
                f2 = 360.0f;
                this.f6735 = f - f2;
            }
            return;
        }
        f = this.f6735;
        this.f6735 = f - f2;
    }
}
