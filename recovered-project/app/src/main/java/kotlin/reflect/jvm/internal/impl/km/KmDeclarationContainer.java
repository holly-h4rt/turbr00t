package kotlin.reflect.jvm.internal.impl.km;

import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface KmDeclarationContainer {
    List<KmFunction> getFunctions();

    List<KmProperty> getProperties();

    List<KmTypeAlias> getTypeAliases();
}
