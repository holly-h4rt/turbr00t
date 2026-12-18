package com.google.firebase.encoders;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public interface ObjectEncoderContext {
    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, double d);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, float f);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, int i2);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, long j);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, Object obj);

    ObjectEncoderContext add(FieldDescriptor fieldDescriptor, boolean z);

    ObjectEncoderContext add(String str, double d);

    ObjectEncoderContext add(String str, int i2);

    ObjectEncoderContext add(String str, long j);

    ObjectEncoderContext add(String str, Object obj);

    ObjectEncoderContext add(String str, boolean z);

    ObjectEncoderContext inline(Object obj);

    ObjectEncoderContext nested(FieldDescriptor fieldDescriptor);

    ObjectEncoderContext nested(String str);
}
