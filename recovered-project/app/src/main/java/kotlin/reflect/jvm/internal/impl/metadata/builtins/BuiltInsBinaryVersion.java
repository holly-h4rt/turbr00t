package kotlin.reflect.jvm.internal.impl.metadata.builtins;

import i.g10;
import i.lr;
import i.nr;
import i.p21;
import i.q21;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class BuiltInsBinaryVersion extends BinaryVersion {
    public static final Companion Companion = new Companion(null);
    public static final BuiltInsBinaryVersion INSTANCE = new BuiltInsBinaryVersion(1, 0, 7);
    public static final BuiltInsBinaryVersion INVALID_VERSION = new BuiltInsBinaryVersion(new int[0]);

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g10 g10Var) {
            this();
        }

        public final BuiltInsBinaryVersion readFrom(InputStream inputStream) {
            inputStream.getClass();
            DataInputStream dataInputStream = new DataInputStream(inputStream);
            p21 p21Var = new p21(1, dataInputStream.readInt(), 1);
            ArrayList arrayList = new ArrayList(nr.m7566(p21Var, 10));
            Iterator it = p21Var.iterator();
            while (true) {
                q21 q21Var = (q21) it;
                if (!q21Var.f11955) {
                    int[] m6835 = lr.m6835(arrayList);
                    return new BuiltInsBinaryVersion(Arrays.copyOf(m6835, m6835.length));
                }
                q21Var.nextInt();
                arrayList.add(Integer.valueOf(dataInputStream.readInt()));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BuiltInsBinaryVersion(int... iArr) {
        super(Arrays.copyOf(iArr, iArr.length));
        iArr.getClass();
    }

    public boolean isCompatibleWithCurrentCompilerVersion() {
        return isCompatibleTo(INSTANCE);
    }
}
