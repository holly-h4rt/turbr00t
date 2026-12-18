package i;

import android.text.SpannableStringBuilder;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class ch {

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public static final ch f3713;

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static final ch f3714;

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public static final String f3715;

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public static final String f3716;

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final boolean f3717;

    static {
        rd0 rd0Var = jm2.f7919;
        f3715 = "\u200e";
        f3716 = "\u200f";
        f3714 = new ch(false);
        f3713 = new ch(true);
    }

    public ch(boolean z) {
        rd0 rd0Var = jm2.f7919;
        this.f3717 = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0041, code lost:
    
        return 1;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:34:0x0020. Please report as an issue. */
    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m3963(CharSequence charSequence) {
        bh bhVar = new bh(charSequence);
        bhVar.f3262 = bhVar.f3260;
        int i2 = 0;
        while (true) {
            int i3 = i2;
            while (bhVar.f3262 > 0) {
                byte m3789 = bhVar.m3789();
                if (m3789 != 0) {
                    if (m3789 == 1 || m3789 == 2) {
                        if (i3 != 0) {
                            if (i2 == 0) {
                                break;
                            }
                        }
                    } else if (m3789 != 9) {
                        switch (m3789) {
                            case 14:
                            case 15:
                                if (i2 == i3) {
                                    break;
                                }
                                i3--;
                                break;
                            case 16:
                            case 17:
                                if (i2 == i3) {
                                    break;
                                }
                                i3--;
                                break;
                            case 18:
                                i3++;
                                break;
                            default:
                                if (i2 != 0) {
                                    break;
                                } else {
                                    break;
                                }
                                break;
                        }
                    } else {
                        continue;
                    }
                } else if (i3 != 0) {
                    if (i2 == 0) {
                        break;
                    }
                }
            }
            return 0;
            i2 = i3;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x006c, code lost:
    
        if (r1 == 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x006e, code lost:
    
        if (r2 == 0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0074, code lost:
    
        if (r0.f3262 <= 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x007a, code lost:
    
        switch(r0.m3789()) {
            case 14: goto L66;
            case 15: goto L66;
            case 16: goto L65;
            case 17: goto L65;
            case 18: goto L64;
            default: goto L70;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x007e, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0081, code lost:
    
        if (r1 != r3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0089, code lost:
    
        r3 = r3 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0085, code lost:
    
        if (r1 != r3) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x008c, code lost:
    
        return 0;
     */
    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m3964(CharSequence charSequence) {
        byte directionality;
        bh bhVar = new bh(charSequence);
        bhVar.f3262 = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            int i5 = bhVar.f3262;
            if (i5 < bhVar.f3260 && i2 == 0) {
                CharSequence charSequence2 = bhVar.f3261;
                char charAt = charSequence2.charAt(i5);
                bhVar.f3259 = charAt;
                boolean isHighSurrogate = Character.isHighSurrogate(charAt);
                int i6 = bhVar.f3262;
                if (isHighSurrogate) {
                    int codePointAt = Character.codePointAt(charSequence2, i6);
                    bhVar.f3262 = Character.charCount(codePointAt) + bhVar.f3262;
                    directionality = Character.getDirectionality(codePointAt);
                } else {
                    bhVar.f3262 = i6 + 1;
                    char c = bhVar.f3259;
                    directionality = c < 1792 ? bh.f3258[c] : Character.getDirectionality(c);
                }
                if (directionality != 0) {
                    if (directionality == 1 || directionality == 2) {
                        if (i4 == 0) {
                        }
                    } else if (directionality != 9) {
                        switch (directionality) {
                            case 14:
                            case 15:
                                i4++;
                                i3 = -1;
                                continue;
                            case 16:
                            case 17:
                                i4++;
                                i3 = 1;
                                continue;
                            case 18:
                                i4--;
                                i3 = 0;
                                continue;
                        }
                    }
                } else if (i4 == 0) {
                }
                i2 = i4;
            }
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x007f, code lost:
    
        if (m3963(r9) != (-1)) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005b  */
    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final SpannableStringBuilder m3965(CharSequence charSequence) {
        String str;
        rd0 rd0Var = jm2.f7922;
        if (charSequence == null) {
            return null;
        }
        boolean m8826 = rd0Var.m8826(charSequence.length(), charSequence);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        boolean m88262 = (m8826 ? jm2.f7920 : jm2.f7921).m8826(charSequence.length(), charSequence);
        String str2 = f3716;
        String str3 = f3715;
        boolean z = this.f3717;
        if (z) {
            if (!m88262 || m3964(charSequence) == -1) {
                str = str2;
                spannableStringBuilder.append((CharSequence) str);
                if (m8826 == z) {
                }
                boolean m88263 = (!m8826 ? jm2.f7920 : jm2.f7921).m8826(charSequence.length(), charSequence);
                if (!z) {
                }
            }
            str = "";
            spannableStringBuilder.append((CharSequence) str);
            if (m8826 == z) {
            }
            boolean m882632 = (!m8826 ? jm2.f7920 : jm2.f7921).m8826(charSequence.length(), charSequence);
            if (!z) {
            }
        } else {
            if (m88262 || m3964(charSequence) == 1) {
                str = str3;
                spannableStringBuilder.append((CharSequence) str);
                if (m8826 == z) {
                    spannableStringBuilder.append(m8826 ? (char) 8235 : (char) 8234);
                    spannableStringBuilder.append(charSequence);
                    spannableStringBuilder.append((char) 8236);
                } else {
                    spannableStringBuilder.append(charSequence);
                }
                boolean m8826322 = (!m8826 ? jm2.f7920 : jm2.f7921).m8826(charSequence.length(), charSequence);
                if (!z) {
                    if (m8826322) {
                    }
                    spannableStringBuilder.append((CharSequence) str2);
                    return spannableStringBuilder;
                }
                if (m8826322 || m3963(charSequence) == 1) {
                    str2 = str3;
                    spannableStringBuilder.append((CharSequence) str2);
                    return spannableStringBuilder;
                }
                str2 = "";
                spannableStringBuilder.append((CharSequence) str2);
                return spannableStringBuilder;
            }
            str = "";
            spannableStringBuilder.append((CharSequence) str);
            if (m8826 == z) {
            }
            boolean m88263222 = (!m8826 ? jm2.f7920 : jm2.f7921).m8826(charSequence.length(), charSequence);
            if (!z) {
            }
        }
    }
}
