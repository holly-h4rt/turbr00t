package org.jsoup.select;

import i.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import org.jsoup.internal.StringUtil;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.LeafNode;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class CombiningEvaluator extends Evaluator {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public boolean f18639;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public int f18643 = 0;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public int f18640 = 0;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final ArrayList f18642 = new ArrayList();

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final ArrayList f18641 = new ArrayList();

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class And extends CombiningEvaluator {
        public And(Collection<Evaluator> collection) {
            this.f18642.addAll(collection);
            m11177();
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            for (int i2 = 0; i2 < this.f18643; i2++) {
                if (!((Evaluator) this.f18641.get(i2)).matches(element, element2)) {
                    return false;
                }
            }
            return true;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, LeafNode leafNode) {
            for (int i2 = 0; i2 < this.f18643; i2++) {
                if (!((Evaluator) this.f18641.get(i2)).matches(element, leafNode)) {
                    return false;
                }
            }
            return true;
        }

        public String toString() {
            return StringUtil.join(this.f18642, "");
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Or extends CombiningEvaluator {
        public Or(Collection<Evaluator> collection) {
            int i2 = this.f18643;
            ArrayList arrayList = this.f18642;
            if (i2 > 1) {
                arrayList.add(new And(collection));
            } else {
                arrayList.addAll(collection);
            }
            m11177();
        }

        public Or(Evaluator... evaluatorArr) {
            this(Arrays.asList(evaluatorArr));
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, Element element2) {
            for (int i2 = 0; i2 < this.f18643; i2++) {
                if (((Evaluator) this.f18641.get(i2)).matches(element, element2)) {
                    return true;
                }
            }
            return false;
        }

        @Override // org.jsoup.select.Evaluator
        public boolean matches(Element element, LeafNode leafNode) {
            for (int i2 = 0; i2 < this.f18643; i2++) {
                if (((Evaluator) this.f18641.get(i2)).matches(element, leafNode)) {
                    return true;
                }
            }
            return false;
        }

        public String toString() {
            return StringUtil.join(this.f18642, ", ");
        }
    }

    public void add(Evaluator evaluator) {
        this.f18642.add(evaluator);
        m11177();
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m11177() {
        ArrayList arrayList = this.f18642;
        this.f18643 = arrayList.size();
        this.f18640 = 0;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Evaluator evaluator = (Evaluator) it.next();
            this.f18640 = evaluator.mo6556() + this.f18640;
        }
        ArrayList arrayList2 = this.f18641;
        arrayList2.clear();
        arrayList2.addAll(arrayList);
        arrayList2.sort(Comparator.comparingInt(new d(1)));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((Evaluator) it2.next()).mo8550()) {
                this.f18639 = true;
                return;
            }
        }
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖۢ */
    public final boolean mo8550() {
        return this.f18639;
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۫ */
    public final int mo6556() {
        return this.f18640;
    }

    @Override // org.jsoup.select.Evaluator
    /* renamed from: ۦۖ۬ */
    public final void mo7296() {
        Iterator it = this.f18642.iterator();
        while (it.hasNext()) {
            ((Evaluator) it.next()).mo7296();
        }
    }
}
