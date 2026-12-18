package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import i.jw0;
import i.mq0;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface ResolutionScope {

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Collection getContributedDescriptors$default(ResolutionScope resolutionScope, DescriptorKindFilter descriptorKindFilter, mq0 mq0Var, int i2, Object obj) {
            if (obj != null) {
                jw0.m6358("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
                return null;
            }
            if ((i2 & 1) != 0) {
                descriptorKindFilter = DescriptorKindFilter.ALL;
            }
            if ((i2 & 2) != 0) {
                mq0Var = MemberScope.Companion.getALL_NAME_FILTER();
            }
            return resolutionScope.getContributedDescriptors(descriptorKindFilter, mq0Var);
        }

        public static void recordLookup(ResolutionScope resolutionScope, Name name, LookupLocation lookupLocation) {
            name.getClass();
            lookupLocation.getClass();
            resolutionScope.getContributedFunctions(name, lookupLocation);
        }
    }

    /* renamed from: getContributedClassifier */
    ClassifierDescriptor mo11015getContributedClassifier(Name name, LookupLocation lookupLocation);

    Collection<DeclarationDescriptor> getContributedDescriptors(DescriptorKindFilter descriptorKindFilter, mq0 mq0Var);

    Collection<? extends FunctionDescriptor> getContributedFunctions(Name name, LookupLocation lookupLocation);

    /* renamed from: recordLookup */
    void mo11019recordLookup(Name name, LookupLocation lookupLocation);
}
