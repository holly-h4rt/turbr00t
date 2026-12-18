package org.chromium.support_lib_boundary;

import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public interface NoVarySearchDataBoundaryInterface {
    List<String> getConsideredQueryParameters();

    boolean getIgnoreDifferencesInParameters();

    List<String> getIgnoredQueryParameters();

    boolean getVaryOnKeyOrder();
}
