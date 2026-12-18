package kotlin.reflect.jvm.internal.impl.resolve;

import i.lr;
import i.mq0;
import i.zw2;
import java.util.Collection;
import java.util.LinkedList;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class OverridingUtilsKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Collection<H>] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.AbstractCollection, kotlin.reflect.jvm.internal.impl.utils.SmartSet] */
    public static final <H> Collection<H> selectMostSpecificInEachOverridableGroup(Collection<? extends H> collection, mq0 mq0Var) {
        collection.getClass();
        mq0Var.getClass();
        if (collection.size() > 1) {
            LinkedList linkedList = new LinkedList(collection);
            collection = SmartSet.Companion.create();
            while (!linkedList.isEmpty()) {
                Object m6823 = lr.m6823(linkedList);
                final SmartSet create = SmartSet.Companion.create();
                Collection extractMembersOverridableInBothWays = OverridingUtil.extractMembersOverridableInBothWays(m6823, linkedList, mq0Var, new mq0(create) { // from class: kotlin.reflect.jvm.internal.impl.resolve.OverridingUtilsKt$$Lambda$1
                    private final SmartSet arg$0;

                    {
                        this.arg$0 = create;
                    }

                    @Override // i.mq0
                    public Object invoke(Object obj) {
                        zw2 selectMostSpecificInEachOverridableGroup$lambda$0;
                        selectMostSpecificInEachOverridableGroup$lambda$0 = OverridingUtilsKt.selectMostSpecificInEachOverridableGroup$lambda$0(this.arg$0, obj);
                        return selectMostSpecificInEachOverridableGroup$lambda$0;
                    }
                });
                extractMembersOverridableInBothWays.getClass();
                if (extractMembersOverridableInBothWays.size() == 1 && create.isEmpty()) {
                    Object m6843 = lr.m6843(extractMembersOverridableInBothWays);
                    m6843.getClass();
                    collection.add(m6843);
                } else {
                    Object selectMostSpecificMember = OverridingUtil.selectMostSpecificMember(extractMembersOverridableInBothWays, mq0Var);
                    selectMostSpecificMember.getClass();
                    CallableDescriptor callableDescriptor = (CallableDescriptor) mq0Var.invoke(selectMostSpecificMember);
                    for (Object obj : extractMembersOverridableInBothWays) {
                        obj.getClass();
                        if (!OverridingUtil.isMoreSpecific(callableDescriptor, (CallableDescriptor) mq0Var.invoke(obj))) {
                            create.add(obj);
                        }
                    }
                    if (!create.isEmpty()) {
                        collection.addAll(create);
                    }
                    collection.add(selectMostSpecificMember);
                }
            }
        }
        return (Collection<H>) collection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final zw2 selectMostSpecificInEachOverridableGroup$lambda$0(SmartSet smartSet, Object obj) {
        obj.getClass();
        smartSet.add(obj);
        return zw2.f17509;
    }
}
