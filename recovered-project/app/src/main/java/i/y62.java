package i;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import kotlin.reflect.KClass;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class y62 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public boolean f16593;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public boolean f16594;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public Executor f16603;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f16605;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public Executor f16607;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public le1 f16608;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final Context f16609;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f16611;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final ArrayList f16604 = new ArrayList();

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ArrayList f16602 = new ArrayList();

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final z62 f16606 = z62.f17162;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final long f16598 = -1;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final jz f16599 = new jz(1);

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final LinkedHashSet f16596 = new LinkedHashSet();

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final LinkedHashSet f16597 = new LinkedHashSet();

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final ArrayList f16601 = new ArrayList();

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f16600 = true;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final boolean f16595 = true;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final KClass f16610 = a42.f2510.getOrCreateKotlinClass(WorkDatabase.class);

    public y62(Context context, String str) {
        this.f16609 = context;
        this.f16611 = str;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m10051(yl1... yl1VarArr) {
        int length = yl1VarArr.length;
        for (yl1 yl1Var : yl1VarArr) {
            Integer valueOf = Integer.valueOf(yl1Var.f16827);
            LinkedHashSet linkedHashSet = this.f16597;
            linkedHashSet.add(valueOf);
            linkedHashSet.add(Integer.valueOf(yl1Var.f16826));
        }
        yl1[] yl1VarArr2 = (yl1[]) Arrays.copyOf(yl1VarArr, length);
        jz jzVar = this.f16599;
        jzVar.getClass();
        for (yl1 yl1Var2 : yl1VarArr2) {
            jzVar.m6381(yl1Var2);
        }
    }
}
