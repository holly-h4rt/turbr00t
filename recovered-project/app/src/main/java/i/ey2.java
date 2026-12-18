package i;

import idm.internet.download.manager.userscript.Resource;
import idm.internet.download.manager.userscript.UserScript;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ey2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final ArrayList f5267;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final ArrayList f5268;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final UserScript f5269;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final List f5270;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final List f5271;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final long f5272;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final long f5273;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final boolean f5274;

    public ey2(UserScript userScript) {
        long j;
        long j2;
        boolean z;
        UserScript userScript2;
        List list;
        List list2;
        List copyNullable;
        List list3;
        List copyNullable2;
        j = userScript.id;
        this.f5273 = j;
        j2 = userScript.updatedAt;
        this.f5272 = j2;
        z = userScript.pendingResourceReplacement;
        this.f5274 = z;
        userScript2 = userScript.updateOpeningSettings;
        UserScript userScript3 = userScript2 == null ? null : new UserScript();
        this.f5269 = userScript3;
        if (userScript3 != null) {
            userScript3.copyUserSettingsFrom(userScript);
            userScript3.setExecutionCount(userScript.getExecutionCount());
            userScript3.setLastExecutedAt(userScript.getLastExecutedAt());
            userScript3.setLastError(userScript.getLastError());
        }
        list = userScript.tempResourceList;
        ArrayList arrayList = new ArrayList(list);
        this.f5267 = arrayList;
        this.f5268 = new ArrayList(arrayList.size());
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Resource resource = (Resource) it.next();
            if (resource != null) {
                this.f5268.add(new dy2(resource));
            }
        }
        list2 = userScript.previousConnectUrls;
        copyNullable = UserScript.copyNullable(list2);
        this.f5270 = copyNullable;
        list3 = userScript.addedAccess;
        copyNullable2 = UserScript.copyNullable(list3);
        this.f5271 = copyNullable2;
    }
}
