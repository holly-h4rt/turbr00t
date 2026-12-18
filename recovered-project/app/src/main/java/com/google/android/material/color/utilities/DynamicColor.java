package com.google.android.material.color.utilities;

import com.google.android.flexbox.FlexItem;
import i.vd0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.function.Function;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class DynamicColor {
    public final Function<DynamicScheme, DynamicColor> background;
    public final ContrastCurve contrastCurve;
    private final HashMap<DynamicScheme, Hct> hctCache;
    public final boolean isBackground;
    public final String name;
    public final Function<DynamicScheme, Double> opacity;
    public final Function<DynamicScheme, TonalPalette> palette;
    public final Function<DynamicScheme, DynamicColor> secondBackground;
    public final Function<DynamicScheme, Double> tone;
    public final Function<DynamicScheme, ToneDeltaPair> toneDeltaPair;

    public DynamicColor(String str, Function<DynamicScheme, TonalPalette> function, Function<DynamicScheme, Double> function2, boolean z, Function<DynamicScheme, DynamicColor> function3, Function<DynamicScheme, DynamicColor> function4, ContrastCurve contrastCurve, Function<DynamicScheme, ToneDeltaPair> function5) {
        this.hctCache = new HashMap<>();
        this.name = str;
        this.palette = function;
        this.tone = function2;
        this.isBackground = z;
        this.background = function3;
        this.secondBackground = function4;
        this.contrastCurve = contrastCurve;
        this.toneDeltaPair = function5;
        this.opacity = null;
    }

    public DynamicColor(String str, Function<DynamicScheme, TonalPalette> function, Function<DynamicScheme, Double> function2, boolean z, Function<DynamicScheme, DynamicColor> function3, Function<DynamicScheme, DynamicColor> function4, ContrastCurve contrastCurve, Function<DynamicScheme, ToneDeltaPair> function5, Function<DynamicScheme, Double> function6) {
        this.hctCache = new HashMap<>();
        this.name = str;
        this.palette = function;
        this.tone = function2;
        this.isBackground = z;
        this.background = function3;
        this.secondBackground = function4;
        this.contrastCurve = contrastCurve;
        this.toneDeltaPair = function5;
        this.opacity = function6;
    }

    public static double enableLightForeground(double d) {
        if (!tonePrefersLightForeground(d) || toneAllowsLightForeground(d)) {
            return d;
        }
        return 49.0d;
    }

    public static double foregroundTone(double d, double d2) {
        double lighterUnsafe = Contrast.lighterUnsafe(d, d2);
        double darkerUnsafe = Contrast.darkerUnsafe(d, d2);
        double ratioOfTones = Contrast.ratioOfTones(lighterUnsafe, d);
        double ratioOfTones2 = Contrast.ratioOfTones(darkerUnsafe, d);
        if (tonePrefersLightForeground(d)) {
            boolean z = Math.abs(ratioOfTones - ratioOfTones2) < 0.1d && ratioOfTones < d2 && ratioOfTones2 < d2;
            if (ratioOfTones >= d2 || ratioOfTones >= ratioOfTones2 || z) {
                return lighterUnsafe;
            }
        } else if (ratioOfTones2 < d2 && ratioOfTones2 < ratioOfTones) {
            return lighterUnsafe;
        }
        return darkerUnsafe;
    }

    public static DynamicColor fromArgb(String str, int i2) {
        return fromPalette(str, new vd0(TonalPalette.fromInt(i2), 0), new vd0(Hct.fromInt(i2), 1));
    }

    public static DynamicColor fromPalette(String str, Function<DynamicScheme, TonalPalette> function, Function<DynamicScheme, Double> function2) {
        return new DynamicColor(str, function, function2, false, null, null, null, null);
    }

    public static DynamicColor fromPalette(String str, Function<DynamicScheme, TonalPalette> function, Function<DynamicScheme, Double> function2, boolean z) {
        return new DynamicColor(str, function, function2, z, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TonalPalette lambda$fromArgb$0(TonalPalette tonalPalette, DynamicScheme dynamicScheme) {
        return tonalPalette;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Double lambda$fromArgb$1(Hct hct, DynamicScheme dynamicScheme) {
        return Double.valueOf(hct.getTone());
    }

    public static boolean toneAllowsLightForeground(double d) {
        return Math.round(d) <= 49;
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [int, boolean] */
    public static boolean tonePrefersLightForeground(double d) {
        return (Math.round(d) > 60L ? 1 : (Math.round(d) == 60L ? 0 : -1)) >>> 31;
    }

    public int getArgb(DynamicScheme dynamicScheme) {
        int i2 = getHct(dynamicScheme).toInt();
        Function<DynamicScheme, Double> function = this.opacity;
        if (function == null) {
            return i2;
        }
        return (i2 & FlexItem.MAX_SIZE) | (MathUtils.clampInt(0, 255, (int) Math.round(function.apply(dynamicScheme).doubleValue() * 255.0d)) << 24);
    }

    public Hct getHct(DynamicScheme dynamicScheme) {
        Hct hct = this.hctCache.get(dynamicScheme);
        if (hct == null) {
            hct = this.palette.apply(dynamicScheme).getHct(getTone(dynamicScheme));
            if (this.hctCache.size() > 4) {
                this.hctCache.clear();
            }
            this.hctCache.put(dynamicScheme, hct);
        }
        return hct;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e0, code lost:
    
        if (r12 > 0.0d) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00fc, code lost:
    
        r1 = java.lang.Math.min(r14, (r16 * r12) + 49.0d);
        r4 = 49.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f1, code lost:
    
        r1 = java.lang.Math.max(r14, (r16 * r12) + 60.0d);
        r4 = 60.0d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ef, code lost:
    
        if (r12 > 0.0d) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public double getTone(DynamicScheme dynamicScheme) {
        double d;
        double d2;
        double d3 = dynamicScheme.contrastLevel;
        Function<DynamicScheme, ToneDeltaPair> function = this.toneDeltaPair;
        if (function == null) {
            double doubleValue = this.tone.apply(dynamicScheme).doubleValue();
            Function<DynamicScheme, DynamicColor> function2 = this.background;
            if (function2 != null) {
                double tone = function2.apply(dynamicScheme).getTone(dynamicScheme);
                double d4 = this.contrastCurve.get(dynamicScheme.contrastLevel);
                if (Contrast.ratioOfTones(tone, doubleValue) < d4) {
                    doubleValue = foregroundTone(tone, d4);
                }
                if (d3 < 0.0d) {
                    doubleValue = foregroundTone(tone, d4);
                }
                if (this.isBackground && 50.0d <= doubleValue && doubleValue < 60.0d) {
                    doubleValue = Contrast.ratioOfTones(49.0d, tone) >= d4 ? 49.0d : 60.0d;
                }
                if (this.secondBackground != null) {
                    double tone2 = this.background.apply(dynamicScheme).getTone(dynamicScheme);
                    double tone3 = this.secondBackground.apply(dynamicScheme).getTone(dynamicScheme);
                    double max = Math.max(tone2, tone3);
                    double min = Math.min(tone2, tone3);
                    if (Contrast.ratioOfTones(max, doubleValue) < d4 || Contrast.ratioOfTones(min, doubleValue) < d4) {
                        double lighter = Contrast.lighter(max, d4);
                        double darker = Contrast.darker(min, d4);
                        ArrayList arrayList = new ArrayList();
                        if (lighter != -1.0d) {
                            arrayList.add(Double.valueOf(lighter));
                        }
                        if (darker != -1.0d) {
                            arrayList.add(Double.valueOf(darker));
                        }
                        if (tonePrefersLightForeground(tone2) || tonePrefersLightForeground(tone3)) {
                            if (lighter == -1.0d) {
                                return 100.0d;
                            }
                            return lighter;
                        }
                        if (arrayList.size() == 1) {
                            return ((Double) arrayList.get(0)).doubleValue();
                        }
                        if (darker == -1.0d) {
                            return 0.0d;
                        }
                        return darker;
                    }
                }
            }
            return doubleValue;
        }
        ToneDeltaPair apply = function.apply(dynamicScheme);
        DynamicColor roleA = apply.getRoleA();
        DynamicColor roleB = apply.getRoleB();
        double delta = apply.getDelta();
        TonePolarity polarity = apply.getPolarity();
        boolean stayTogether = apply.getStayTogether();
        double tone4 = this.background.apply(dynamicScheme).getTone(dynamicScheme);
        if (polarity != TonePolarity.NEARER && ((polarity != TonePolarity.LIGHTER || dynamicScheme.isDark) && (polarity != TonePolarity.DARKER || !dynamicScheme.isDark))) {
            roleB = roleA;
            roleA = roleB;
        }
        boolean equals = this.name.equals(roleA.name);
        double d5 = dynamicScheme.isDark ? 1.0d : -1.0d;
        double d6 = roleA.contrastCurve.get(dynamicScheme.contrastLevel);
        double d7 = roleB.contrastCurve.get(dynamicScheme.contrastLevel);
        double doubleValue2 = roleA.tone.apply(dynamicScheme).doubleValue();
        if (Contrast.ratioOfTones(tone4, doubleValue2) < d6) {
            doubleValue2 = foregroundTone(tone4, d6);
        }
        double doubleValue3 = roleB.tone.apply(dynamicScheme).doubleValue();
        if (Contrast.ratioOfTones(tone4, doubleValue3) < d7) {
            doubleValue3 = foregroundTone(tone4, d7);
        }
        if (d3 < 0.0d) {
            doubleValue2 = foregroundTone(tone4, d6);
            doubleValue3 = foregroundTone(tone4, d7);
        }
        if ((doubleValue3 - doubleValue2) * d5 < delta) {
            double d8 = delta * d5;
            doubleValue3 = MathUtils.clampDouble(0.0d, 100.0d, doubleValue2 + d8);
            if ((doubleValue3 - doubleValue2) * d5 < delta) {
                doubleValue2 = MathUtils.clampDouble(0.0d, 100.0d, doubleValue3 - d8);
            }
        }
        if (50.0d > doubleValue2 || doubleValue2 >= 60.0d) {
            if (50.0d > doubleValue3 || doubleValue3 >= 60.0d) {
                d = doubleValue2;
                d2 = doubleValue3;
            } else if (!stayTogether) {
                d = doubleValue2;
                d2 = d5 > 0.0d ? 60.0d : 49.0d;
            }
        }
        return !equals ? d2 : d;
    }
}
