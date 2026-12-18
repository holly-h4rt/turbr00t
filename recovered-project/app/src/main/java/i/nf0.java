package i;

import android.text.InputFilter;
import android.text.method.PasswordTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.SparseArray;
import android.widget.TextView;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nf0 extends gi {

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f10235 = true;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final TextView f10236;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final jf0 f10237;

    public nf0(TextView textView) {
        this.f10236 = textView;
        this.f10237 = new jf0(textView);
    }

    @Override // i.gi
    /* renamed from: ۦۗ۠ */
    public final boolean mo5632() {
        return this.f10235;
    }

    @Override // i.gi
    /* renamed from: ۦۗۧ */
    public final InputFilter[] mo5633(InputFilter[] inputFilterArr) {
        int length;
        if (this.f10235) {
            int length2 = inputFilterArr.length;
            int i2 = 0;
            while (true) {
                jf0 jf0Var = this.f10237;
                if (i2 >= length2) {
                    InputFilter[] inputFilterArr2 = new InputFilter[length2 + 1];
                    System.arraycopy(inputFilterArr, 0, inputFilterArr2, 0, length2);
                    inputFilterArr2[length2] = jf0Var;
                    return inputFilterArr2;
                }
                if (inputFilterArr[i2] == jf0Var) {
                    break;
                }
                i2++;
            }
        } else {
            SparseArray sparseArray = new SparseArray(1);
            int i3 = 0;
            while (true) {
                length = inputFilterArr.length;
                if (i3 >= length) {
                    break;
                }
                InputFilter inputFilter = inputFilterArr[i3];
                if (inputFilter instanceof jf0) {
                    sparseArray.put(i3, inputFilter);
                }
                i3++;
            }
            if (sparseArray.size() != 0) {
                InputFilter[] inputFilterArr3 = new InputFilter[length - sparseArray.size()];
                int i4 = 0;
                for (int i5 = 0; i5 < length; i5++) {
                    if (sparseArray.indexOfKey(i5) < 0) {
                        inputFilterArr3[i4] = inputFilterArr[i5];
                        i4++;
                    }
                }
                return inputFilterArr3;
            }
        }
        return inputFilterArr;
    }

    @Override // i.gi
    /* renamed from: ۦۘۜ */
    public final void mo5634(boolean z) {
        this.f10235 = z;
        TextView textView = this.f10236;
        textView.setTransformationMethod(mo5636(textView.getTransformationMethod()));
        textView.setFilters(mo5633(textView.getFilters()));
    }

    @Override // i.gi
    /* renamed from: ۦۘۦ */
    public final void mo5635(boolean z) {
        if (z) {
            TextView textView = this.f10236;
            textView.setTransformationMethod(mo5636(textView.getTransformationMethod()));
        }
    }

    @Override // i.gi
    /* renamed from: ۦۙۤ */
    public final TransformationMethod mo5636(TransformationMethod transformationMethod) {
        return this.f10235 ? ((transformationMethod instanceof sf0) || (transformationMethod instanceof PasswordTransformationMethod)) ? transformationMethod : new sf0(transformationMethod) : transformationMethod instanceof sf0 ? ((sf0) transformationMethod).f13465 : transformationMethod;
    }
}
