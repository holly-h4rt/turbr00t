package i;

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class dg0 implements xg1 {

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final /* synthetic */ mg0 f4435;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f4436;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f4437;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f4438;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final /* synthetic */ int f4439;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f4440;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f4441;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f4442;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final /* synthetic */ HashMap f4443;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final /* synthetic */ gg0 f4444;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f4445;

    public dg0(mg0 mg0Var, gg0 gg0Var, HashMap hashMap, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, ArrayList arrayList4, ArrayList arrayList5, ArrayList arrayList6, int i2, ArrayList arrayList7) {
        this.f4435 = mg0Var;
        this.f4444 = gg0Var;
        this.f4443 = hashMap;
        this.f4445 = arrayList;
        this.f4438 = arrayList2;
        this.f4436 = arrayList3;
        this.f4437 = arrayList4;
        this.f4441 = arrayList5;
        this.f4442 = arrayList6;
        this.f4439 = i2;
        this.f4440 = arrayList7;
    }

    @Override // i.xg1
    public final void processCosmeticFilter(String str) {
        try {
            cy m4140 = cy.m4140(this.f4439, str, true);
            if (m4140 != null) {
                this.f4440.add(m4140);
            }
        } catch (Throwable th) {
            mg0.m7238(th);
            th.printStackTrace();
        }
    }

    @Override // i.xg1
    public final void processNetworkFilter(String str) {
        try {
            cp1 m4034 = cp1.m4034(str);
            if (m4034 != null) {
                cp1 cp1Var = (cp1) this.f4443.get(Integer.valueOf(m4034.m4042()));
                byte[] bArr = cp1Var != null ? zj0.f17349 : zj0.f17346;
                if (cp1Var != null) {
                    cp1Var.f3811 = bArr;
                }
                m4034.f3814 = str;
                m4034.f3811 = bArr;
                mg0.m7234(m4034, this.f4445, this.f4438, this.f4436, this.f4437, this.f4441, this.f4442);
                if (e.m4993(m4034.f3823, 2048)) {
                    this.f4435.f9609 = true;
                }
            }
        } catch (Throwable th) {
            mg0.m7238(th);
            th.printStackTrace();
        }
    }

    @Override // i.xg1
    public final void processNetworkHost(String str) {
        try {
            this.f4444.m5554(d43.m4432(str));
        } catch (Throwable th) {
            mg0.m7238(th);
            th.printStackTrace();
        }
    }

    @Override // i.xg1
    public final void totalCount(int i2) {
    }
}
