package i;

import idm.internet.download.manager.userscript.activities.UserScriptPermissionActivity;
import java.util.ArrayList;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class s13 extends bb1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final /* synthetic */ TreeSet f13263;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final /* synthetic */ TreeSet f13264;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final /* synthetic */ ArrayList f13265;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final /* synthetic */ k13 f13266;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final /* synthetic */ TreeSet f13267;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final /* synthetic */ boolean f13268;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final /* synthetic */ boolean f13269;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final /* synthetic */ UserScriptPermissionActivity f13270;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s13(UserScriptPermissionActivity userScriptPermissionActivity, c01 c01Var, k13 k13Var, TreeSet treeSet, boolean z, boolean z2, TreeSet treeSet2, TreeSet treeSet3, ArrayList arrayList) {
        super(c01Var);
        this.f13270 = userScriptPermissionActivity;
        this.f13266 = k13Var;
        this.f13267 = treeSet;
        this.f13269 = z;
        this.f13268 = z2;
        this.f13263 = treeSet2;
        this.f13264 = treeSet3;
        this.f13265 = arrayList;
    }

    @Override // i.xg0
    public final Object doInBackground() {
        UserScriptPermissionActivity userScriptPermissionActivity = this.f13270;
        this.f13266.m6416(userScriptPermissionActivity.f18318.getScriptId(), this.f13267, this.f13269, this.f13268, userScriptPermissionActivity.f18310, this.f13263, userScriptPermissionActivity.f18311, this.f13264, userScriptPermissionActivity.f18319, this.f13265);
        return null;
    }

    @Override // i.bb1
    public final void onSuccess2(Object obj) {
        ConcurrentHashMap concurrentHashMap = UserScriptPermissionActivity.f18308;
        this.f13270.m10997();
    }
}
