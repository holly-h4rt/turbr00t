package i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class qs1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final /* synthetic */ int f12494;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public jd3 f12495;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public UUID f12496;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final LinkedHashSet f12497;

    public qs1(int i2, Class cls) {
        this.f12494 = i2;
        UUID randomUUID = UUID.randomUUID();
        randomUUID.getClass();
        this.f12496 = randomUUID;
        String uuid = this.f12496.toString();
        uuid.getClass();
        this.f12495 = new jd3(uuid, (yc3) null, cls.getName(), (String) null, (kz) null, (kz) null, 0L, 0L, 0L, (gw) null, 0, (gc) null, 0L, 0L, 0L, 0L, false, (xs1) null, 0, 0L, 0, 0, (String) null, (Boolean) null, 33554426);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(kh1.m6547(1));
        ja.m6217(strArr, linkedHashSet);
        this.f12497 = linkedHashSet;
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d5, code lost:
    
        if (r1.length() <= 127) goto L48;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.ArrayList] */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hd3 m8696() {
        hd3 hd3Var;
        ?? m3998;
        String str;
        int i2 = this.f12494;
        LinkedHashSet linkedHashSet = this.f12497;
        if (i2 != 0) {
            jd3 jd3Var = this.f12495;
            if (jd3Var.f7699) {
                jk.m6316("PeriodicWorkRequests cannot be expedited");
                hd3Var = null;
            } else {
                hd3Var = new hd3(this.f12496, jd3Var, linkedHashSet);
            }
        } else {
            hd3Var = new hd3(this.f12496, this.f12495, linkedHashSet);
        }
        gw gwVar = this.f12495.f7712;
        boolean z = !gwVar.f6355.isEmpty() || gwVar.f6352 || gwVar.f6360 || gwVar.f6354;
        jd3 jd3Var2 = this.f12495;
        if (jd3Var2.f7699) {
            if (!z) {
                str = jd3Var2.f7713 > 0 ? "Expedited jobs cannot be delayed" : "Expedited jobs only support network and storage constraints";
            }
            jk.m6316(str);
            return null;
        }
        String str2 = jd3Var2.f7719;
        if (str2 != null) {
            if (str2.length() > 127) {
                jd3Var2 = this.f12495;
            }
            UUID randomUUID = UUID.randomUUID();
            randomUUID.getClass();
            this.f12496 = randomUUID;
            String uuid = randomUUID.toString();
            uuid.getClass();
            jd3 jd3Var3 = this.f12495;
            jd3Var3.getClass();
            this.f12495 = new jd3(uuid, jd3Var3.f7715, jd3Var3.f7717, jd3Var3.f7710, new kz(jd3Var3.f7708), new kz(jd3Var3.f7709), jd3Var3.f7713, jd3Var3.f7714, jd3Var3.f7711, new gw(jd3Var3.f7712), jd3Var3.f7704, jd3Var3.f7705, jd3Var3.f7702, jd3Var3.f7703, jd3Var3.f7707, jd3Var3.f7706, jd3Var3.f7699, jd3Var3.f7700, jd3Var3.f7701, jd3Var3.f7723, jd3Var3.f7720, jd3Var3.f7718, jd3Var3.f7719, jd3Var3.f7721, 524288);
            return hd3Var;
        }
        String str3 = jd3Var2.f7717;
        String[] strArr = {"."};
        str3.getClass();
        String str4 = strArr[0];
        if (str4.length() == 0) {
            List asList = Arrays.asList(strArr);
            asList.getClass();
            v20<r21> v20Var = new v20(str3, new la2(asList, 2));
            m3998 = new ArrayList(nr.m7566(new ha(v20Var, 2), 10));
            for (r21 r21Var : v20Var) {
                r21Var.getClass();
                m3998.add(str3.subSequence(r21Var.f11475, r21Var.f11476 + 1).toString());
            }
        } else {
            m3998 = cj2.m3998(str4, str3);
        }
        str2 = (String) (m3998.size() == 1 ? m3998.get(0) : lr.m6846(m3998));
        str2 = cj2.m3996(127, str2);
        jd3Var2.f7719 = str2;
        UUID randomUUID2 = UUID.randomUUID();
        randomUUID2.getClass();
        this.f12496 = randomUUID2;
        String uuid2 = randomUUID2.toString();
        uuid2.getClass();
        jd3 jd3Var32 = this.f12495;
        jd3Var32.getClass();
        this.f12495 = new jd3(uuid2, jd3Var32.f7715, jd3Var32.f7717, jd3Var32.f7710, new kz(jd3Var32.f7708), new kz(jd3Var32.f7709), jd3Var32.f7713, jd3Var32.f7714, jd3Var32.f7711, new gw(jd3Var32.f7712), jd3Var32.f7704, jd3Var32.f7705, jd3Var32.f7702, jd3Var32.f7703, jd3Var32.f7707, jd3Var32.f7706, jd3Var32.f7699, jd3Var32.f7700, jd3Var32.f7701, jd3Var32.f7723, jd3Var32.f7720, jd3Var32.f7718, jd3Var32.f7719, jd3Var32.f7721, 524288);
        return hd3Var;
    }
}
