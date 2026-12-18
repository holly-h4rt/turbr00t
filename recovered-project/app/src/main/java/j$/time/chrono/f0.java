package j$.time.chrono;

import j$.time.LocalDate;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import java.io.Externalizable;
import java.io.InvalidClassException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class f0 implements Externalizable {
    private static final long serialVersionUID = -6103370247208168577L;
    public byte a;
    public Object b;

    public f0() {
    }

    public f0(byte b, Object obj) {
        this.a = b;
        this.b = obj;
    }

    private Object readResolve() {
        return this.b;
    }

    @Override // java.io.Externalizable
    public final void readExternal(ObjectInput objectInput) {
        Object of;
        byte readByte = objectInput.readByte();
        this.a = readByte;
        switch (readByte) {
            case 1:
                ConcurrentHashMap concurrentHashMap = a.a;
                of = m.of(objectInput.readUTF());
                break;
            case 2:
                of = ((b) objectInput.readObject()).B((LocalTime) objectInput.readObject());
                break;
            case 3:
                of = ((e) objectInput.readObject()).o((ZoneOffset) objectInput.readObject()).v((ZoneId) objectInput.readObject());
                break;
            case 4:
                LocalDate localDate = y.d;
                int readInt = objectInput.readInt();
                byte readByte2 = objectInput.readByte();
                byte readByte3 = objectInput.readByte();
                w.c.getClass();
                of = new y(LocalDate.of(readInt, readByte2, readByte3));
                break;
            case 5:
                z zVar = z.d;
                of = z.r(objectInput.readByte());
                break;
            case 6:
                p pVar = (p) objectInput.readObject();
                int readInt2 = objectInput.readInt();
                byte readByte4 = objectInput.readByte();
                byte readByte5 = objectInput.readByte();
                pVar.getClass();
                of = new r(pVar, readInt2, readByte4, readByte5);
                break;
            case 7:
                int readInt3 = objectInput.readInt();
                byte readByte6 = objectInput.readByte();
                byte readByte7 = objectInput.readByte();
                b0.c.getClass();
                of = new d0(LocalDate.of(readInt3 + 1911, readByte6, readByte7));
                break;
            case 8:
                int readInt4 = objectInput.readInt();
                byte readByte8 = objectInput.readByte();
                byte readByte9 = objectInput.readByte();
                h0.c.getClass();
                of = new j0(LocalDate.of(readInt4 - 543, readByte8, readByte9));
                break;
            case 9:
                int i2 = h.e;
                of = new h(m.of(objectInput.readUTF()), objectInput.readInt(), objectInput.readInt(), objectInput.readInt());
                break;
            default:
                throw new StreamCorruptedException("Unknown serialized type");
        }
        this.b = of;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x0007. Please report as an issue. */
    @Override // java.io.Externalizable
    public final void writeExternal(ObjectOutput objectOutput) {
        Object obj;
        j$.time.temporal.n nVar;
        int i2;
        byte b = this.a;
        Object obj2 = this.b;
        objectOutput.writeByte(b);
        switch (b) {
            case 1:
                objectOutput.writeUTF(((a) obj2).getId());
                return;
            case 2:
                g gVar = (g) obj2;
                objectOutput.writeObject(gVar.a);
                obj = gVar.b;
                objectOutput.writeObject(obj);
                return;
            case 3:
                l lVar = (l) obj2;
                objectOutput.writeObject(lVar.a);
                objectOutput.writeObject(lVar.b);
                obj = lVar.c;
                objectOutput.writeObject(obj);
                return;
            case 4:
                nVar = (y) obj2;
                nVar.getClass();
                objectOutput.writeInt(nVar.e(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(nVar.e(j$.time.temporal.a.MONTH_OF_YEAR));
                i2 = nVar.e(j$.time.temporal.a.DAY_OF_MONTH);
                objectOutput.writeByte(i2);
                return;
            case 5:
                i2 = ((z) obj2).a;
                objectOutput.writeByte(i2);
                return;
            case 6:
                r rVar = (r) obj2;
                objectOutput.writeObject(rVar.a);
                objectOutput.writeInt(rVar.e(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(rVar.e(j$.time.temporal.a.MONTH_OF_YEAR));
                objectOutput.writeByte(rVar.e(j$.time.temporal.a.DAY_OF_MONTH));
                return;
            case 7:
                nVar = (d0) obj2;
                nVar.getClass();
                objectOutput.writeInt(nVar.e(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(nVar.e(j$.time.temporal.a.MONTH_OF_YEAR));
                i2 = nVar.e(j$.time.temporal.a.DAY_OF_MONTH);
                objectOutput.writeByte(i2);
                return;
            case 8:
                nVar = (j0) obj2;
                nVar.getClass();
                objectOutput.writeInt(nVar.e(j$.time.temporal.a.YEAR));
                objectOutput.writeByte(nVar.e(j$.time.temporal.a.MONTH_OF_YEAR));
                i2 = nVar.e(j$.time.temporal.a.DAY_OF_MONTH);
                objectOutput.writeByte(i2);
                return;
            case 9:
                h hVar = (h) obj2;
                objectOutput.writeUTF(hVar.a.getId());
                objectOutput.writeInt(hVar.b);
                objectOutput.writeInt(hVar.c);
                objectOutput.writeInt(hVar.d);
                return;
            default:
                throw new InvalidClassException("Unknown serialized type");
        }
    }
}
