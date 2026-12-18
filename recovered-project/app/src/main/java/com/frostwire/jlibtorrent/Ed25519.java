package com.frostwire.jlibtorrent;

import com.frostwire.jlibtorrent.swig.byte_vector_byte_vector_pair;
import com.frostwire.jlibtorrent.swig.libtorrent;
import i.jk;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class Ed25519 {
    public static final int PUBLIC_KEY_SIZE = 32;
    public static final int SCALAR_SIZE = 32;
    public static final int SECRET_KEY_SIZE = 64;
    public static final int SEED_SIZE = 32;
    public static final int SHARED_SECRET_SIZE = 32;
    public static final int SIGNATURE_SIZE = 64;

    private Ed25519() {
    }

    public static byte[] addScalarPublic(byte[] bArr, byte[] bArr2) {
        String str;
        if (bArr == null || bArr.length != 32) {
            str = "public key must be not null and of size 32";
        } else {
            if (bArr2 != null && bArr2.length == 32) {
                return Vectors.byte_vector2bytes(libtorrent.ed25519_add_scalar_public(Vectors.bytes2byte_vector(bArr), Vectors.bytes2byte_vector(bArr2)));
            }
            str = "scalar must be not null and of size 32";
        }
        jk.m6316(str);
        return null;
    }

    public static byte[] addScalarSecret(byte[] bArr, byte[] bArr2) {
        String str;
        if (bArr == null || bArr.length != 64) {
            str = "public key must be not null and of size 64";
        } else {
            if (bArr2 != null && bArr2.length == 32) {
                return Vectors.byte_vector2bytes(libtorrent.ed25519_add_scalar_secret(Vectors.bytes2byte_vector(bArr), Vectors.bytes2byte_vector(bArr2)));
            }
            str = "scalar must be not null and of size 32";
        }
        jk.m6316(str);
        return null;
    }

    public static Pair<byte[], byte[]> createKeypair(byte[] bArr) {
        if (bArr == null || bArr.length != 32) {
            jk.m6316("seed must be not null and of size 32");
            return null;
        }
        byte_vector_byte_vector_pair ed25519_create_keypair = libtorrent.ed25519_create_keypair(Vectors.bytes2byte_vector(bArr));
        return new Pair<>(Vectors.byte_vector2bytes(ed25519_create_keypair.getFirst()), Vectors.byte_vector2bytes(ed25519_create_keypair.getSecond()));
    }

    public static byte[] createSeed() {
        return Vectors.byte_array2bytes(libtorrent.ed25519_create_seed());
    }

    public static byte[] sign(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        String str;
        if (bArr2 == null || bArr2.length != 32) {
            str = "public key must be not null and of size 32";
        } else {
            if (bArr3 != null && bArr3.length == 64) {
                return Vectors.byte_vector2bytes(libtorrent.ed25519_sign(Vectors.bytes2byte_vector(bArr), Vectors.bytes2byte_vector(bArr2), Vectors.bytes2byte_vector(bArr3)));
            }
            str = "secret key must be not null and of size 64";
        }
        jk.m6316(str);
        return null;
    }

    public static boolean verify(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        String str;
        if (bArr == null || bArr.length != 64) {
            str = "signature must be not null and of size 64";
        } else {
            if (bArr3 != null && bArr3.length == 32) {
                return libtorrent.ed25519_verify(Vectors.bytes2byte_vector(bArr), Vectors.bytes2byte_vector(bArr2), Vectors.bytes2byte_vector(bArr3));
            }
            str = "public key must be not null and of size 32";
        }
        jk.m6316(str);
        return false;
    }

    public byte[] keyExchange(byte[] bArr, byte[] bArr2) {
        String str;
        if (bArr == null || bArr.length != 32) {
            str = "public key must be not null and of size 32";
        } else {
            if (bArr2 != null && bArr2.length == 64) {
                return Vectors.byte_vector2bytes(libtorrent.ed25519_key_exchange(Vectors.bytes2byte_vector(bArr), Vectors.bytes2byte_vector(bArr2)));
            }
            str = "private key must be not null and of size 64";
        }
        jk.m6316(str);
        return null;
    }
}
