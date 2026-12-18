package org.jsoup.internal;

import i.ef2;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import org.jsoup.helper.Validate;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class SimpleStreamReader extends Reader {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final InputStream f18479;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final CharsetDecoder f18480;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public ByteBuffer f18481;

    public SimpleStreamReader(InputStream inputStream, Charset charset) {
        this.f18479 = inputStream;
        CharsetDecoder newDecoder = charset.newDecoder();
        CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
        this.f18480 = newDecoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
        ByteBuffer wrap = ByteBuffer.wrap((byte[]) ef2.f5012.borrow());
        this.f18481 = wrap;
        wrap.flip();
    }

    @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        ByteBuffer byteBuffer = this.f18481;
        if (byteBuffer != null) {
            ef2.f5012.release(byteBuffer.array());
            this.f18481 = null;
            this.f18479.close();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:51:0x0093, code lost:
    
        throw new java.io.IOException("Underlying input stream returned zero bytes");
     */
    @Override // java.io.Reader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int read(char[] cArr, int i2, int i3) {
        CharsetDecoder charsetDecoder;
        Validate.notNull(this.f18481);
        CharBuffer wrap = CharBuffer.wrap(cArr, i2, i3);
        if (wrap.position() != 0) {
            wrap = wrap.slice();
        }
        boolean z = false;
        while (true) {
            ByteBuffer byteBuffer = this.f18481;
            charsetDecoder = this.f18480;
            CoderResult decode = charsetDecoder.decode(byteBuffer, wrap, z);
            if (decode.isUnderflow()) {
                if (z || !wrap.hasRemaining()) {
                    break;
                }
                int position = wrap.position();
                InputStream inputStream = this.f18479;
                if (position > 0) {
                    try {
                        if (inputStream.available() <= 0) {
                            break;
                        }
                    } catch (IOException unused) {
                    }
                }
                this.f18481.compact();
                try {
                    int position2 = this.f18481.position();
                    int read = inputStream.read(this.f18481.array(), this.f18481.arrayOffset() + position2, this.f18481.limit() - position2);
                    if (read >= 0) {
                        if (read == 0) {
                            break;
                        }
                        this.f18481.position(position2 + read);
                        this.f18481.flip();
                        read = this.f18481.remaining();
                    }
                    if (read < 0) {
                        if (wrap.position() == 0 && !this.f18481.hasRemaining()) {
                            z = true;
                            break;
                        }
                        z = true;
                    } else {
                        continue;
                    }
                } finally {
                    this.f18481.flip();
                }
            } else {
                if (decode.isOverflow()) {
                    break;
                }
                decode.throwException();
            }
        }
        if (z) {
            charsetDecoder.reset();
        }
        return wrap.position() == 0 ? z ? -1 : 0 : wrap.position();
    }
}
