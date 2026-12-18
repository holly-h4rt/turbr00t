package com.google.firebase.encoders;

import java.io.Writer;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface DataEncoder {
    String encode(Object obj);

    void encode(Object obj, Writer writer);
}
