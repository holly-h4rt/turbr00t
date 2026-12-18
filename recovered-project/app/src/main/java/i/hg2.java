package i;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class hg2 extends SpannableStringBuilder {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Class f6642;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final ArrayList f6643;

    public hg2(Class cls, hg2 hg2Var, int i2, int i3) {
        super(hg2Var, i2, i3);
        this.f6643 = new ArrayList();
        lt2.m6865(cls, "watcherClass cannot be null");
        this.f6642 = cls;
    }

    public hg2(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f6643 = new ArrayList();
        lt2.m6865(cls, "watcherClass cannot be null");
        this.f6642 = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i2, int i3) {
        super.append(charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i2, int i3) {
        super.append(charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i2) {
        super.append(charSequence, obj, i2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c) {
        super.append(c);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i2, int i3) {
        super.append(charSequence, i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i2, int i3) {
        super.delete(i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i2, int i3) {
        super.delete(i2, i3);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        gg2 m5831;
        if (m5828(obj) && (m5831 = m5831(obj)) != null) {
            obj = m5831;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        gg2 m5831;
        if (m5828(obj) && (m5831 = m5831(obj)) != null) {
            obj = m5831;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        gg2 m5831;
        if (m5828(obj) && (m5831 = m5831(obj)) != null) {
            obj = m5831;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i2, int i3, Class cls) {
        if (this.f6642 != cls) {
            return super.getSpans(i2, i3, cls);
        }
        gg2[] gg2VarArr = (gg2[]) super.getSpans(i2, i3, gg2.class);
        int length = gg2VarArr.length;
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, length);
        for (int i4 = 0; i4 < length; i4++) {
            objArr[i4] = gg2VarArr[i4].f6181;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i2, CharSequence charSequence) {
        super.insert(i2, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i2, CharSequence charSequence, int i3, int i4) {
        super.insert(i2, charSequence, i3, i4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i2, CharSequence charSequence) {
        super.insert(i2, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i2, CharSequence charSequence, int i3, int i4) {
        super.insert(i2, charSequence, i3, i4);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i2, int i3, Class cls) {
        if (cls == null || this.f6642 == cls) {
            cls = gg2.class;
        }
        return super.nextSpanTransition(i2, i3, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        gg2 gg2Var;
        if (m5828(obj)) {
            gg2Var = m5831(obj);
            if (gg2Var != null) {
                obj = gg2Var;
            }
        } else {
            gg2Var = null;
        }
        super.removeSpan(obj);
        if (gg2Var != null) {
            this.f6643.remove(gg2Var);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i2, int i3, CharSequence charSequence) {
        replace(i2, i3, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i2, int i3, CharSequence charSequence, int i4, int i5) {
        replace(i2, i3, charSequence, i4, i5);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i2, int i3, CharSequence charSequence) {
        m5830();
        super.replace(i2, i3, charSequence);
        m5827();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i2, int i3, CharSequence charSequence, int i4, int i5) {
        m5830();
        super.replace(i2, i3, charSequence, i4, i5);
        m5827();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i2, int i3, int i4) {
        if (m5828(obj)) {
            gg2 gg2Var = new gg2(obj);
            this.f6643.add(gg2Var);
            obj = gg2Var;
        }
        super.setSpan(obj, i2, i3, i4);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i2, int i3) {
        return new hg2(this.f6642, this, i2, i3);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m5827() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f6643;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((gg2) arrayList.get(i2)).f6182.decrementAndGet();
            i2++;
        }
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final boolean m5828(Object obj) {
        if (obj != null) {
            if (this.f6642 == obj.getClass()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m5829() {
        m5827();
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f6643;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((gg2) arrayList.get(i2)).onTextChanged(this, 0, length(), length());
            i2++;
        }
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m5830() {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f6643;
            if (i2 >= arrayList.size()) {
                return;
            }
            ((gg2) arrayList.get(i2)).f6182.incrementAndGet();
            i2++;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final gg2 m5831(Object obj) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.f6643;
            if (i2 >= arrayList.size()) {
                return null;
            }
            gg2 gg2Var = (gg2) arrayList.get(i2);
            if (gg2Var.f6181 == obj) {
                return gg2Var;
            }
            i2++;
        }
    }
}
