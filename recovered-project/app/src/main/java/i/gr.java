package i;

import java.io.IOException;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class gr extends IOException {
    private static final long serialVersionUID = -6947486886997889499L;

    public gr(IndexOutOfBoundsException indexOutOfBoundsException) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", indexOutOfBoundsException);
    }
}
