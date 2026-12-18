package i;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import org.jsoup.nodes.Attribute;
import org.jsoup.nodes.Attributes;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qa implements Iterator {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ int f12142;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f12143;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ Iterable f12144;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int f12145;

    public qa(vl vlVar) {
        this.f12142 = 1;
        this.f12144 = vlVar;
        this.f12143 = 0;
        this.f12145 = vlVar.size();
    }

    public qa(Attributes attributes) {
        this.f12142 = 0;
        this.f12144 = attributes;
        this.f12143 = attributes.f18498;
        this.f12145 = 0;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f12142 == 0) {
            Attributes attributes = (Attributes) this.f12144;
            if (attributes.f18498 != this.f12143) {
                throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
            }
            while (true) {
                int i2 = this.f12145;
                if (i2 >= attributes.f18498 || !Attributes.m11051(attributes.f18499[i2])) {
                    break;
                }
                this.f12145++;
            }
            if (this.f12145 >= attributes.f18498) {
                return false;
            }
        } else if (this.f12143 >= this.f12145) {
            return false;
        }
        return true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f12142;
        Iterable iterable = this.f12144;
        if (i2 != 0) {
            int i3 = this.f12143;
            if (i3 < this.f12145) {
                this.f12143 = i3 + 1;
                return Byte.valueOf(((vl) iterable).mo9494(i3));
            }
        } else {
            Attributes attributes = (Attributes) iterable;
            int i4 = attributes.f18498;
            if (i4 != this.f12143) {
                throw new ConcurrentModificationException("Use Iterator#remove() instead to remove attributes while iterating.");
            }
            int i5 = this.f12145;
            if (i5 < i4) {
                Attribute attribute = new Attribute(attributes.f18499[i5], (String) attributes.f18500[this.f12145], attributes);
                this.f12145++;
                return attribute;
            }
        }
        jw0.m6360();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (this.f12142 != 0) {
            throw new UnsupportedOperationException();
        }
        Attributes attributes = (Attributes) this.f12144;
        int i2 = this.f12145 - 1;
        this.f12145 = i2;
        attributes.m11060(i2);
        this.f12143--;
    }
}
