package i;

import java.lang.reflect.Type;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'EF0' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class jj0 {

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public static final Type[] f7849;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public static final /* synthetic */ jj0[] f7850;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public static final jj0 f7851;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public static final jj0[] f7852;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public static final jj0 f7853;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final int f7854;

    /* JADX INFO: Fake field, exist only in values array */
    jj0 EF0;

    static {
        x41 x41Var = x41.f16074;
        jj0 jj0Var = new jj0("DOUBLE", 0, 0, 1, x41Var);
        x41 x41Var2 = x41.f16079;
        jj0 jj0Var2 = new jj0("FLOAT", 1, 1, 1, x41Var2);
        x41 x41Var3 = x41.f16080;
        jj0 jj0Var3 = new jj0("INT64", 2, 2, 1, x41Var3);
        jj0 jj0Var4 = new jj0("UINT64", 3, 3, 1, x41Var3);
        x41 x41Var4 = x41.f16078;
        jj0 jj0Var5 = new jj0("INT32", 4, 4, 1, x41Var4);
        jj0 jj0Var6 = new jj0("FIXED64", 5, 5, 1, x41Var3);
        jj0 jj0Var7 = new jj0("FIXED32", 6, 6, 1, x41Var4);
        x41 x41Var5 = x41.f16075;
        jj0 jj0Var8 = new jj0("BOOL", 7, 7, 1, x41Var5);
        x41 x41Var6 = x41.f16076;
        jj0 jj0Var9 = new jj0("STRING", 8, 8, 1, x41Var6);
        x41 x41Var7 = x41.f16082;
        jj0 jj0Var10 = new jj0("MESSAGE", 9, 9, 1, x41Var7);
        x41 x41Var8 = x41.f16083;
        jj0 jj0Var11 = new jj0("BYTES", 10, 10, 1, x41Var8);
        jj0 jj0Var12 = new jj0("UINT32", 11, 11, 1, x41Var4);
        x41 x41Var9 = x41.f16084;
        jj0 jj0Var13 = new jj0("ENUM", 12, 12, 1, x41Var9);
        jj0 jj0Var14 = new jj0("SFIXED32", 13, 13, 1, x41Var4);
        jj0 jj0Var15 = new jj0("SFIXED64", 14, 14, 1, x41Var3);
        jj0 jj0Var16 = new jj0("SINT32", 15, 15, 1, x41Var4);
        jj0 jj0Var17 = new jj0("SINT64", 16, 16, 1, x41Var3);
        jj0 jj0Var18 = new jj0("GROUP", 17, 17, 1, x41Var7);
        jj0 jj0Var19 = new jj0("DOUBLE_LIST", 18, 18, 2, x41Var);
        jj0 jj0Var20 = new jj0("FLOAT_LIST", 19, 19, 2, x41Var2);
        jj0 jj0Var21 = new jj0("INT64_LIST", 20, 20, 2, x41Var3);
        jj0 jj0Var22 = new jj0("UINT64_LIST", 21, 21, 2, x41Var3);
        jj0 jj0Var23 = new jj0("INT32_LIST", 22, 22, 2, x41Var4);
        jj0 jj0Var24 = new jj0("FIXED64_LIST", 23, 23, 2, x41Var3);
        jj0 jj0Var25 = new jj0("FIXED32_LIST", 24, 24, 2, x41Var4);
        jj0 jj0Var26 = new jj0("BOOL_LIST", 25, 25, 2, x41Var5);
        jj0 jj0Var27 = new jj0("STRING_LIST", 26, 26, 2, x41Var6);
        jj0 jj0Var28 = new jj0("MESSAGE_LIST", 27, 27, 2, x41Var7);
        jj0 jj0Var29 = new jj0("BYTES_LIST", 28, 28, 2, x41Var8);
        jj0 jj0Var30 = new jj0("UINT32_LIST", 29, 29, 2, x41Var4);
        jj0 jj0Var31 = new jj0("ENUM_LIST", 30, 30, 2, x41Var9);
        jj0 jj0Var32 = new jj0("SFIXED32_LIST", 31, 31, 2, x41Var4);
        jj0 jj0Var33 = new jj0("SFIXED64_LIST", 32, 32, 2, x41Var3);
        jj0 jj0Var34 = new jj0("SINT32_LIST", 33, 33, 2, x41Var4);
        jj0 jj0Var35 = new jj0("SINT64_LIST", 34, 34, 2, x41Var3);
        jj0 jj0Var36 = new jj0("DOUBLE_LIST_PACKED", 35, 35, 3, x41Var);
        f7851 = jj0Var36;
        jj0 jj0Var37 = new jj0("FLOAT_LIST_PACKED", 36, 36, 3, x41Var2);
        jj0 jj0Var38 = new jj0("INT64_LIST_PACKED", 37, 37, 3, x41Var3);
        jj0 jj0Var39 = new jj0("UINT64_LIST_PACKED", 38, 38, 3, x41Var3);
        jj0 jj0Var40 = new jj0("INT32_LIST_PACKED", 39, 39, 3, x41Var4);
        jj0 jj0Var41 = new jj0("FIXED64_LIST_PACKED", 40, 40, 3, x41Var3);
        jj0 jj0Var42 = new jj0("FIXED32_LIST_PACKED", 41, 41, 3, x41Var4);
        jj0 jj0Var43 = new jj0("BOOL_LIST_PACKED", 42, 42, 3, x41Var5);
        jj0 jj0Var44 = new jj0("UINT32_LIST_PACKED", 43, 43, 3, x41Var4);
        jj0 jj0Var45 = new jj0("ENUM_LIST_PACKED", 44, 44, 3, x41Var9);
        jj0 jj0Var46 = new jj0("SFIXED32_LIST_PACKED", 45, 45, 3, x41Var4);
        jj0 jj0Var47 = new jj0("SFIXED64_LIST_PACKED", 46, 46, 3, x41Var3);
        jj0 jj0Var48 = new jj0("SINT32_LIST_PACKED", 47, 47, 3, x41Var4);
        jj0 jj0Var49 = new jj0("SINT64_LIST_PACKED", 48, 48, 3, x41Var3);
        f7853 = jj0Var49;
        f7850 = new jj0[]{jj0Var, jj0Var2, jj0Var3, jj0Var4, jj0Var5, jj0Var6, jj0Var7, jj0Var8, jj0Var9, jj0Var10, jj0Var11, jj0Var12, jj0Var13, jj0Var14, jj0Var15, jj0Var16, jj0Var17, jj0Var18, jj0Var19, jj0Var20, jj0Var21, jj0Var22, jj0Var23, jj0Var24, jj0Var25, jj0Var26, jj0Var27, jj0Var28, jj0Var29, jj0Var30, jj0Var31, jj0Var32, jj0Var33, jj0Var34, jj0Var35, jj0Var36, jj0Var37, jj0Var38, jj0Var39, jj0Var40, jj0Var41, jj0Var42, jj0Var43, jj0Var44, jj0Var45, jj0Var46, jj0Var47, jj0Var48, jj0Var49, new jj0("GROUP_LIST", 49, 49, 2, x41Var7), new jj0("MAP", 50, 50, 4, x41.f16077)};
        f7849 = new Type[0];
        jj0[] values = values();
        f7852 = new jj0[values.length];
        for (jj0 jj0Var50 : values) {
            f7852[jj0Var50.f7854] = jj0Var50;
        }
    }

    public jj0(String str, int i2, int i3, int i4, x41 x41Var) {
        this.f7854 = i3;
        int m9748 = vs1.m9748(i4);
        if (m9748 == 1 || m9748 == 3) {
            x41Var.getClass();
        }
        if (i4 == 1) {
            x41Var.ordinal();
        }
    }

    public static jj0 valueOf(String str) {
        return (jj0) Enum.valueOf(jj0.class, str);
    }

    public static jj0[] values() {
        return (jj0[]) f7850.clone();
    }
}
