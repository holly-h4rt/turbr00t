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
public final class a71 extends w61 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f2575 = 0;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f2576 = -1;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public String f2579 = null;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f2580 = Float.NaN;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f2577 = 0.0f;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f2578 = 0.0f;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public float f2571 = Float.NaN;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f2572 = -1;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f2569 = Float.NaN;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f2570 = Float.NaN;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public float f2574 = Float.NaN;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f2573 = Float.NaN;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f2566 = Float.NaN;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public float f2567 = Float.NaN;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f2568 = Float.NaN;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public float f2583 = Float.NaN;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public float f2584 = Float.NaN;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public float f2582 = Float.NaN;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public float f2581 = Float.NaN;

    public a71() {
        this.f15582 = new HashMap();
    }

    @Override // i.w61
    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void mo3353(Context context, AttributeSet attributeSet) {
        int i2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9289);
        SparseIntArray sparseIntArray = z61.f17161;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = obtainStyledAttributes.getIndex(i3);
            SparseIntArray sparseIntArray2 = z61.f17161;
            switch (sparseIntArray2.get(index)) {
                case 1:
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
                case 2:
                    this.f15584 = obtainStyledAttributes.getInt(index, this.f15584);
                    break;
                case 3:
                    obtainStyledAttributes.getString(index);
                    break;
                case 4:
                    this.f2575 = obtainStyledAttributes.getInteger(index, this.f2575);
                    break;
                case 5:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        this.f2579 = obtainStyledAttributes.getString(index);
                        i2 = 7;
                    } else {
                        i2 = obtainStyledAttributes.getInt(index, this.f2576);
                    }
                    this.f2576 = i2;
                    break;
                case 6:
                    this.f2580 = obtainStyledAttributes.getFloat(index, this.f2580);
                    break;
                case 7:
                    int i4 = obtainStyledAttributes.peekValue(index).type;
                    float f = this.f2577;
                    this.f2577 = i4 == 5 ? obtainStyledAttributes.getDimension(index, f) : obtainStyledAttributes.getFloat(index, f);
                    break;
                case 8:
                    this.f2572 = obtainStyledAttributes.getInt(index, this.f2572);
                    break;
                case 9:
                    this.f2569 = obtainStyledAttributes.getFloat(index, this.f2569);
                    break;
                case 10:
                    this.f2570 = obtainStyledAttributes.getDimension(index, this.f2570);
                    break;
                case 11:
                    this.f2574 = obtainStyledAttributes.getFloat(index, this.f2574);
                    break;
                case 12:
                    this.f2566 = obtainStyledAttributes.getFloat(index, this.f2566);
                    break;
                case 13:
                    this.f2567 = obtainStyledAttributes.getFloat(index, this.f2567);
                    break;
                case 14:
                    this.f2573 = obtainStyledAttributes.getFloat(index, this.f2573);
                    break;
                case 15:
                    this.f2568 = obtainStyledAttributes.getFloat(index, this.f2568);
                    break;
                case 16:
                    this.f2583 = obtainStyledAttributes.getFloat(index, this.f2583);
                    break;
                case 17:
                    this.f2584 = obtainStyledAttributes.getDimension(index, this.f2584);
                    break;
                case 18:
                    this.f2582 = obtainStyledAttributes.getDimension(index, this.f2582);
                    break;
                case 19:
                    this.f2581 = obtainStyledAttributes.getDimension(index, this.f2581);
                    break;
                case 20:
                    this.f2571 = obtainStyledAttributes.getFloat(index, this.f2571);
                    break;
                case 21:
                    this.f2578 = obtainStyledAttributes.getFloat(index, this.f2578) / 360.0f;
                    break;
                default:
                    sparseIntArray2.get(index);
                    break;
            }
        }
    }

    @Override // i.w61
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final void mo3354(HashSet hashSet) {
        if (!Float.isNaN(this.f2569)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f2570)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f2574)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f2566)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f2567)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f2568)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f2583)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f2573)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f2584)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f2582)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f2581)) {
            hashSet.add("translationZ");
        }
        if (this.f15582.size() > 0) {
            Iterator it = this.f15582.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00b7, code lost:
    
        if (r1.equals("scaleY") == false) goto L61;
     */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m3355(HashMap hashMap) {
        e73 e73Var;
        float f;
        e73 e73Var2;
        for (String str : hashMap.keySet()) {
            char c = 7;
            if (str.startsWith("CUSTOM")) {
                ev evVar = (ev) this.f15582.get(str.substring(7));
                if (evVar != null && evVar.f5222 == 2 && (e73Var = (e73) hashMap.get(str)) != null) {
                    int i2 = this.f15584;
                    int i3 = this.f2576;
                    String str2 = this.f2579;
                    int i4 = this.f2572;
                    e73Var.f4906.add(new c71(i2, this.f2580, this.f2577, this.f2578, evVar.m5210()));
                    if (i4 != -1) {
                        e73Var.f4905 = i4;
                    }
                    e73Var.f4910 = i3;
                    e73Var.mo3691(evVar);
                    e73Var.f4907 = str2;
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
                    case -40300674:
                        if (str.equals("rotation")) {
                            c = '\b';
                            break;
                        }
                        break;
                    case -4379043:
                        if (str.equals("elevation")) {
                            c = '\t';
                            break;
                        }
                        break;
                    case 37232917:
                        if (str.equals("transitionPathRotate")) {
                            c = '\n';
                            break;
                        }
                        break;
                    case 92909918:
                        if (str.equals("alpha")) {
                            c = 11;
                            break;
                        }
                        break;
                    case 156108012:
                        if (str.equals("waveOffset")) {
                            c = '\f';
                            break;
                        }
                        break;
                    case 1530034690:
                        if (str.equals("wavePhase")) {
                            c = '\r';
                            break;
                        }
                        break;
                }
                c = 65535;
                switch (c) {
                    case 0:
                        f = this.f2566;
                        break;
                    case 1:
                        f = this.f2567;
                        break;
                    case 2:
                        f = this.f2584;
                        break;
                    case 3:
                        f = this.f2582;
                        break;
                    case 4:
                        f = this.f2581;
                        break;
                    case 5:
                        f = this.f2571;
                        break;
                    case 6:
                        f = this.f2568;
                        break;
                    case 7:
                        f = this.f2583;
                        break;
                    case '\b':
                        f = this.f2574;
                        break;
                    case '\t':
                        f = this.f2570;
                        break;
                    case '\n':
                        f = this.f2573;
                        break;
                    case 11:
                        f = this.f2569;
                        break;
                    case '\f':
                        f = this.f2577;
                        break;
                    case '\r':
                        f = this.f2578;
                        break;
                    default:
                        str.startsWith("CUSTOM");
                        f = Float.NaN;
                        break;
                }
                float f2 = f;
                if (!Float.isNaN(f2) && (e73Var2 = (e73) hashMap.get(str)) != null) {
                    int i5 = this.f15584;
                    int i6 = this.f2576;
                    String str3 = this.f2579;
                    int i7 = this.f2572;
                    e73Var2.f4906.add(new c71(i5, this.f2580, this.f2577, this.f2578, f2));
                    if (i7 != -1) {
                        e73Var2.f4905 = i7;
                    }
                    e73Var2.f4910 = i6;
                    e73Var2.f4907 = str3;
                }
            }
        }
    }

    @Override // i.w61
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final w61 clone() {
        a71 a71Var = new a71();
        super.m9776(this);
        a71Var.f2575 = this.f2575;
        a71Var.f2576 = this.f2576;
        a71Var.f2579 = this.f2579;
        a71Var.f2580 = this.f2580;
        a71Var.f2577 = this.f2577;
        a71Var.f2578 = this.f2578;
        a71Var.f2571 = this.f2571;
        a71Var.f2572 = this.f2572;
        a71Var.f2569 = this.f2569;
        a71Var.f2570 = this.f2570;
        a71Var.f2574 = this.f2574;
        a71Var.f2573 = this.f2573;
        a71Var.f2566 = this.f2566;
        a71Var.f2567 = this.f2567;
        a71Var.f2568 = this.f2568;
        a71Var.f2583 = this.f2583;
        a71Var.f2584 = this.f2584;
        a71Var.f2582 = this.f2582;
        a71Var.f2581 = this.f2581;
        return a71Var;
    }

    @Override // i.w61
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void mo3357(HashMap hashMap) {
        throw null;
    }
}
