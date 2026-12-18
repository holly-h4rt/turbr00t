package org.chromium.support_lib_boundary;

import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface NavigationParametersBoundaryInterface extends FeatureFlagHolderBoundaryInterface {
    Map<String, String> getAdditionalHeaders();

    boolean getShouldReplaceCurrentEntry();
}
