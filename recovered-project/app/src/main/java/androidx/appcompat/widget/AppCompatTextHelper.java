package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.fonts.FontVariationAxis;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.collection.LruCache;
import i.b1;
import i.c5;
import i.d1;
import i.i63;
import i.ow;
import i.qe0;
import i.qe3;
import i.s52;
import i.t02;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public class AppCompatTextHelper {
    private static final int MONOSPACE = 3;
    private static final int SANS = 1;
    private static final int SERIF = 2;
    private static final int TEXT_FONT_WEIGHT_UNSPECIFIED = -1;
    private boolean mAsyncFontPending;
    private final AppCompatTextViewAutoSizeHelper mAutoSizeTextHelper;
    private TintInfo mDrawableBottomTint;
    private TintInfo mDrawableEndTint;
    private TintInfo mDrawableLeftTint;
    private TintInfo mDrawableRightTint;
    private TintInfo mDrawableStartTint;
    private TintInfo mDrawableTint;
    private TintInfo mDrawableTopTint;
    private Typeface mFontTypeface;
    private final TextView mView;
    private int mStyle = 0;
    private int mFontWeight = -1;
    private String mFontVariationSettings = null;

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Api24Impl {
        private Api24Impl() {
        }

        public static LocaleList forLanguageTags(String str) {
            return LocaleList.forLanguageTags(str);
        }

        public static void setTextLocales(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Api26Impl {
        private static Paint sPaint;
        private static final LruCache<VarCacheKey, Typeface> sVariationsCache = new LruCache<>(30);

        /* compiled from: RBMods */
        /* loaded from: classes.dex */
        public static class VarCacheKey {
            private final String mFontVariationSettings;
            private final Typeface mTypeface;
            private final int mWeightAdjustment;

            public VarCacheKey(Typeface typeface, String str, int i2) {
                this.mTypeface = typeface;
                this.mFontVariationSettings = str;
                this.mWeightAdjustment = i2;
            }

            public boolean equals(Object obj) {
                if (!(obj instanceof VarCacheKey)) {
                    return false;
                }
                VarCacheKey varCacheKey = (VarCacheKey) obj;
                return this.mWeightAdjustment == varCacheKey.mWeightAdjustment && Objects.equals(this.mTypeface, varCacheKey.mTypeface) && Objects.equals(this.mFontVariationSettings, varCacheKey.mFontVariationSettings);
            }

            public int hashCode() {
                return Objects.hash(this.mTypeface, this.mFontVariationSettings, Integer.valueOf(this.mWeightAdjustment));
            }
        }

        private Api26Impl() {
        }

        public static String adjustFontVariationSettings(String str, int i2) {
            FontVariationAxis[] fontVariationAxisArr;
            int length;
            if (i2 == 0) {
                return str;
            }
            if (TextUtils.isEmpty(str)) {
                fontVariationAxisArr = new FontVariationAxis[0];
            } else {
                FontVariationAxis[] fromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(str);
                if (fromFontVariationSettings == null) {
                    return str;
                }
                fontVariationAxisArr = fromFontVariationSettings;
            }
            int i3 = 0;
            boolean z = false;
            while (true) {
                length = fontVariationAxisArr.length;
                if (i3 >= length) {
                    break;
                }
                FontVariationAxis fontVariationAxis = fontVariationAxisArr[i3];
                if ("wght".equals(fontVariationAxis.getTag())) {
                    fontVariationAxisArr[i3] = new FontVariationAxis("wght", clampWeight(fontVariationAxis.getStyleValue() + i2));
                    z = true;
                }
                i3++;
            }
            if (!z) {
                FontVariationAxis[] fontVariationAxisArr2 = new FontVariationAxis[length + 1];
                System.arraycopy(fontVariationAxisArr, 0, fontVariationAxisArr2, 0, length);
                fontVariationAxisArr2[length] = new FontVariationAxis("wght", clampWeight(i2 + 400));
                fontVariationAxisArr = fontVariationAxisArr2;
            }
            return FontVariationAxis.toFontVariationSettings(fontVariationAxisArr);
        }

        private static float clampWeight(float f) {
            if (f >= 1.0f) {
                return Math.min(f, 1000.0f);
            }
            return 1.0f;
        }

        public static Typeface createVariationInstance(Typeface typeface, String str, int i2) {
            VarCacheKey varCacheKey = new VarCacheKey(typeface, str, i2);
            LruCache<VarCacheKey, Typeface> lruCache = sVariationsCache;
            Typeface typeface2 = lruCache.get(varCacheKey);
            if (typeface2 != null) {
                return typeface2;
            }
            Paint paint = sPaint;
            if (paint == null) {
                paint = new Paint();
                sPaint = paint;
            }
            String adjustFontVariationSettings = adjustFontVariationSettings(str, i2);
            if (Objects.equals(paint.getFontVariationSettings(), adjustFontVariationSettings)) {
                paint.setFontVariationSettings(null);
            }
            paint.setTypeface(typeface);
            if (!paint.setFontVariationSettings(adjustFontVariationSettings)) {
                return null;
            }
            Typeface typeface3 = paint.getTypeface();
            lruCache.put(varCacheKey, typeface3);
            return typeface3;
        }

        public static int getAutoSizeStepGranularity(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        public static String getFontVariationSettings(TextView textView) {
            return textView.getFontVariationSettings();
        }

        public static void setAutoSizeTextTypeUniformWithConfiguration(TextView textView, int i2, int i3, int i4, int i5) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
        }

        public static void setAutoSizeTextTypeUniformWithPresetSizes(TextView textView, int[] iArr, int i2) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
        }

        public static boolean setFontVariationSettings(TextView textView, String str) {
            if (Objects.equals(textView.getFontVariationSettings(), str)) {
                textView.setFontVariationSettings("");
            }
            return textView.setFontVariationSettings(str);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class Api28Impl {
        private Api28Impl() {
        }

        public static Typeface create(Typeface typeface, int i2, boolean z) {
            return Typeface.create(typeface, i2, z);
        }
    }

    /* compiled from: RBMods */
    /* loaded from: classes.dex */
    public static class FontVariationSettingsManager {
        private static final String TAG = "FontVarSettings";
        private String mFontVariationSettings;
        private int mFontWeightAdjustmentForTesting = -1;
        private Typeface mLastKnownTypefaceSetOnPaint;
        private Typeface mOriginalTypeface;
        private final TextView mTextView;
        private final ow mTypefaceSetter;

        public FontVariationSettingsManager(TextView textView, ow owVar) {
            this.mTextView = textView;
            this.mTypefaceSetter = owVar;
        }

        private void setTypefaceInternal(Typeface typeface) {
            this.mLastKnownTypefaceSetOnPaint = typeface;
            this.mTypefaceSetter.accept(typeface);
        }

        public String getFontVariationSettings() {
            return this.mFontVariationSettings;
        }

        public int getFontWeightAdjustment() {
            int m3917;
            int i2 = this.mFontWeightAdjustmentForTesting;
            if (i2 != -1) {
                return i2;
            }
            if (Build.VERSION.SDK_INT < 31 || (m3917 = c5.m3917(this.mTextView.getContext().getResources().getConfiguration())) == Integer.MAX_VALUE) {
                return 0;
            }
            return m3917;
        }

        public Typeface getTypeface() {
            return this.mOriginalTypeface;
        }

        public boolean setFontVariationSettings(String str) {
            Typeface typeface = this.mOriginalTypeface;
            TextPaint paint = this.mTextView.getPaint();
            if (this.mLastKnownTypefaceSetOnPaint != paint.getTypeface()) {
                typeface = paint.getTypeface();
            }
            int fontWeightAdjustment = getFontWeightAdjustment();
            if (fontWeightAdjustment == Integer.MAX_VALUE) {
                fontWeightAdjustment = 0;
            }
            Typeface createVariationInstance = Api26Impl.createVariationInstance(typeface, str, fontWeightAdjustment);
            if (createVariationInstance == null) {
                return false;
            }
            setTypefaceInternal(createVariationInstance);
            this.mFontVariationSettings = str;
            return true;
        }

        public void setFontWeightAdjustmentForTesting(int i2) {
            this.mFontWeightAdjustmentForTesting = i2;
        }

        public void setTypeface(Typeface typeface) {
            this.mOriginalTypeface = typeface;
            setTypefaceInternal(typeface);
        }
    }

    public AppCompatTextHelper(TextView textView) {
        this.mView = textView;
        this.mAutoSizeTextHelper = new AppCompatTextViewAutoSizeHelper(textView);
    }

    private void applyCompoundDrawableTint(Drawable drawable, TintInfo tintInfo) {
        if (drawable == null || tintInfo == null) {
            return;
        }
        AppCompatDrawableManager.tintDrawable(drawable, tintInfo, this.mView.getDrawableState());
    }

    private void applyFontAndVariationSettings(boolean z) {
        Typeface typeface = this.mFontTypeface;
        if (typeface != null) {
            int i2 = this.mFontWeight;
            TextView textView = this.mView;
            if (i2 == -1) {
                textView.setTypeface(typeface, this.mStyle);
            } else {
                textView.setTypeface(typeface);
            }
        } else if (z) {
            this.mView.setTypeface(null);
        }
        String str = this.mFontVariationSettings;
        if (str != null) {
            Api26Impl.setFontVariationSettings(this.mView, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void applyNewTypefacePreservingVariationSettings(TextView textView, Typeface typeface, int i2) {
        String fontVariationSettings = Api26Impl.getFontVariationSettings(textView);
        if (!TextUtils.isEmpty(fontVariationSettings)) {
            Api26Impl.setFontVariationSettings(textView, null);
        }
        textView.setTypeface(typeface, i2);
        if (TextUtils.isEmpty(fontVariationSettings)) {
            return;
        }
        Api26Impl.setFontVariationSettings(textView, fontVariationSettings);
    }

    private static TintInfo createTintInfo(Context context, AppCompatDrawableManager appCompatDrawableManager, int i2) {
        ColorStateList tintList = appCompatDrawableManager.getTintList(context, i2);
        if (tintList == null) {
            return null;
        }
        TintInfo tintInfo = new TintInfo();
        tintInfo.mHasTintList = true;
        tintInfo.mTintList = tintList;
        return tintInfo;
    }

    private s52 makeFontCallback(final int i2, final int i3) {
        final WeakReference weakReference = new WeakReference(this.mView);
        return new s52() { // from class: androidx.appcompat.widget.AppCompatTextHelper.1
            @Override // i.s52
            public void onFontRetrievalFailed(int i4) {
            }

            @Override // i.s52
            public void onFontRetrieved(Typeface typeface) {
                int i4 = i2;
                if (i4 != -1) {
                    typeface = Api28Impl.create(typeface, i4, (i3 & 2) != 0);
                }
                AppCompatTextHelper.this.onAsyncTypefaceReceived(weakReference, typeface);
            }
        };
    }

    private void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.mView.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.mView;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.mView.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.mView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.mView.getCompoundDrawables();
        TextView textView2 = this.mView;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    private void setCompoundTints() {
        TintInfo tintInfo = this.mDrawableTint;
        this.mDrawableLeftTint = tintInfo;
        this.mDrawableTopTint = tintInfo;
        this.mDrawableRightTint = tintInfo;
        this.mDrawableBottomTint = tintInfo;
        this.mDrawableStartTint = tintInfo;
        this.mDrawableEndTint = tintInfo;
    }

    private void setTextSizeInternal(int i2, float f) {
        this.mAutoSizeTextHelper.setTextSizeInternal(i2, f);
    }

    private boolean updateTypefaceAndStyle(Context context, TintTypedArray tintTypedArray) {
        String string;
        Typeface create;
        Typeface typeface;
        this.mStyle = tintTypedArray.getInt(2, this.mStyle);
        int i2 = tintTypedArray.getInt(11, -1);
        this.mFontWeight = i2;
        if (i2 != -1) {
            this.mStyle &= 2;
        }
        if (tintTypedArray.hasValue(13)) {
            this.mFontVariationSettings = tintTypedArray.getString(13);
        }
        if (!tintTypedArray.hasValue(10) && !tintTypedArray.hasValue(12)) {
            if (tintTypedArray.hasValue(1)) {
                this.mAsyncFontPending = false;
                int i3 = tintTypedArray.getInt(1, 1);
                if (i3 == 1) {
                    create = Typeface.SANS_SERIF;
                } else {
                    if (i3 != 2) {
                        if (i3 == 3) {
                            create = Typeface.MONOSPACE;
                        }
                        return true;
                    }
                    create = Typeface.SERIF;
                }
            } else {
                int i4 = this.mFontWeight;
                if (i4 == -1 || (typeface = this.mFontTypeface) == null) {
                    return false;
                }
                create = Api28Impl.create(typeface, i4, (this.mStyle & 2) != 0);
            }
            this.mFontTypeface = create;
            return true;
        }
        this.mFontTypeface = null;
        int i5 = tintTypedArray.hasValue(12) ? 12 : 10;
        int i6 = this.mFontWeight;
        int i7 = this.mStyle;
        if (!context.isRestricted()) {
            try {
                Typeface font = tintTypedArray.getFont(i5, this.mStyle, makeFontCallback(i6, i7));
                if (font != null) {
                    if (this.mFontWeight != -1) {
                        font = Api28Impl.create(Typeface.create(font, 0), this.mFontWeight, (this.mStyle & 2) != 0);
                    }
                    this.mFontTypeface = font;
                }
                this.mAsyncFontPending = this.mFontTypeface == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.mFontTypeface == null && (string = tintTypedArray.getString(i5)) != null) {
            if (this.mFontWeight != -1) {
                create = Api28Impl.create(Typeface.create(string, 0), this.mFontWeight, (this.mStyle & 2) != 0);
            } else {
                create = Typeface.create(string, this.mStyle);
            }
            this.mFontTypeface = create;
        }
        return true;
    }

    public void applyCompoundDrawablesTints() {
        if (this.mDrawableLeftTint != null || this.mDrawableTopTint != null || this.mDrawableRightTint != null || this.mDrawableBottomTint != null) {
            Drawable[] compoundDrawables = this.mView.getCompoundDrawables();
            applyCompoundDrawableTint(compoundDrawables[0], this.mDrawableLeftTint);
            applyCompoundDrawableTint(compoundDrawables[1], this.mDrawableTopTint);
            applyCompoundDrawableTint(compoundDrawables[2], this.mDrawableRightTint);
            applyCompoundDrawableTint(compoundDrawables[3], this.mDrawableBottomTint);
        }
        if (this.mDrawableStartTint == null && this.mDrawableEndTint == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.mView.getCompoundDrawablesRelative();
        applyCompoundDrawableTint(compoundDrawablesRelative[0], this.mDrawableStartTint);
        applyCompoundDrawableTint(compoundDrawablesRelative[2], this.mDrawableEndTint);
    }

    public void autoSizeText() {
        this.mAutoSizeTextHelper.autoSizeText();
    }

    public int getAutoSizeMaxTextSize() {
        return this.mAutoSizeTextHelper.getAutoSizeMaxTextSize();
    }

    public int getAutoSizeMinTextSize() {
        return this.mAutoSizeTextHelper.getAutoSizeMinTextSize();
    }

    public int getAutoSizeStepGranularity() {
        return this.mAutoSizeTextHelper.getAutoSizeStepGranularity();
    }

    public int[] getAutoSizeTextAvailableSizes() {
        return this.mAutoSizeTextHelper.getAutoSizeTextAvailableSizes();
    }

    public int getAutoSizeTextType() {
        return this.mAutoSizeTextHelper.getAutoSizeTextType();
    }

    public ColorStateList getCompoundDrawableTintList() {
        TintInfo tintInfo = this.mDrawableTint;
        if (tintInfo != null) {
            return tintInfo.mTintList;
        }
        return null;
    }

    public PorterDuff.Mode getCompoundDrawableTintMode() {
        TintInfo tintInfo = this.mDrawableTint;
        if (tintInfo != null) {
            return tintInfo.mTintMode;
        }
        return null;
    }

    public boolean isAutoSizeEnabled() {
        return this.mAutoSizeTextHelper.isAutoSizeEnabled();
    }

    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0237  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void loadFromAttributes(AttributeSet attributeSet, int i2) {
        boolean z;
        boolean z2;
        String str;
        Drawable drawable;
        Drawable drawable2;
        Drawable drawable3;
        float f;
        int i3;
        int round;
        Context context = this.mView.getContext();
        AppCompatDrawableManager appCompatDrawableManager = AppCompatDrawableManager.get();
        int[] iArr = t02.f13748;
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, attributeSet, iArr, i2, 0);
        TextView textView = this.mView;
        i63.m6026(textView, textView.getContext(), iArr, attributeSet, obtainStyledAttributes.getWrappedTypeArray(), i2);
        int resourceId = obtainStyledAttributes.getResourceId(0, -1);
        if (obtainStyledAttributes.hasValue(3)) {
            this.mDrawableLeftTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes.getResourceId(3, 0));
        }
        boolean z3 = true;
        if (obtainStyledAttributes.hasValue(1)) {
            this.mDrawableTopTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes.getResourceId(1, 0));
        }
        if (obtainStyledAttributes.hasValue(4)) {
            this.mDrawableRightTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes.getResourceId(4, 0));
        }
        if (obtainStyledAttributes.hasValue(2)) {
            this.mDrawableBottomTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes.getResourceId(2, 0));
        }
        if (obtainStyledAttributes.hasValue(5)) {
            this.mDrawableStartTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes.getResourceId(5, 0));
        }
        if (obtainStyledAttributes.hasValue(6)) {
            this.mDrawableEndTint = createTintInfo(context, appCompatDrawableManager, obtainStyledAttributes.getResourceId(6, 0));
        }
        obtainStyledAttributes.recycle();
        boolean z4 = this.mView.getTransformationMethod() instanceof PasswordTransformationMethod;
        int[] iArr2 = t02.f13762;
        if (resourceId != -1) {
            TintTypedArray obtainStyledAttributes2 = TintTypedArray.obtainStyledAttributes(context, resourceId, iArr2);
            if (z4 || !obtainStyledAttributes2.hasValue(14)) {
                z = false;
                z2 = false;
            } else {
                z = obtainStyledAttributes2.getBoolean(14, false);
                z2 = true;
            }
            updateTypefaceAndStyle(context, obtainStyledAttributes2);
            str = obtainStyledAttributes2.hasValue(15) ? obtainStyledAttributes2.getString(15) : null;
            obtainStyledAttributes2.recycle();
        } else {
            z = false;
            z2 = false;
            str = null;
        }
        TintTypedArray obtainStyledAttributes3 = TintTypedArray.obtainStyledAttributes(context, attributeSet, iArr2, i2, 0);
        if (z4 || !obtainStyledAttributes3.hasValue(14)) {
            z3 = z2;
        } else {
            z = obtainStyledAttributes3.getBoolean(14, false);
        }
        boolean z5 = z;
        if (obtainStyledAttributes3.hasValue(15)) {
            str = obtainStyledAttributes3.getString(15);
        }
        int i4 = Build.VERSION.SDK_INT;
        if (obtainStyledAttributes3.hasValue(0) && obtainStyledAttributes3.getDimensionPixelSize(0, -1) == 0) {
            this.mView.setTextSize(0, 0.0f);
        }
        updateTypefaceAndStyle(context, obtainStyledAttributes3);
        obtainStyledAttributes3.recycle();
        if (!z4 && z3) {
            setAllCaps(z5);
        }
        applyFontAndVariationSettings(false);
        if (str != null) {
            Api24Impl.setTextLocales(this.mView, Api24Impl.forLanguageTags(str));
        }
        this.mAutoSizeTextHelper.loadFromAttributes(attributeSet, i2);
        if (ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE && this.mAutoSizeTextHelper.getAutoSizeTextType() != 0) {
            int[] autoSizeTextAvailableSizes = this.mAutoSizeTextHelper.getAutoSizeTextAvailableSizes();
            if (autoSizeTextAvailableSizes.length > 0) {
                float autoSizeStepGranularity = Api26Impl.getAutoSizeStepGranularity(this.mView);
                TextView textView2 = this.mView;
                if (autoSizeStepGranularity != -1.0f) {
                    Api26Impl.setAutoSizeTextTypeUniformWithConfiguration(textView2, this.mAutoSizeTextHelper.getAutoSizeMinTextSize(), this.mAutoSizeTextHelper.getAutoSizeMaxTextSize(), this.mAutoSizeTextHelper.getAutoSizeStepGranularity(), 0);
                } else {
                    Api26Impl.setAutoSizeTextTypeUniformWithPresetSizes(textView2, autoSizeTextAvailableSizes, 0);
                }
            }
        }
        TintTypedArray obtainStyledAttributes4 = TintTypedArray.obtainStyledAttributes(context, attributeSet, t02.f13749);
        int resourceId2 = obtainStyledAttributes4.getResourceId(8, -1);
        Drawable drawable4 = resourceId2 != -1 ? appCompatDrawableManager.getDrawable(context, resourceId2) : null;
        int resourceId3 = obtainStyledAttributes4.getResourceId(13, -1);
        Drawable drawable5 = resourceId3 != -1 ? appCompatDrawableManager.getDrawable(context, resourceId3) : null;
        int resourceId4 = obtainStyledAttributes4.getResourceId(9, -1);
        Drawable drawable6 = resourceId4 != -1 ? appCompatDrawableManager.getDrawable(context, resourceId4) : null;
        int resourceId5 = obtainStyledAttributes4.getResourceId(6, -1);
        Drawable drawable7 = resourceId5 != -1 ? appCompatDrawableManager.getDrawable(context, resourceId5) : null;
        int resourceId6 = obtainStyledAttributes4.getResourceId(10, -1);
        Drawable drawable8 = resourceId6 != -1 ? appCompatDrawableManager.getDrawable(context, resourceId6) : null;
        int resourceId7 = obtainStyledAttributes4.getResourceId(7, -1);
        if (resourceId7 != -1) {
            drawable3 = appCompatDrawableManager.getDrawable(context, resourceId7);
            Drawable drawable9 = drawable6;
            drawable = drawable7;
            drawable2 = drawable9;
        } else {
            Drawable drawable10 = drawable6;
            drawable = drawable7;
            drawable2 = drawable10;
            drawable3 = null;
        }
        setCompoundDrawables(drawable4, drawable5, drawable2, drawable, drawable8, drawable3);
        if (obtainStyledAttributes4.hasValue(11)) {
            ColorStateList colorStateList = obtainStyledAttributes4.getColorStateList(11);
            TextView textView3 = this.mView;
            textView3.getClass();
            textView3.setCompoundDrawableTintList(colorStateList);
        }
        if (obtainStyledAttributes4.hasValue(12)) {
            PorterDuff.Mode parseTintMode = DrawableUtils.parseTintMode(obtainStyledAttributes4.getInt(12, -1), null);
            TextView textView4 = this.mView;
            textView4.getClass();
            textView4.setCompoundDrawableTintMode(parseTintMode);
        }
        int dimensionPixelSize = obtainStyledAttributes4.getDimensionPixelSize(15, -1);
        int dimensionPixelSize2 = obtainStyledAttributes4.getDimensionPixelSize(18, -1);
        if (obtainStyledAttributes4.hasValue(19)) {
            TypedValue peekValue = obtainStyledAttributes4.peekValue(19);
            if (peekValue != null && peekValue.type == 5) {
                int i5 = peekValue.data;
                i3 = i5 & 15;
                f = TypedValue.complexToFloat(i5);
                obtainStyledAttributes4.recycle();
                if (dimensionPixelSize != -1) {
                    qe3.m8520(this.mView, dimensionPixelSize);
                }
                if (dimensionPixelSize2 != -1) {
                    qe3.m8521(this.mView, dimensionPixelSize2);
                }
                if (f == -1.0f) {
                    TextView textView5 = this.mView;
                    if (i3 == -1) {
                        round = (int) f;
                    } else {
                        if (i4 >= 34) {
                            d1.m4163(textView5, i3, f);
                            return;
                        }
                        round = Math.round(TypedValue.applyDimension(i3, f, textView5.getResources().getDisplayMetrics()));
                    }
                    qe3.m8544(textView5, round);
                    return;
                }
                return;
            }
            f = obtainStyledAttributes4.getDimensionPixelSize(19, -1);
        } else {
            f = -1.0f;
        }
        i3 = -1;
        obtainStyledAttributes4.recycle();
        if (dimensionPixelSize != -1) {
        }
        if (dimensionPixelSize2 != -1) {
        }
        if (f == -1.0f) {
        }
    }

    public void onAsyncTypefaceReceived(WeakReference<TextView> weakReference, final Typeface typeface) {
        if (this.mAsyncFontPending) {
            this.mFontTypeface = typeface;
            final TextView textView = weakReference.get();
            if (textView != null) {
                boolean isAttachedToWindow = textView.isAttachedToWindow();
                final int i2 = this.mStyle;
                if (isAttachedToWindow) {
                    textView.post(new Runnable() { // from class: androidx.appcompat.widget.AppCompatTextHelper.2
                        @Override // java.lang.Runnable
                        public void run() {
                            AppCompatTextHelper.applyNewTypefacePreservingVariationSettings(textView, typeface, i2);
                        }
                    });
                } else {
                    applyNewTypefacePreservingVariationSettings(textView, typeface, i2);
                }
            }
        }
    }

    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        if (ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE) {
            return;
        }
        autoSizeText();
    }

    public void onSetCompoundDrawables() {
        applyCompoundDrawablesTints();
    }

    public void onSetTextAppearance(Context context, int i2) {
        TintTypedArray obtainStyledAttributes = TintTypedArray.obtainStyledAttributes(context, i2, t02.f13762);
        if (obtainStyledAttributes.hasValue(14)) {
            setAllCaps(obtainStyledAttributes.getBoolean(14, false));
        }
        if (obtainStyledAttributes.hasValue(0) && obtainStyledAttributes.getDimensionPixelSize(0, -1) == 0) {
            this.mView.setTextSize(0, 0.0f);
        }
        boolean updateTypefaceAndStyle = updateTypefaceAndStyle(context, obtainStyledAttributes);
        obtainStyledAttributes.recycle();
        applyFontAndVariationSettings(updateTypefaceAndStyle);
    }

    public void populateSurroundingTextIfNeeded(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        int i2;
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30 || inputConnection == null) {
            return;
        }
        CharSequence text = textView.getText();
        if (i3 < 30) {
            text.getClass();
            if (i3 < 30) {
                int i4 = editorInfo.initialSelStart;
                int i5 = editorInfo.initialSelEnd;
                if (i4 > i5) {
                    i5 = i4;
                    i4 = i5;
                }
                int length = text.length();
                if (i4 < 0 || i5 > length || (i2 = editorInfo.inputType & 4095) == 129 || i2 == 225 || i2 == 18) {
                    qe0.m8482(editorInfo, null, 0, 0);
                    return;
                }
                if (length <= 2048) {
                    qe0.m8482(editorInfo, text, i4, i5);
                    return;
                }
                int i6 = i5 - i4;
                int i7 = i6 > 1024 ? 0 : i6;
                int i8 = 2048 - i7;
                int min = Math.min(text.length() - i5, i8 - Math.min(i4, (int) (i8 * 0.8d)));
                int min2 = Math.min(i4, i8 - min);
                int i9 = i4 - min2;
                if (Character.isLowSurrogate(text.charAt(i9))) {
                    i9++;
                    min2--;
                }
                if (Character.isHighSurrogate(text.charAt((i5 + min) - 1))) {
                    min--;
                }
                int i10 = min2 + i7;
                qe0.m8482(editorInfo, i7 != i6 ? TextUtils.concat(text.subSequence(i9, i9 + min2), text.subSequence(i5, min + i5)) : text.subSequence(i9, i10 + min + i9), min2, i10);
                return;
            }
        }
        b1.m3584(editorInfo, text);
    }

    public void setAllCaps(boolean z) {
        this.mView.setAllCaps(z);
    }

    public void setAutoSizeTextTypeUniformWithConfiguration(int i2, int i3, int i4, int i5) {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeUniformWithConfiguration(i2, i3, i4, i5);
    }

    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i2) {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i2);
    }

    public void setAutoSizeTextTypeWithDefaults(int i2) {
        this.mAutoSizeTextHelper.setAutoSizeTextTypeWithDefaults(i2);
    }

    public void setCompoundDrawableTintList(ColorStateList colorStateList) {
        TintInfo tintInfo = this.mDrawableTint;
        if (tintInfo == null) {
            tintInfo = new TintInfo();
            this.mDrawableTint = tintInfo;
        }
        tintInfo.mTintList = colorStateList;
        tintInfo.mHasTintList = colorStateList != null;
        setCompoundTints();
    }

    public void setCompoundDrawableTintMode(PorterDuff.Mode mode) {
        TintInfo tintInfo = this.mDrawableTint;
        if (tintInfo == null) {
            tintInfo = new TintInfo();
            this.mDrawableTint = tintInfo;
        }
        tintInfo.mTintMode = mode;
        tintInfo.mHasTintMode = mode != null;
        setCompoundTints();
    }

    public void setTextSize(int i2, float f) {
        if (ViewUtils.SDK_LEVEL_SUPPORTS_AUTOSIZE || isAutoSizeEnabled()) {
            return;
        }
        setTextSizeInternal(i2, f);
    }
}
