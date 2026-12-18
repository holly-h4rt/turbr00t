package i;

import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mp extends qk0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final Object f9739;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final /* synthetic */ int f9740 = 1;

    public mp(qk0 qk0Var) {
        this.f9739 = qk0Var;
    }

    public mp(String str) {
        char[] charArray = str.toString().toCharArray();
        this.f9739 = charArray;
        Arrays.sort(charArray);
    }

    public final String toString() {
        StringBuilder sb;
        String str;
        int i2 = this.f9740;
        Object obj = this.f9739;
        if (i2 != 0) {
            sb = new StringBuilder();
            sb.append((qk0) obj);
            str = ".negate()";
        } else {
            sb = new StringBuilder("CharMatcher.anyOf(\"");
            for (char c : (char[]) obj) {
                sb.append(qk0.m8565(c));
            }
            str = "\")";
        }
        sb.append(str);
        return sb.toString();
    }

    @Override // i.qk0
    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public int mo7305(CharSequence charSequence) {
        return this.f9740 != 1 ? super.mo7305(charSequence) : charSequence.length() - ((qk0) this.f9739).mo7305(charSequence);
    }

    @Override // i.qk0
    /* renamed from: ۦۘۦ, reason: contains not printable characters */
    public boolean mo7306(CharSequence charSequence) {
        return this.f9740 != 1 ? super.mo7306(charSequence) : ((qk0) this.f9739).mo7307(charSequence);
    }

    @Override // i.qk0
    /* renamed from: ۦۘۧ, reason: contains not printable characters */
    public boolean mo7307(CharSequence charSequence) {
        return this.f9740 != 1 ? super.mo7307(charSequence) : ((qk0) this.f9739).mo7306(charSequence);
    }

    /* JADX WARN: Type inference failed for: r1v5, types: [int, boolean] */
    @Override // i.qk0
    /* renamed from: ۦۘۨ, reason: contains not printable characters */
    public final boolean mo7308(char c) {
        return this.f9740 != 0 ? !((qk0) r1).mo7308(c) : (~Arrays.binarySearch((char[]) this.f9739, c)) >>> 31;
    }
}
