package i;

import java.io.Externalizable;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.Iterator;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ld2 implements Externalizable {
    private static final long serialVersionUID = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public dh1 f8952;

    private final Object readResolve() {
        return this.f8952;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        objectInput.getClass();
        byte readByte = objectInput.readByte();
        if (readByte != 0) {
            throw new InvalidObjectException(f30.m5276(readByte, "Unsupported flags value: "));
        }
        int readInt = objectInput.readInt();
        if (readInt < 0) {
            ab2.m3403(readInt, "Illegal size value: ");
            return;
        }
        dh1 dh1Var = new dh1(readInt);
        for (int i2 = 0; i2 < readInt; i2++) {
            dh1Var.put(objectInput.readObject(), objectInput.readObject());
        }
        this.f8952 = dh1Var.m4843();
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.getClass();
        objectOutput.writeByte(0);
        objectOutput.writeInt(this.f8952.f4469);
        Iterator it = ((eh1) this.f8952.entrySet()).iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objectOutput.writeObject(entry.getKey());
            objectOutput.writeObject(entry.getValue());
        }
    }
}
