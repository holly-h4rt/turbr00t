package com.google.android.material.shape;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.google.android.material.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class StateListSizeChange {
    private static final int INITIAL_CAPACITY = 10;
    private SizeChange defaultSizeChange;
    int stateCount;
    int[][] stateSpecs = new int[10];
    SizeChange[] sizeChanges = new SizeChange[10];

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class SizeChange {
        public SizeChangeAmount widthChange;

        public SizeChange(SizeChange sizeChange) {
            SizeChangeAmount sizeChangeAmount = sizeChange.widthChange;
            this.widthChange = new SizeChangeAmount(sizeChangeAmount.type, sizeChangeAmount.amount);
        }

        public SizeChange(SizeChangeAmount sizeChangeAmount) {
            this.widthChange = sizeChangeAmount;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public static class SizeChangeAmount {
        float amount;
        SizeChangeType type;

        public SizeChangeAmount(SizeChangeType sizeChangeType, float f) {
            this.type = sizeChangeType;
            this.amount = f;
        }

        public int getChange(int i2) {
            float f;
            SizeChangeType sizeChangeType = this.type;
            if (sizeChangeType == SizeChangeType.PERCENT) {
                f = this.amount * i2;
            } else {
                if (sizeChangeType != SizeChangeType.PIXELS) {
                    return 0;
                }
                f = this.amount;
            }
            return (int) f;
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes2.dex */
    public enum SizeChangeType {
        PERCENT,
        PIXELS
    }

    private void addStateSizeChange(int[] iArr, SizeChange sizeChange) {
        int i2 = this.stateCount;
        if (i2 == 0 || iArr.length == 0) {
            this.defaultSizeChange = sizeChange;
        }
        if (i2 >= this.stateSpecs.length) {
            growArray(i2, i2 + 10);
        }
        int[][] iArr2 = this.stateSpecs;
        int i3 = this.stateCount;
        iArr2[i3] = iArr;
        this.sizeChanges[i3] = sizeChange;
        this.stateCount = i3 + 1;
    }

    public static StateListSizeChange create(Context context, TypedArray typedArray, int i2) {
        int next;
        int resourceId = typedArray.getResourceId(i2, 0);
        if (resourceId != 0 && context.getResources().getResourceTypeName(resourceId).equals("xml")) {
            try {
                XmlResourceParser xml = context.getResources().getXml(resourceId);
                try {
                    StateListSizeChange stateListSizeChange = new StateListSizeChange();
                    AttributeSet asAttributeSet = Xml.asAttributeSet(xml);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            if (xml.getName().equals("selector")) {
                                stateListSizeChange.loadSizeChangeFromItems(context, xml, asAttributeSet, context.getTheme());
                            }
                            xml.close();
                            return stateListSizeChange;
                        }
                    } while (next != 1);
                    throw new XmlPullParserException("No start tag found");
                } catch (Throwable th) {
                    if (xml != null) {
                        try {
                            xml.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                    }
                    throw th;
                }
            } catch (Resources.NotFoundException | IOException | XmlPullParserException unused) {
            }
        }
        return null;
    }

    private SizeChangeAmount getSizeChangeAmount(TypedArray typedArray, int i2, SizeChangeAmount sizeChangeAmount) {
        TypedValue peekValue = typedArray.peekValue(i2);
        if (peekValue == null) {
            return sizeChangeAmount;
        }
        int i3 = peekValue.type;
        return i3 == 5 ? new SizeChangeAmount(SizeChangeType.PIXELS, TypedValue.complexToDimensionPixelSize(peekValue.data, typedArray.getResources().getDisplayMetrics())) : i3 == 6 ? new SizeChangeAmount(SizeChangeType.PERCENT, peekValue.getFraction(1.0f, 1.0f)) : sizeChangeAmount;
    }

    private void growArray(int i2, int i3) {
        int[][] iArr = new int[i3];
        System.arraycopy(this.stateSpecs, 0, iArr, 0, i2);
        this.stateSpecs = iArr;
        SizeChange[] sizeChangeArr = new SizeChange[i3];
        System.arraycopy(this.sizeChanges, 0, sizeChangeArr, 0, i2);
        this.sizeChanges = sizeChangeArr;
    }

    private int indexOfStateSet(int[] iArr) {
        int[][] iArr2 = this.stateSpecs;
        for (int i2 = 0; i2 < this.stateCount; i2++) {
            if (StateSet.stateSetMatches(iArr2[i2], iArr)) {
                return i2;
            }
        }
        return -1;
    }

    private void loadSizeChangeFromItems(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray obtainAttributes = theme == null ? context.getResources().obtainAttributes(attributeSet, R.styleable.StateListSizeChange) : theme.obtainStyledAttributes(attributeSet, R.styleable.StateListSizeChange, 0, 0);
                SizeChangeAmount sizeChangeAmount = getSizeChangeAmount(obtainAttributes, R.styleable.StateListSizeChange_widthChange, null);
                obtainAttributes.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr = new int[attributeCount];
                int i2 = 0;
                for (int i3 = 0; i3 < attributeCount; i3++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i3);
                    if (attributeNameResource != R.attr.widthChange) {
                        int i4 = i2 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i3, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr[i2] = attributeNameResource;
                        i2 = i4;
                    }
                }
                addStateSizeChange(StateSet.trimStateSet(iArr, i2), new SizeChange(sizeChangeAmount));
            }
        }
    }

    public SizeChange getDefaultSizeChange() {
        return this.defaultSizeChange;
    }

    public int getMaxWidthChange(int i2) {
        float max;
        int i3 = -i2;
        for (int i4 = 0; i4 < this.stateCount; i4++) {
            SizeChangeAmount sizeChangeAmount = this.sizeChanges[i4].widthChange;
            SizeChangeType sizeChangeType = sizeChangeAmount.type;
            if (sizeChangeType == SizeChangeType.PIXELS) {
                max = Math.max(i3, sizeChangeAmount.amount);
            } else if (sizeChangeType == SizeChangeType.PERCENT) {
                max = Math.max(i3, i2 * sizeChangeAmount.amount);
            }
            i3 = (int) max;
        }
        return i3;
    }

    public SizeChange getSizeChangeForState(int[] iArr) {
        int indexOfStateSet = indexOfStateSet(iArr);
        if (indexOfStateSet < 0) {
            indexOfStateSet = indexOfStateSet(StateSet.WILD_CARD);
        }
        return indexOfStateSet < 0 ? this.defaultSizeChange : this.sizeChanges[indexOfStateSet];
    }

    public boolean isStateful() {
        return this.stateCount > 1;
    }
}
