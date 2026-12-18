package com.google.android.material.color.utilities;

import java.util.HashMap;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class TonalPalette {
    Map<Integer, Integer> cache = new HashMap();
    double chroma;
    double hue;
    Hct keyColor;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class KeyColor {
        private static final double MAX_CHROMA_VALUE = 200.0d;
        private final Map<Integer, Double> chromaCache = new HashMap();
        private final double hue;
        private final double requestedChroma;

        public KeyColor(double d, double d2) {
            this.hue = d;
            this.requestedChroma = d2;
        }

        private double maxChroma(int i2) {
            if (this.chromaCache.get(Integer.valueOf(i2)) == null) {
                this.chromaCache.put(Integer.valueOf(i2), Double.valueOf(Hct.from(this.hue, MAX_CHROMA_VALUE, i2).getChroma()));
            }
            return this.chromaCache.get(Integer.valueOf(i2)).doubleValue();
        }

        public Hct create() {
            int i2 = 0;
            int i3 = 100;
            while (i2 < i3) {
                int i4 = (i2 + i3) / 2;
                double maxChroma = maxChroma(i4);
                int i5 = i4 + 1;
                double maxChroma2 = maxChroma(i5);
                if (maxChroma(i4) >= this.requestedChroma - 0.01d) {
                    if (Math.abs(i2 - 50) < Math.abs(i3 - 50)) {
                        i3 = i4;
                    } else {
                        if (i2 == i4) {
                            break;
                        }
                        i2 = i4;
                    }
                } else if (maxChroma < maxChroma2) {
                    i2 = i5;
                } else {
                    i3 = i4;
                }
            }
            return Hct.from(this.hue, this.requestedChroma, i2);
        }
    }

    private TonalPalette(double d, double d2, Hct hct) {
        this.hue = d;
        this.chroma = d2;
        this.keyColor = hct;
    }

    public static TonalPalette fromHct(Hct hct) {
        return new TonalPalette(hct.getHue(), hct.getChroma(), hct);
    }

    public static TonalPalette fromHueAndChroma(double d, double d2) {
        return new TonalPalette(d, d2, new KeyColor(d, d2).create());
    }

    public static TonalPalette fromInt(int i2) {
        return fromHct(Hct.fromInt(i2));
    }

    public double getChroma() {
        return this.chroma;
    }

    public Hct getHct(double d) {
        return Hct.from(this.hue, this.chroma, d);
    }

    public double getHue() {
        return this.hue;
    }

    public Hct getKeyColor() {
        return this.keyColor;
    }

    public int tone(int i2) {
        Integer num = this.cache.get(Integer.valueOf(i2));
        if (num == null) {
            num = Integer.valueOf(Hct.from(this.hue, this.chroma, i2).toInt());
            this.cache.put(Integer.valueOf(i2), num);
        }
        return num.intValue();
    }
}
