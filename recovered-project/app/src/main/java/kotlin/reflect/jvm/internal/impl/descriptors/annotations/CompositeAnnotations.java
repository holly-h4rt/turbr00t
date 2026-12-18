package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import i.cd2;
import i.ck0;
import i.dk0;
import i.ed2;
import i.ia;
import i.ja;
import i.lr;
import i.lx;
import i.mq0;
import i.os2;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class CompositeAnnotations implements Annotations {
    private final List<Annotations> delegates;

    /* JADX WARN: Multi-variable type inference failed */
    public CompositeAnnotations(List<? extends Annotations> list) {
        list.getClass();
        this.delegates = list;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CompositeAnnotations(Annotations... annotationsArr) {
        this((List<? extends Annotations>) ja.m6218(annotationsArr));
        annotationsArr.getClass();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final AnnotationDescriptor findAnnotation$lambda$0(FqName fqName, Annotations annotations) {
        annotations.getClass();
        return annotations.mo11004findAnnotation(fqName);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final cd2 iterator$lambda$0(Annotations annotations) {
        annotations.getClass();
        return new ia(annotations, 1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    /* renamed from: findAnnotation */
    public AnnotationDescriptor mo11004findAnnotation(final FqName fqName) {
        fqName.getClass();
        ck0 ck0Var = new ck0(new dk0(new os2(lr.m6827(this.delegates), new mq0(fqName) { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations$$Lambda$0
            private final FqName arg$0;

            {
                this.arg$0 = fqName;
            }

            @Override // i.mq0
            public Object invoke(Object obj) {
                AnnotationDescriptor findAnnotation$lambda$0;
                findAnnotation$lambda$0 = CompositeAnnotations.findAnnotation$lambda$0(this.arg$0, (Annotations) obj);
                return findAnnotation$lambda$0;
            }
        }), false, new lx(7)));
        return (AnnotationDescriptor) (!ck0Var.hasNext() ? null : ck0Var.next());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean hasAnnotation(FqName fqName) {
        fqName.getClass();
        Iterator it = ((Iterable) lr.m6827(this.delegates).f7117).iterator();
        while (it.hasNext()) {
            if (((Annotations) it.next()).hasAnnotation(fqName)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations
    public boolean isEmpty() {
        List<Annotations> list = this.delegates;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!((Annotations) it.next()).isEmpty()) {
                return false;
            }
        }
        return true;
    }

    @Override // java.lang.Iterable
    public Iterator<AnnotationDescriptor> iterator() {
        return new ck0(ed2.m5118(lr.m6827(this.delegates), new mq0() { // from class: kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations$$Lambda$1
            @Override // i.mq0
            public Object invoke(Object obj) {
                cd2 iterator$lambda$0;
                iterator$lambda$0 = CompositeAnnotations.iterator$lambda$0((Annotations) obj);
                return iterator$lambda$0;
            }
        }));
    }
}
