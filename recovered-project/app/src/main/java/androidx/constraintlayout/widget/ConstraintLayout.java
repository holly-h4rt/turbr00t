package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import com.aspsine.multithreaddownload.core.DataUsageInfo;
import com.google.android.flexbox.FlexItem;
import i.b53;
import i.bd3;
import i.c30;
import i.cw;
import i.dw;
import i.ew;
import i.gg;
import i.hw;
import i.i93;
import i.iv;
import i.kt0;
import i.m02;
import i.me2;
import i.mw;
import i.no;
import i.ot0;
import i.ps0;
import i.qs0;
import i.r91;
import i.sg;
import i.t80;
import i.vl1;
import i.xa3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class ConstraintLayout extends ViewGroup {
    private static final boolean DEBUG = false;
    private static final boolean DEBUG_DRAW_CONSTRAINTS = false;
    public static final int DESIGN_INFO_ID = 0;
    private static final boolean OPTIMIZE_HEIGHT_CHANGE = false;
    private static final String TAG = "ConstraintLayout";
    private static final boolean USE_CONSTRAINTS_HELPER = true;
    public static final String VERSION = "ConstraintLayout-2.2.0-alpha04";
    private static me2 sSharedValues;
    SparseArray<View> mChildrenByIds;
    private ArrayList<ConstraintHelper> mConstraintHelpers;
    protected iv mConstraintLayoutSpec;
    private e mConstraintSet;
    private int mConstraintSetId;
    private HashMap<String, Integer> mDesignIds;
    protected boolean mDirtyHierarchy;
    private int mLastMeasureHeight;
    int mLastMeasureHeightMode;
    int mLastMeasureHeightSize;
    private int mLastMeasureWidth;
    int mLastMeasureWidthMode;
    int mLastMeasureWidthSize;
    protected ew mLayoutWidget;
    private int mMaxHeight;
    private int mMaxWidth;
    b mMeasurer;
    private vl1 mMetrics;
    private int mMinHeight;
    private int mMinWidth;
    private ArrayList<c> mModifiers;
    private int mOnMeasureHeightMeasureSpec;
    private int mOnMeasureWidthMeasureSpec;
    private int mOptimizationLevel;
    private SparseArray<dw> mTempMapIdToWidget;

    /* compiled from: RBMods */
    /* loaded from: classes3.dex */
    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public int O;

        /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
        public int f877;

        /* renamed from: ۦۖۖ, reason: contains not printable characters */
        public float f878;

        /* renamed from: ۦۖۗ, reason: contains not printable characters */
        public int f879;

        /* renamed from: ۦۖۘ, reason: contains not printable characters */
        public int f880;

        /* renamed from: ۦۖۙ, reason: contains not printable characters */
        public int f881;

        /* renamed from: ۦۖۚ, reason: contains not printable characters */
        public int f882;

        /* renamed from: ۦۖۛ, reason: contains not printable characters */
        public int f883;

        /* renamed from: ۦۖۜ, reason: contains not printable characters */
        public int f884;

        /* renamed from: ۦۖ۟, reason: contains not printable characters */
        public int f885;

        /* renamed from: ۦۖ۠, reason: contains not printable characters */
        public int f886;

        /* renamed from: ۦۖۡ, reason: contains not printable characters */
        public int f887;

        /* renamed from: ۦۖۢ, reason: contains not printable characters */
        public final boolean f888;

        /* renamed from: ۦۖۤ, reason: contains not printable characters */
        public int f889;

        /* renamed from: ۦۖۥ, reason: contains not printable characters */
        public int f890;

        /* renamed from: ۦۖۦ, reason: contains not printable characters */
        public int f891;

        /* renamed from: ۦۖۧ, reason: contains not printable characters */
        public int f892;

        /* renamed from: ۦۖۨ, reason: contains not printable characters */
        public int f893;

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public int f894;

        /* renamed from: ۦۖ۬, reason: contains not printable characters */
        public float f895;

        /* renamed from: ۦۗۖ, reason: contains not printable characters */
        public int f896;

        /* renamed from: ۦۗۗ, reason: contains not printable characters */
        public int f897;

        /* renamed from: ۦۗۘ, reason: contains not printable characters */
        public int f898;

        /* renamed from: ۦۗۙ, reason: contains not printable characters */
        public float f899;

        /* renamed from: ۦۗۚ, reason: contains not printable characters */
        public String f900;

        /* renamed from: ۦۗۛ, reason: contains not printable characters */
        public final int f901;

        /* renamed from: ۦۗۜ, reason: contains not printable characters */
        public float f902;

        /* renamed from: ۦۗ۟, reason: contains not printable characters */
        public float f903;

        /* renamed from: ۦۗ۠, reason: contains not printable characters */
        public float f904;

        /* renamed from: ۦۗۡ, reason: contains not printable characters */
        public final int f905;

        /* renamed from: ۦۗۢ, reason: contains not printable characters */
        public int f906;

        /* renamed from: ۦۗۤ, reason: contains not printable characters */
        public int f907;

        /* renamed from: ۦۗۥ, reason: contains not printable characters */
        public int f908;

        /* renamed from: ۦۗۦ, reason: contains not printable characters */
        public final int f909;

        /* renamed from: ۦۗۧ, reason: contains not printable characters */
        public final int f910;

        /* renamed from: ۦۗۨ, reason: contains not printable characters */
        public int f911;

        /* renamed from: ۦۗ۫, reason: contains not printable characters */
        public int f912;

        /* renamed from: ۦۗ۬, reason: contains not printable characters */
        public int f913;

        /* renamed from: ۦۘۖ, reason: contains not printable characters */
        public boolean f914;

        /* renamed from: ۦۘۗ, reason: contains not printable characters */
        public boolean f915;

        /* renamed from: ۦۘۘ, reason: contains not printable characters */
        public boolean f916;

        /* renamed from: ۦۘۙ, reason: contains not printable characters */
        public boolean f917;

        /* renamed from: ۦۘۚ, reason: contains not printable characters */
        public int f918;

        /* renamed from: ۦۘۛ, reason: contains not printable characters */
        public boolean f919;

        /* renamed from: ۦۘۜ, reason: contains not printable characters */
        public int f920;

        /* renamed from: ۦۘ۟, reason: contains not printable characters */
        public int f921;

        /* renamed from: ۦۘ۠, reason: contains not printable characters */
        public boolean f922;

        /* renamed from: ۦۘۡ, reason: contains not printable characters */
        public String f923;

        /* renamed from: ۦۘۢ, reason: contains not printable characters */
        public int f924;

        /* renamed from: ۦۘۤ, reason: contains not printable characters */
        public int f925;

        /* renamed from: ۦۘۥ, reason: contains not printable characters */
        public int f926;

        /* renamed from: ۦۘۦ, reason: contains not printable characters */
        public float f927;

        /* renamed from: ۦۘۧ, reason: contains not printable characters */
        public int f928;

        /* renamed from: ۦۘۨ, reason: contains not printable characters */
        public float f929;

        /* renamed from: ۦۘ۫, reason: contains not printable characters */
        public int f930;

        /* renamed from: ۦۘ۬, reason: contains not printable characters */
        public int f931;

        /* renamed from: ۦۙۛ, reason: contains not printable characters */
        public int f932;

        /* renamed from: ۦۙۜ, reason: contains not printable characters */
        public float f933;

        /* renamed from: ۦۙ۟, reason: contains not printable characters */
        public float f934;

        /* renamed from: ۦۙ۠, reason: contains not printable characters */
        public dw f935;

        /* renamed from: ۦۙۡ, reason: contains not printable characters */
        public int f936;

        /* renamed from: ۦۙۢ, reason: contains not printable characters */
        public int f937;

        /* renamed from: ۦۙۤ, reason: contains not printable characters */
        public int f938;

        /* renamed from: ۦۙۥ, reason: contains not printable characters */
        public int f939;

        /* renamed from: ۦۙۦ, reason: contains not printable characters */
        public int f940;

        /* renamed from: ۦۙۧ, reason: contains not printable characters */
        public int f941;

        /* renamed from: ۦۙۨ, reason: contains not printable characters */
        public int f942;

        /* renamed from: ۦۙ۫, reason: contains not printable characters */
        public boolean f943;

        /* renamed from: ۦۙ۬, reason: contains not printable characters */
        public boolean f944;

        public LayoutParams(int i2, int i3) {
            super(i2, i3);
            this.f894 = -1;
            this.f893 = -1;
            this.f895 = -1.0f;
            this.f888 = true;
            this.f886 = -1;
            this.f887 = -1;
            this.f891 = -1;
            this.f892 = -1;
            this.f889 = -1;
            this.f890 = -1;
            this.f882 = -1;
            this.f883 = -1;
            this.f880 = -1;
            this.f881 = -1;
            this.f885 = -1;
            this.f884 = -1;
            this.f877 = 0;
            this.f878 = 0.0f;
            this.f879 = -1;
            this.f912 = -1;
            this.f913 = -1;
            this.f907 = -1;
            this.f905 = Integer.MIN_VALUE;
            this.f906 = Integer.MIN_VALUE;
            this.f910 = Integer.MIN_VALUE;
            this.f911 = Integer.MIN_VALUE;
            this.f908 = Integer.MIN_VALUE;
            this.O = Integer.MIN_VALUE;
            this.f909 = Integer.MIN_VALUE;
            this.f901 = 0;
            this.f902 = 0.5f;
            this.f899 = 0.5f;
            this.f900 = null;
            this.f903 = -1.0f;
            this.f904 = -1.0f;
            this.f897 = 0;
            this.f898 = 0;
            this.f896 = 0;
            this.f931 = 0;
            this.f930 = 0;
            this.f925 = 0;
            this.f926 = 0;
            this.f924 = 0;
            this.f929 = 1.0f;
            this.f927 = 1.0f;
            this.f928 = -1;
            this.f920 = -1;
            this.f918 = -1;
            this.f919 = false;
            this.f922 = false;
            this.f923 = null;
            this.f921 = 0;
            this.f916 = true;
            this.f917 = true;
            this.f914 = false;
            this.f915 = false;
            this.f943 = false;
            this.f944 = false;
            this.f939 = -1;
            this.f940 = -1;
            this.f938 = -1;
            this.f941 = -1;
            this.f942 = Integer.MIN_VALUE;
            this.f932 = Integer.MIN_VALUE;
            this.f933 = 0.5f;
            this.f935 = new dw();
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f894 = -1;
            this.f893 = -1;
            this.f895 = -1.0f;
            this.f888 = true;
            this.f886 = -1;
            this.f887 = -1;
            this.f891 = -1;
            this.f892 = -1;
            this.f889 = -1;
            this.f890 = -1;
            this.f882 = -1;
            this.f883 = -1;
            this.f880 = -1;
            this.f881 = -1;
            this.f885 = -1;
            this.f884 = -1;
            this.f877 = 0;
            this.f878 = 0.0f;
            this.f879 = -1;
            this.f912 = -1;
            this.f913 = -1;
            this.f907 = -1;
            this.f905 = Integer.MIN_VALUE;
            this.f906 = Integer.MIN_VALUE;
            this.f910 = Integer.MIN_VALUE;
            this.f911 = Integer.MIN_VALUE;
            this.f908 = Integer.MIN_VALUE;
            this.O = Integer.MIN_VALUE;
            this.f909 = Integer.MIN_VALUE;
            this.f901 = 0;
            this.f902 = 0.5f;
            this.f899 = 0.5f;
            this.f900 = null;
            this.f903 = -1.0f;
            this.f904 = -1.0f;
            this.f897 = 0;
            this.f898 = 0;
            this.f896 = 0;
            this.f931 = 0;
            this.f930 = 0;
            this.f925 = 0;
            this.f926 = 0;
            this.f924 = 0;
            this.f929 = 1.0f;
            this.f927 = 1.0f;
            this.f928 = -1;
            this.f920 = -1;
            this.f918 = -1;
            this.f919 = false;
            this.f922 = false;
            this.f923 = null;
            this.f921 = 0;
            this.f916 = true;
            this.f917 = true;
            this.f914 = false;
            this.f915 = false;
            this.f943 = false;
            this.f944 = false;
            this.f939 = -1;
            this.f940 = -1;
            this.f938 = -1;
            this.f941 = -1;
            this.f942 = Integer.MIN_VALUE;
            this.f932 = Integer.MIN_VALUE;
            this.f933 = 0.5f;
            this.f935 = new dw();
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, m02.f9301);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i2 = 0; i2 < indexCount; i2++) {
                int index = obtainStyledAttributes.getIndex(i2);
                int i3 = a.f969.get(index);
                switch (i3) {
                    case 1:
                        this.f918 = obtainStyledAttributes.getInt(index, this.f918);
                        break;
                    case 2:
                        int resourceId = obtainStyledAttributes.getResourceId(index, this.f884);
                        this.f884 = resourceId;
                        if (resourceId == -1) {
                            this.f884 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 3:
                        this.f877 = obtainStyledAttributes.getDimensionPixelSize(index, this.f877);
                        break;
                    case 4:
                        float f = obtainStyledAttributes.getFloat(index, this.f878) % 360.0f;
                        this.f878 = f;
                        if (f < 0.0f) {
                            this.f878 = (360.0f - f) % 360.0f;
                            break;
                        } else {
                            break;
                        }
                    case 5:
                        this.f894 = obtainStyledAttributes.getDimensionPixelOffset(index, this.f894);
                        break;
                    case 6:
                        this.f893 = obtainStyledAttributes.getDimensionPixelOffset(index, this.f893);
                        break;
                    case 7:
                        this.f895 = obtainStyledAttributes.getFloat(index, this.f895);
                        break;
                    case 8:
                        int resourceId2 = obtainStyledAttributes.getResourceId(index, this.f886);
                        this.f886 = resourceId2;
                        if (resourceId2 == -1) {
                            this.f886 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 9:
                        int resourceId3 = obtainStyledAttributes.getResourceId(index, this.f887);
                        this.f887 = resourceId3;
                        if (resourceId3 == -1) {
                            this.f887 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 10:
                        int resourceId4 = obtainStyledAttributes.getResourceId(index, this.f891);
                        this.f891 = resourceId4;
                        if (resourceId4 == -1) {
                            this.f891 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 11:
                        int resourceId5 = obtainStyledAttributes.getResourceId(index, this.f892);
                        this.f892 = resourceId5;
                        if (resourceId5 == -1) {
                            this.f892 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 12:
                        int resourceId6 = obtainStyledAttributes.getResourceId(index, this.f889);
                        this.f889 = resourceId6;
                        if (resourceId6 == -1) {
                            this.f889 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 13:
                        int resourceId7 = obtainStyledAttributes.getResourceId(index, this.f890);
                        this.f890 = resourceId7;
                        if (resourceId7 == -1) {
                            this.f890 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 14:
                        int resourceId8 = obtainStyledAttributes.getResourceId(index, this.f882);
                        this.f882 = resourceId8;
                        if (resourceId8 == -1) {
                            this.f882 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 15:
                        int resourceId9 = obtainStyledAttributes.getResourceId(index, this.f883);
                        this.f883 = resourceId9;
                        if (resourceId9 == -1) {
                            this.f883 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 16:
                        int resourceId10 = obtainStyledAttributes.getResourceId(index, this.f880);
                        this.f880 = resourceId10;
                        if (resourceId10 == -1) {
                            this.f880 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 17:
                        int resourceId11 = obtainStyledAttributes.getResourceId(index, this.f879);
                        this.f879 = resourceId11;
                        if (resourceId11 == -1) {
                            this.f879 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 18:
                        int resourceId12 = obtainStyledAttributes.getResourceId(index, this.f912);
                        this.f912 = resourceId12;
                        if (resourceId12 == -1) {
                            this.f912 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 19:
                        int resourceId13 = obtainStyledAttributes.getResourceId(index, this.f913);
                        this.f913 = resourceId13;
                        if (resourceId13 == -1) {
                            this.f913 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 20:
                        int resourceId14 = obtainStyledAttributes.getResourceId(index, this.f907);
                        this.f907 = resourceId14;
                        if (resourceId14 == -1) {
                            this.f907 = obtainStyledAttributes.getInt(index, -1);
                            break;
                        } else {
                            break;
                        }
                    case 21:
                        this.f905 = obtainStyledAttributes.getDimensionPixelSize(index, this.f905);
                        break;
                    case 22:
                        this.f906 = obtainStyledAttributes.getDimensionPixelSize(index, this.f906);
                        break;
                    case 23:
                        this.f910 = obtainStyledAttributes.getDimensionPixelSize(index, this.f910);
                        break;
                    case 24:
                        this.f911 = obtainStyledAttributes.getDimensionPixelSize(index, this.f911);
                        break;
                    case 25:
                        this.f908 = obtainStyledAttributes.getDimensionPixelSize(index, this.f908);
                        break;
                    case 26:
                        this.O = obtainStyledAttributes.getDimensionPixelSize(index, this.O);
                        break;
                    case 27:
                        this.f919 = obtainStyledAttributes.getBoolean(index, this.f919);
                        break;
                    case 28:
                        this.f922 = obtainStyledAttributes.getBoolean(index, this.f922);
                        break;
                    case 29:
                        this.f902 = obtainStyledAttributes.getFloat(index, this.f902);
                        break;
                    case 30:
                        this.f899 = obtainStyledAttributes.getFloat(index, this.f899);
                        break;
                    case 31:
                        this.f896 = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 32:
                        this.f931 = obtainStyledAttributes.getInt(index, 0);
                        break;
                    case 33:
                        try {
                            this.f930 = obtainStyledAttributes.getDimensionPixelSize(index, this.f930);
                            break;
                        } catch (Exception unused) {
                            if (obtainStyledAttributes.getInt(index, this.f930) == -2) {
                                this.f930 = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 34:
                        try {
                            this.f926 = obtainStyledAttributes.getDimensionPixelSize(index, this.f926);
                            break;
                        } catch (Exception unused2) {
                            if (obtainStyledAttributes.getInt(index, this.f926) == -2) {
                                this.f926 = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 35:
                        this.f929 = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f929));
                        this.f896 = 2;
                        break;
                    case 36:
                        try {
                            this.f925 = obtainStyledAttributes.getDimensionPixelSize(index, this.f925);
                            break;
                        } catch (Exception unused3) {
                            if (obtainStyledAttributes.getInt(index, this.f925) == -2) {
                                this.f925 = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 37:
                        try {
                            this.f924 = obtainStyledAttributes.getDimensionPixelSize(index, this.f924);
                            break;
                        } catch (Exception unused4) {
                            if (obtainStyledAttributes.getInt(index, this.f924) == -2) {
                                this.f924 = -2;
                                break;
                            } else {
                                break;
                            }
                        }
                    case 38:
                        this.f927 = Math.max(0.0f, obtainStyledAttributes.getFloat(index, this.f927));
                        this.f931 = 2;
                        break;
                    default:
                        switch (i3) {
                            case 44:
                                e.m2212(this, obtainStyledAttributes.getString(index));
                                break;
                            case 45:
                                this.f903 = obtainStyledAttributes.getFloat(index, this.f903);
                                break;
                            case 46:
                                this.f904 = obtainStyledAttributes.getFloat(index, this.f904);
                                break;
                            case 47:
                                this.f897 = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 48:
                                this.f898 = obtainStyledAttributes.getInt(index, 0);
                                break;
                            case 49:
                                this.f928 = obtainStyledAttributes.getDimensionPixelOffset(index, this.f928);
                                break;
                            case 50:
                                this.f920 = obtainStyledAttributes.getDimensionPixelOffset(index, this.f920);
                                break;
                            case 51:
                                this.f923 = obtainStyledAttributes.getString(index);
                                break;
                            case 52:
                                int resourceId15 = obtainStyledAttributes.getResourceId(index, this.f881);
                                this.f881 = resourceId15;
                                if (resourceId15 == -1) {
                                    this.f881 = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 53:
                                int resourceId16 = obtainStyledAttributes.getResourceId(index, this.f885);
                                this.f885 = resourceId16;
                                if (resourceId16 == -1) {
                                    this.f885 = obtainStyledAttributes.getInt(index, -1);
                                    break;
                                } else {
                                    break;
                                }
                            case 54:
                                this.f901 = obtainStyledAttributes.getDimensionPixelSize(index, this.f901);
                                break;
                            case 55:
                                this.f909 = obtainStyledAttributes.getDimensionPixelSize(index, this.f909);
                                break;
                            default:
                                switch (i3) {
                                    case 64:
                                        e.m2211(this, obtainStyledAttributes, index, 0);
                                        break;
                                    case 65:
                                        e.m2211(this, obtainStyledAttributes, index, 1);
                                        break;
                                    case 66:
                                        this.f921 = obtainStyledAttributes.getInt(index, this.f921);
                                        break;
                                    case 67:
                                        this.f888 = obtainStyledAttributes.getBoolean(index, this.f888);
                                        break;
                                }
                        }
                }
            }
            obtainStyledAttributes.recycle();
            m2202();
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f894 = -1;
            this.f893 = -1;
            this.f895 = -1.0f;
            this.f888 = true;
            this.f886 = -1;
            this.f887 = -1;
            this.f891 = -1;
            this.f892 = -1;
            this.f889 = -1;
            this.f890 = -1;
            this.f882 = -1;
            this.f883 = -1;
            this.f880 = -1;
            this.f881 = -1;
            this.f885 = -1;
            this.f884 = -1;
            this.f877 = 0;
            this.f878 = 0.0f;
            this.f879 = -1;
            this.f912 = -1;
            this.f913 = -1;
            this.f907 = -1;
            this.f905 = Integer.MIN_VALUE;
            this.f906 = Integer.MIN_VALUE;
            this.f910 = Integer.MIN_VALUE;
            this.f911 = Integer.MIN_VALUE;
            this.f908 = Integer.MIN_VALUE;
            this.O = Integer.MIN_VALUE;
            this.f909 = Integer.MIN_VALUE;
            this.f901 = 0;
            this.f902 = 0.5f;
            this.f899 = 0.5f;
            this.f900 = null;
            this.f903 = -1.0f;
            this.f904 = -1.0f;
            this.f897 = 0;
            this.f898 = 0;
            this.f896 = 0;
            this.f931 = 0;
            this.f930 = 0;
            this.f925 = 0;
            this.f926 = 0;
            this.f924 = 0;
            this.f929 = 1.0f;
            this.f927 = 1.0f;
            this.f928 = -1;
            this.f920 = -1;
            this.f918 = -1;
            this.f919 = false;
            this.f922 = false;
            this.f923 = null;
            this.f921 = 0;
            this.f916 = true;
            this.f917 = true;
            this.f914 = false;
            this.f915 = false;
            this.f943 = false;
            this.f944 = false;
            this.f939 = -1;
            this.f940 = -1;
            this.f938 = -1;
            this.f941 = -1;
            this.f942 = Integer.MIN_VALUE;
            this.f932 = Integer.MIN_VALUE;
            this.f933 = 0.5f;
            this.f935 = new dw();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) this).leftMargin = marginLayoutParams.leftMargin;
                ((ViewGroup.MarginLayoutParams) this).rightMargin = marginLayoutParams.rightMargin;
                ((ViewGroup.MarginLayoutParams) this).topMargin = marginLayoutParams.topMargin;
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = marginLayoutParams.bottomMargin;
                setMarginStart(marginLayoutParams.getMarginStart());
                setMarginEnd(marginLayoutParams.getMarginEnd());
            }
            if (layoutParams instanceof LayoutParams) {
                LayoutParams layoutParams2 = (LayoutParams) layoutParams;
                this.f894 = layoutParams2.f894;
                this.f893 = layoutParams2.f893;
                this.f895 = layoutParams2.f895;
                this.f888 = layoutParams2.f888;
                this.f886 = layoutParams2.f886;
                this.f887 = layoutParams2.f887;
                this.f891 = layoutParams2.f891;
                this.f892 = layoutParams2.f892;
                this.f889 = layoutParams2.f889;
                this.f890 = layoutParams2.f890;
                this.f882 = layoutParams2.f882;
                this.f883 = layoutParams2.f883;
                this.f880 = layoutParams2.f880;
                this.f881 = layoutParams2.f881;
                this.f885 = layoutParams2.f885;
                this.f884 = layoutParams2.f884;
                this.f877 = layoutParams2.f877;
                this.f878 = layoutParams2.f878;
                this.f879 = layoutParams2.f879;
                this.f912 = layoutParams2.f912;
                this.f913 = layoutParams2.f913;
                this.f907 = layoutParams2.f907;
                this.f905 = layoutParams2.f905;
                this.f906 = layoutParams2.f906;
                this.f910 = layoutParams2.f910;
                this.f911 = layoutParams2.f911;
                this.f908 = layoutParams2.f908;
                this.O = layoutParams2.O;
                this.f909 = layoutParams2.f909;
                this.f901 = layoutParams2.f901;
                this.f902 = layoutParams2.f902;
                this.f899 = layoutParams2.f899;
                this.f900 = layoutParams2.f900;
                this.f903 = layoutParams2.f903;
                this.f904 = layoutParams2.f904;
                this.f897 = layoutParams2.f897;
                this.f898 = layoutParams2.f898;
                this.f919 = layoutParams2.f919;
                this.f922 = layoutParams2.f922;
                this.f896 = layoutParams2.f896;
                this.f931 = layoutParams2.f931;
                this.f930 = layoutParams2.f930;
                this.f926 = layoutParams2.f926;
                this.f925 = layoutParams2.f925;
                this.f924 = layoutParams2.f924;
                this.f929 = layoutParams2.f929;
                this.f927 = layoutParams2.f927;
                this.f928 = layoutParams2.f928;
                this.f920 = layoutParams2.f920;
                this.f918 = layoutParams2.f918;
                this.f916 = layoutParams2.f916;
                this.f917 = layoutParams2.f917;
                this.f914 = layoutParams2.f914;
                this.f915 = layoutParams2.f915;
                this.f939 = layoutParams2.f939;
                this.f940 = layoutParams2.f940;
                this.f938 = layoutParams2.f938;
                this.f941 = layoutParams2.f941;
                this.f942 = layoutParams2.f942;
                this.f932 = layoutParams2.f932;
                this.f933 = layoutParams2.f933;
                this.f923 = layoutParams2.f923;
                this.f921 = layoutParams2.f921;
                this.f935 = layoutParams2.f935;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:47:0x00c7, code lost:
        
            if (r1 > 0) goto L76;
         */
        /* JADX WARN: Code restructure failed: missing block: B:48:0x00d6, code lost:
        
            ((android.view.ViewGroup.MarginLayoutParams) r13).rightMargin = r1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:71:0x00d4, code lost:
        
            if (r1 > 0) goto L76;
         */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x0079  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x00e5  */
        @Override // android.view.ViewGroup.MarginLayoutParams, android.view.ViewGroup.LayoutParams
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void resolveLayoutDirection(int i2) {
            int i3;
            int i4;
            int i5;
            int i6;
            int i7;
            int i8 = ((ViewGroup.MarginLayoutParams) this).leftMargin;
            int i9 = ((ViewGroup.MarginLayoutParams) this).rightMargin;
            super.resolveLayoutDirection(i2);
            boolean z = false;
            boolean z2 = 1 == getLayoutDirection();
            this.f938 = -1;
            this.f941 = -1;
            this.f939 = -1;
            this.f940 = -1;
            this.f942 = this.f905;
            this.f932 = this.f910;
            float f = this.f902;
            this.f933 = f;
            int i10 = this.f894;
            this.f936 = i10;
            int i11 = this.f893;
            this.f937 = i11;
            float f2 = this.f895;
            this.f934 = f2;
            int i12 = this.f879;
            if (z2) {
                if (i12 != -1) {
                    this.f938 = i12;
                } else {
                    int i13 = this.f912;
                    if (i13 != -1) {
                        this.f941 = i13;
                    }
                    i3 = this.f913;
                    if (i3 != -1) {
                        this.f940 = i3;
                        z = true;
                    }
                    i4 = this.f907;
                    if (i4 != -1) {
                        this.f939 = i4;
                        z = true;
                    }
                    i6 = this.f908;
                    if (i6 != Integer.MIN_VALUE) {
                        this.f932 = i6;
                    }
                    i7 = this.O;
                    if (i7 != Integer.MIN_VALUE) {
                        this.f942 = i7;
                    }
                    if (z) {
                        this.f933 = 1.0f - f;
                    }
                    if (this.f915 && this.f918 == 1 && this.f888) {
                        if (f2 == -1.0f) {
                            this.f934 = 1.0f - f2;
                            this.f936 = -1;
                            this.f937 = -1;
                        } else {
                            if (i10 != -1) {
                                this.f937 = i10;
                                this.f936 = -1;
                            } else if (i11 != -1) {
                                this.f936 = i11;
                                this.f937 = -1;
                            }
                            this.f934 = -1.0f;
                        }
                    }
                }
                z = true;
                i3 = this.f913;
                if (i3 != -1) {
                }
                i4 = this.f907;
                if (i4 != -1) {
                }
                i6 = this.f908;
                if (i6 != Integer.MIN_VALUE) {
                }
                i7 = this.O;
                if (i7 != Integer.MIN_VALUE) {
                }
                if (z) {
                }
                if (this.f915) {
                    if (f2 == -1.0f) {
                    }
                }
            } else {
                if (i12 != -1) {
                    this.f940 = i12;
                }
                int i14 = this.f912;
                if (i14 != -1) {
                    this.f939 = i14;
                }
                i3 = this.f913;
                if (i3 != -1) {
                    this.f938 = i3;
                }
                i4 = this.f907;
                if (i4 != -1) {
                    this.f941 = i4;
                }
                int i15 = this.f908;
                if (i15 != Integer.MIN_VALUE) {
                    this.f942 = i15;
                }
                int i16 = this.O;
                if (i16 != Integer.MIN_VALUE) {
                    this.f932 = i16;
                }
            }
            if (i3 == -1 && i4 == -1 && this.f912 == -1 && i12 == -1) {
                int i17 = this.f891;
                if (i17 == -1) {
                    int i18 = this.f892;
                    if (i18 != -1) {
                        this.f941 = i18;
                        if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0) {
                        }
                    }
                    i5 = this.f886;
                    if (i5 == -1) {
                    }
                    ((ViewGroup.MarginLayoutParams) this).leftMargin = i8;
                }
                this.f938 = i17;
                if (((ViewGroup.MarginLayoutParams) this).rightMargin <= 0) {
                }
                i5 = this.f886;
                if (i5 == -1) {
                    this.f939 = i5;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i8 <= 0) {
                        return;
                    }
                } else {
                    int i19 = this.f887;
                    if (i19 == -1) {
                        return;
                    }
                    this.f940 = i19;
                    if (((ViewGroup.MarginLayoutParams) this).leftMargin > 0 || i8 <= 0) {
                        return;
                    }
                }
                ((ViewGroup.MarginLayoutParams) this).leftMargin = i8;
            }
        }

        /* renamed from: ۦۖ۫, reason: contains not printable characters */
        public final void m2202() {
            this.f915 = false;
            this.f916 = true;
            this.f917 = true;
            int i2 = ((ViewGroup.MarginLayoutParams) this).width;
            if (i2 == -2 && this.f919) {
                this.f916 = false;
                if (this.f896 == 0) {
                    this.f896 = 1;
                }
            }
            int i3 = ((ViewGroup.MarginLayoutParams) this).height;
            if (i3 == -2 && this.f922) {
                this.f917 = false;
                if (this.f931 == 0) {
                    this.f931 = 1;
                }
            }
            if (i2 == 0 || i2 == -1) {
                this.f916 = false;
                if (i2 == 0 && this.f896 == 1) {
                    ((ViewGroup.MarginLayoutParams) this).width = -2;
                    this.f919 = true;
                }
            }
            if (i3 == 0 || i3 == -1) {
                this.f917 = false;
                if (i3 == 0 && this.f931 == 1) {
                    ((ViewGroup.MarginLayoutParams) this).height = -2;
                    this.f922 = true;
                }
            }
            if (this.f895 == -1.0f && this.f894 == -1 && this.f893 == -1) {
                return;
            }
            this.f915 = true;
            this.f916 = true;
            this.f917 = true;
            dw dwVar = this.f935;
            if (!(dwVar instanceof ps0)) {
                dwVar = new ps0();
                this.f935 = dwVar;
            }
            ((ps0) dwVar).m8244(this.f918);
        }
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new ew();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new b(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        m2201(attributeSet, 0);
    }

    public ConstraintLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.mChildrenByIds = new SparseArray<>();
        this.mConstraintHelpers = new ArrayList<>(4);
        this.mLayoutWidget = new ew();
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        this.mMaxWidth = Integer.MAX_VALUE;
        this.mMaxHeight = Integer.MAX_VALUE;
        this.mDirtyHierarchy = true;
        this.mOptimizationLevel = 257;
        this.mConstraintSet = null;
        this.mConstraintLayoutSpec = null;
        this.mConstraintSetId = -1;
        this.mDesignIds = new HashMap<>();
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        this.mTempMapIdToWidget = new SparseArray<>();
        this.mMeasurer = new b(this, this);
        this.mOnMeasureWidthMeasureSpec = 0;
        this.mOnMeasureHeightMeasureSpec = 0;
        m2201(attributeSet, i2);
    }

    public static /* synthetic */ vl1 access$000(ConstraintLayout constraintLayout) {
        constraintLayout.getClass();
        return null;
    }

    private int getPaddingWidth() {
        int max = Math.max(0, getPaddingRight()) + Math.max(0, getPaddingLeft());
        int max2 = Math.max(0, getPaddingEnd()) + Math.max(0, getPaddingStart());
        return max2 > 0 ? max2 : max;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, i.me2] */
    public static me2 getSharedValues() {
        me2 me2Var = sSharedValues;
        if (me2Var != null) {
            return me2Var;
        }
        ?? obj = new Object();
        new SparseIntArray();
        obj.f9577 = new HashMap();
        sSharedValues = obj;
        return obj;
    }

    public void addValueModifier(c cVar) {
        ArrayList<c> arrayList = this.mModifiers;
        if (arrayList == null) {
            arrayList = new ArrayList<>();
            this.mModifiers = arrayList;
        }
        arrayList.add(cVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:157:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0159  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x02c4 -> B:80:0x02c5). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void applyConstraintsFromLayoutParams(boolean z, View view, dw dwVar, LayoutParams layoutParams, SparseArray<dw> sparseArray) {
        ConstraintLayout constraintLayout;
        dw dwVar2;
        dw dwVar3;
        float f;
        int i2;
        int i3;
        int i4;
        float f2;
        int i5;
        dw dwVar4;
        int i6;
        dw dwVar5;
        int i7;
        int i8;
        int i9;
        int i10;
        dw dwVar6;
        int i11;
        LayoutParams layoutParams2;
        dw dwVar7;
        int i12;
        int i13;
        float f3;
        int i14;
        int i15;
        float f4;
        int i16;
        float f5;
        dw dwVar8 = dwVar;
        layoutParams.m2202();
        dwVar8.f4695 = view.getVisibility();
        if (layoutParams.f944) {
            dwVar8.f4653 = true;
            dwVar8.f4695 = 8;
        }
        dwVar8.f4697 = view;
        if (view instanceof ConstraintHelper) {
            constraintLayout = this;
            ((ConstraintHelper) view).mo2133(dwVar8, constraintLayout.mLayoutWidget.f5239);
        } else {
            constraintLayout = this;
        }
        if (layoutParams.f915) {
            ps0 ps0Var = (ps0) dwVar8;
            int i17 = layoutParams.f936;
            int i18 = layoutParams.f937;
            float f6 = layoutParams.f934;
            if (f6 != -1.0f) {
                if (f6 <= -1.0f) {
                    return;
                }
                ps0Var.f11804 = f6;
                ps0Var.f11805 = -1;
            } else {
                if (i17 == -1) {
                    if (i18 == -1 || i18 <= -1) {
                        return;
                    }
                    ps0Var.f11804 = -1.0f;
                    ps0Var.f11805 = -1;
                    ps0Var.f11809 = i18;
                    return;
                }
                if (i17 <= -1) {
                    return;
                }
                ps0Var.f11804 = -1.0f;
                ps0Var.f11805 = i17;
            }
            ps0Var.f11809 = -1;
            return;
        }
        int i19 = layoutParams.f939;
        int i20 = layoutParams.f940;
        int i21 = layoutParams.f938;
        int i22 = layoutParams.f941;
        int i23 = layoutParams.f942;
        int i24 = layoutParams.f932;
        float f7 = layoutParams.f933;
        int i25 = layoutParams.f884;
        if (i25 != -1) {
            dw dwVar9 = sparseArray.get(i25);
            if (dwVar9 != null) {
                float f8 = layoutParams.f878;
                f5 = 0.0f;
                dwVar.m4964(7, dwVar9, 7, layoutParams.f877, 0);
                dwVar8 = dwVar;
                dwVar8.f4655 = f8;
            } else {
                f5 = 0.0f;
            }
            dwVar7 = dwVar8;
            layoutParams2 = layoutParams;
            i3 = 1;
            f2 = f5;
            i5 = 2;
            i12 = 5;
            i10 = 3;
        } else {
            if (i19 != -1) {
                dw dwVar10 = sparseArray.get(i19);
                if (dwVar10 != null) {
                    dwVar3 = dwVar10;
                    f = 0.0f;
                    i2 = 2;
                    i3 = 1;
                    f2 = f;
                    i4 = 2;
                    dwVar8.m4964(2, dwVar3, i2, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i23);
                }
                i3 = 1;
                i4 = 2;
                f2 = 0.0f;
            } else {
                if (i20 != -1 && (dwVar2 = sparseArray.get(i20)) != null) {
                    dwVar3 = dwVar2;
                    f = 0.0f;
                    i2 = 4;
                    i3 = 1;
                    f2 = f;
                    i4 = 2;
                    dwVar8.m4964(2, dwVar3, i2, ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin, i23);
                }
                i3 = 1;
                i4 = 2;
                f2 = 0.0f;
            }
            int i26 = i4;
            if (i21 != -1) {
                dw dwVar11 = sparseArray.get(i21);
                if (dwVar11 != null) {
                    dwVar.m4964(4, dwVar11, i26, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i24);
                }
                i5 = i26;
            } else {
                i5 = i26;
                if (i22 != -1 && (dwVar4 = sparseArray.get(i22)) != null) {
                    dwVar.m4964(4, dwVar4, 4, ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, i24);
                }
            }
            int i27 = layoutParams.f889;
            if (i27 != -1) {
                dw dwVar12 = sparseArray.get(i27);
                if (dwVar12 != null) {
                    i6 = 3;
                    dwVar.m4964(3, dwVar12, 3, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f906);
                    i7 = i6;
                    i8 = 5;
                    i9 = layoutParams.f882;
                    if (i9 == -1) {
                        dw dwVar13 = sparseArray.get(i9);
                        if (dwVar13 != null) {
                            dwVar.m4964(i8, dwVar13, i7, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f911);
                        }
                        i10 = i7;
                    } else {
                        i10 = i7;
                        int i28 = layoutParams.f883;
                        if (i28 != -1 && (dwVar6 = sparseArray.get(i28)) != null) {
                            dwVar.m4964(i8, dwVar6, i8, ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, layoutParams.f911);
                        }
                    }
                    int i29 = i8;
                    i11 = layoutParams.f880;
                    if (i11 == -1) {
                        i13 = 6;
                    } else {
                        i11 = layoutParams.f881;
                        if (i11 != -1) {
                            i13 = i10;
                        } else {
                            layoutParams2 = layoutParams;
                            int i30 = layoutParams2.f885;
                            if (i30 != -1) {
                                m2200(dwVar, layoutParams2, sparseArray, i30, i29);
                                dwVar7 = dwVar;
                                i12 = i29;
                                if (f7 >= f2) {
                                    dwVar7.f4701 = f7;
                                }
                                f3 = layoutParams2.f899;
                                if (f3 >= f2) {
                                    dwVar7.f4696 = f3;
                                }
                            }
                            dwVar7 = dwVar;
                            i12 = i29;
                            if (f7 >= f2) {
                            }
                            f3 = layoutParams2.f899;
                            if (f3 >= f2) {
                            }
                        }
                    }
                    layoutParams2 = layoutParams;
                    constraintLayout.m2200(dwVar, layoutParams2, sparseArray, i11, i13);
                    dwVar7 = dwVar;
                    i12 = i29;
                    if (f7 >= f2) {
                    }
                    f3 = layoutParams2.f899;
                    if (f3 >= f2) {
                    }
                } else {
                    i8 = 5;
                    i7 = 3;
                    i9 = layoutParams.f882;
                    if (i9 == -1) {
                    }
                    int i292 = i8;
                    i11 = layoutParams.f880;
                    if (i11 == -1) {
                    }
                    layoutParams2 = layoutParams;
                    constraintLayout.m2200(dwVar, layoutParams2, sparseArray, i11, i13);
                    dwVar7 = dwVar;
                    i12 = i292;
                    if (f7 >= f2) {
                    }
                    f3 = layoutParams2.f899;
                    if (f3 >= f2) {
                    }
                }
            } else {
                i6 = 3;
                int i31 = layoutParams.f890;
                if (i31 != -1 && (dwVar5 = sparseArray.get(i31)) != null) {
                    dwVar.m4964(3, dwVar5, 5, ((ViewGroup.MarginLayoutParams) layoutParams).topMargin, layoutParams.f906);
                    i7 = 3;
                    i8 = 5;
                    i9 = layoutParams.f882;
                    if (i9 == -1) {
                    }
                    int i2922 = i8;
                    i11 = layoutParams.f880;
                    if (i11 == -1) {
                    }
                    layoutParams2 = layoutParams;
                    constraintLayout.m2200(dwVar, layoutParams2, sparseArray, i11, i13);
                    dwVar7 = dwVar;
                    i12 = i2922;
                    if (f7 >= f2) {
                    }
                    f3 = layoutParams2.f899;
                    if (f3 >= f2) {
                    }
                }
                i7 = i6;
                i8 = 5;
                i9 = layoutParams.f882;
                if (i9 == -1) {
                }
                int i29222 = i8;
                i11 = layoutParams.f880;
                if (i11 == -1) {
                }
                layoutParams2 = layoutParams;
                constraintLayout.m2200(dwVar, layoutParams2, sparseArray, i11, i13);
                dwVar7 = dwVar;
                i12 = i29222;
                if (f7 >= f2) {
                }
                f3 = layoutParams2.f899;
                if (f3 >= f2) {
                }
            }
        }
        if (z && ((i16 = layoutParams2.f928) != -1 || layoutParams2.f920 != -1)) {
            int i32 = layoutParams2.f920;
            dwVar7.f4670 = i16;
            dwVar7.f4671 = i32;
        }
        boolean z2 = layoutParams2.f916;
        cw cwVar = cw.f3899;
        cw cwVar2 = cw.f3898;
        cw cwVar3 = cw.f3900;
        cw cwVar4 = cw.f3901;
        if (z2) {
            dwVar7.m4977(cwVar2);
            dwVar7.m4975(((ViewGroup.MarginLayoutParams) layoutParams2).width);
            if (((ViewGroup.MarginLayoutParams) layoutParams2).width == -2) {
                dwVar7.m4977(cwVar);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).width == -1) {
            if (layoutParams2.f919) {
                dwVar7.m4977(cwVar4);
            } else {
                dwVar7.m4977(cwVar3);
            }
            dwVar7.mo4951(i5).f4624 = ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin;
            dwVar7.mo4951(4).f4624 = ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin;
        } else {
            dwVar7.m4977(cwVar4);
            dwVar7.m4975(0);
        }
        if (layoutParams2.f917) {
            dwVar7.m4974(cwVar2);
            dwVar7.m4978(((ViewGroup.MarginLayoutParams) layoutParams2).height);
            if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -2) {
                dwVar7.m4974(cwVar);
            }
        } else if (((ViewGroup.MarginLayoutParams) layoutParams2).height == -1) {
            if (layoutParams2.f922) {
                dwVar7.m4974(cwVar4);
            } else {
                dwVar7.m4974(cwVar3);
            }
            dwVar7.mo4951(i10).f4624 = ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin;
            dwVar7.mo4951(i12).f4624 = ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin;
        } else {
            dwVar7.m4974(cwVar4);
            dwVar7.m4978(0);
        }
        String str = layoutParams2.f900;
        if (str == null || str.length() == 0) {
            dwVar7.f4677 = f2;
        } else {
            int length = str.length();
            int indexOf = str.indexOf(44);
            if (indexOf <= 0 || indexOf >= length - 1) {
                i14 = -1;
                i15 = 0;
            } else {
                String substring = str.substring(0, indexOf);
                i14 = substring.equalsIgnoreCase("W") ? 0 : substring.equalsIgnoreCase(DataUsageInfo.HOUR) ? i3 : -1;
                i15 = indexOf + 1;
            }
            int indexOf2 = str.indexOf(58);
            if (indexOf2 < 0 || indexOf2 >= length - 1) {
                String substring2 = str.substring(i15);
                if (substring2.length() > 0) {
                    f4 = Float.parseFloat(substring2);
                }
                f4 = f2;
            } else {
                String substring3 = str.substring(i15, indexOf2);
                String substring4 = str.substring(indexOf2 + 1);
                if (substring3.length() > 0 && substring4.length() > 0) {
                    float parseFloat = Float.parseFloat(substring3);
                    float parseFloat2 = Float.parseFloat(substring4);
                    if (parseFloat > f2 && parseFloat2 > f2) {
                        f4 = i14 == i3 ? Math.abs(parseFloat2 / parseFloat) : Math.abs(parseFloat / parseFloat2);
                    }
                }
                f4 = f2;
            }
            if (f4 > f2) {
                dwVar7.f4677 = f4;
                dwVar7.f4675 = i14;
            }
        }
        float f9 = layoutParams2.f903;
        float[] fArr = dwVar7.f4693;
        fArr[0] = f9;
        fArr[1] = layoutParams2.f904;
        dwVar7.f4689 = layoutParams2.f897;
        dwVar7.f4690 = layoutParams2.f898;
        int i33 = layoutParams2.f921;
        if (i33 >= 0 && i33 <= 3) {
            dwVar7.f4631 = i33;
        }
        int i34 = layoutParams2.f896;
        int i35 = layoutParams2.f930;
        int i36 = layoutParams2.f926;
        float f10 = layoutParams2.f929;
        dwVar7.f4632 = i34;
        dwVar7.f4667 = i35;
        if (i36 == Integer.MAX_VALUE) {
            i36 = 0;
        }
        dwVar7.f4661 = i36;
        dwVar7.f4659 = f10;
        if (f10 > f2 && f10 < 1.0f && i34 == 0) {
            dwVar7.f4632 = 2;
        }
        int i37 = layoutParams2.f931;
        int i38 = layoutParams2.f925;
        int i39 = layoutParams2.f924;
        float f11 = layoutParams2.f927;
        dwVar7.f4633 = i37;
        dwVar7.f4660 = i38;
        dwVar7.f4664 = i39 != Integer.MAX_VALUE ? i39 : 0;
        dwVar7.f4665 = f11;
        if (f11 <= f2 || f11 >= 1.0f || i37 != 0) {
            return;
        }
        dwVar7.f4633 = 2;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        Object tag;
        int size;
        ArrayList<ConstraintHelper> arrayList = this.mConstraintHelpers;
        if (arrayList != null && (size = arrayList.size()) > 0) {
            for (int i2 = 0; i2 < size; i2++) {
                this.mConstraintHelpers.get(i2).mo2149(this);
            }
        }
        super.dispatchDraw(canvas);
        if (isInEditMode()) {
            float width = getWidth();
            float height = getHeight();
            int childCount = getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() != 8 && (tag = childAt.getTag()) != null && (tag instanceof String)) {
                    String[] split = ((String) tag).split(",");
                    if (split.length == 4) {
                        int parseInt = Integer.parseInt(split[0]);
                        int parseInt2 = Integer.parseInt(split[1]);
                        int parseInt3 = Integer.parseInt(split[2]);
                        int i4 = (int) ((parseInt / 1080.0f) * width);
                        int i5 = (int) ((parseInt2 / 1920.0f) * height);
                        Paint paint = new Paint();
                        paint.setColor(-65536);
                        float f = i4;
                        float f2 = i5;
                        float f3 = i4 + ((int) ((parseInt3 / 1080.0f) * width));
                        canvas.drawLine(f, f2, f3, f2, paint);
                        float parseInt4 = i5 + ((int) ((Integer.parseInt(split[3]) / 1920.0f) * height));
                        canvas.drawLine(f3, f2, f3, parseInt4, paint);
                        canvas.drawLine(f3, parseInt4, f, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f, f2, paint);
                        paint.setColor(-16711936);
                        canvas.drawLine(f, f2, f3, parseInt4, paint);
                        canvas.drawLine(f, parseInt4, f3, f2, paint);
                    }
                }
            }
        }
    }

    public boolean dynamicUpdateConstraints(int i2, int i3) {
        Iterator it;
        if (this.mModifiers != null) {
            View.MeasureSpec.getSize(i2);
            View.MeasureSpec.getSize(i3);
            Iterator<c> it2 = this.mModifiers.iterator();
            do {
                if (it2.hasNext()) {
                    if (it2.next() == null) {
                        it = this.mLayoutWidget.f5226.iterator();
                    } else {
                        mw.m7332();
                    }
                }
            } while (!it.hasNext());
            View view = ((dw) it.next()).f4697;
            view.getId();
            throw null;
        }
        return false;
    }

    public void fillMetrics(vl1 vl1Var) {
        this.mLayoutWidget.f5240.getClass();
    }

    @Override // android.view.View
    public void forceLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.forceLayout();
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.ViewGroup
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public Object getDesignInformation(int i2, Object obj) {
        if (i2 == 0 && (obj instanceof String)) {
            String str = (String) obj;
            HashMap<String, Integer> hashMap = this.mDesignIds;
            if (hashMap != null && hashMap.containsKey(str)) {
                return this.mDesignIds.get(str);
            }
        }
        return null;
    }

    public int getMaxHeight() {
        return this.mMaxHeight;
    }

    public int getMaxWidth() {
        return this.mMaxWidth;
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public int getOptimizationLevel() {
        return this.mLayoutWidget.f5237;
    }

    public String getSceneString() {
        int id;
        StringBuilder sb = new StringBuilder();
        ew ewVar = this.mLayoutWidget;
        if (ewVar.f4644 == null) {
            int id2 = getId();
            if (id2 != -1) {
                String resourceEntryName = getContext().getResources().getResourceEntryName(id2);
                ew ewVar2 = this.mLayoutWidget;
                ewVar2.f4644 = resourceEntryName;
                ewVar = ewVar2;
            } else {
                ewVar = this.mLayoutWidget;
                ewVar.f4644 = "parent";
            }
        }
        if (ewVar.f4699 == null) {
            ewVar.f4699 = ewVar.f4644;
        }
        Iterator it = ewVar.f5226.iterator();
        while (it.hasNext()) {
            dw dwVar = (dw) it.next();
            View view = dwVar.f4697;
            if (view != null) {
                if (dwVar.f4644 == null && (id = view.getId()) != -1) {
                    dwVar.f4644 = getContext().getResources().getResourceEntryName(id);
                }
                if (dwVar.f4699 == null) {
                    dwVar.f4699 = dwVar.f4644;
                }
            }
        }
        this.mLayoutWidget.mo4946(sb);
        return sb.toString();
    }

    public View getViewById(int i2) {
        return this.mChildrenByIds.get(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0020, code lost:
    
        if ((r2.getLayoutParams() instanceof androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final dw getViewWidget(View view) {
        if (view == this) {
            return this.mLayoutWidget;
        }
        if (view != null) {
            if (!(view.getLayoutParams() instanceof LayoutParams)) {
                view.setLayoutParams(generateLayoutParams(view.getLayoutParams()));
            }
            return ((LayoutParams) view.getLayoutParams()).f935;
        }
        return null;
    }

    public boolean isRtl() {
        return (getContext().getApplicationInfo().flags & 4194304) != 0 && 1 == getLayoutDirection();
    }

    public void loadLayoutDescription(int i2) {
        if (i2 != 0) {
            try {
                this.mConstraintLayoutSpec = new iv(getContext(), this, i2);
                return;
            } catch (Resources.NotFoundException unused) {
            }
        }
        this.mConstraintLayoutSpec = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        View content;
        int childCount = getChildCount();
        boolean isInEditMode = isInEditMode();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
            dw dwVar = layoutParams.f935;
            if ((childAt.getVisibility() != 8 || layoutParams.f915 || layoutParams.f943 || isInEditMode) && !layoutParams.f944) {
                int m4941 = dwVar.m4941();
                int m4971 = dwVar.m4971();
                int m4940 = dwVar.m4940() + m4941;
                int m4945 = dwVar.m4945() + m4971;
                childAt.layout(m4941, m4971, m4940, m4945);
                if ((childAt instanceof Placeholder) && (content = ((Placeholder) childAt).getContent()) != null) {
                    content.setVisibility(0);
                    content.layout(m4941, m4971, m4940, m4945);
                }
            }
        }
        int size = this.mConstraintHelpers.size();
        if (size > 0) {
            for (int i7 = 0; i7 < size; i7++) {
                this.mConstraintHelpers.get(i7).mo2148();
            }
        }
    }

    @Override // android.view.View
    public void onMeasure(int i2, int i3) {
        boolean z;
        String str;
        int m2197;
        String resourceName;
        int id;
        dw dwVar;
        boolean dynamicUpdateConstraints = this.mDirtyHierarchy | dynamicUpdateConstraints(i2, i3);
        this.mDirtyHierarchy = dynamicUpdateConstraints;
        int i4 = 0;
        if (!dynamicUpdateConstraints) {
            int childCount = getChildCount();
            int i5 = 0;
            while (true) {
                if (i5 >= childCount) {
                    break;
                }
                if (getChildAt(i5).isLayoutRequested()) {
                    this.mDirtyHierarchy = true;
                    break;
                }
                i5++;
            }
        }
        this.mOnMeasureWidthMeasureSpec = i2;
        this.mOnMeasureHeightMeasureSpec = i3;
        this.mLayoutWidget.f5239 = isRtl();
        if (this.mDirtyHierarchy) {
            this.mDirtyHierarchy = false;
            int childCount2 = getChildCount();
            int i6 = 0;
            while (true) {
                if (i6 >= childCount2) {
                    z = false;
                    break;
                } else {
                    if (getChildAt(i6).isLayoutRequested()) {
                        z = true;
                        break;
                    }
                    i6++;
                }
            }
            if (z) {
                boolean isInEditMode = isInEditMode();
                int childCount3 = getChildCount();
                for (int i7 = 0; i7 < childCount3; i7++) {
                    dw viewWidget = getViewWidget(getChildAt(i7));
                    if (viewWidget != null) {
                        viewWidget.mo4962();
                    }
                }
                Object obj = null;
                if (isInEditMode) {
                    for (int i8 = 0; i8 < childCount3; i8++) {
                        View childAt = getChildAt(i8);
                        try {
                            resourceName = getResources().getResourceName(childAt.getId());
                            setDesignInformation(0, resourceName, Integer.valueOf(childAt.getId()));
                            int indexOf = resourceName.indexOf(47);
                            if (indexOf != -1) {
                                resourceName = resourceName.substring(indexOf + 1);
                            }
                            id = childAt.getId();
                        } catch (Resources.NotFoundException unused) {
                        }
                        if (id != 0) {
                            View view = this.mChildrenByIds.get(id);
                            if (view == null && (view = findViewById(id)) != null && view != this && view.getParent() == this) {
                                onViewAdded(view);
                            }
                            if (view != this) {
                                dwVar = view == null ? null : ((LayoutParams) view.getLayoutParams()).f935;
                                dwVar.f4699 = resourceName;
                            }
                        }
                        dwVar = this.mLayoutWidget;
                        dwVar.f4699 = resourceName;
                    }
                }
                if (this.mConstraintSetId != -1) {
                    for (int i9 = 0; i9 < childCount3; i9++) {
                        View childAt2 = getChildAt(i9);
                        if (childAt2.getId() == this.mConstraintSetId && (childAt2 instanceof Constraints)) {
                            this.mConstraintSet = ((Constraints) childAt2).getConstraintSet();
                        }
                    }
                }
                e eVar = this.mConstraintSet;
                if (eVar != null) {
                    eVar.m2225(this);
                }
                this.mLayoutWidget.f5226.clear();
                int size = this.mConstraintHelpers.size();
                if (size > 0) {
                    int i10 = 0;
                    while (i10 < size) {
                        ConstraintHelper constraintHelper = this.mConstraintHelpers.get(i10);
                        HashMap hashMap = constraintHelper.f876;
                        if (constraintHelper.isInEditMode()) {
                            constraintHelper.setIds(constraintHelper.f869);
                        }
                        kt0 kt0Var = constraintHelper.f873;
                        if (kt0Var != null) {
                            kt0Var.f8571 = i4;
                            Arrays.fill(kt0Var.f8570, obj);
                            for (int i11 = i4; i11 < constraintHelper.f872; i11++) {
                                int i12 = constraintHelper.f871[i11];
                                View viewById = getViewById(i12);
                                if (viewById == null && (m2197 = constraintHelper.m2197(this, (str = (String) hashMap.get(Integer.valueOf(i12))))) != 0) {
                                    constraintHelper.f871[i11] = m2197;
                                    hashMap.put(Integer.valueOf(m2197), str);
                                    viewById = getViewById(m2197);
                                }
                                View view2 = viewById;
                                if (view2 != null) {
                                    constraintHelper.f873.m6627(getViewWidget(view2));
                                }
                            }
                            constraintHelper.f873.mo6081();
                        }
                        i10++;
                        i4 = 0;
                        obj = null;
                    }
                }
                for (int i13 = 0; i13 < childCount3; i13++) {
                    View childAt3 = getChildAt(i13);
                    if (childAt3 instanceof Placeholder) {
                        Placeholder placeholder = (Placeholder) childAt3;
                        if (placeholder.f960 == -1 && !placeholder.isInEditMode()) {
                            placeholder.setVisibility(placeholder.f962);
                        }
                        View findViewById = findViewById(placeholder.f960);
                        placeholder.f961 = findViewById;
                        if (findViewById != null) {
                            ((LayoutParams) findViewById.getLayoutParams()).f944 = true;
                            placeholder.f961.setVisibility(0);
                            placeholder.setVisibility(0);
                        }
                    }
                }
                this.mTempMapIdToWidget.clear();
                this.mTempMapIdToWidget.put(0, this.mLayoutWidget);
                this.mTempMapIdToWidget.put(getId(), this.mLayoutWidget);
                for (int i14 = 0; i14 < childCount3; i14++) {
                    View childAt4 = getChildAt(i14);
                    this.mTempMapIdToWidget.put(childAt4.getId(), getViewWidget(childAt4));
                }
                for (int i15 = 0; i15 < childCount3; i15++) {
                    View childAt5 = getChildAt(i15);
                    dw viewWidget2 = getViewWidget(childAt5);
                    if (viewWidget2 != null) {
                        LayoutParams layoutParams = (LayoutParams) childAt5.getLayoutParams();
                        ew ewVar = this.mLayoutWidget;
                        ewVar.f5226.add(viewWidget2);
                        dw dwVar2 = viewWidget2.f4672;
                        if (dwVar2 != null) {
                            ((ew) dwVar2).f5226.remove(viewWidget2);
                            viewWidget2.mo4962();
                        }
                        viewWidget2.f4672 = ewVar;
                        applyConstraintsFromLayoutParams(isInEditMode, childAt5, viewWidget2, layoutParams, this.mTempMapIdToWidget);
                    }
                }
            }
            if (z) {
                ew ewVar2 = this.mLayoutWidget;
                ewVar2.f5227.m9278(ewVar2);
            }
        }
        this.mLayoutWidget.f5240.getClass();
        resolveSystem(this.mLayoutWidget, this.mOptimizationLevel, i2, i3);
        int m4940 = this.mLayoutWidget.m4940();
        int m4945 = this.mLayoutWidget.m4945();
        ew ewVar3 = this.mLayoutWidget;
        resolveMeasuredDimension(i2, i3, m4940, m4945, ewVar3.f5228, ewVar3.f5229);
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        dw viewWidget = getViewWidget(view);
        if ((view instanceof Guideline) && !(viewWidget instanceof ps0)) {
            LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
            ps0 ps0Var = new ps0();
            layoutParams.f935 = ps0Var;
            layoutParams.f915 = true;
            ps0Var.m8244(layoutParams.f918);
        }
        if (view instanceof ConstraintHelper) {
            ConstraintHelper constraintHelper = (ConstraintHelper) view;
            constraintHelper.m2191();
            ((LayoutParams) view.getLayoutParams()).f943 = true;
            if (!this.mConstraintHelpers.contains(constraintHelper)) {
                this.mConstraintHelpers.add(constraintHelper);
            }
        }
        this.mChildrenByIds.put(view.getId(), view);
        this.mDirtyHierarchy = true;
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        this.mChildrenByIds.remove(view.getId());
        dw viewWidget = getViewWidget(view);
        this.mLayoutWidget.f5226.remove(viewWidget);
        viewWidget.mo4962();
        this.mConstraintHelpers.remove(view);
        this.mDirtyHierarchy = true;
    }

    public void parseLayoutDescription(int i2) {
        this.mConstraintLayoutSpec = new iv(getContext(), this, i2);
    }

    public void removeValueModifier(c cVar) {
        if (cVar != null) {
            this.mModifiers.remove(cVar);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        this.mDirtyHierarchy = true;
        this.mLastMeasureWidth = -1;
        this.mLastMeasureHeight = -1;
        this.mLastMeasureWidthSize = -1;
        this.mLastMeasureHeightSize = -1;
        this.mLastMeasureWidthMode = 0;
        this.mLastMeasureHeightMode = 0;
        super.requestLayout();
    }

    public void resolveMeasuredDimension(int i2, int i3, int i4, int i5, boolean z, boolean z2) {
        b bVar = this.mMeasurer;
        int i6 = bVar.f970;
        int resolveSizeAndState = View.resolveSizeAndState(i4 + bVar.f972, i2, 0);
        int resolveSizeAndState2 = View.resolveSizeAndState(i5 + i6, i3, 0);
        int i7 = resolveSizeAndState & FlexItem.MAX_SIZE;
        int i8 = resolveSizeAndState2 & FlexItem.MAX_SIZE;
        int min = Math.min(this.mMaxWidth, i7);
        int min2 = Math.min(this.mMaxHeight, i8);
        if (z) {
            min |= 16777216;
        }
        if (z2) {
            min2 |= 16777216;
        }
        setMeasuredDimension(min, min2);
        this.mLastMeasureWidth = min;
        this.mLastMeasureHeight = min2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:378:0x005e, code lost:
    
        if (isRtl() == false) goto L8;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03a7  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x04b9  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0396  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0127  */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r30v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void resolveSystem(ew ewVar, int i2, int i3, int i4) {
        boolean z;
        boolean z2;
        boolean z3;
        ?? r30;
        boolean z4;
        ew ewVar2;
        ArrayList arrayList;
        int i5;
        boolean z5;
        int i6;
        int size;
        int i7;
        int i8;
        sg sgVar;
        boolean z6;
        sg sgVar2;
        boolean z7;
        ot0 ot0Var;
        b53 b53Var;
        boolean z8;
        int i9;
        int i10;
        ArrayList arrayList2;
        int i11;
        int i12;
        boolean z9;
        boolean z10;
        int mode = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int mode2 = View.MeasureSpec.getMode(i4);
        int size3 = View.MeasureSpec.getSize(i4);
        int max = Math.max(0, getPaddingTop());
        int max2 = Math.max(0, getPaddingBottom());
        int i13 = max + max2;
        int paddingWidth = getPaddingWidth();
        b bVar = this.mMeasurer;
        bVar.f975 = max;
        bVar.f977 = max2;
        bVar.f972 = paddingWidth;
        bVar.f970 = i13;
        bVar.f971 = i3;
        bVar.f973 = i4;
        int max3 = Math.max(0, getPaddingStart());
        int max4 = Math.max(0, getPaddingEnd());
        if (max3 <= 0 && max4 <= 0) {
            max3 = Math.max(0, getPaddingLeft());
        }
        max4 = max3;
        int i14 = size2 - paddingWidth;
        int i15 = size3 - i13;
        setSelfDimensionBehaviour(ewVar, mode, i14, mode2, i15);
        ewVar.f5244 = max4;
        c30 c30Var = ewVar.f5245;
        ewVar.f5243 = max;
        t80 t80Var = ewVar.f5227;
        ew ewVar3 = (ew) t80Var.f13864;
        ArrayList arrayList3 = (ArrayList) t80Var.f13863;
        sg sgVar3 = ewVar.f5242;
        int size4 = ewVar.f5226.size();
        int m4940 = ewVar.m4940();
        int m4945 = ewVar.m4945();
        boolean m3769 = bd3.m3769(i2, 128);
        boolean z11 = false;
        sg sgVar4 = sgVar3;
        boolean z12 = m3769 || bd3.m3769(i2, 64);
        cw cwVar = cw.f3901;
        if (z12) {
            int i16 = 0;
            z = true;
            r30 = 1;
            while (true) {
                z2 = z12;
                if (i16 >= size4) {
                    break;
                }
                dw dwVar = (dw) ewVar.f5226.get(i16);
                int i17 = i16;
                cw[] cwVarArr = dwVar.f4674;
                boolean z13 = (cwVarArr[0] == cwVar) && (cwVarArr[1] == cwVar) && dwVar.f4677 > 0.0f;
                if ((!dwVar.m4969() || !z13) && ((!dwVar.m4970() || !z13) && !(dwVar instanceof i93) && !dwVar.m4969() && !dwVar.m4970())) {
                    i16 = i17 + 1;
                    z12 = z2;
                }
            }
            z3 = false;
            z4 = z3 & (((mode == 1073741824 || mode2 != 1073741824) && !m3769) ? false : r30);
            cw cwVar2 = cw.f3899;
            cw cwVar3 = cw.f3898;
            if (z4) {
                ewVar2 = ewVar3;
                arrayList = arrayList3;
                i5 = m4940;
                z5 = false;
                i6 = 0;
            } else {
                int min = Math.min(ewVar.f4663[0], i14);
                int min2 = Math.min(ewVar.f4663[r30], i15);
                int i18 = 1073741824;
                if (mode == 1073741824) {
                    if (ewVar.m4940() != min) {
                        ewVar.m4975(min);
                        z8 = r30;
                        c30Var.f3546 = z8;
                    } else {
                        z8 = r30;
                    }
                    i18 = 1073741824;
                } else {
                    z8 = r30;
                }
                if (mode2 == i18) {
                    if (ewVar.m4945() != min2) {
                        ewVar.m4978(min2);
                        c30Var.f3546 = z8;
                    }
                    i18 = 1073741824;
                }
                if (mode == i18 && mode2 == i18) {
                    ArrayList arrayList4 = (ArrayList) c30Var.f3541;
                    ew ewVar4 = (ew) c30Var.f3542;
                    if (c30Var.f3546 || c30Var.f3548) {
                        Iterator it = ewVar4.f5226.iterator();
                        while (it.hasNext()) {
                            ArrayList arrayList5 = arrayList4;
                            dw dwVar2 = (dw) it.next();
                            dwVar2.m4950();
                            dwVar2.f4648 = z11;
                            dwVar2.f4642.m7756();
                            dwVar2.f4640.m3661();
                            it = it;
                            arrayList4 = arrayList5;
                            z11 = false;
                        }
                        arrayList2 = arrayList4;
                        ewVar4.m4950();
                        i11 = 0;
                        ewVar4.f4648 = false;
                        ewVar4.f4642.m7756();
                        ewVar4.f4640.m3661();
                        c30Var.f3548 = false;
                    } else {
                        arrayList2 = arrayList4;
                        i11 = 0;
                    }
                    c30Var.m3900((ew) c30Var.f3540);
                    ewVar4.f4670 = i11;
                    ewVar4.f4671 = i11;
                    cw m4944 = ewVar4.m4944(i11);
                    arrayList = arrayList3;
                    cw m49442 = ewVar4.m4944(1);
                    if (c30Var.f3546) {
                        c30Var.m3902();
                    }
                    int m4941 = ewVar4.m4941();
                    ewVar2 = ewVar3;
                    int m4971 = ewVar4.m4971();
                    i5 = m4940;
                    ewVar4.f4642.f16168.mo4196(m4941);
                    ewVar4.f4640.f16168.mo4196(m4971);
                    c30Var.m3899();
                    if (m4944 == cwVar2 || m49442 == cwVar2) {
                        if (m3769) {
                            Iterator it2 = arrayList2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (!((xa3) it2.next()).mo3662()) {
                                        m3769 = false;
                                        break;
                                    }
                                } else {
                                    break;
                                }
                            }
                        }
                        if (m3769 && m4944 == cwVar2) {
                            ewVar4.m4977(cwVar3);
                            i12 = m4971;
                            ewVar4.m4975(c30Var.m3898(ewVar4, 0));
                            ewVar4.f4642.f16162.mo4196(ewVar4.m4940());
                        } else {
                            i12 = m4971;
                        }
                        if (m3769 && m49442 == cwVar2) {
                            ewVar4.m4974(cwVar3);
                            ewVar4.m4978(c30Var.m3898(ewVar4, 1));
                            ewVar4.f4640.f16162.mo4196(ewVar4.m4945());
                        }
                    } else {
                        i12 = m4971;
                    }
                    cw cwVar4 = ewVar4.f4674[0];
                    cw cwVar5 = cw.f3900;
                    if (cwVar4 == cwVar3 || cwVar4 == cwVar5) {
                        int m49402 = ewVar4.m4940() + m4941;
                        ewVar4.f4642.f16165.mo4196(m49402);
                        ewVar4.f4642.f16162.mo4196(m49402 - m4941);
                        c30Var.m3899();
                        cw cwVar6 = ewVar4.f4674[1];
                        if (cwVar6 == cwVar3 || cwVar6 == cwVar5) {
                            int m49452 = ewVar4.m4945() + i12;
                            ewVar4.f4640.f16165.mo4196(m49452);
                            ewVar4.f4640.f16162.mo4196(m49452 - i12);
                        }
                        c30Var.m3899();
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    Iterator it3 = arrayList2.iterator();
                    while (it3.hasNext()) {
                        xa3 xa3Var = (xa3) it3.next();
                        if (xa3Var.f16169 != ewVar4 || xa3Var.f16167) {
                            xa3Var.mo3663();
                        }
                    }
                    Iterator it4 = arrayList2.iterator();
                    while (it4.hasNext()) {
                        xa3 xa3Var2 = (xa3) it4.next();
                        if (z9 || xa3Var2.f16169 != ewVar4) {
                            if (!xa3Var2.f16168.f4034 || ((!xa3Var2.f16165.f4034 && !(xa3Var2 instanceof qs0)) || (!xa3Var2.f16162.f4034 && !(xa3Var2 instanceof no) && !(xa3Var2 instanceof qs0)))) {
                                z10 = false;
                                break;
                            }
                        }
                    }
                    z10 = true;
                    ewVar4.m4977(m4944);
                    ewVar4.m4974(m49442);
                    z5 = z10;
                    i10 = 1073741824;
                    i6 = 2;
                } else {
                    ewVar2 = ewVar3;
                    arrayList = arrayList3;
                    i5 = m4940;
                    ew ewVar5 = (ew) c30Var.f3542;
                    if (c30Var.f3546) {
                        Iterator it5 = ewVar5.f5226.iterator();
                        while (it5.hasNext()) {
                            dw dwVar3 = (dw) it5.next();
                            dwVar3.m4950();
                            dwVar3.f4648 = false;
                            ot0 ot0Var2 = dwVar3.f4642;
                            ot0Var2.f16162.f4034 = false;
                            ot0Var2.f16167 = false;
                            ot0Var2.m7756();
                            b53 b53Var2 = dwVar3.f4640;
                            b53Var2.f16162.f4034 = false;
                            b53Var2.f16167 = false;
                            b53Var2.m3661();
                        }
                        i9 = 0;
                        ewVar5.m4950();
                        ewVar5.f4648 = false;
                        ot0 ot0Var3 = ewVar5.f4642;
                        ot0Var3.f16162.f4034 = false;
                        ot0Var3.f16167 = false;
                        ot0Var3.m7756();
                        b53 b53Var3 = ewVar5.f4640;
                        b53Var3.f16162.f4034 = false;
                        b53Var3.f16167 = false;
                        b53Var3.m3661();
                        c30Var.m3902();
                    } else {
                        i9 = 0;
                    }
                    c30Var.m3900((ew) c30Var.f3540);
                    ewVar5.f4670 = i9;
                    ewVar5.f4671 = i9;
                    ewVar5.f4642.f16168.mo4196(i9);
                    ewVar5.f4640.f16168.mo4196(i9);
                    i10 = 1073741824;
                    if (mode == 1073741824) {
                        z5 = ewVar.m5214(i9, m3769);
                        i6 = 1;
                    } else {
                        z5 = true;
                        i6 = 0;
                    }
                    if (mode2 == 1073741824) {
                        z5 &= ewVar.m5214(1, m3769);
                        i6++;
                    }
                }
                if (z5) {
                    ewVar.mo4973(mode == i10, mode2 == i10);
                }
            }
            if (z5 || i6 != 2) {
                int i19 = ewVar.f5237;
                if (size4 > 0) {
                    int size5 = ewVar.f5226.size();
                    boolean m5215 = ewVar.m5215(64);
                    sg sgVar5 = ewVar.f5242;
                    for (int i20 = 0; i20 < size5; i20++) {
                        dw dwVar4 = (dw) ewVar.f5226.get(i20);
                        if (!(dwVar4 instanceof ps0) && !(dwVar4 instanceof gg) && !dwVar4.f4654 && (!m5215 || (ot0Var = dwVar4.f4642) == null || (b53Var = dwVar4.f4640) == null || !ot0Var.f16162.f4034 || !b53Var.f16162.f4034)) {
                            cw m49443 = dwVar4.m4944(0);
                            cw m49444 = dwVar4.m4944(1);
                            boolean z14 = m49443 == cwVar && dwVar4.f4632 != 1 && m49444 == cwVar && dwVar4.f4633 != 1;
                            if (!z14 && ewVar.m5215(1) && !(dwVar4 instanceof i93)) {
                                if (m49443 == cwVar && dwVar4.f4632 == 0 && m49444 != cwVar && !dwVar4.m4969()) {
                                    z14 = true;
                                }
                                if (m49444 == cwVar && dwVar4.f4633 == 0 && m49443 != cwVar && !dwVar4.m4969()) {
                                    z14 = true;
                                }
                                if ((m49443 == cwVar || m49444 == cwVar) && dwVar4.f4677 > 0.0f) {
                                    z14 = true;
                                }
                            }
                            if (!z14) {
                                t80Var.m9274(0, sgVar5, dwVar4);
                            }
                        }
                    }
                    ConstraintLayout constraintLayout = ((b) sgVar5).f976;
                    int childCount = constraintLayout.getChildCount();
                    for (int i21 = 0; i21 < childCount; i21++) {
                        View childAt = constraintLayout.getChildAt(i21);
                        if (childAt instanceof Placeholder) {
                            Placeholder placeholder = (Placeholder) childAt;
                            if (placeholder.f961 != null) {
                                LayoutParams layoutParams = (LayoutParams) placeholder.getLayoutParams();
                                LayoutParams layoutParams2 = (LayoutParams) placeholder.f961.getLayoutParams();
                                dw dwVar5 = layoutParams2.f935;
                                dwVar5.f4695 = 0;
                                dw dwVar6 = layoutParams.f935;
                                if (dwVar6.f4674[0] != cwVar3) {
                                    dwVar6.m4975(dwVar5.m4940());
                                }
                                dw dwVar7 = layoutParams.f935;
                                if (dwVar7.f4674[1] != cwVar3) {
                                    dwVar7.m4978(layoutParams2.f935.m4945());
                                }
                                layoutParams2.f935.f4695 = 8;
                            }
                        }
                    }
                    int size6 = constraintLayout.mConstraintHelpers.size();
                    if (size6 > 0) {
                        for (int i22 = 0; i22 < size6; i22++) {
                            ((ConstraintHelper) constraintLayout.mConstraintHelpers.get(i22)).getClass();
                        }
                    }
                }
                t80Var.m9278(ewVar);
                size = arrayList.size();
                int i23 = i5;
                if (size4 > 0) {
                    t80Var.m9280(ewVar, 0, i23, m4945);
                }
                if (size > 0) {
                    cw[] cwVarArr2 = ewVar.f4674;
                    boolean z15 = cwVarArr2[0] == cwVar2;
                    boolean z16 = cwVarArr2[1] == cwVar2;
                    ew ewVar6 = ewVar2;
                    int max5 = Math.max(ewVar.m4940(), ewVar6.f4669);
                    int max6 = Math.max(ewVar.m4945(), ewVar6.f4700);
                    int i24 = 0;
                    boolean z17 = false;
                    while (i24 < size) {
                        ArrayList arrayList6 = arrayList;
                        dw dwVar8 = (dw) arrayList6.get(i24);
                        if (dwVar8 instanceof i93) {
                            int m49403 = dwVar8.m4940();
                            int m49453 = dwVar8.m4945();
                            z6 = z16;
                            sgVar2 = sgVar4;
                            z7 = z15;
                            boolean m9274 = z17 | t80Var.m9274(1, sgVar2, dwVar8);
                            int m49404 = dwVar8.m4940();
                            boolean z18 = m9274;
                            int m49454 = dwVar8.m4945();
                            if (m49404 != m49403) {
                                dwVar8.m4975(m49404);
                                if (z7 && dwVar8.m4941() + dwVar8.f4673 > max5) {
                                    max5 = Math.max(max5, dwVar8.mo4951(4).m4926() + dwVar8.m4941() + dwVar8.f4673);
                                }
                                z18 = true;
                            }
                            if (m49454 != m49453) {
                                dwVar8.m4978(m49454);
                                if (z6 && dwVar8.m4971() + dwVar8.f4676 > max6) {
                                    max6 = Math.max(max6, dwVar8.mo4951(5).m4926() + dwVar8.m4971() + dwVar8.f4676);
                                }
                                z18 = true;
                            }
                            z17 = z18 | ((i93) dwVar8).f7114;
                        } else {
                            z6 = z16;
                            sgVar2 = sgVar4;
                            z7 = z15;
                        }
                        i24++;
                        z15 = z7;
                        sgVar4 = sgVar2;
                        arrayList = arrayList6;
                        z16 = z6;
                    }
                    boolean z19 = z16;
                    ArrayList arrayList7 = arrayList;
                    sg sgVar6 = sgVar4;
                    boolean z20 = z15;
                    int i25 = 0;
                    for (int i26 = 2; i25 < i26; i26 = 2) {
                        int i27 = 0;
                        while (i27 < size) {
                            dw dwVar9 = (dw) arrayList7.get(i27);
                            if (((dwVar9 instanceof kt0) && !(dwVar9 instanceof i93)) || (dwVar9 instanceof ps0) || dwVar9.f4695 == 8 || ((z4 && dwVar9.f4642.f16162.f4034 && dwVar9.f4640.f16162.f4034) || (dwVar9 instanceof i93))) {
                                i7 = size;
                                sgVar = sgVar6;
                                i8 = i27;
                            } else {
                                int m49405 = dwVar9.m4940();
                                int m49455 = dwVar9.m4945();
                                i7 = size;
                                int i28 = dwVar9.f4668;
                                i8 = i27;
                                boolean m92742 = t80Var.m9274(i25 == 1 ? 2 : 1, sgVar6, dwVar9) | z17;
                                int m49406 = dwVar9.m4940();
                                sgVar = sgVar6;
                                int m49456 = dwVar9.m4945();
                                if (m49406 != m49405) {
                                    dwVar9.m4975(m49406);
                                    if (z20 && dwVar9.m4941() + dwVar9.f4673 > max5) {
                                        max5 = Math.max(max5, dwVar9.mo4951(4).m4926() + dwVar9.m4941() + dwVar9.f4673);
                                    }
                                    m92742 = true;
                                }
                                if (m49456 != m49455) {
                                    dwVar9.m4978(m49456);
                                    if (z19 && dwVar9.m4971() + dwVar9.f4676 > max6) {
                                        max6 = Math.max(max6, dwVar9.mo4951(5).m4926() + dwVar9.m4971() + dwVar9.f4676);
                                    }
                                    m92742 = true;
                                }
                                z17 = (!dwVar9.f4656 || i28 == dwVar9.f4668) ? m92742 : true;
                            }
                            i27 = i8 + 1;
                            size = i7;
                            sgVar6 = sgVar;
                        }
                        int i29 = size;
                        sg sgVar7 = sgVar6;
                        if (!z17) {
                            break;
                        }
                        i25++;
                        t80Var.m9280(ewVar, i25, i23, m4945);
                        size = i29;
                        sgVar6 = sgVar7;
                        z17 = false;
                    }
                }
                ewVar.f5237 = i19;
                r91.f12810 = ewVar.m5215(512);
            }
            return;
        }
        z = true;
        z2 = z12;
        z3 = z2;
        r30 = z;
        z4 = z3 & (((mode == 1073741824 || mode2 != 1073741824) && !m3769) ? false : r30);
        cw cwVar22 = cw.f3899;
        cw cwVar32 = cw.f3898;
        if (z4) {
        }
        if (z5) {
        }
        int i192 = ewVar.f5237;
        if (size4 > 0) {
        }
        t80Var.m9278(ewVar);
        size = arrayList.size();
        int i232 = i5;
        if (size4 > 0) {
        }
        if (size > 0) {
        }
        ewVar.f5237 = i192;
        r91.f12810 = ewVar.m5215(512);
    }

    public void setConstraintSet(e eVar) {
        this.mConstraintSet = eVar;
    }

    public void setDesignInformation(int i2, Object obj, Object obj2) {
        if (i2 == 0 && (obj instanceof String) && (obj2 instanceof Integer)) {
            if (this.mDesignIds == null) {
                this.mDesignIds = new HashMap<>();
            }
            String str = (String) obj;
            int indexOf = str.indexOf("/");
            if (indexOf != -1) {
                str = str.substring(indexOf + 1);
            }
            this.mDesignIds.put(str, (Integer) obj2);
        }
    }

    @Override // android.view.View
    public void setId(int i2) {
        this.mChildrenByIds.remove(getId());
        super.setId(i2);
        this.mChildrenByIds.put(getId(), this);
    }

    public void setMaxHeight(int i2) {
        if (i2 != this.mMaxHeight) {
            this.mMaxHeight = i2;
            requestLayout();
        }
    }

    public void setMaxWidth(int i2) {
        if (i2 != this.mMaxWidth) {
            this.mMaxWidth = i2;
            requestLayout();
        }
    }

    public void setMinHeight(int i2) {
        if (i2 != this.mMinHeight) {
            this.mMinHeight = i2;
            requestLayout();
        }
    }

    public void setMinWidth(int i2) {
        if (i2 != this.mMinWidth) {
            this.mMinWidth = i2;
            requestLayout();
        }
    }

    public void setOnConstraintsChanged(hw hwVar) {
    }

    public void setOptimizationLevel(int i2) {
        this.mOptimizationLevel = i2;
        ew ewVar = this.mLayoutWidget;
        ewVar.f5237 = i2;
        r91.f12810 = ewVar.m5215(512);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0045, code lost:
    
        if (r2 != 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x004b, code lost:
    
        r13 = java.lang.Math.max(0, r8.mMinHeight);
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r2 == 0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x002a, code lost:
    
        if (r2 == 0) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setSelfDimensionBehaviour(ew ewVar, int i2, int i3, int i4, int i5) {
        int i6;
        cw cwVar;
        int i7;
        int i8;
        cw cwVar2;
        b bVar = this.mMeasurer;
        int i9 = bVar.f970;
        int i10 = bVar.f972;
        int childCount = getChildCount();
        cw cwVar3 = cw.f3899;
        cw cwVar4 = cw.f3898;
        if (i2 != Integer.MIN_VALUE) {
            if (i2 != 0) {
                if (i2 == 1073741824) {
                    i6 = Math.min(this.mMaxWidth - i10, i3);
                    cwVar = cwVar4;
                    if (i4 != Integer.MIN_VALUE) {
                        if (i4 != 0) {
                            if (i4 != 1073741824) {
                                cwVar3 = cwVar4;
                            } else {
                                i5 = Math.min(this.mMaxHeight - i9, i5);
                                cwVar3 = cwVar4;
                            }
                        }
                        i5 = 0;
                    }
                    if (i6 == ewVar.m4940() || i5 != ewVar.m4945()) {
                        ewVar.f5245.f3548 = true;
                    }
                    ewVar.f4670 = 0;
                    ewVar.f4671 = 0;
                    int i11 = this.mMaxWidth - i10;
                    int[] iArr = ewVar.f4663;
                    iArr[0] = i11;
                    iArr[1] = this.mMaxHeight - i9;
                    ewVar.f4669 = 0;
                    ewVar.f4700 = 0;
                    ewVar.m4977(cwVar);
                    ewVar.m4975(i6);
                    ewVar.m4974(cwVar3);
                    ewVar.m4978(i5);
                    i7 = this.mMinWidth - i10;
                    if (i7 < 0) {
                        ewVar.f4669 = 0;
                    } else {
                        ewVar.f4669 = i7;
                    }
                    i8 = this.mMinHeight - i9;
                    if (i8 < 0) {
                        ewVar.f4700 = 0;
                        return;
                    } else {
                        ewVar.f4700 = i8;
                        return;
                    }
                }
                cwVar2 = cwVar4;
            } else if (childCount != 0) {
                cwVar2 = cwVar3;
            }
            cwVar = cwVar2;
            i6 = 0;
            if (i4 != Integer.MIN_VALUE) {
            }
            if (i6 == ewVar.m4940()) {
            }
            ewVar.f5245.f3548 = true;
            ewVar.f4670 = 0;
            ewVar.f4671 = 0;
            int i112 = this.mMaxWidth - i10;
            int[] iArr2 = ewVar.f4663;
            iArr2[0] = i112;
            iArr2[1] = this.mMaxHeight - i9;
            ewVar.f4669 = 0;
            ewVar.f4700 = 0;
            ewVar.m4977(cwVar);
            ewVar.m4975(i6);
            ewVar.m4974(cwVar3);
            ewVar.m4978(i5);
            i7 = this.mMinWidth - i10;
            if (i7 < 0) {
            }
            i8 = this.mMinHeight - i9;
            if (i8 < 0) {
            }
        }
        i3 = Math.max(0, this.mMinWidth);
        i6 = i3;
        cwVar = cwVar3;
        if (i4 != Integer.MIN_VALUE) {
        }
        if (i6 == ewVar.m4940()) {
        }
        ewVar.f5245.f3548 = true;
        ewVar.f4670 = 0;
        ewVar.f4671 = 0;
        int i1122 = this.mMaxWidth - i10;
        int[] iArr22 = ewVar.f4663;
        iArr22[0] = i1122;
        iArr22[1] = this.mMaxHeight - i9;
        ewVar.f4669 = 0;
        ewVar.f4700 = 0;
        ewVar.m4977(cwVar);
        ewVar.m4975(i6);
        ewVar.m4974(cwVar3);
        ewVar.m4978(i5);
        i7 = this.mMinWidth - i10;
        if (i7 < 0) {
        }
        i8 = this.mMinHeight - i9;
        if (i8 < 0) {
        }
    }

    public void setState(int i2, int i3, int i4) {
        iv ivVar = this.mConstraintLayoutSpec;
        if (ivVar != null) {
            ivVar.m6161(i3, i4, i2);
        }
    }

    @Override // android.view.ViewGroup
    public boolean shouldDelayChildPressedState() {
        return false;
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final void m2200(dw dwVar, LayoutParams layoutParams, SparseArray sparseArray, int i2, int i3) {
        View view = this.mChildrenByIds.get(i2);
        dw dwVar2 = (dw) sparseArray.get(i2);
        if (dwVar2 == null || view == null || !(view.getLayoutParams() instanceof LayoutParams)) {
            return;
        }
        layoutParams.f914 = true;
        if (i3 == 6) {
            LayoutParams layoutParams2 = (LayoutParams) view.getLayoutParams();
            layoutParams2.f914 = true;
            layoutParams2.f935.f4656 = true;
        }
        dwVar.mo4951(6).m4933(dwVar2.mo4951(i3), layoutParams.f901, layoutParams.f909, true);
        dwVar.f4656 = true;
        dwVar.mo4951(3).m4930();
        dwVar.mo4951(5).m4930();
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m2201(AttributeSet attributeSet, int i2) {
        ew ewVar = this.mLayoutWidget;
        ewVar.f4697 = this;
        b bVar = this.mMeasurer;
        ewVar.f5242 = bVar;
        ewVar.f5245.f3545 = bVar;
        this.mChildrenByIds.put(getId(), this);
        this.mConstraintSet = null;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, m02.f9301, i2, 0);
            int indexCount = obtainStyledAttributes.getIndexCount();
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = obtainStyledAttributes.getIndex(i3);
                if (index == 16) {
                    this.mMinWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinWidth);
                } else if (index == 17) {
                    this.mMinHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMinHeight);
                } else if (index == 14) {
                    this.mMaxWidth = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxWidth);
                } else if (index == 15) {
                    this.mMaxHeight = obtainStyledAttributes.getDimensionPixelOffset(index, this.mMaxHeight);
                } else if (index == 113) {
                    this.mOptimizationLevel = obtainStyledAttributes.getInt(index, this.mOptimizationLevel);
                } else if (index == 56) {
                    int resourceId = obtainStyledAttributes.getResourceId(index, 0);
                    if (resourceId != 0) {
                        try {
                            parseLayoutDescription(resourceId);
                        } catch (Resources.NotFoundException unused) {
                            this.mConstraintLayoutSpec = null;
                        }
                    }
                } else if (index == 34) {
                    int resourceId2 = obtainStyledAttributes.getResourceId(index, 0);
                    try {
                        e eVar = new e();
                        this.mConstraintSet = eVar;
                        eVar.m2221(getContext(), resourceId2);
                    } catch (Resources.NotFoundException unused2) {
                        this.mConstraintSet = null;
                    }
                    this.mConstraintSetId = resourceId2;
                }
            }
            obtainStyledAttributes.recycle();
        }
        ew ewVar2 = this.mLayoutWidget;
        ewVar2.f5237 = this.mOptimizationLevel;
        r91.f12810 = ewVar2.m5215(512);
    }
}
