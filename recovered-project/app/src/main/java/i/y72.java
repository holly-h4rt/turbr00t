package i;

import android.graphics.Matrix;
import java.util.HashSet;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class y72 extends v82 implements a82, s82 {

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public Matrix f16617;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public HashSet f16620 = null;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public String f16621 = null;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public HashSet f16618 = null;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public HashSet f16619 = null;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public HashSet f16616 = null;

    @Override // i.s82
    public final Set getRequiredFeatures() {
        return this.f16620;
    }

    @Override // i.s82
    /* renamed from: ۦۖۘ */
    public final Set mo9110() {
        return this.f16616;
    }

    @Override // i.a82
    /* renamed from: ۦۖۚ */
    public final void mo3372(Matrix matrix) {
        this.f16617 = matrix;
    }

    @Override // i.s82
    /* renamed from: ۦۖۛ */
    public final Set mo9111() {
        return this.f16619;
    }

    @Override // i.s82
    /* renamed from: ۦۖ۠ */
    public final void mo9112(HashSet hashSet) {
        this.f16620 = hashSet;
    }

    @Override // i.s82
    /* renamed from: ۦۖۡ */
    public final void mo9113(HashSet hashSet) {
        this.f16616 = hashSet;
    }

    @Override // i.s82
    /* renamed from: ۦۖۤ */
    public final void mo9114(HashSet hashSet) {
        this.f16619 = hashSet;
    }

    @Override // i.s82
    /* renamed from: ۦۖۥ */
    public final void mo9115(HashSet hashSet) {
        this.f16618 = hashSet;
    }

    @Override // i.s82
    /* renamed from: ۦۖۧ */
    public final void mo9116(String str) {
        this.f16621 = str;
    }

    @Override // i.s82
    /* renamed from: ۦۖۨ */
    public final Set mo9117() {
        return this.f16618;
    }

    @Override // i.s82
    /* renamed from: ۦۖ۬ */
    public final String mo9118() {
        return this.f16621;
    }
}
