package i;

import java.io.Externalizable;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.util.AbstractCollection;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class kd2 implements Externalizable {
    private static final long serialVersionUID = 0;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public AbstractCollection f8350;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final int f8351;

    public kd2(AbstractCollection abstractCollection, int i2) {
        this.f8350 = abstractCollection;
        this.f8351 = i2;
    }

    private final Object readResolve() {
        return this.f8350;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        String str;
        AbstractCollection m8497;
        objectInput.getClass();
        int readByte = objectInput.readByte();
        int i2 = readByte & 1;
        if ((readByte & (-2)) == 0) {
            readByte = objectInput.readInt();
            if (readByte >= 0) {
                int i3 = 0;
                if (i2 == 0) {
                    da1 da1Var = new da1(readByte);
                    while (i3 < readByte) {
                        da1Var.add(objectInput.readObject());
                        i3++;
                    }
                    m8497 = qe3.m8497(da1Var);
                } else {
                    if (i2 != 1) {
                        ab2.m3403(i2, "Unsupported collection type tag: ");
                        return;
                    }
                    td2 td2Var = new td2(readByte);
                    while (i3 < readByte) {
                        td2Var.add(objectInput.readObject());
                        i3++;
                    }
                    m8497 = bd3.m3744(td2Var);
                }
                this.f8350 = m8497;
                return;
            }
            str = "Illegal size value: ";
        } else {
            str = "Unsupported flags value: ";
        }
        ab2.m3403(readByte, str);
    }

    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        objectOutput.getClass();
        objectOutput.writeByte(this.f8351);
        objectOutput.writeInt(this.f8350.size());
        Iterator it = this.f8350.iterator();
        while (it.hasNext()) {
            objectOutput.writeObject(it.next());
        }
    }
}
