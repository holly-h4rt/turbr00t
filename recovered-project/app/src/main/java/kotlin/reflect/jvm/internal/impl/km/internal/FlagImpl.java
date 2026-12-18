package kotlin.reflect.jvm.internal.impl.km.internal;

import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class FlagImpl {
    private final int bitWidth;
    private final int offset;
    private final int value;

    public FlagImpl(int i2, int i3, int i4) {
        this.offset = i2;
        this.bitWidth = i3;
        this.value = i4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlagImpl(Flags.BooleanFlagField booleanFlagField) {
        this(booleanFlagField, 1);
        booleanFlagField.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlagImpl(Flags.FlagField<?> flagField, int i2) {
        this(flagField.offset, flagField.bitWidth, i2);
        flagField.getClass();
    }

    public final int getBitWidth$kotlin_metadata() {
        return this.bitWidth;
    }

    public final int getOffset$kotlin_metadata() {
        return this.offset;
    }

    public final int getValue$kotlin_metadata() {
        return this.value;
    }

    public final boolean invoke(int i2) {
        return ((i2 >>> this.offset) & ((1 << this.bitWidth) - 1)) == this.value;
    }

    public final int plus$kotlin_metadata(int i2) {
        int i3 = (1 << this.bitWidth) - 1;
        int i4 = this.offset;
        return (i2 & (~(i3 << i4))) + (this.value << i4);
    }
}
