package com.dropbox.core.stone;

import i.f61;
import i.w51;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public abstract class StructSerializer<T> extends CompositeSerializer<T> {
    @Override // com.dropbox.core.stone.StoneSerializer
    public T deserialize(f61 f61Var) {
        return deserialize(f61Var, false);
    }

    public abstract T deserialize(f61 f61Var, boolean z);

    @Override // com.dropbox.core.stone.StoneSerializer
    public void serialize(T t, w51 w51Var) {
        serialize((StructSerializer<T>) t, w51Var, false);
    }

    public abstract void serialize(T t, w51 w51Var, boolean z);
}
