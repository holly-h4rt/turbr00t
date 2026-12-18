package i;

import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gg2 implements TextWatcher, SpanWatcher {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Object f6181;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final AtomicInteger f6182 = new AtomicInteger(0);

    public gg2(Object obj) {
        this.f6181 = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f6181).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        ((TextWatcher) this.f6181).beforeTextChanged(charSequence, i2, i3, i4);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i2, int i3) {
        if (this.f6182.get() <= 0 || !(obj instanceof gw2)) {
            ((SpanWatcher) this.f6181).onSpanAdded(spannable, obj, i2, i3);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i2, int i3, int i4, int i5) {
        if (this.f6182.get() <= 0 || !(obj instanceof gw2)) {
            ((SpanWatcher) this.f6181).onSpanChanged(spannable, obj, i2, i3, i4, i5);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i2, int i3) {
        if (this.f6182.get() <= 0 || !(obj instanceof gw2)) {
            ((SpanWatcher) this.f6181).onSpanRemoved(spannable, obj, i2, i3);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
        ((TextWatcher) this.f6181).onTextChanged(charSequence, i2, i3, i4);
    }
}
