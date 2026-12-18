package i;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ns2 implements Iterator, t61 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f10355;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Iterator f10356;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Object f10357;

    public ns2(a0 a0Var) {
        this.f10355 = 1;
        this.f10357 = new ArrayList();
        this.f10356 = a0Var;
    }

    public ns2(os2 os2Var) {
        this.f10355 = 0;
        this.f10357 = os2Var;
        this.f10356 = os2Var.f10871.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f10356.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f10355;
        Object obj = this.f10357;
        if (i2 == 0) {
            return ((os2) obj).f10870.invoke(this.f10356.next());
        }
        Object next = this.f10356.next();
        ArrayList arrayList = (ArrayList) obj;
        View view = (View) next;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        a0 a0Var = viewGroup != null ? new a0(viewGroup, 2) : null;
        if (a0Var != null && a0Var.hasNext()) {
            arrayList.add(this.f10356);
            this.f10356 = a0Var;
            return next;
        }
        while (!this.f10356.hasNext() && !arrayList.isEmpty()) {
            this.f10356 = (Iterator) lr.m6846(arrayList);
            lr.m6839(arrayList);
        }
        return next;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f10355 == 0) {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
