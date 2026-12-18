package i;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class uo1 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public ArrayList f14785;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public ArrayList f14786;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public int f14787;

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public boolean f14789;

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public int f14790;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public String f14793;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public int f14794;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public String f14795;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public boolean f14796;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public boolean f14798;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public boolean f14799;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public int f14800;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public int f14801;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public CharSequence f14802;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public boolean f14797 = true;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public boolean f14788 = true;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public boolean f14792 = false;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public boolean f14791 = false;

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static uo1 m9514(String str, CharSequence charSequence, int i2) {
        uo1 uo1Var = new uo1();
        uo1Var.f14794 = 2;
        uo1Var.f14795 = str;
        uo1Var.f14802 = charSequence;
        uo1Var.f14801 = i2;
        return uo1Var;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static uo1 m9515(String str, String str2, String str3, boolean z) {
        uo1 uo1Var = new uo1();
        uo1Var.f14794 = 5;
        uo1Var.f14795 = str;
        uo1Var.f14793 = str2;
        uo1Var.f14802 = str3;
        uo1Var.f14789 = z;
        return uo1Var;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static uo1 m9516(String str, String str2, String str3) {
        uo1 uo1Var = new uo1();
        uo1Var.f14794 = 1;
        uo1Var.f14795 = str;
        uo1Var.f14793 = str2;
        uo1Var.f14802 = str3;
        return uo1Var;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public static uo1 m9517(Context context, String str, String str2, String str3, int i2, int i3, String str4) {
        ArrayList arrayList = new ArrayList(Arrays.asList(context.getResources().getStringArray(i2)));
        ArrayList arrayList2 = new ArrayList(Arrays.asList(context.getResources().getStringArray(i3)));
        String valueOf = String.valueOf(str4);
        uo1 uo1Var = new uo1();
        uo1Var.f14794 = 6;
        uo1Var.f14795 = str;
        uo1Var.f14793 = str2;
        uo1Var.f14802 = str3;
        uo1Var.f14785 = arrayList;
        uo1Var.f14786 = arrayList2;
        uo1Var.f14790 = arrayList2.indexOf(valueOf);
        return uo1Var;
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static uo1 m9518(String str, String str2, CharSequence charSequence, int i2, int i3) {
        uo1 uo1Var = new uo1();
        uo1Var.f14794 = 4;
        uo1Var.f14795 = str;
        uo1Var.f14793 = str2;
        uo1Var.f14802 = charSequence;
        uo1Var.f14787 = i2;
        uo1Var.f14790 = i3;
        return uo1Var;
    }
}
