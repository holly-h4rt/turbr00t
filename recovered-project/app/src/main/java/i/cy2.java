package i;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class cy2 {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final String f3930;

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final String f3931;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final String f3932;

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean f3933;

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final ArrayList f3934;

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final boolean f3935;

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final int f3936;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final String f3937;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final List f3938;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final String f3939;

    static {
        Collections.unmodifiableSet(new HashSet(Arrays.asList("Desktop", "Automotive", "Mobile", "Tablet", "XR", "EInk", "Watch")));
    }

    public cy2(List list, String str, String str2, String str3, String str4, String str5, boolean z, int i2, boolean z2, ArrayList arrayList) {
        this.f3938 = list;
        this.f3937 = str;
        this.f3939 = str2;
        this.f3932 = str3;
        this.f3930 = str4;
        this.f3931 = str5;
        this.f3935 = z;
        this.f3936 = i2;
        this.f3933 = z2;
        this.f3934 = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof cy2) {
                cy2 cy2Var = (cy2) obj;
                if (this.f3935 != cy2Var.f3935 || this.f3936 != cy2Var.f3936 || this.f3933 != cy2Var.f3933 || !Objects.equals(this.f3938, cy2Var.f3938) || !Objects.equals(this.f3937, cy2Var.f3937) || !Objects.equals(this.f3939, cy2Var.f3939) || !Objects.equals(this.f3932, cy2Var.f3932) || !Objects.equals(this.f3930, cy2Var.f3930) || !Objects.equals(this.f3931, cy2Var.f3931) || !this.f3934.equals(cy2Var.f3934)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(this.f3938, this.f3937, this.f3939, this.f3932, this.f3930, this.f3931, Boolean.valueOf(this.f3935), Integer.valueOf(this.f3936), Boolean.valueOf(this.f3933), this.f3934);
    }
}
