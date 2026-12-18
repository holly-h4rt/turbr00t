package kotlin.reflect.jvm.internal.impl.descriptors;

import i.g10;
import i.jw0;
import i.mq0;
import i.nr;
import i.ut1;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.model.RigidTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class ValueClassRepresentation<Type extends RigidTypeMarker> {
    private ValueClassRepresentation() {
    }

    public /* synthetic */ ValueClassRepresentation(g10 g10Var) {
        this();
    }

    public abstract boolean containsPropertyWithName(Name name);

    public final <Other extends SimpleTypeMarker> ValueClassRepresentation<Other> mapUnderlyingType(mq0 mq0Var) {
        mq0Var.getClass();
        if (this instanceof InlineClassRepresentation) {
            InlineClassRepresentation inlineClassRepresentation = (InlineClassRepresentation) this;
            return new InlineClassRepresentation(inlineClassRepresentation.getUnderlyingPropertyName(), (RigidTypeMarker) mq0Var.invoke(inlineClassRepresentation.getUnderlyingType()));
        }
        if (!(this instanceof MultiFieldValueClassRepresentation)) {
            jw0.m6365();
            return null;
        }
        List<ut1> underlyingPropertyNamesToTypes = ((MultiFieldValueClassRepresentation) this).getUnderlyingPropertyNamesToTypes();
        ArrayList arrayList = new ArrayList(nr.m7566(underlyingPropertyNamesToTypes, 10));
        for (ut1 ut1Var : underlyingPropertyNamesToTypes) {
            arrayList.add(new ut1((Name) ut1Var.f14851, mq0Var.invoke((RigidTypeMarker) ut1Var.f14852)));
        }
        return new MultiFieldValueClassRepresentation(arrayList);
    }
}
