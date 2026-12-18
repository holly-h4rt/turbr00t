package i;

import android.app.Notification;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class nq1 {

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final Notification f10343;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final int f10344;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final String f10345;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f10346;

    public nq1(String str, int i2, String str2, Notification notification) {
        this.f10345 = str;
        this.f10344 = i2;
        this.f10346 = str2;
        this.f10343 = notification;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NotifyTask[packageName:");
        sb.append(this.f10345);
        sb.append(", id:");
        sb.append(this.f10344);
        sb.append(", tag:");
        return vs1.m9757(sb, this.f10346, "]");
    }
}
