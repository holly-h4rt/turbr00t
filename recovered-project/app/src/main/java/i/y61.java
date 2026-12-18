package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y61 extends w61 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f16587 = -1;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public float f16588 = Float.NaN;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f16591 = Float.NaN;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f16592 = Float.NaN;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f16589 = Float.NaN;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f16590 = Float.NaN;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public float f16583 = Float.NaN;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public float f16584 = Float.NaN;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f16581 = Float.NaN;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f16582 = Float.NaN;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public float f16586 = Float.NaN;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f16585 = Float.NaN;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f16578 = Float.NaN;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f16579 = Float.NaN;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f16580 = Float.NaN;

    public y61() {
        this.f15582 = new HashMap();
    }

    @Override // i.w61
    /* renamed from: ۦۖ۠ */
    public final void mo3353(Context context, AttributeSet attributeSet) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9288);
        SparseIntArray sparseIntArray = x61.f16108;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray2 = x61.f16108;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f16588 = obtainStyledAttributes.getFloat(index, this.f16588);
                    break;
                case 2:
                    this.f16591 = obtainStyledAttributes.getDimension(index, this.f16591);
                    break;
                case 3:
                case 11:
                default:
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f16592 = obtainStyledAttributes.getFloat(index, this.f16592);
                    break;
                case 5:
                    this.f16589 = obtainStyledAttributes.getFloat(index, this.f16589);
                    break;
                case 6:
                    this.f16590 = obtainStyledAttributes.getFloat(index, this.f16590);
                    break;
                case 7:
                    this.f16582 = obtainStyledAttributes.getFloat(index, this.f16582);
                    break;
                case 8:
                    this.f16581 = obtainStyledAttributes.getFloat(index, this.f16581);
                    break;
                case 9:
                    obtainStyledAttributes.getString(index);
                    break;
                case 10:
                    if (MotionLayout.f704) {
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f15583);
                        this.f15583 = resourceId;
                        if (resourceId != -1) {
                            break;
                        }
                        this.f15585 = obtainStyledAttributes.getString(index);
                        break;
                    } else {
                        if (obtainStyledAttributes.peekValue(index).type != 3) {
                            this.f15583 = obtainStyledAttributes.getResourceId(index, this.f15583);
                            break;
                        }
                        this.f15585 = obtainStyledAttributes.getString(index);
                    }
                case 12:
                    this.f15584 = obtainStyledAttributes.getInt(index, this.f15584);
                    break;
                case 13:
                    this.f16587 = obtainStyledAttributes.getInteger(index, this.f16587);
                    break;
                case 14:
                    this.f16586 = obtainStyledAttributes.getFloat(index, this.f16586);
                    break;
                case 15:
                    this.f16585 = obtainStyledAttributes.getDimension(index, this.f16585);
                    break;
                case 16:
                    this.f16578 = obtainStyledAttributes.getDimension(index, this.f16578);
                    break;
                case 17:
                    this.f16579 = obtainStyledAttributes.getDimension(index, this.f16579);
                    break;
                case 18:
                    this.f16580 = obtainStyledAttributes.getFloat(index, this.f16580);
                    break;
                case 19:
                    this.f16583 = obtainStyledAttributes.getDimension(index, this.f16583);
                    break;
                case 20:
                    this.f16584 = obtainStyledAttributes.getDimension(index, this.f16584);
                    break;
            }
        }
    }

    @Override // i.w61
    /* renamed from: ۦۖۡ */
    public final void mo6072(HashMap hashMap) {
        if (this.f16587 != -1) {
            if (!Float.isNaN(this.f16588)) {
                hashMap.put("alpha", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16591)) {
                hashMap.put("elevation", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16592)) {
                hashMap.put("rotation", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16589)) {
                hashMap.put("rotationX", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16590)) {
                hashMap.put("rotationY", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16583)) {
                hashMap.put("transformPivotX", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16584)) {
                hashMap.put("transformPivotY", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16585)) {
                hashMap.put("translationX", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16578)) {
                hashMap.put("translationY", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16579)) {
                hashMap.put("translationZ", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16581)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16582)) {
                hashMap.put("scaleX", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16586)) {
                hashMap.put("scaleY", Integer.valueOf(this.f16587));
            }
            if (!Float.isNaN(this.f16580)) {
                hashMap.put("progress", Integer.valueOf(this.f16587));
            }
            if (this.f15582.size() > 0) {
                Iterator it = this.f15582.keySet().iterator();
                while (it.hasNext()) {
                    hashMap.put(f30.m5292("CUSTOM,", (String) it.next()), Integer.valueOf(this.f16587));
                }
            }
        }
    }

    @Override // i.w61
    /* renamed from: ۦۖۢ */
    public final void mo3354(HashSet hashSet) {
        if (!Float.isNaN(this.f16588)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f16591)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f16592)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f16589)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f16590)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f16583)) {
            hashSet.add("transformPivotX");
        }
        if (!Float.isNaN(this.f16584)) {
            hashSet.add("transformPivotY");
        }
        if (!Float.isNaN(this.f16585)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f16578)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f16579)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f16581)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f16582)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f16586)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f16580)) {
            hashSet.add("progress");
        }
        if (this.f15582.size() > 0) {
            Iterator it = this.f15582.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m10050(Object obj, String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1913008125:
                if (str.equals("motionProgress")) {
                    c = 0;
                    break;
                }
                break;
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c = 1;
                    break;
                }
                break;
            case -1249320806:
                if (str.equals("rotationX")) {
                    c = 2;
                    break;
                }
                break;
            case -1249320805:
                if (str.equals("rotationY")) {
                    c = 3;
                    break;
                }
                break;
            case -1225497657:
                if (str.equals("translationX")) {
                    c = 4;
                    break;
                }
                break;
            case -1225497656:
                if (str.equals("translationY")) {
                    c = 5;
                    break;
                }
                break;
            case -1225497655:
                if (str.equals("translationZ")) {
                    c = 6;
                    break;
                }
                break;
            case -908189618:
                if (str.equals("scaleX")) {
                    c = 7;
                    break;
                }
                break;
            case -908189617:
                if (str.equals("scaleY")) {
                    c = '\b';
                    break;
                }
                break;
            case -760884510:
                if (str.equals("transformPivotX")) {
                    c = '\t';
                    break;
                }
                break;
            case -760884509:
                if (str.equals("transformPivotY")) {
                    c = '\n';
                    break;
                }
                break;
            case -40300674:
                if (str.equals("rotation")) {
                    c = 11;
                    break;
                }
                break;
            case -4379043:
                if (str.equals("elevation")) {
                    c = '\f';
                    break;
                }
                break;
            case 37232917:
                if (str.equals("transitionPathRotate")) {
                    c = '\r';
                    break;
                }
                break;
            case 92909918:
                if (str.equals("alpha")) {
                    c = 14;
                    break;
                }
                break;
            case 579057826:
                if (str.equals("curveFit")) {
                    c = 15;
                    break;
                }
                break;
            case 1941332754:
                if (str.equals("visibility")) {
                    c = 16;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.f16580 = w61.m9775((Number) obj);
                return;
            case 1:
                break;
            case 2:
                this.f16589 = w61.m9775((Number) obj);
                return;
            case 3:
                this.f16590 = w61.m9775((Number) obj);
                return;
            case 4:
                this.f16585 = w61.m9775((Number) obj);
                return;
            case 5:
                this.f16578 = w61.m9775((Number) obj);
                return;
            case 6:
                this.f16579 = w61.m9775((Number) obj);
                return;
            case 7:
                this.f16582 = w61.m9775((Number) obj);
                return;
            case '\b':
                this.f16586 = w61.m9775((Number) obj);
                return;
            case '\t':
                this.f16583 = w61.m9775((Number) obj);
                return;
            case '\n':
                this.f16584 = w61.m9775((Number) obj);
                return;
            case 11:
                this.f16592 = w61.m9775((Number) obj);
                return;
            case '\f':
                this.f16591 = w61.m9775((Number) obj);
                return;
            case '\r':
                this.f16581 = w61.m9775((Number) obj);
                return;
            case 14:
                this.f16588 = w61.m9775((Number) obj);
                return;
            case 15:
                Number number = (Number) obj;
                this.f16587 = number instanceof Integer ? ((Integer) number).intValue() : Integer.parseInt(number.toString());
                return;
            case 16:
                if (obj instanceof Boolean) {
                    return;
                }
                break;
            default:
                return;
        }
        obj.toString();
    }

    @Override // i.w61
    /* renamed from: ۦۖۨ */
    public final w61 clone() {
        y61 y61Var = new y61();
        super.m9776(this);
        y61Var.f16587 = this.f16587;
        y61Var.f16588 = this.f16588;
        y61Var.f16591 = this.f16591;
        y61Var.f16592 = this.f16592;
        y61Var.f16589 = this.f16589;
        y61Var.f16590 = this.f16590;
        y61Var.f16583 = this.f16583;
        y61Var.f16584 = this.f16584;
        y61Var.f16581 = this.f16581;
        y61Var.f16582 = this.f16582;
        y61Var.f16586 = this.f16586;
        y61Var.f16585 = this.f16585;
        y61Var.f16578 = this.f16578;
        y61Var.f16579 = this.f16579;
        y61Var.f16580 = this.f16580;
        return y61Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x0094, code lost:
    
        if (r1.equals("scaleY") == false) goto L56;
     */
    @Override // i.w61
    /* renamed from: ۦۖ۫ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void mo3357(HashMap hashMap) {
        int i2;
        float f;
        for (String str : hashMap.keySet()) {
            o83 o83Var = (o83) hashMap.get(str);
            if (o83Var != null) {
                char c = 7;
                if (str.startsWith("CUSTOM")) {
                    ev evVar = (ev) this.f15582.get(str.substring(7));
                    if (evVar != null) {
                        ((l83) o83Var).f8869.append(this.f15584, evVar);
                    }
                } else {
                    switch (str.hashCode()) {
                        case -1249320806:
                            if (str.equals("rotationX")) {
                                c = 0;
                                break;
                            }
                            break;
                        case -1249320805:
                            if (str.equals("rotationY")) {
                                c = 1;
                                break;
                            }
                            break;
                        case -1225497657:
                            if (str.equals("translationX")) {
                                c = 2;
                                break;
                            }
                            break;
                        case -1225497656:
                            if (str.equals("translationY")) {
                                c = 3;
                                break;
                            }
                            break;
                        case -1225497655:
                            if (str.equals("translationZ")) {
                                c = 4;
                                break;
                            }
                            break;
                        case -1001078227:
                            if (str.equals("progress")) {
                                c = 5;
                                break;
                            }
                            break;
                        case -908189618:
                            if (str.equals("scaleX")) {
                                c = 6;
                                break;
                            }
                            break;
                        case -908189617:
                            break;
                        case -760884510:
                            if (str.equals("transformPivotX")) {
                                c = '\b';
                                break;
                            }
                            break;
                        case -760884509:
                            if (str.equals("transformPivotY")) {
                                c = '\t';
                                break;
                            }
                            break;
                        case -40300674:
                            if (str.equals("rotation")) {
                                c = '\n';
                                break;
                            }
                            break;
                        case -4379043:
                            if (str.equals("elevation")) {
                                c = 11;
                                break;
                            }
                            break;
                        case 37232917:
                            if (str.equals("transitionPathRotate")) {
                                c = '\f';
                                break;
                            }
                            break;
                        case 92909918:
                            if (str.equals("alpha")) {
                                c = '\r';
                                break;
                            }
                            break;
                    }
                    c = 65535;
                    switch (c) {
                        case 0:
                            if (Float.isNaN(this.f16589)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16589;
                                break;
                            }
                        case 1:
                            if (Float.isNaN(this.f16590)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16590;
                                break;
                            }
                        case 2:
                            if (Float.isNaN(this.f16585)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16585;
                                break;
                            }
                        case 3:
                            if (Float.isNaN(this.f16578)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16578;
                                break;
                            }
                        case 4:
                            if (Float.isNaN(this.f16579)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16579;
                                break;
                            }
                        case 5:
                            if (Float.isNaN(this.f16580)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16580;
                                break;
                            }
                        case 6:
                            if (Float.isNaN(this.f16582)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16582;
                                break;
                            }
                        case 7:
                            if (Float.isNaN(this.f16586)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16586;
                                break;
                            }
                        case '\b':
                            if (Float.isNaN(this.f16589)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16583;
                                break;
                            }
                        case '\t':
                            if (Float.isNaN(this.f16590)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16584;
                                break;
                            }
                        case '\n':
                            if (Float.isNaN(this.f16592)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16592;
                                break;
                            }
                        case 11:
                            if (Float.isNaN(this.f16591)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16591;
                                break;
                            }
                        case '\f':
                            if (Float.isNaN(this.f16581)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16581;
                                break;
                            }
                        case '\r':
                            if (Float.isNaN(this.f16588)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f16588;
                                break;
                            }
                    }
                    o83Var.mo6722(f, i2);
                }
            }
        }
    }
}
