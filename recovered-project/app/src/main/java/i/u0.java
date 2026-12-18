package i;

import java.io.Serializable;
import java.util.Arrays;
import org.jsoup.parser.Token$TokenType;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class u0 {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f14320;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public int f14321 = -1;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public Serializable f14322;

    public u0(Token$TokenType token$TokenType) {
        this.f14322 = token$TokenType;
    }

    /* renamed from: ۦۖۘ */
    public abstract void mo6777();

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean m9412() {
        return ((Token$TokenType) this.f14322) == Token$TokenType.EndTag;
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public boolean m9413() {
        return ((Token$TokenType) this.f14322) == Token$TokenType.StartTag;
    }

    /* renamed from: ۦۖ۠ */
    public abstract v0 mo3456();

    /* renamed from: ۦۖۡ */
    public abstract v0[] mo3457();

    /* JADX WARN: Type inference failed for: r0v8, types: [i.v0[], java.io.Serializable] */
    /* JADX WARN: Type inference failed for: r1v4, types: [i.v0[], java.io.Serializable] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public v0 m9414() {
        v0[] v0VarArr;
        v0 v0Var;
        synchronized (this) {
            v0[] v0VarArr2 = (v0[]) this.f14322;
            if (v0VarArr2 == null) {
                ?? mo3457 = mo3457();
                this.f14322 = mo3457;
                v0VarArr = mo3457;
            } else {
                int i2 = this.f14320;
                int length = v0VarArr2.length;
                v0VarArr = v0VarArr2;
                if (i2 >= length) {
                    Object[] copyOf = Arrays.copyOf(v0VarArr2, v0VarArr2.length << 1);
                    this.f14322 = (v0[]) copyOf;
                    v0VarArr = (v0[]) copyOf;
                }
            }
            int i3 = this.f14321;
            do {
                v0 v0Var2 = v0VarArr[i3];
                v0Var = v0Var2;
                if (v0Var2 == null) {
                    v0 mo3456 = mo3456();
                    v0VarArr[i3] = mo3456;
                    v0Var = mo3456;
                }
                i3++;
                if (i3 >= v0VarArr.length) {
                    i3 = 0;
                }
            } while (!v0Var.mo3502(this));
            this.f14321 = i3;
            this.f14320++;
        }
        return v0Var;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean m9415() {
        return ((Token$TokenType) this.f14322) == Token$TokenType.Doctype;
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean m9416() {
        return ((Token$TokenType) this.f14322) == Token$TokenType.EOF;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public void m9417(v0 v0Var) {
        int i2;
        bx[] mo3501;
        synchronized (this) {
            int i3 = this.f14320 - 1;
            this.f14320 = i3;
            if (i3 == 0) {
                this.f14321 = 0;
            }
            v0Var.getClass();
            mo3501 = v0Var.mo3501(this);
        }
        for (bx bxVar : mo3501) {
            if (bxVar != null) {
                bxVar.resumeWith(zw2.f17509);
            }
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean m9418() {
        return ((Token$TokenType) this.f14322) == Token$TokenType.Comment;
    }
}
