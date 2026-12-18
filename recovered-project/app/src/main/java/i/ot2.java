package i;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ot2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final Date f10875;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String f10876;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f10877;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f10878;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final Date f10879;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f10880;

    public ot2(String str, String str2, String str3, String str4, Date date, Date date2) {
        this.f10879 = date;
        this.f10878 = str2;
        this.f10877 = str;
        this.f10875 = date2;
        this.f10876 = str4;
        this.f10880 = str3;
    }

    public final String toString() {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("HH:mm:ss dd.MM.yyyy", Locale.US);
        StringBuilder sb = new StringBuilder("{key: ");
        sb.append(this.f10878);
        sb.append(", value: ");
        sb.append(this.f10876);
        sb.append(", module: ");
        sb.append(this.f10877);
        sb.append(", created: ");
        sb.append(simpleDateFormat.format(this.f10879));
        sb.append(", updated: ");
        sb.append(simpleDateFormat.format(this.f10875));
        sb.append(", migratedKey: ");
        return vs1.m9757(sb, this.f10880, "}");
    }
}
