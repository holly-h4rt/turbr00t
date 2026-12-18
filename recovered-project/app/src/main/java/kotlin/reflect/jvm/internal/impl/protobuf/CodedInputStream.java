package kotlin.reflect.jvm.internal.impl.protobuf;

import i.f30;
import i.jk;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class CodedInputStream {
    private final byte[] buffer;
    private final boolean bufferIsImmutable;
    private int bufferPos;
    private int bufferSize;
    private int bufferSizeAfterLimit;
    private int currentLimit;
    private boolean enableAliasing;
    private final InputStream input;
    private int lastTag;
    private int recursionDepth;
    private int recursionLimit;
    private RefillCallback refillCallback;
    private int sizeLimit;
    private int totalBytesRetired;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public interface RefillCallback {
        void onRefill();
    }

    private CodedInputStream(InputStream inputStream) {
        this.enableAliasing = false;
        this.currentLimit = Integer.MAX_VALUE;
        this.recursionLimit = 64;
        this.sizeLimit = 67108864;
        this.refillCallback = null;
        this.buffer = new byte[4096];
        this.bufferSize = 0;
        this.bufferPos = 0;
        this.totalBytesRetired = 0;
        this.input = inputStream;
        this.bufferIsImmutable = false;
    }

    private CodedInputStream(LiteralByteString literalByteString) {
        this.enableAliasing = false;
        this.currentLimit = Integer.MAX_VALUE;
        this.recursionLimit = 64;
        this.sizeLimit = 67108864;
        this.refillCallback = null;
        this.buffer = literalByteString.bytes;
        int offsetIntoBytes = literalByteString.getOffsetIntoBytes();
        this.bufferPos = offsetIntoBytes;
        this.bufferSize = offsetIntoBytes + literalByteString.size();
        this.totalBytesRetired = -this.bufferPos;
        this.input = null;
        this.bufferIsImmutable = true;
    }

    public static int decodeZigZag32(int i2) {
        return (-(i2 & 1)) ^ (i2 >>> 1);
    }

    public static long decodeZigZag64(long j) {
        return (-(j & 1)) ^ (j >>> 1);
    }

    private void ensureAvailable(int i2) {
        if (this.bufferSize - this.bufferPos < i2) {
            refillBuffer(i2);
        }
    }

    public static CodedInputStream newInstance(InputStream inputStream) {
        return new CodedInputStream(inputStream);
    }

    public static CodedInputStream newInstance(LiteralByteString literalByteString) {
        CodedInputStream codedInputStream = new CodedInputStream(literalByteString);
        try {
            codedInputStream.pushLimit(literalByteString.size());
            return codedInputStream;
        } catch (InvalidProtocolBufferException e) {
            throw new IllegalArgumentException(e);
        }
    }

    private byte[] readRawBytesSlowPath(int i2) {
        if (i2 <= 0) {
            if (i2 == 0) {
                return Internal.EMPTY_BYTE_ARRAY;
            }
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i3 = this.totalBytesRetired;
        int i4 = this.bufferPos;
        int i5 = i3 + i4 + i2;
        int i6 = this.currentLimit;
        if (i5 > i6) {
            skipRawBytes((i6 - i3) - i4);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        if (i2 < 4096) {
            byte[] bArr = new byte[i2];
            int i7 = this.bufferSize - i4;
            System.arraycopy(this.buffer, i4, bArr, 0, i7);
            this.bufferPos = this.bufferSize;
            int i8 = i2 - i7;
            ensureAvailable(i8);
            System.arraycopy(this.buffer, 0, bArr, i7, i8);
            this.bufferPos = i8;
            return bArr;
        }
        int i9 = this.bufferSize;
        this.totalBytesRetired = i3 + i9;
        this.bufferPos = 0;
        this.bufferSize = 0;
        int i10 = i9 - i4;
        int i11 = i2 - i10;
        ArrayList arrayList = new ArrayList();
        while (i11 > 0) {
            int min = Math.min(i11, 4096);
            byte[] bArr2 = new byte[min];
            int i12 = 0;
            while (i12 < min) {
                InputStream inputStream = this.input;
                int read = inputStream == null ? -1 : inputStream.read(bArr2, i12, min - i12);
                if (read == -1) {
                    throw InvalidProtocolBufferException.truncatedMessage();
                }
                this.totalBytesRetired += read;
                i12 += read;
            }
            i11 -= min;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i2];
        System.arraycopy(this.buffer, i4, bArr3, 0, i10);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            byte[] bArr4 = (byte[]) it.next();
            int length = bArr4.length;
            System.arraycopy(bArr4, 0, bArr3, i10, length);
            i10 += length;
        }
        return bArr3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0032, code lost:
    
        throw kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException.truncatedMessage();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int readRawVarint32(int i2, InputStream inputStream) {
        if ((i2 & 128) != 0) {
            i2 &= 127;
            int i3 = 7;
            while (true) {
                if (i3 >= 32) {
                    while (i3 < 64) {
                        int read = inputStream.read();
                        if (read != -1) {
                            if ((read & 128) != 0) {
                                i3 += 7;
                            }
                        }
                    }
                    throw InvalidProtocolBufferException.malformedVarint();
                }
                int read2 = inputStream.read();
                if (read2 == -1) {
                    break;
                }
                i2 |= (read2 & 127) << i3;
                if ((read2 & 128) == 0) {
                    break;
                }
                i3 += 7;
            }
        }
        return i2;
    }

    private void recomputeBufferSizeAfterLimit() {
        int i2 = this.bufferSize + this.bufferSizeAfterLimit;
        this.bufferSize = i2;
        int i3 = this.totalBytesRetired + i2;
        int i4 = this.currentLimit;
        if (i3 <= i4) {
            this.bufferSizeAfterLimit = 0;
            return;
        }
        int i5 = i3 - i4;
        this.bufferSizeAfterLimit = i5;
        this.bufferSize = i2 - i5;
    }

    private void refillBuffer(int i2) {
        if (!tryRefillBuffer(i2)) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
    }

    private void skipRawBytesSlowPath(int i2) {
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i3 = this.totalBytesRetired;
        int i4 = this.bufferPos;
        int i5 = i3 + i4 + i2;
        int i6 = this.currentLimit;
        if (i5 > i6) {
            skipRawBytes((i6 - i3) - i4);
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        int i7 = this.bufferSize;
        int i8 = i7 - i4;
        this.bufferPos = i7;
        refillBuffer(1);
        while (true) {
            int i9 = i2 - i8;
            int i10 = this.bufferSize;
            if (i9 <= i10) {
                this.bufferPos = i9;
                return;
            } else {
                i8 += i10;
                this.bufferPos = i10;
                refillBuffer(1);
            }
        }
    }

    private boolean tryRefillBuffer(int i2) {
        String m5269;
        int i3 = this.bufferPos;
        if (i3 + i2 <= this.bufferSize) {
            m5269 = f30.m5269(i2, "refillBuffer() called when ", " bytes were already available in buffer");
        } else {
            if (this.totalBytesRetired + i3 + i2 > this.currentLimit) {
                return false;
            }
            RefillCallback refillCallback = this.refillCallback;
            if (refillCallback != null) {
                refillCallback.onRefill();
            }
            if (this.input == null) {
                return false;
            }
            int i4 = this.bufferPos;
            if (i4 > 0) {
                int i5 = this.bufferSize;
                if (i5 > i4) {
                    byte[] bArr = this.buffer;
                    System.arraycopy(bArr, i4, bArr, 0, i5 - i4);
                }
                this.totalBytesRetired += i4;
                this.bufferSize -= i4;
                this.bufferPos = 0;
            }
            InputStream inputStream = this.input;
            byte[] bArr2 = this.buffer;
            int i6 = this.bufferSize;
            int read = inputStream.read(bArr2, i6, bArr2.length - i6);
            if (read != 0 && read >= -1 && read <= this.buffer.length) {
                if (read <= 0) {
                    return false;
                }
                this.bufferSize += read;
                if ((this.totalBytesRetired + i2) - this.sizeLimit > 0) {
                    throw InvalidProtocolBufferException.sizeLimitExceeded();
                }
                recomputeBufferSizeAfterLimit();
                if (this.bufferSize >= i2) {
                    return true;
                }
                return tryRefillBuffer(i2);
            }
            m5269 = f30.m5269(read, "InputStream#read(byte[]) returned invalid result: ", "\nThe InputStream implementation is buggy.");
        }
        jk.m6318(m5269);
        return false;
    }

    public void checkLastTagWas(int i2) {
        if (this.lastTag != i2) {
            throw InvalidProtocolBufferException.invalidEndTag();
        }
    }

    public void checkRecursionLimit() {
        if (this.recursionDepth >= this.recursionLimit) {
            throw InvalidProtocolBufferException.recursionLimitExceeded();
        }
    }

    public int getBytesUntilLimit() {
        int i2 = this.currentLimit;
        if (i2 == Integer.MAX_VALUE) {
            return -1;
        }
        return i2 - (this.totalBytesRetired + this.bufferPos);
    }

    public boolean isAtEnd() {
        return this.bufferPos == this.bufferSize && !tryRefillBuffer(1);
    }

    public void popLimit(int i2) {
        this.currentLimit = i2;
        recomputeBufferSizeAfterLimit();
    }

    public int pushLimit(int i2) {
        if (i2 < 0) {
            throw InvalidProtocolBufferException.negativeSize();
        }
        int i3 = this.totalBytesRetired + this.bufferPos + i2;
        int i4 = this.currentLimit;
        if (i3 > i4) {
            throw InvalidProtocolBufferException.truncatedMessage();
        }
        this.currentLimit = i3;
        recomputeBufferSizeAfterLimit();
        return i4;
    }

    public boolean readBool() {
        return readRawVarint64() != 0;
    }

    public ByteString readBytes() {
        int readRawVarint32 = readRawVarint32();
        int i2 = this.bufferSize;
        int i3 = this.bufferPos;
        if (readRawVarint32 > i2 - i3 || readRawVarint32 <= 0) {
            return readRawVarint32 == 0 ? ByteString.EMPTY : new LiteralByteString(readRawBytesSlowPath(readRawVarint32));
        }
        ByteString boundedByteString = (this.bufferIsImmutable && this.enableAliasing) ? new BoundedByteString(this.buffer, this.bufferPos, readRawVarint32) : ByteString.copyFrom(this.buffer, i3, readRawVarint32);
        this.bufferPos += readRawVarint32;
        return boundedByteString;
    }

    public double readDouble() {
        return Double.longBitsToDouble(readRawLittleEndian64());
    }

    public int readEnum() {
        return readRawVarint32();
    }

    public int readFixed32() {
        return readRawLittleEndian32();
    }

    public long readFixed64() {
        return readRawLittleEndian64();
    }

    public float readFloat() {
        return Float.intBitsToFloat(readRawLittleEndian32());
    }

    public void readGroup(int i2, MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) {
        checkRecursionLimit();
        this.recursionDepth++;
        builder.mergeFrom(this, extensionRegistryLite);
        checkLastTagWas(WireFormat.makeTag(i2, 4));
        this.recursionDepth--;
    }

    public int readInt32() {
        return readRawVarint32();
    }

    public long readInt64() {
        return readRawVarint64();
    }

    public <T extends MessageLite> T readMessage(Parser<T> parser, ExtensionRegistryLite extensionRegistryLite) {
        int readRawVarint32 = readRawVarint32();
        checkRecursionLimit();
        int pushLimit = pushLimit(readRawVarint32);
        this.recursionDepth++;
        T parsePartialFrom = parser.parsePartialFrom(this, extensionRegistryLite);
        checkLastTagWas(0);
        this.recursionDepth--;
        popLimit(pushLimit);
        return parsePartialFrom;
    }

    public void readMessage(MessageLite.Builder builder, ExtensionRegistryLite extensionRegistryLite) {
        int readRawVarint32 = readRawVarint32();
        checkRecursionLimit();
        int pushLimit = pushLimit(readRawVarint32);
        this.recursionDepth++;
        builder.mergeFrom(this, extensionRegistryLite);
        checkLastTagWas(0);
        this.recursionDepth--;
        popLimit(pushLimit);
    }

    public byte readRawByte() {
        if (this.bufferPos == this.bufferSize) {
            refillBuffer(1);
        }
        byte[] bArr = this.buffer;
        int i2 = this.bufferPos;
        this.bufferPos = i2 + 1;
        return bArr[i2];
    }

    public int readRawLittleEndian32() {
        int i2 = this.bufferPos;
        if (this.bufferSize - i2 < 4) {
            refillBuffer(4);
            i2 = this.bufferPos;
        }
        byte[] bArr = this.buffer;
        this.bufferPos = i2 + 4;
        return (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24);
    }

    public long readRawLittleEndian64() {
        int i2 = this.bufferPos;
        if (this.bufferSize - i2 < 8) {
            refillBuffer(8);
            i2 = this.bufferPos;
        }
        byte[] bArr = this.buffer;
        this.bufferPos = i2 + 8;
        return ((bArr[i2 + 7] & 255) << 56) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16) | ((bArr[i2 + 3] & 255) << 24) | ((bArr[i2 + 4] & 255) << 32) | ((bArr[i2 + 5] & 255) << 40) | ((bArr[i2 + 6] & 255) << 48);
    }

    public int readRawVarint32() {
        int i2;
        int i3;
        int i4;
        int i5 = this.bufferPos;
        int i6 = this.bufferSize;
        if (i6 != i5) {
            byte[] bArr = this.buffer;
            int i7 = i5 + 1;
            byte b = bArr[i5];
            if (b >= 0) {
                this.bufferPos = i7;
                return b;
            }
            if (i6 - i7 >= 9) {
                int i8 = i5 + 2;
                int i9 = (bArr[i7] << 7) ^ b;
                long j = i9;
                if (j < 0) {
                    i2 = (int) (j ^ (-128));
                } else {
                    int i10 = i5 + 3;
                    int i11 = (bArr[i8] << 14) ^ i9;
                    long j2 = i11;
                    if (j2 >= 0) {
                        i2 = (int) (j2 ^ 16256);
                    } else {
                        int i12 = i5 + 4;
                        long j3 = i11 ^ (bArr[i10] << 21);
                        if (j3 < 0) {
                            i2 = (int) (j3 ^ (-2080896));
                        } else {
                            i10 = i5 + 5;
                            int i13 = (int) ((r1 ^ (r3 << 28)) ^ 266354560);
                            if (bArr[i12] < 0) {
                                i12 = i5 + 6;
                                if (bArr[i10] < 0) {
                                    i10 = i5 + 7;
                                    if (bArr[i12] < 0) {
                                        i12 = i5 + 8;
                                        if (bArr[i10] < 0) {
                                            i10 = i5 + 9;
                                            if (bArr[i12] < 0) {
                                                i3 = i5 + 10;
                                                if (bArr[i10] >= 0) {
                                                    i4 = i13;
                                                    this.bufferPos = i3;
                                                    return i4;
                                                }
                                            }
                                        }
                                    }
                                }
                                i2 = i13;
                            }
                            i2 = i13;
                        }
                        i8 = i12;
                    }
                    i8 = i10;
                }
                i4 = i2;
                i3 = i8;
                this.bufferPos = i3;
                return i4;
            }
        }
        return (int) readRawVarint64SlowPath();
    }

    public long readRawVarint64() {
        int i2;
        long j;
        long j2;
        long j3;
        int i3 = this.bufferPos;
        int i4 = this.bufferSize;
        if (i4 != i3) {
            byte[] bArr = this.buffer;
            int i5 = i3 + 1;
            byte b = bArr[i3];
            if (b >= 0) {
                this.bufferPos = i5;
                return b;
            }
            if (i4 - i5 >= 9) {
                int i6 = i3 + 2;
                long j4 = (bArr[i5] << 7) ^ b;
                if (j4 >= 0) {
                    i2 = i3 + 3;
                    long j5 = j4 ^ (bArr[i6] << 14);
                    if (j5 >= 0) {
                        j3 = 16256;
                    } else {
                        i6 = i3 + 4;
                        j4 = j5 ^ (bArr[i2] << 21);
                        if (j4 < 0) {
                            j2 = -2080896;
                        } else {
                            i2 = i3 + 5;
                            j5 = j4 ^ (bArr[i6] << 28);
                            if (j5 >= 0) {
                                j3 = 266354560;
                            } else {
                                i6 = i3 + 6;
                                j4 = j5 ^ (bArr[i2] << 35);
                                if (j4 < 0) {
                                    j2 = -34093383808L;
                                } else {
                                    i2 = i3 + 7;
                                    j5 = j4 ^ (bArr[i6] << 42);
                                    if (j5 >= 0) {
                                        j3 = 4363953127296L;
                                    } else {
                                        i6 = i3 + 8;
                                        j4 = j5 ^ (bArr[i2] << 49);
                                        if (j4 >= 0) {
                                            i2 = i3 + 9;
                                            j = (j4 ^ (bArr[i6] << 56)) ^ 71499008037633920L;
                                            if (j < 0) {
                                                int i7 = i3 + 10;
                                                if (bArr[i2] >= 0) {
                                                    i2 = i7;
                                                }
                                            }
                                            long j6 = j;
                                            this.bufferPos = i2;
                                            return j6;
                                        }
                                        j2 = -558586000294016L;
                                    }
                                }
                            }
                        }
                    }
                    j = j5 ^ j3;
                    long j62 = j;
                    this.bufferPos = i2;
                    return j62;
                }
                j2 = -128;
                j = j4 ^ j2;
                i2 = i6;
                long j622 = j;
                this.bufferPos = i2;
                return j622;
            }
        }
        return readRawVarint64SlowPath();
    }

    public long readRawVarint64SlowPath() {
        long j = 0;
        for (int i2 = 0; i2 < 64; i2 += 7) {
            j |= (r3 & Byte.MAX_VALUE) << i2;
            if ((readRawByte() & 128) == 0) {
                return j;
            }
        }
        throw InvalidProtocolBufferException.malformedVarint();
    }

    public int readSFixed32() {
        return readRawLittleEndian32();
    }

    public long readSFixed64() {
        return readRawLittleEndian64();
    }

    public int readSInt32() {
        return decodeZigZag32(readRawVarint32());
    }

    public long readSInt64() {
        return decodeZigZag64(readRawVarint64());
    }

    public String readString() {
        int readRawVarint32 = readRawVarint32();
        int i2 = this.bufferSize;
        int i3 = this.bufferPos;
        if (readRawVarint32 > i2 - i3 || readRawVarint32 <= 0) {
            return readRawVarint32 == 0 ? "" : new String(readRawBytesSlowPath(readRawVarint32), "UTF-8");
        }
        String str = new String(this.buffer, i3, readRawVarint32, "UTF-8");
        this.bufferPos += readRawVarint32;
        return str;
    }

    public String readStringRequireUtf8() {
        byte[] readRawBytesSlowPath;
        int readRawVarint32 = readRawVarint32();
        int i2 = this.bufferPos;
        if (readRawVarint32 <= this.bufferSize - i2 && readRawVarint32 > 0) {
            readRawBytesSlowPath = this.buffer;
            this.bufferPos = i2 + readRawVarint32;
        } else {
            if (readRawVarint32 == 0) {
                return "";
            }
            readRawBytesSlowPath = readRawBytesSlowPath(readRawVarint32);
            i2 = 0;
        }
        if (Utf8.isValidUtf8(readRawBytesSlowPath, i2, i2 + readRawVarint32)) {
            return new String(readRawBytesSlowPath, i2, readRawVarint32, "UTF-8");
        }
        throw InvalidProtocolBufferException.invalidUtf8();
    }

    public int readTag() {
        if (isAtEnd()) {
            this.lastTag = 0;
            return 0;
        }
        int readRawVarint32 = readRawVarint32();
        this.lastTag = readRawVarint32;
        if (WireFormat.getTagFieldNumber(readRawVarint32) != 0) {
            return this.lastTag;
        }
        throw InvalidProtocolBufferException.invalidTag();
    }

    public int readUInt32() {
        return readRawVarint32();
    }

    public long readUInt64() {
        return readRawVarint64();
    }

    public boolean skipField(int i2, CodedOutputStream codedOutputStream) {
        int tagWireType = WireFormat.getTagWireType(i2);
        if (tagWireType == 0) {
            long readInt64 = readInt64();
            codedOutputStream.writeRawVarint32(i2);
            codedOutputStream.writeUInt64NoTag(readInt64);
            return true;
        }
        if (tagWireType == 1) {
            long readRawLittleEndian64 = readRawLittleEndian64();
            codedOutputStream.writeRawVarint32(i2);
            codedOutputStream.writeFixed64NoTag(readRawLittleEndian64);
            return true;
        }
        if (tagWireType == 2) {
            ByteString readBytes = readBytes();
            codedOutputStream.writeRawVarint32(i2);
            codedOutputStream.writeBytesNoTag(readBytes);
            return true;
        }
        if (tagWireType == 3) {
            codedOutputStream.writeRawVarint32(i2);
            skipMessage(codedOutputStream);
            int makeTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(i2), 4);
            checkLastTagWas(makeTag);
            codedOutputStream.writeRawVarint32(makeTag);
            return true;
        }
        if (tagWireType == 4) {
            return false;
        }
        if (tagWireType != 5) {
            throw InvalidProtocolBufferException.invalidWireType();
        }
        int readRawLittleEndian32 = readRawLittleEndian32();
        codedOutputStream.writeRawVarint32(i2);
        codedOutputStream.writeFixed32NoTag(readRawLittleEndian32);
        return true;
    }

    public void skipMessage(CodedOutputStream codedOutputStream) {
        int readTag;
        do {
            readTag = readTag();
            if (readTag == 0) {
                return;
            }
            checkRecursionLimit();
            this.recursionDepth++;
            this.recursionDepth--;
        } while (skipField(readTag, codedOutputStream));
    }

    public void skipRawBytes(int i2) {
        int i3 = this.bufferSize;
        int i4 = this.bufferPos;
        if (i2 > i3 - i4 || i2 < 0) {
            skipRawBytesSlowPath(i2);
        } else {
            this.bufferPos = i4 + i2;
        }
    }
}
