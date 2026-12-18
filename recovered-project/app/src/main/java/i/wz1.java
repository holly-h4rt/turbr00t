package i;

import java.io.IOException;
import org.jsoup.SerializationException;
import org.jsoup.internal.QuietAppendable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class wz1 extends QuietAppendable {

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Appendable f15957;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ int f15958;

    public /* synthetic */ wz1(Appendable appendable, int i2) {
        this.f15958 = i2;
        this.f15957 = appendable;
    }

    @Override // org.jsoup.internal.QuietAppendable
    public final QuietAppendable append(char c) {
        if (this.f15958 != 0) {
            ((StringBuilder) this.f15957).append(c);
        } else {
            try {
                this.f15957.append(c);
            } catch (IOException e) {
                throw new SerializationException(e);
            }
        }
        return this;
    }

    @Override // org.jsoup.internal.QuietAppendable
    public final QuietAppendable append(CharSequence charSequence) {
        if (this.f15958 != 0) {
            ((StringBuilder) this.f15957).append(charSequence);
        } else {
            try {
                this.f15957.append(charSequence);
            } catch (IOException e) {
                throw new SerializationException(e);
            }
        }
        return this;
    }

    @Override // org.jsoup.internal.QuietAppendable
    public final QuietAppendable append(char[] cArr, int i2, int i3) {
        if (this.f15958 != 0) {
            ((StringBuilder) this.f15957).append(cArr, i2, i3);
        } else {
            try {
                this.f15957.append(new String(cArr, i2, i3));
            } catch (IOException e) {
                throw new SerializationException(e);
            }
        }
        return this;
    }

    public String toString() {
        return this.f15958 != 1 ? super.toString() : ((StringBuilder) this.f15957).toString();
    }
}
