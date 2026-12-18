package i;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public abstract class t82 extends v82 implements u82, s82 {

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public List f13872 = new ArrayList();

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public HashSet f13873 = null;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public String f13870 = null;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public HashSet f13871 = null;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public HashSet f13869 = null;

    @Override // i.s82
    public final Set getRequiredFeatures() {
        return this.f13873;
    }

    @Override // i.s82
    /* renamed from: ۦۖۘ */
    public final Set mo9110() {
        return this.f13869;
    }

    @Override // i.s82
    /* renamed from: ۦۖۛ */
    public final Set mo9111() {
        return this.f13871;
    }

    @Override // i.s82
    /* renamed from: ۦۖ۠ */
    public final void mo9112(HashSet hashSet) {
        this.f13873 = hashSet;
    }

    @Override // i.s82
    /* renamed from: ۦۖۡ */
    public final void mo9113(HashSet hashSet) {
        this.f13869 = hashSet;
    }

    @Override // i.s82
    /* renamed from: ۦۖۤ */
    public final void mo9114(HashSet hashSet) {
        this.f13871 = hashSet;
    }

    @Override // i.s82
    /* renamed from: ۦۖۥ */
    public final void mo9115(HashSet hashSet) {
    }

    /* renamed from: ۦۖۦ */
    public void mo6206(y82 y82Var) {
        this.f13872.add(y82Var);
    }

    @Override // i.s82
    /* renamed from: ۦۖۧ */
    public final void mo9116(String str) {
        this.f13870 = str;
    }

    @Override // i.s82
    /* renamed from: ۦۖۨ */
    public final Set mo9117() {
        return null;
    }

    @Override // i.u82
    /* renamed from: ۦۖ۫ */
    public final List mo7634() {
        return this.f13872;
    }

    @Override // i.s82
    /* renamed from: ۦۖ۬ */
    public final String mo9118() {
        return this.f13870;
    }
}
