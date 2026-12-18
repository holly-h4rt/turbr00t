package com.google.android.material.carousel;

import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.carousel.CarouselStrategy;
import com.google.android.material.carousel.KeylineState;
import i.qk0;
import i.vs1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class KeylineStateList {
    private static final int NO_INDEX = -1;
    private final KeylineState defaultState;
    private final float endShiftRange;
    private final List<KeylineState> endStateSteps;
    private final float[] endStateStepsInterpolationPoints;
    private final float startShiftRange;
    private final List<KeylineState> startStateSteps;
    private final float[] startStateStepsInterpolationPoints;

    /* compiled from: RBMods */
    /* renamed from: com.google.android.material.carousel.KeylineStateList$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$google$android$material$carousel$CarouselStrategy$StrategyType;

        static {
            int[] iArr = new int[CarouselStrategy.StrategyType.values().length];
            $SwitchMap$com$google$android$material$carousel$CarouselStrategy$StrategyType = iArr;
            try {
                iArr[CarouselStrategy.StrategyType.CONTAINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private KeylineStateList(KeylineState keylineState, List<KeylineState> list, List<KeylineState> list2) {
        this.defaultState = keylineState;
        this.startStateSteps = Collections.unmodifiableList(list);
        this.endStateSteps = Collections.unmodifiableList(list2);
        float f = list.get(list.size() - 1).getFirstKeyline().loc - keylineState.getFirstKeyline().loc;
        this.startShiftRange = f;
        float f2 = keylineState.getLastKeyline().loc - list2.get(list2.size() - 1).getLastKeyline().loc;
        this.endShiftRange = f2;
        this.startStateStepsInterpolationPoints = getStateStepInterpolationPoints(f, list, true);
        this.endStateStepsInterpolationPoints = getStateStepInterpolationPoints(f2, list2, false);
    }

    private KeylineState closestStateStepFromInterpolation(List<KeylineState> list, float f, float[] fArr) {
        float[] stateStepsRange = getStateStepsRange(list, f, fArr);
        return list.get((int) (stateStepsRange[0] >= 0.5f ? stateStepsRange[2] : stateStepsRange[1]));
    }

    private static int findFirstIndexAfterLastFocalKeylineWithMask(KeylineState keylineState, float f) {
        for (int lastFocalKeylineIndex = keylineState.getLastFocalKeylineIndex(); lastFocalKeylineIndex < keylineState.getKeylines().size(); lastFocalKeylineIndex++) {
            if (f == keylineState.getKeylines().get(lastFocalKeylineIndex).mask) {
                return lastFocalKeylineIndex;
            }
        }
        return keylineState.getKeylines().size() - 1;
    }

    private static int findFirstNonAnchorKeylineIndex(KeylineState keylineState) {
        for (int i2 = 0; i2 < keylineState.getKeylines().size(); i2++) {
            if (!keylineState.getKeylines().get(i2).isAnchor) {
                return i2;
            }
        }
        return -1;
    }

    private static int findLastIndexBeforeFirstFocalKeylineWithMask(KeylineState keylineState, float f) {
        for (int firstFocalKeylineIndex = keylineState.getFirstFocalKeylineIndex() - 1; firstFocalKeylineIndex >= 0; firstFocalKeylineIndex--) {
            if (f == keylineState.getKeylines().get(firstFocalKeylineIndex).mask) {
                return firstFocalKeylineIndex;
            }
        }
        return 0;
    }

    private static int findLastNonAnchorKeylineIndex(KeylineState keylineState) {
        for (int size = keylineState.getKeylines().size() - 1; size >= 0; size--) {
            if (!keylineState.getKeylines().get(size).isAnchor) {
                return size;
            }
        }
        return -1;
    }

    public static KeylineStateList from(Carousel carousel, KeylineState keylineState, float f, float f2, float f3, CarouselStrategy.StrategyType strategyType) {
        return new KeylineStateList(keylineState, getStateStepsStart(carousel, keylineState, f, f2, strategyType), getStateStepsEnd(carousel, keylineState, f, f3, strategyType));
    }

    private static float[] getStateStepInterpolationPoints(float f, List<KeylineState> list, boolean z) {
        int size = list.size();
        float[] fArr = new float[size];
        int i2 = 1;
        while (i2 < size) {
            int i3 = i2 - 1;
            KeylineState keylineState = list.get(i3);
            KeylineState keylineState2 = list.get(i2);
            fArr[i2] = i2 == size + (-1) ? 1.0f : fArr[i3] + ((z ? keylineState2.getFirstKeyline().loc - keylineState.getFirstKeyline().loc : keylineState.getLastKeyline().loc - keylineState2.getLastKeyline().loc) / f);
            i2++;
        }
        return fArr;
    }

    private static List<KeylineState> getStateStepsEnd(Carousel carousel, KeylineState keylineState, float f, float f2, CarouselStrategy.StrategyType strategyType) {
        KeylineState shiftKeylineStateForPadding;
        ArrayList arrayList = new ArrayList();
        arrayList.add(keylineState);
        int findLastNonAnchorKeylineIndex = findLastNonAnchorKeylineIndex(keylineState);
        int containerWidth = carousel.isHorizontal() ? carousel.getContainerWidth() : carousel.getContainerHeight();
        if (!isLastFocalItemVisibleAtRightOfContainer(carousel, keylineState) && findLastNonAnchorKeylineIndex != -1) {
            int lastFocalKeylineIndex = findLastNonAnchorKeylineIndex - keylineState.getLastFocalKeylineIndex();
            float f3 = keylineState.getFirstKeyline().locOffset - (keylineState.getFirstKeyline().maskedItemSize / 2.0f);
            if (lastFocalKeylineIndex > 0 || keylineState.getLastFocalKeyline().cutoff <= 0.0f) {
                float f4 = 0.0f;
                int i2 = 0;
                while (i2 < lastFocalKeylineIndex) {
                    KeylineState keylineState2 = (KeylineState) vs1.m9742(1, arrayList);
                    int i3 = findLastNonAnchorKeylineIndex - i2;
                    float f5 = f4 + keylineState.getKeylines().get(i3).cutoff;
                    int i4 = i3 + 1;
                    int i5 = containerWidth;
                    KeylineState moveKeylineAndCreateKeylineState = moveKeylineAndCreateKeylineState(keylineState2, findLastNonAnchorKeylineIndex, i4 < keylineState.getKeylines().size() ? findLastIndexBeforeFirstFocalKeylineWithMask(keylineState2, keylineState.getKeylines().get(i4).mask) + 1 : 0, f3 - f5, keylineState.getFirstFocalKeylineIndex() + i2 + 1, keylineState.getLastFocalKeylineIndex() + i2 + 1, i5);
                    containerWidth = i5;
                    if (i2 == lastFocalKeylineIndex - 1 && f2 > 0.0f) {
                        moveKeylineAndCreateKeylineState = shiftKeylineStateForPadding(moveKeylineAndCreateKeylineState, f2, containerWidth, false, f, strategyType);
                    }
                    arrayList.add(moveKeylineAndCreateKeylineState);
                    i2++;
                    f4 = f5;
                }
            } else {
                shiftKeylineStateForPadding = shiftKeylinesAndCreateKeylineState(keylineState, (f3 - keylineState.getLastFocalKeyline().cutoff) - f2, containerWidth);
                arrayList.add(shiftKeylineStateForPadding);
            }
        } else if (f2 > 0.0f) {
            shiftKeylineStateForPadding = shiftKeylineStateForPadding(keylineState, f2, containerWidth, false, f, strategyType);
            arrayList.add(shiftKeylineStateForPadding);
        }
        return arrayList;
    }

    private static float[] getStateStepsRange(List<KeylineState> list, float f, float[] fArr) {
        int size = list.size();
        float f2 = fArr[0];
        int i2 = 1;
        while (i2 < size) {
            float f3 = fArr[i2];
            if (f <= f3) {
                return new float[]{AnimationUtils.lerp(0.0f, 1.0f, f2, f3, f), i2 - 1, i2};
            }
            i2++;
            f2 = f3;
        }
        return new float[]{0.0f, 0.0f, 0.0f};
    }

    private static List<KeylineState> getStateStepsStart(Carousel carousel, KeylineState keylineState, float f, float f2, CarouselStrategy.StrategyType strategyType) {
        KeylineState shiftKeylineStateForPadding;
        ArrayList arrayList = new ArrayList();
        arrayList.add(keylineState);
        int findFirstNonAnchorKeylineIndex = findFirstNonAnchorKeylineIndex(keylineState);
        int containerWidth = carousel.isHorizontal() ? carousel.getContainerWidth() : carousel.getContainerHeight();
        if (!isFirstFocalItemAtLeftOfContainer(keylineState) && findFirstNonAnchorKeylineIndex != -1) {
            int firstFocalKeylineIndex = keylineState.getFirstFocalKeylineIndex() - findFirstNonAnchorKeylineIndex;
            float f3 = keylineState.getFirstKeyline().locOffset - (keylineState.getFirstKeyline().maskedItemSize / 2.0f);
            if (firstFocalKeylineIndex > 0 || keylineState.getFirstFocalKeyline().cutoff <= 0.0f) {
                int i2 = 0;
                float f4 = 0.0f;
                while (i2 < firstFocalKeylineIndex) {
                    KeylineState keylineState2 = (KeylineState) vs1.m9742(1, arrayList);
                    int i3 = findFirstNonAnchorKeylineIndex + i2;
                    int size = keylineState.getKeylines().size() - 1;
                    float f5 = f4 + keylineState.getKeylines().get(i3).cutoff;
                    int i4 = i3 - 1;
                    if (i4 >= 0) {
                        size = findFirstIndexAfterLastFocalKeylineWithMask(keylineState2, keylineState.getKeylines().get(i4).mask) - 1;
                    }
                    int i5 = size;
                    int i6 = containerWidth;
                    KeylineState moveKeylineAndCreateKeylineState = moveKeylineAndCreateKeylineState(keylineState2, findFirstNonAnchorKeylineIndex, i5, f3 + f5, (keylineState.getFirstFocalKeylineIndex() - i2) - 1, (keylineState.getLastFocalKeylineIndex() - i2) - 1, i6);
                    if (i2 == firstFocalKeylineIndex - 1 && f2 > 0.0f) {
                        moveKeylineAndCreateKeylineState = shiftKeylineStateForPadding(moveKeylineAndCreateKeylineState, f2, i6, true, f, strategyType);
                        i6 = i6;
                    }
                    arrayList.add(moveKeylineAndCreateKeylineState);
                    i2++;
                    containerWidth = i6;
                    f4 = f5;
                }
            } else {
                shiftKeylineStateForPadding = shiftKeylinesAndCreateKeylineState(keylineState, f3 + keylineState.getFirstFocalKeyline().cutoff + f2, containerWidth);
                arrayList.add(shiftKeylineStateForPadding);
            }
        } else if (f2 > 0.0f) {
            shiftKeylineStateForPadding = shiftKeylineStateForPadding(keylineState, f2, containerWidth, true, f, strategyType);
            arrayList.add(shiftKeylineStateForPadding);
        }
        return arrayList;
    }

    private static boolean isFirstFocalItemAtLeftOfContainer(KeylineState keylineState) {
        return keylineState.getFirstFocalKeyline().locOffset - (keylineState.getFirstFocalKeyline().maskedItemSize / 2.0f) >= 0.0f && keylineState.getFirstFocalKeyline() == keylineState.getFirstNonAnchorKeyline();
    }

    private static boolean isLastFocalItemVisibleAtRightOfContainer(Carousel carousel, KeylineState keylineState) {
        int containerHeight = carousel.getContainerHeight();
        if (carousel.isHorizontal()) {
            containerHeight = carousel.getContainerWidth();
        }
        return (keylineState.getLastFocalKeyline().maskedItemSize / 2.0f) + keylineState.getLastFocalKeyline().locOffset <= ((float) containerHeight) && keylineState.getLastFocalKeyline() == keylineState.getLastNonAnchorKeyline();
    }

    private static KeylineState lerp(List<KeylineState> list, float f, float[] fArr) {
        float[] stateStepsRange = getStateStepsRange(list, f, fArr);
        return KeylineState.lerp(list.get((int) stateStepsRange[1]), list.get((int) stateStepsRange[2]), stateStepsRange[0]);
    }

    private static KeylineState moveKeylineAndCreateKeylineState(KeylineState keylineState, int i2, int i3, float f, int i4, int i5, int i6) {
        ArrayList arrayList = new ArrayList(keylineState.getKeylines());
        arrayList.add(i3, (KeylineState.Keyline) arrayList.remove(i2));
        KeylineState.Builder builder = new KeylineState.Builder(keylineState.getItemSize(), i6);
        int i7 = 0;
        while (i7 < arrayList.size()) {
            KeylineState.Keyline keyline = (KeylineState.Keyline) arrayList.get(i7);
            float f2 = keyline.maskedItemSize;
            builder.addKeyline((f2 / 2.0f) + f, keyline.mask, f2, i7 >= i4 && i7 <= i5, keyline.isAnchor, keyline.cutoff);
            f += keyline.maskedItemSize;
            i7++;
        }
        return builder.build();
    }

    private static KeylineState shiftKeylineStateForPadding(KeylineState keylineState, float f, int i2, boolean z, float f2, CarouselStrategy.StrategyType strategyType) {
        return AnonymousClass1.$SwitchMap$com$google$android$material$carousel$CarouselStrategy$StrategyType[strategyType.ordinal()] != 1 ? shiftKeylineStateForPaddingUncontained(keylineState, f, i2, z) : shiftKeylineStateForPaddingContained(keylineState, f, i2, z, f2);
    }

    private static KeylineState shiftKeylineStateForPaddingContained(KeylineState keylineState, float f, int i2, boolean z, float f2) {
        float f3;
        float f4;
        ArrayList arrayList = new ArrayList(keylineState.getKeylines());
        KeylineState.Builder builder = new KeylineState.Builder(keylineState.getItemSize(), i2);
        float numberOfNonAnchorKeylines = f / keylineState.getNumberOfNonAnchorKeylines();
        float f5 = z ? f : 0.0f;
        int i3 = 0;
        while (i3 < arrayList.size()) {
            KeylineState.Keyline keyline = (KeylineState.Keyline) arrayList.get(i3);
            if (keyline.isAnchor) {
                builder.addKeyline(keyline.locOffset, keyline.mask, keyline.maskedItemSize, false, true, keyline.cutoff);
            } else {
                boolean z2 = i3 >= keylineState.getFirstFocalKeylineIndex() && i3 <= keylineState.getLastFocalKeylineIndex();
                float f6 = keyline.maskedItemSize - numberOfNonAnchorKeylines;
                float childMaskPercentage = CarouselStrategy.getChildMaskPercentage(f6, keylineState.getItemSize(), f2);
                float f7 = (f6 / 2.0f) + f5;
                float abs = Math.abs(f7 - keyline.locOffset);
                float f8 = keyline.cutoff;
                if (z) {
                    f4 = abs;
                    f3 = 0.0f;
                } else {
                    f3 = abs;
                    f4 = 0.0f;
                }
                builder.addKeyline(f7, childMaskPercentage, f6, z2, false, f8, f4, f3);
                f5 += f6;
            }
            i3++;
        }
        return builder.build();
    }

    private static KeylineState shiftKeylineStateForPaddingUncontained(KeylineState keylineState, float f, int i2, boolean z) {
        float f2;
        float f3;
        ArrayList arrayList = new ArrayList(keylineState.getKeylines());
        KeylineState.Builder builder = new KeylineState.Builder(keylineState.getItemSize(), i2);
        boolean z2 = true;
        int size = z ? 0 : arrayList.size() - 1;
        int i3 = 0;
        while (i3 < arrayList.size()) {
            KeylineState.Keyline keyline = (KeylineState.Keyline) arrayList.get(i3);
            if (keyline.isAnchor && i3 == size) {
                builder.addKeyline(keyline.locOffset, keyline.mask, keyline.maskedItemSize, false, true, keyline.cutoff);
            } else {
                float f4 = keyline.locOffset;
                float f5 = z ? f4 + f : f4 - f;
                if (z) {
                    f3 = f;
                    f2 = 0.0f;
                } else {
                    f2 = f;
                    f3 = 0.0f;
                }
                boolean z3 = (i3 < keylineState.getFirstFocalKeylineIndex() || i3 > keylineState.getLastFocalKeylineIndex()) ? false : z2;
                float f6 = f5;
                float f7 = keyline.mask;
                float f8 = keyline.maskedItemSize;
                builder.addKeyline(f6, f7, f8, z3, keyline.isAnchor, Math.abs(z ? Math.max(0.0f, ((f8 / 2.0f) + f6) - i2) : Math.min(0.0f, f6 - (f8 / 2.0f))), f3, f2);
            }
            i3++;
            z2 = true;
        }
        return builder.build();
    }

    private static KeylineState shiftKeylinesAndCreateKeylineState(KeylineState keylineState, float f, int i2) {
        return moveKeylineAndCreateKeylineState(keylineState, 0, 0, f, keylineState.getFirstFocalKeylineIndex(), keylineState.getLastFocalKeylineIndex(), i2);
    }

    public KeylineState getDefaultState() {
        return this.defaultState;
    }

    public KeylineState getEndState() {
        return this.endStateSteps.get(r1.size() - 1);
    }

    public Map<Integer, KeylineState> getKeylineStateForPositionMap(int i2, int i3, int i4, boolean z) {
        float itemSize = this.defaultState.getItemSize();
        HashMap hashMap = new HashMap();
        int i5 = 0;
        int i6 = 0;
        while (true) {
            if (i5 >= i2) {
                break;
            }
            int i7 = z ? (i2 - i5) - 1 : i5;
            if (i7 * itemSize * (z ? -1 : 1) > i4 - this.endShiftRange || i5 >= i2 - this.endStateSteps.size()) {
                Integer valueOf = Integer.valueOf(i7);
                List<KeylineState> list = this.endStateSteps;
                hashMap.put(valueOf, list.get(qk0.m8563(i6, 0, list.size() - 1)));
                i6++;
            }
            i5++;
        }
        int i8 = 0;
        for (int i9 = i2 - 1; i9 >= 0; i9--) {
            int i10 = z ? (i2 - i9) - 1 : i9;
            if (i10 * itemSize * (z ? -1 : 1) < i3 + this.startShiftRange || i9 < this.startStateSteps.size()) {
                Integer valueOf2 = Integer.valueOf(i10);
                List<KeylineState> list2 = this.startStateSteps;
                hashMap.put(valueOf2, list2.get(qk0.m8563(i8, 0, list2.size() - 1)));
                i8++;
            }
        }
        return hashMap;
    }

    public KeylineState getShiftedState(float f, float f2, float f3) {
        return getShiftedState(f, f2, f3, false);
    }

    public KeylineState getShiftedState(float f, float f2, float f3, boolean z) {
        float lerp;
        List<KeylineState> list;
        float[] fArr;
        float f4 = this.startShiftRange + f2;
        float f5 = f3 - this.endShiftRange;
        float f6 = getStartState().getFirstFocalKeyline().leftOrTopPaddingShift;
        float f7 = getEndState().getFirstFocalKeyline().rightOrBottomPaddingShift;
        if (this.startShiftRange == f6) {
            f4 += f6;
        }
        if (this.endShiftRange == f7) {
            f5 -= f7;
        }
        if (f < f4) {
            lerp = AnimationUtils.lerp(1.0f, 0.0f, f2, f4, f);
            list = this.startStateSteps;
            fArr = this.startStateStepsInterpolationPoints;
        } else {
            if (f <= f5) {
                return this.defaultState;
            }
            lerp = AnimationUtils.lerp(0.0f, 1.0f, f5, f3, f);
            list = this.endStateSteps;
            fArr = this.endStateStepsInterpolationPoints;
        }
        return z ? closestStateStepFromInterpolation(list, lerp, fArr) : lerp(list, lerp, fArr);
    }

    public KeylineState getStartState() {
        return this.startStateSteps.get(r1.size() - 1);
    }
}
