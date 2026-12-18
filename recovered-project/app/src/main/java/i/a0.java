package i;

import android.view.View;
import android.view.ViewGroup;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class a0 implements Iterator, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f2455;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f2456;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f2457;

    public /* synthetic */ a0(Object obj, int i2) {
        this.f2455 = i2;
        this.f2457 = obj;
    }

    public a0(Object[] objArr) {
        this.f2455 = 1;
        objArr.getClass();
        this.f2457 = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2 = this.f2455;
        Object obj = this.f2457;
        int i3 = this.f2456;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i3 >= ((ViewGroup) obj).getChildCount()) {
                    return false;
                }
            } else if (i3 >= ((Object[]) obj).length) {
                return false;
            }
        } else if (i3 >= ((d0) obj).mo3796()) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f2455;
        Object obj = this.f2457;
        if (i2 == 0) {
            if (!hasNext()) {
                jw0.m6360();
                return null;
            }
            int i3 = this.f2456;
            this.f2456 = i3 + 1;
            return ((d0) obj).get(i3);
        }
        if (i2 != 1) {
            int i4 = this.f2456;
            this.f2456 = i4 + 1;
            View childAt = ((ViewGroup) obj).getChildAt(i4);
            if (childAt == null) {
                throw new IndexOutOfBoundsException();
            }
            return childAt;
        }
        try {
            int i5 = this.f2456;
            this.f2456 = i5 + 1;
            return ((Object[]) obj)[i5];
        } catch (ArrayIndexOutOfBoundsException e) {
            this.f2456--;
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        int i2 = this.f2455;
        if (i2 == 0) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
        if (i2 == 1) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
        ViewGroup viewGroup = (ViewGroup) this.f2457;
        int i3 = this.f2456 - 1;
        this.f2456 = i3;
        viewGroup.removeViewAt(i3);
    }
}
