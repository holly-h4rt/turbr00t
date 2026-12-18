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
public final class i71 extends w61 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f7061 = -1;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public float f7062 = Float.NaN;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public float f7065 = Float.NaN;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public float f7066 = Float.NaN;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f7063 = Float.NaN;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f7064 = Float.NaN;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public float f7057 = Float.NaN;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public float f7058 = Float.NaN;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public float f7055 = Float.NaN;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public float f7056 = Float.NaN;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public float f7060 = Float.NaN;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public float f7059 = Float.NaN;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public float f7052 = Float.NaN;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f7053 = 0;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public float f7054 = Float.NaN;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public float f7067 = 0.0f;

    public i71() {
        this.f15582 = new HashMap();
    }

    @Override // i.w61
    /* renamed from: ۦۖ۠ */
    public final void mo3353(Context context, AttributeSet attributeSet) {
        int i2;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9287);
        SparseIntArray sparseIntArray = h71.f6502;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i3 = 0; i3 < indexCount; i3++) {
            int index = obtainStyledAttributes.getIndex(i3);
            SparseIntArray sparseIntArray2 = h71.f6502;
            switch (sparseIntArray2.get(index)) {
                case 1:
                    this.f7062 = obtainStyledAttributes.getFloat(index, this.f7062);
                    break;
                case 2:
                    this.f7065 = obtainStyledAttributes.getDimension(index, this.f7065);
                    break;
                case 3:
                case 11:
                default:
                    sparseIntArray2.get(index);
                    break;
                case 4:
                    this.f7066 = obtainStyledAttributes.getFloat(index, this.f7066);
                    break;
                case 5:
                    this.f7063 = obtainStyledAttributes.getFloat(index, this.f7063);
                    break;
                case 6:
                    this.f7064 = obtainStyledAttributes.getFloat(index, this.f7064);
                    break;
                case 7:
                    this.f7058 = obtainStyledAttributes.getFloat(index, this.f7058);
                    break;
                case 8:
                    this.f7057 = obtainStyledAttributes.getFloat(index, this.f7057);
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
                    this.f7061 = obtainStyledAttributes.getInteger(index, this.f7061);
                    break;
                case 14:
                    this.f7055 = obtainStyledAttributes.getFloat(index, this.f7055);
                    break;
                case 15:
                    this.f7056 = obtainStyledAttributes.getDimension(index, this.f7056);
                    break;
                case 16:
                    this.f7060 = obtainStyledAttributes.getDimension(index, this.f7060);
                    break;
                case 17:
                    this.f7059 = obtainStyledAttributes.getDimension(index, this.f7059);
                    break;
                case 18:
                    this.f7052 = obtainStyledAttributes.getFloat(index, this.f7052);
                    break;
                case 19:
                    if (obtainStyledAttributes.peekValue(index).type == 3) {
                        obtainStyledAttributes.getString(index);
                        i2 = 7;
                    } else {
                        i2 = obtainStyledAttributes.getInt(index, this.f7053);
                    }
                    this.f7053 = i2;
                    break;
                case 20:
                    this.f7054 = obtainStyledAttributes.getFloat(index, this.f7054);
                    break;
                case 21:
                    int i4 = obtainStyledAttributes.peekValue(index).type;
                    float f = this.f7067;
                    this.f7067 = i4 == 5 ? obtainStyledAttributes.getDimension(index, f) : obtainStyledAttributes.getFloat(index, f);
                    break;
            }
        }
    }

    @Override // i.w61
    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void mo6072(HashMap hashMap) {
        if (this.f7061 != -1) {
            if (!Float.isNaN(this.f7062)) {
                hashMap.put("alpha", Integer.valueOf(this.f7061));
            }
            if (!Float.isNaN(this.f7065)) {
                hashMap.put("elevation", Integer.valueOf(this.f7061));
            }
            if (!Float.isNaN(this.f7066)) {
                hashMap.put("rotation", Integer.valueOf(this.f7061));
            }
            if (!Float.isNaN(this.f7063)) {
                hashMap.put("rotationX", Integer.valueOf(this.f7061));
            }
            if (!Float.isNaN(this.f7064)) {
                hashMap.put("rotationY", Integer.valueOf(this.f7061));
            }
            if (!Float.isNaN(this.f7056)) {
                hashMap.put("translationX", Integer.valueOf(this.f7061));
            }
            if (!Float.isNaN(this.f7060)) {
                hashMap.put("translationY", Integer.valueOf(this.f7061));
            }
            if (!Float.isNaN(this.f7059)) {
                hashMap.put("translationZ", Integer.valueOf(this.f7061));
            }
            if (!Float.isNaN(this.f7057)) {
                hashMap.put("transitionPathRotate", Integer.valueOf(this.f7061));
            }
            if (!Float.isNaN(this.f7058)) {
                hashMap.put("scaleX", Integer.valueOf(this.f7061));
            }
            if (!Float.isNaN(this.f7058)) {
                hashMap.put("scaleY", Integer.valueOf(this.f7061));
            }
            if (!Float.isNaN(this.f7052)) {
                hashMap.put("progress", Integer.valueOf(this.f7061));
            }
            if (this.f15582.size() > 0) {
                Iterator it = this.f15582.keySet().iterator();
                while (it.hasNext()) {
                    hashMap.put(f30.m5292("CUSTOM,", (String) it.next()), Integer.valueOf(this.f7061));
                }
            }
        }
    }

    @Override // i.w61
    /* renamed from: ۦۖۢ */
    public final void mo3354(HashSet hashSet) {
        if (!Float.isNaN(this.f7062)) {
            hashSet.add("alpha");
        }
        if (!Float.isNaN(this.f7065)) {
            hashSet.add("elevation");
        }
        if (!Float.isNaN(this.f7066)) {
            hashSet.add("rotation");
        }
        if (!Float.isNaN(this.f7063)) {
            hashSet.add("rotationX");
        }
        if (!Float.isNaN(this.f7064)) {
            hashSet.add("rotationY");
        }
        if (!Float.isNaN(this.f7056)) {
            hashSet.add("translationX");
        }
        if (!Float.isNaN(this.f7060)) {
            hashSet.add("translationY");
        }
        if (!Float.isNaN(this.f7059)) {
            hashSet.add("translationZ");
        }
        if (!Float.isNaN(this.f7057)) {
            hashSet.add("transitionPathRotate");
        }
        if (!Float.isNaN(this.f7058)) {
            hashSet.add("scaleX");
        }
        if (!Float.isNaN(this.f7055)) {
            hashSet.add("scaleY");
        }
        if (!Float.isNaN(this.f7052)) {
            hashSet.add("progress");
        }
        if (this.f15582.size() > 0) {
            Iterator it = this.f15582.keySet().iterator();
            while (it.hasNext()) {
                hashSet.add("CUSTOM," + ((String) it.next()));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:122:0x00d5, code lost:
    
        if (r1.equals("rotationY") == false) goto L50;
     */
    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m6073(HashMap hashMap) {
        int i2;
        float f;
        for (String str : hashMap.keySet()) {
            u83 u83Var = (u83) hashMap.get(str);
            if (u83Var != null) {
                char c = 1;
                if (str.startsWith("CUSTOM")) {
                    ev evVar = (ev) this.f15582.get(str.substring(7));
                    if (evVar != null) {
                        r83 r83Var = (r83) u83Var;
                        int i3 = this.f15584;
                        float f2 = this.f7054;
                        int i4 = this.f7053;
                        float f3 = this.f7067;
                        r83Var.f12797.append(i3, evVar);
                        r83Var.f12794.append(i3, new float[]{f2, f3});
                        r83Var.f14497 = Math.max(r83Var.f14497, i4);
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
                            if (str.equals("scaleY")) {
                                c = 7;
                                break;
                            }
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
                    }
                    c = 65535;
                    switch (c) {
                        case 0:
                            if (Float.isNaN(this.f7063)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7063;
                                break;
                            }
                        case 1:
                            if (Float.isNaN(this.f7064)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7064;
                                break;
                            }
                        case 2:
                            if (Float.isNaN(this.f7056)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7056;
                                break;
                            }
                        case 3:
                            if (Float.isNaN(this.f7060)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7060;
                                break;
                            }
                        case 4:
                            if (Float.isNaN(this.f7059)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7059;
                                break;
                            }
                        case 5:
                            if (Float.isNaN(this.f7052)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7052;
                                break;
                            }
                        case 6:
                            if (Float.isNaN(this.f7058)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7058;
                                break;
                            }
                        case 7:
                            if (Float.isNaN(this.f7055)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7055;
                                break;
                            }
                        case '\b':
                            if (Float.isNaN(this.f7066)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7066;
                                break;
                            }
                        case '\t':
                            if (Float.isNaN(this.f7065)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7065;
                                break;
                            }
                        case '\n':
                            if (Float.isNaN(this.f7057)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7057;
                                break;
                            }
                        case 11:
                            if (Float.isNaN(this.f7062)) {
                                break;
                            } else {
                                i2 = this.f15584;
                                f = this.f7062;
                                break;
                            }
                        default:
                            continue;
                    }
                    u83Var.mo8770(f, this.f7054, this.f7067, i2, this.f7053);
                }
            }
        }
    }

    @Override // i.w61
    /* renamed from: ۦۖۨ */
    public final w61 clone() {
        i71 i71Var = new i71();
        super.m9776(this);
        i71Var.f7061 = this.f7061;
        i71Var.f7053 = this.f7053;
        i71Var.f7054 = this.f7054;
        i71Var.f7067 = this.f7067;
        i71Var.f7052 = this.f7052;
        i71Var.f7062 = this.f7062;
        i71Var.f7065 = this.f7065;
        i71Var.f7066 = this.f7066;
        i71Var.f7057 = this.f7057;
        i71Var.f7063 = this.f7063;
        i71Var.f7064 = this.f7064;
        i71Var.f7058 = this.f7058;
        i71Var.f7055 = this.f7055;
        i71Var.f7056 = this.f7056;
        i71Var.f7060 = this.f7060;
        i71Var.f7059 = this.f7059;
        return i71Var;
    }

    @Override // i.w61
    /* renamed from: ۦۖ۫ */
    public final void mo3357(HashMap hashMap) {
        throw null;
    }
}
