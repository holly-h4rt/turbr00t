package i;

import java.io.Serializable;
import java.util.LinkedList;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class eu2 implements Serializable {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final LinkedList f5212;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final LinkedList f5213;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final Boolean f5214;

    public eu2(LinkedList linkedList, LinkedList linkedList2, Boolean bool) {
        this.f5212 = linkedList;
        this.f5213 = linkedList2;
        this.f5214 = bool;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof eu2) {
                eu2 eu2Var = (eu2) obj;
                if (!this.f5212.equals(eu2Var.f5212) || !this.f5213.equals(eu2Var.f5213) || !this.f5214.equals(eu2Var.f5214)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f5214.hashCode() + ((this.f5213.hashCode() + (this.f5212.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "(" + this.f5212 + ", " + this.f5213 + ", " + this.f5214 + ')';
    }
}
