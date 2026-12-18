package com.google.firebase.components;

import i.jk;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface ComponentRegistrarProcessor {
    public static final ComponentRegistrarProcessor NOOP = new jk(22);

    List<Component<?>> processRegistrar(ComponentRegistrar componentRegistrar);
}
