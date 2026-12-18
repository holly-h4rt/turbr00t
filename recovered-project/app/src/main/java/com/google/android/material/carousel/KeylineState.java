package com.google.android.material.carousel;

import com.google.android.material.animation.AnimationUtils;
import i.jk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public final class KeylineState {
    private final int carouselSize;
    private final int firstFocalKeylineIndex;
    private final float itemSize;
    private final List<Keyline> keylines;
    private final int lastFocalKeylineIndex;
    private int totalVisibleFocalItems;

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class Builder {
        private static final int NO_INDEX = -1;
        private static final float UNKNOWN_LOC = Float.MIN_VALUE;
        private final int carouselSize;
        private final float itemSize;
        private Keyline tmpFirstFocalKeyline;
        private Keyline tmpLastFocalKeyline;
        private final List<Keyline> tmpKeylines = new ArrayList();
        private int firstFocalKeylineIndex = -1;
        private int lastFocalKeylineIndex = -1;
        private float lastKeylineMaskedSize = 0.0f;
        private int latestAnchorKeylineIndex = -1;

        public Builder(float f, int i2) {
            this.itemSize = f;
            this.carouselSize = i2;
        }

        private static float calculateKeylineLocationForItemPosition(float f, float f2, int i2, int i3) {
            return (i3 * f2) + (f - (i2 * f2));
        }

        public Builder addAnchorKeyline(float f, float f2, float f3) {
            return addKeyline(f, f2, f3, false, true);
        }

        public Builder addKeyline(float f, float f2, float f3) {
            return addKeyline(f, f2, f3, false);
        }

        public Builder addKeyline(float f, float f2, float f3, boolean z) {
            return addKeyline(f, f2, f3, z, false);
        }

        public Builder addKeyline(float f, float f2, float f3, boolean z, boolean z2) {
            float f4;
            float f5 = f3 / 2.0f;
            float f6 = f - f5;
            float f7 = f5 + f;
            float f8 = this.carouselSize;
            if (f7 > f8) {
                f4 = Math.abs(f7 - Math.max(f7 - f3, f8));
            } else {
                f4 = 0.0f;
                if (f6 < 0.0f) {
                    f4 = Math.abs(f6 - Math.min(f6 + f3, 0.0f));
                }
            }
            return addKeyline(f, f2, f3, z, z2, f4);
        }

        public Builder addKeyline(float f, float f2, float f3, boolean z, boolean z2, float f4) {
            return addKeyline(f, f2, f3, z, z2, f4, 0.0f, 0.0f);
        }

        public Builder addKeyline(float f, float f2, float f3, boolean z, boolean z2, float f4, float f5, float f6) {
            String str;
            if (f3 <= 0.0f) {
                return this;
            }
            if (z2) {
                if (z) {
                    str = "Anchor keylines cannot be focal.";
                } else {
                    int i2 = this.latestAnchorKeylineIndex;
                    if (i2 == -1 || i2 == 0) {
                        this.latestAnchorKeylineIndex = this.tmpKeylines.size();
                    } else {
                        str = "Anchor keylines must be either the first or last keyline.";
                    }
                }
                jk.m6316(str);
                return null;
            }
            Keyline keyline = new Keyline(UNKNOWN_LOC, f, f2, f3, z2, f4, f5, f6);
            Keyline keyline2 = this.tmpFirstFocalKeyline;
            if (!z) {
                if (keyline2 != null || keyline.maskedItemSize >= this.lastKeylineMaskedSize) {
                    if (this.tmpLastFocalKeyline != null && keyline.maskedItemSize > this.lastKeylineMaskedSize) {
                        str = "Keylines after the last focal keyline must be ordered by decreasing masked item size.";
                    }
                    this.lastKeylineMaskedSize = keyline.maskedItemSize;
                    this.tmpKeylines.add(keyline);
                    return this;
                }
                str = "Keylines before the first focal keyline must be ordered by incrementing masked item size.";
                jk.m6316(str);
                return null;
            }
            if (keyline2 == null) {
                this.tmpFirstFocalKeyline = keyline;
                this.firstFocalKeylineIndex = this.tmpKeylines.size();
            }
            if (this.lastFocalKeylineIndex != -1 && this.tmpKeylines.size() - this.lastFocalKeylineIndex > 1) {
                str = "Keylines marked as focal must be placed next to each other. There cannot be non-focal keylines between focal keylines.";
            } else {
                if (f3 == this.tmpFirstFocalKeyline.maskedItemSize) {
                    this.tmpLastFocalKeyline = keyline;
                    this.lastFocalKeylineIndex = this.tmpKeylines.size();
                    this.lastKeylineMaskedSize = keyline.maskedItemSize;
                    this.tmpKeylines.add(keyline);
                    return this;
                }
                str = "Keylines that are marked as focal must all have the same masked item size.";
            }
            jk.m6316(str);
            return null;
        }

        public Builder addKeylineRange(float f, float f2, float f3, int i2) {
            return addKeylineRange(f, f2, f3, i2, false);
        }

        public Builder addKeylineRange(float f, float f2, float f3, int i2, boolean z) {
            if (i2 > 0 && f3 > 0.0f) {
                for (int i3 = 0; i3 < i2; i3++) {
                    addKeyline((i3 * f3) + f, f2, f3, z);
                }
            }
            return this;
        }

        public KeylineState build() {
            if (this.tmpFirstFocalKeyline == null) {
                jk.m6318("There must be a keyline marked as focal.");
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < this.tmpKeylines.size(); i2++) {
                Keyline keyline = this.tmpKeylines.get(i2);
                arrayList.add(new Keyline(calculateKeylineLocationForItemPosition(this.tmpFirstFocalKeyline.locOffset, this.itemSize, this.firstFocalKeylineIndex, i2), keyline.locOffset, keyline.mask, keyline.maskedItemSize, keyline.isAnchor, keyline.cutoff, keyline.leftOrTopPaddingShift, keyline.rightOrBottomPaddingShift));
            }
            return new KeylineState(this.itemSize, arrayList, this.firstFocalKeylineIndex, this.lastFocalKeylineIndex, this.carouselSize);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static final class Keyline {
        final float cutoff;
        final boolean isAnchor;
        final float leftOrTopPaddingShift;
        final float loc;
        final float locOffset;
        final float mask;
        final float maskedItemSize;
        final float rightOrBottomPaddingShift;

        public Keyline(float f, float f2, float f3, float f4) {
            this(f, f2, f3, f4, false, 0.0f, 0.0f, 0.0f);
        }

        public Keyline(float f, float f2, float f3, float f4, boolean z, float f5, float f6, float f7) {
            this.loc = f;
            this.locOffset = f2;
            this.mask = f3;
            this.maskedItemSize = f4;
            this.isAnchor = z;
            this.cutoff = f5;
            this.leftOrTopPaddingShift = f6;
            this.rightOrBottomPaddingShift = f7;
        }

        public static Keyline lerp(Keyline keyline, Keyline keyline2, float f) {
            return new Keyline(AnimationUtils.lerp(keyline.loc, keyline2.loc, f), AnimationUtils.lerp(keyline.locOffset, keyline2.locOffset, f), AnimationUtils.lerp(keyline.mask, keyline2.mask, f), AnimationUtils.lerp(keyline.maskedItemSize, keyline2.maskedItemSize, f));
        }
    }

    private KeylineState(float f, List<Keyline> list, int i2, int i3, int i4) {
        this.itemSize = f;
        this.keylines = Collections.unmodifiableList(list);
        this.firstFocalKeylineIndex = i2;
        this.lastFocalKeylineIndex = i3;
        while (i2 <= i3) {
            if (list.get(i2).cutoff == 0.0f) {
                this.totalVisibleFocalItems++;
            }
            i2++;
        }
        this.carouselSize = i4;
    }

    public static KeylineState lerp(KeylineState keylineState, KeylineState keylineState2, float f) {
        String str;
        if (keylineState.getItemSize() == keylineState2.getItemSize()) {
            List<Keyline> keylines = keylineState.getKeylines();
            List<Keyline> keylines2 = keylineState2.getKeylines();
            if (keylines.size() == keylines2.size()) {
                ArrayList arrayList = new ArrayList();
                for (int i2 = 0; i2 < keylineState.getKeylines().size(); i2++) {
                    arrayList.add(Keyline.lerp(keylines.get(i2), keylines2.get(i2), f));
                }
                return new KeylineState(keylineState.getItemSize(), arrayList, AnimationUtils.lerp(keylineState.getFirstFocalKeylineIndex(), keylineState2.getFirstFocalKeylineIndex(), f), AnimationUtils.lerp(keylineState.getLastFocalKeylineIndex(), keylineState2.getLastFocalKeylineIndex(), f), keylineState.carouselSize);
            }
            str = "Keylines being linearly interpolated must have the same number of keylines.";
        } else {
            str = "Keylines being linearly interpolated must have the same item size.";
        }
        jk.m6316(str);
        return null;
    }

    public static KeylineState reverse(KeylineState keylineState, int i2) {
        Builder builder = new Builder(keylineState.getItemSize(), i2);
        float f = (i2 - keylineState.getLastKeyline().locOffset) - (keylineState.getLastKeyline().maskedItemSize / 2.0f);
        int size = keylineState.getKeylines().size() - 1;
        while (size >= 0) {
            Keyline keyline = keylineState.getKeylines().get(size);
            builder.addKeyline((keyline.maskedItemSize / 2.0f) + f, keyline.mask, keyline.maskedItemSize, size >= keylineState.getFirstFocalKeylineIndex() && size <= keylineState.getLastFocalKeylineIndex(), keyline.isAnchor);
            f += keyline.maskedItemSize;
            size--;
        }
        return builder.build();
    }

    public int getCarouselSize() {
        return this.carouselSize;
    }

    public Keyline getFirstFocalKeyline() {
        return this.keylines.get(this.firstFocalKeylineIndex);
    }

    public int getFirstFocalKeylineIndex() {
        return this.firstFocalKeylineIndex;
    }

    public Keyline getFirstKeyline() {
        return this.keylines.get(0);
    }

    public Keyline getFirstNonAnchorKeyline() {
        for (int i2 = 0; i2 < this.keylines.size(); i2++) {
            Keyline keyline = this.keylines.get(i2);
            if (!keyline.isAnchor) {
                return keyline;
            }
        }
        return null;
    }

    public List<Keyline> getFocalKeylines() {
        return this.keylines.subList(this.firstFocalKeylineIndex, this.lastFocalKeylineIndex + 1);
    }

    public float getItemSize() {
        return this.itemSize;
    }

    public List<Keyline> getKeylines() {
        return this.keylines;
    }

    public Keyline getLastFocalKeyline() {
        return this.keylines.get(this.lastFocalKeylineIndex);
    }

    public int getLastFocalKeylineIndex() {
        return this.lastFocalKeylineIndex;
    }

    public Keyline getLastKeyline() {
        return this.keylines.get(r1.size() - 1);
    }

    public Keyline getLastNonAnchorKeyline() {
        for (int size = this.keylines.size() - 1; size >= 0; size--) {
            Keyline keyline = this.keylines.get(size);
            if (!keyline.isAnchor) {
                return keyline;
            }
        }
        return null;
    }

    public int getNumberOfNonAnchorKeylines() {
        Iterator<Keyline> it = this.keylines.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            if (it.next().isAnchor) {
                i2++;
            }
        }
        return this.keylines.size() - i2;
    }

    public int getTotalVisibleFocalItems() {
        return this.totalVisibleFocalItems;
    }
}
