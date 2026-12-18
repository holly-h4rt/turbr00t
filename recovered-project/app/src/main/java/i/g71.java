package i;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class g71 extends w61 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public int f5980 = -1;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public String f5981 = null;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public int f5984 = -1;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public int f5985 = 0;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public float f5982 = Float.NaN;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public float f5983 = Float.NaN;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public float f5978 = Float.NaN;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public float f5979 = Float.NaN;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f5977 = 0;

    @Override // i.w61
    /* renamed from: ۦۖ۠ */
    public final void mo3353(Context context, AttributeSet attributeSet) {
        float f;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9286);
        SparseIntArray sparseIntArray = f71.f5424;
        int indexCount = obtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = obtainStyledAttributes.getIndex(i2);
            SparseIntArray sparseIntArray2 = f71.f5424;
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
                            continue;
                        }
                        this.f15585 = obtainStyledAttributes.getString(index);
                    }
                case 2:
                    this.f15584 = obtainStyledAttributes.getInt(index, this.f15584);
                    continue;
                case 3:
                    this.f5981 = obtainStyledAttributes.peekValue(index).type == 3 ? obtainStyledAttributes.getString(index) : ne0.f10218[obtainStyledAttributes.getInteger(index, 0)];
                    continue;
                case 4:
                    this.f5980 = obtainStyledAttributes.getInteger(index, this.f5980);
                    continue;
                case 5:
                    this.f5985 = obtainStyledAttributes.getInt(index, this.f5985);
                    continue;
                case 6:
                    this.f5978 = obtainStyledAttributes.getFloat(index, this.f5978);
                    continue;
                case 7:
                    this.f5979 = obtainStyledAttributes.getFloat(index, this.f5979);
                    continue;
                case 8:
                    f = obtainStyledAttributes.getFloat(index, this.f5983);
                    this.f5982 = f;
                    break;
                case 9:
                    this.f5977 = obtainStyledAttributes.getInt(index, this.f5977);
                    continue;
                case 10:
                    this.f5984 = obtainStyledAttributes.getInt(index, this.f5984);
                    continue;
                case 11:
                    this.f5982 = obtainStyledAttributes.getFloat(index, this.f5982);
                    continue;
                case 12:
                    f = obtainStyledAttributes.getFloat(index, this.f5983);
                    break;
                default:
                    sparseIntArray2.get(index);
                    continue;
            }
            this.f5983 = f;
        }
    }

    @Override // i.w61
    /* renamed from: ۦۖۢ */
    public final void mo3354(HashSet hashSet) {
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m5495(Object obj, String str) {
        float m9775;
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case -1812823328:
                if (str.equals("transitionEasing")) {
                    c = 0;
                    break;
                }
                break;
            case -1127236479:
                if (str.equals("percentWidth")) {
                    c = 1;
                    break;
                }
                break;
            case -1017587252:
                if (str.equals("percentHeight")) {
                    c = 2;
                    break;
                }
                break;
            case -827014263:
                if (str.equals("drawPath")) {
                    c = 3;
                    break;
                }
                break;
            case -200259324:
                if (str.equals("sizePercent")) {
                    c = 4;
                    break;
                }
                break;
            case 428090547:
                if (str.equals("percentX")) {
                    c = 5;
                    break;
                }
                break;
            case 428090548:
                if (str.equals("percentY")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.f5981 = obj.toString();
                return;
            case 1:
                this.f5982 = w61.m9775((Number) obj);
                return;
            case 2:
                m9775 = w61.m9775((Number) obj);
                break;
            case 3:
                Number number = (Number) obj;
                this.f5985 = number instanceof Integer ? ((Integer) number).intValue() : Integer.parseInt(number.toString());
                return;
            case 4:
                m9775 = w61.m9775((Number) obj);
                this.f5982 = m9775;
                break;
            case 5:
                this.f5978 = w61.m9775((Number) obj);
                return;
            case 6:
                this.f5979 = w61.m9775((Number) obj);
                return;
            default:
                return;
        }
        this.f5983 = m9775;
    }

    @Override // i.w61
    /* renamed from: ۦۖۨ */
    public final w61 clone() {
        g71 g71Var = new g71();
        super.m9776(this);
        g71Var.f5981 = this.f5981;
        g71Var.f5984 = this.f5984;
        g71Var.f5985 = this.f5985;
        g71Var.f5982 = this.f5982;
        g71Var.f5983 = Float.NaN;
        g71Var.f5978 = this.f5978;
        g71Var.f5979 = this.f5979;
        return g71Var;
    }

    @Override // i.w61
    /* renamed from: ۦۖ۫ */
    public final void mo3357(HashMap hashMap) {
        throw null;
    }
}
