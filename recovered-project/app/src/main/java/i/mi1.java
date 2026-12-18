package i;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Handler;
import android.os.IBinder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.ProgressBar;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import carbon.widget.CheckBox;
import carbon.widget.RadioButton;
import com.afollestad.materialdialogs.internal.MDButton;
import com.afollestad.materialdialogs.internal.MDRootLayout;
import com.rengwuxian.materialedittext.MaterialEditText;
import com.turbr00t.idm.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import me.zhanghai.android.materialprogressbar.HorizontalProgressDrawable;
import me.zhanghai.android.materialprogressbar.IndeterminateCircularProgressDrawable;
import me.zhanghai.android.materialprogressbar.IndeterminateHorizontalProgressDrawable;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public final class mi1 extends Dialog implements c01, View.OnClickListener, AdapterView.OnItemClickListener, DialogInterface.OnShowListener {

    /* renamed from: ۦۗ۠, reason: contains not printable characters */
    public static final yy f9641 = new yy(28);
    public final CheckBox O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final ListView f9642;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final ImageView f9643;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final TextView f9644;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public final MDRootLayout f9645;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public DialogInterface.OnShowListener f9646;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final ei1 f9647;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final AtomicBoolean f9648;

    /* renamed from: ۦۗۙ, reason: contains not printable characters */
    public final int f9649;

    /* renamed from: ۦۗۚ, reason: contains not printable characters */
    public ArrayList f9650;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public final MDButton f9651;

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public final MDButton f9652;

    /* renamed from: ۦۗ۟, reason: contains not printable characters */
    public final Handler f9653;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public final TextView f9654;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public final TextView f9655;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public final ProgressBar f9656;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public final TextView f9657;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public final MDButton f9658;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public final TextView f9659;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public final MaterialEditText f9660;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public final ImageView f9661;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public final View f9662;

    /* JADX WARN: Can't wrap try/catch for region: R(78:1|(1:3)(1:307)|4|(1:6)(2:287|(2:294|(1:296)(2:297|(2:299|(1:301)(1:302))(2:303|(1:305)(1:306))))(1:291))|7|(1:11)|12|(1:14)|(1:16)|17|(1:19)|20|(1:22)|23|(1:25)|26|(1:28)|29|(1:31)|32|(1:34)|35|(1:37)|38|(1:42)|43|(1:45)(1:286)|46|(1:48)(1:285)|49|(1:51)(1:284)|52|(1:54)(2:280|(1:282)(41:283|56|(4:58|59|60|61)|67|(1:279)|71|(1:73)|74|(1:76)|77|78|79|(3:82|(1:84)|85)|87|(4:89|(1:(1:92)(1:105))(1:106)|93|(1:95)(4:96|(1:98)|99|(3:101|(1:103)|104)))|107|(6:109|(1:111)(1:122)|112|(1:(1:115)(1:120))(1:121)|116|(1:118)(1:119))|123|(1:125)|126|(1:128)|129|(4:135|(1:137)(2:159|(1:161)(1:162))|138|(5:140|(1:142)(2:153|(2:155|(1:157))(1:158))|143|(1:(1:(1:147)(2:149|150))(1:151))(1:152)|148))|165|(2:251|(4:253|(2:255|(1:257)(1:276))(1:277)|258|(4:262|(1:264)|265|(2:267|(3:269|(1:271)(1:273)|272)(1:274))(1:275))))|169|(10:171|(2:173|(1:175)(1:176))|177|(1:179)|180|(2:182|(1:186))|187|(1:189)(2:196|(1:198)(2:201|(2:203|200)(1:204)))|190|(1:195)(1:194))|205|(5:207|(1:209)|210|(3:212|(1:214)(1:217)|215)(1:218)|216)|219|(1:221)|222|(1:224)|225|(1:227)|228|(1:230)|231|(2:237|(1:243))|246|(2:248|249)(1:250)))|55|56|(0)|67|(1:69)|279|71|(0)|74|(0)|77|78|79|(3:82|(0)|85)|87|(0)|107|(0)|123|(0)|126|(0)|129|(6:131|133|135|(0)(0)|138|(0))|165|(1:167)|251|(0)|169|(0)|205|(0)|219|(0)|222|(0)|225|(0)|228|(0)|231|(4:233|235|237|(2:239|243))|246|(0)(0)|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:199:0x0659, code lost:
    
        if (r4 > 0) goto L250;
     */
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x05e4  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x06a3  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x072c  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x0733  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0767  */
    /* JADX WARN: Removed duplicated region for block: B:250:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mi1(ei1 ei1Var) {
        super(r2, r3 == r4 ? R.style.MD_Dark : R.style.MD_Light);
        int i2;
        Drawable m8595;
        int i3;
        TextView textView;
        TextView textView2;
        ListView listView;
        ProgressBar progressBar;
        HorizontalProgressDrawable horizontalProgressDrawable;
        MaterialEditText materialEditText;
        DialogInterface.OnShowListener onShowListener;
        DialogInterface.OnCancelListener onCancelListener;
        DialogInterface.OnDismissListener onDismissListener;
        DialogInterface.OnKeyListener onKeyListener;
        ListView listView2;
        ListView listView3;
        CharSequence[] charSequenceArr;
        int i4;
        int i5;
        CharSequence[] charSequenceArr2;
        int i6;
        Drawable m85952;
        int i7;
        int i8;
        Context context = ei1Var.context;
        nm2 nm2Var = ei1Var.theme;
        nm2 nm2Var2 = nm2.f10308;
        int i9 = 0;
        this.f9648 = new AtomicBoolean(false);
        this.f9653 = new Handler();
        this.f9647 = ei1Var;
        LayoutInflater from = LayoutInflater.from(ei1Var.context);
        if (ei1Var.customView != null) {
            i2 = R.layout.md_dialog_custom;
        } else {
            CharSequence[] charSequenceArr3 = ei1Var.items;
            i2 = ((charSequenceArr3 == null || charSequenceArr3.length <= 0) && ei1Var.adapter == null) ? ei1Var.progress > -2 ? R.layout.md_dialog_progress : ei1Var.indeterminateProgress ? ei1Var.indeterminateIsHorizontalProgress ? R.layout.md_dialog_progress_indeterminate_horizontal : R.layout.md_dialog_progress_indeterminate : ei1Var.inputCallback != null ? R.layout.md_dialog_input : R.layout.md_dialog_basic : R.layout.md_dialog_list;
        }
        MDRootLayout mDRootLayout = (MDRootLayout) from.inflate(i2, (ViewGroup) null);
        this.f9645 = mDRootLayout;
        if (!d43.m4567(getContext()).f11145 && !ei1Var.disableAnimation) {
            getWindow().getAttributes().windowAnimations = R.style.MD_WindowAnimation;
        }
        setCancelable(ei1Var.cancelable);
        setCanceledOnTouchOutside(ei1Var.canceledOnTouchOutside);
        int i10 = ei1Var.backgroundColor;
        if (i10 == 0) {
            i10 = qk0.m8594(ei1Var.context, R.attr.md_background_color, qk0.m8594(getContext(), R.attr.colorBackgroundFloating, 0));
            ei1Var.backgroundColor = i10;
        }
        if (i10 != 0) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setCornerRadius(ei1Var.context.getResources().getDimension(R.dimen.md_bg_corner_radius));
            gradientDrawable.setColor(ei1Var.backgroundColor);
            mDRootLayout.setBackground(gradientDrawable);
        }
        if (!ei1Var.positiveColorSet) {
            ei1Var.positiveColor = qk0.m8598(ei1Var.context, R.attr.md_positive_color, ei1Var.positiveColor);
        }
        if (!ei1Var.neutralColorSet) {
            ei1Var.neutralColor = qk0.m8598(ei1Var.context, R.attr.md_neutral_color, ei1Var.neutralColor);
        }
        if (!ei1Var.negativeColorSet) {
            ei1Var.negativeColor = qk0.m8598(ei1Var.context, R.attr.md_negative_color, ei1Var.negativeColor);
        }
        if (!ei1Var.widgetColorSet) {
            ei1Var.widgetColor = qk0.m8594(ei1Var.context, R.attr.md_widget_color, ei1Var.widgetColor);
        }
        if (!ei1Var.titleColorSet) {
            ei1Var.titleColor = qk0.m8594(ei1Var.context, R.attr.md_title_color, qk0.m8594(getContext(), android.R.attr.textColorPrimary, 0));
        }
        if (!ei1Var.contentColorSet) {
            ei1Var.contentColor = qk0.m8594(ei1Var.context, R.attr.md_content_color, qk0.m8594(getContext(), android.R.attr.textColorSecondary, 0));
        }
        if (!ei1Var.itemColorSet) {
            ei1Var.itemColor = qk0.m8594(ei1Var.context, R.attr.md_item_color, ei1Var.contentColor);
        }
        this.f9644 = (TextView) mDRootLayout.findViewById(R.id.title);
        this.f9661 = (ImageView) mDRootLayout.findViewById(R.id.iconRight);
        ImageView imageView = (ImageView) mDRootLayout.findViewById(R.id.icon);
        this.f9643 = imageView;
        this.f9662 = mDRootLayout.findViewById(R.id.titleFrame);
        this.f9659 = (TextView) mDRootLayout.findViewById(R.id.content);
        this.O = (CheckBox) mDRootLayout.findViewById(R.id.header_checkbox);
        ListView listView4 = (ListView) mDRootLayout.findViewById(R.id.contentListView);
        this.f9642 = listView4;
        MDButton mDButton = (MDButton) mDRootLayout.findViewById(R.id.buttonDefaultPositive);
        this.f9658 = mDButton;
        MDButton mDButton2 = (MDButton) mDRootLayout.findViewById(R.id.buttonDefaultNeutral);
        this.f9651 = mDButton2;
        MDButton mDButton3 = (MDButton) mDRootLayout.findViewById(R.id.buttonDefaultNegative);
        this.f9652 = mDButton3;
        if (ei1Var.inputCallback != null && ei1Var.positiveText == null) {
            ei1Var.positiveText = ei1Var.context.getText(android.R.string.ok);
        }
        mDButton.setVisibility(ei1Var.positiveText != null ? 0 : 8);
        mDButton2.setVisibility(ei1Var.neutralText != null ? 0 : 8);
        mDButton3.setVisibility(ei1Var.negativeText != null ? 0 : 8);
        if (ei1Var.icon != null) {
            imageView.setVisibility(0);
            m8595 = ei1Var.icon;
        } else {
            m8595 = qk0.m8595(ei1Var.context, R.attr.md_icon);
            if (m8595 == null) {
                imageView.setVisibility(8);
                i3 = ei1Var.maxIconSize;
                if (i3 == -1) {
                    TypedArray obtainStyledAttributes = ei1Var.context.getTheme().obtainStyledAttributes(new int[]{R.attr.md_icon_max_size});
                    try {
                        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, -1);
                        obtainStyledAttributes.recycle();
                        i3 = dimensionPixelSize;
                    } catch (Throwable th) {
                        obtainStyledAttributes.recycle();
                        throw th;
                    }
                }
                i3 = (!ei1Var.limitIconToDefaultSize || qk0.m8599(ei1Var.context, R.attr.md_icon_limit_icon_to_default_size, false)) ? ei1Var.context.getResources().getDimensionPixelSize(R.dimen.md_icon_max_size) : i3;
                if (i3 > -1) {
                    imageView.setAdjustViewBounds(true);
                    imageView.setMaxHeight(i3);
                    imageView.setMaxWidth(i3);
                    imageView.requestLayout();
                }
                if (!ei1Var.dividerColorSet) {
                    ei1Var.dividerColor = qk0.m8594(ei1Var.context, R.attr.md_divider_color, qk0.m8594(getContext(), R.attr.md_divider, 0));
                }
                mDRootLayout.setDividerColor(ei1Var.dividerColor);
                if (ei1Var.listDividerColor != 0 && listView4 != null) {
                    int dividerHeight = listView4.getDividerHeight();
                    listView4.setDivider(new ColorDrawable(ei1Var.listDividerColor));
                    listView4.setDividerHeight(dividerHeight <= 0 ? 1 : dividerHeight);
                }
                textView = this.f9644;
                if (textView != null) {
                    m7276(textView, ei1Var.mediumFont);
                    this.f9644.setTextColor(ei1Var.titleColor);
                    this.f9644.setGravity(ei1Var.titleGravity.m5927());
                    TextView textView3 = this.f9644;
                    int ordinal = ei1Var.titleGravity.ordinal();
                    textView3.setTextAlignment(ordinal != 1 ? ordinal != 2 ? 5 : 6 : 4);
                    if (ei1Var.title == null) {
                        this.f9662.setVisibility(8);
                    } else {
                        int i11 = ei1Var.titleMaxLineCount;
                        if (i11 > 0) {
                            this.f9644.setMaxLines(i11);
                        }
                        this.f9644.setText(ei1Var.title);
                        this.f9662.setVisibility(0);
                        if (ei1Var.titleRightIconId != 0) {
                            View view = this.f9662;
                            view.setPadding(view.getPaddingLeft(), d43.m4435(4.0f), d43.m4435(6.0f), d43.m4435(4.0f));
                            this.f9661.setImageResource(ei1Var.titleRightIconId);
                            if (ei1Var.titleRightIconClickListener != null) {
                                this.f9661.setOnClickListener(new r60(i9, ei1Var, this));
                            }
                            this.f9661.setVisibility(0);
                        }
                    }
                }
                textView2 = this.f9659;
                if (textView2 != null) {
                    textView2.setMovementMethod(new LinkMovementMethod());
                    m7276(this.f9659, ei1Var.regularFont);
                    this.f9659.setLineSpacing(0.0f, ei1Var.contentLineSpacingMultiplier);
                    ColorStateList colorStateList = ei1Var.linkColor;
                    TextView textView4 = this.f9659;
                    if (colorStateList == null) {
                        textView4.setLinkTextColor(qk0.m8594(getContext(), android.R.attr.textColorPrimary, 0));
                    } else {
                        textView4.setLinkTextColor(colorStateList);
                    }
                    this.f9659.setTextColor(ei1Var.contentColor);
                    this.f9659.setGravity(ei1Var.contentGravity.m5927());
                    TextView textView5 = this.f9659;
                    int ordinal2 = ei1Var.contentGravity.ordinal();
                    textView5.setTextAlignment(ordinal2 != 1 ? ordinal2 != 2 ? 5 : 6 : 4);
                    CharSequence charSequence = ei1Var.content;
                    TextView textView6 = this.f9659;
                    if (charSequence != null) {
                        textView6.setText(charSequence);
                        this.f9659.setVisibility(0);
                    } else {
                        textView6.setVisibility(8);
                    }
                }
                this.f9645.setButtonGravity(ei1Var.buttonsGravity);
                this.f9645.setButtonStackedGravity(ei1Var.btnStackedGravity);
                this.f9645.setForceStack(ei1Var.forceStacking);
                boolean m8599 = qk0.m8599(ei1Var.context, android.R.attr.textAllCaps, true);
                m8599 = m8599 ? qk0.m8599(ei1Var.context, R.attr.textAllCaps, true) : m8599;
                MDButton mDButton4 = this.f9658;
                m7276(mDButton4, ei1Var.mediumFont);
                mDButton4.setAllCapsCompat(m8599);
                mDButton4.setText(ei1Var.positiveText);
                mDButton4.setTextColor(ei1Var.positiveColor);
                MDButton mDButton5 = this.f9658;
                m30 m30Var = m30.f9336;
                mDButton5.setStackedSelector(m7295(m30Var, true));
                this.f9658.setDefaultSelector(m7295(m30Var, false));
                this.f9658.setTag(m30Var);
                this.f9658.setOnClickListener(this);
                this.f9658.setVisibility(0);
                MDButton mDButton6 = this.f9652;
                m7276(mDButton6, ei1Var.mediumFont);
                mDButton6.setAllCapsCompat(m8599);
                mDButton6.setText(ei1Var.negativeText);
                mDButton6.setTextColor(ei1Var.negativeColor);
                MDButton mDButton7 = this.f9652;
                m30 m30Var2 = m30.f9339;
                mDButton7.setStackedSelector(m7295(m30Var2, true));
                this.f9652.setDefaultSelector(m7295(m30Var2, false));
                this.f9652.setTag(m30Var2);
                this.f9652.setOnClickListener(this);
                this.f9652.setVisibility(0);
                MDButton mDButton8 = this.f9651;
                m7276(mDButton8, ei1Var.mediumFont);
                mDButton8.setAllCapsCompat(m8599);
                mDButton8.setText(ei1Var.neutralText);
                mDButton8.setTextColor(ei1Var.neutralColor);
                MDButton mDButton9 = this.f9651;
                m30 m30Var3 = m30.f9337;
                mDButton9.setStackedSelector(m7295(m30Var3, true));
                this.f9651.setDefaultSelector(m7295(m30Var3, false));
                this.f9651.setTag(m30Var3);
                this.f9651.setOnClickListener(this);
                this.f9651.setVisibility(0);
                if (ei1Var.listCallbackMultiChoice != null) {
                    this.f9650 = new ArrayList();
                }
                listView = this.f9642;
                if (listView != null && (((charSequenceArr2 = ei1Var.items) != null && charSequenceArr2.length > 0) || ei1Var.adapter != null)) {
                    i6 = ei1Var.listSelector;
                    Context context2 = ei1Var.context;
                    if (i6 == 0) {
                        Resources resources = context2.getResources();
                        int i12 = ei1Var.listSelector;
                        WeakHashMap weakHashMap = t52.f13826;
                        m85952 = resources.getDrawable(i12, null);
                    } else {
                        Drawable m85953 = qk0.m8595(context2, R.attr.md_list_selector);
                        m85952 = m85953 != null ? m85953 : qk0.m8595(getContext(), R.attr.md_list_selector);
                    }
                    listView.setSelector(m85952);
                    if (ei1Var.adapter == null) {
                        if (ei1Var.listCallbackSingleChoice != null) {
                            this.f9649 = 2;
                            i7 = 2;
                        } else if (ei1Var.listCallbackMultiChoice != null) {
                            i7 = 3;
                            this.f9649 = 3;
                            if (ei1Var.selectedIndices != null) {
                                this.f9650 = new ArrayList(Arrays.asList(ei1Var.selectedIndices));
                                ei1Var.selectedIndices = null;
                            }
                        } else {
                            this.f9649 = 1;
                            i7 = 1;
                        }
                        int m9748 = vs1.m9748(i7);
                        if (m9748 == 0) {
                            i8 = R.layout.md_listitem;
                        } else if (m9748 == 1) {
                            i8 = R.layout.md_listitem_singlechoice;
                        } else {
                            if (m9748 != 2) {
                                jk.m6316("Not a valid list type");
                                throw null;
                            }
                            i8 = R.layout.md_listitem_multichoice;
                        }
                        ei1Var.adapter = new f10(this, i8);
                    }
                }
                if (!ei1Var.indeterminateProgress || ei1Var.progress > -2) {
                    progressBar = (ProgressBar) this.f9645.findViewById(android.R.id.progress);
                    this.f9656 = progressBar;
                    if (progressBar != null) {
                        if (!ei1Var.indeterminateProgress) {
                            HorizontalProgressDrawable horizontalProgressDrawable2 = new HorizontalProgressDrawable(ei1Var.getContext());
                            horizontalProgressDrawable2.setTint(ei1Var.widgetColor);
                            horizontalProgressDrawable = horizontalProgressDrawable2;
                        } else if (ei1Var.indeterminateIsHorizontalProgress) {
                            IndeterminateHorizontalProgressDrawable indeterminateHorizontalProgressDrawable = new IndeterminateHorizontalProgressDrawable(ei1Var.getContext());
                            indeterminateHorizontalProgressDrawable.setTint(ei1Var.widgetColor);
                            horizontalProgressDrawable = indeterminateHorizontalProgressDrawable;
                        } else {
                            IndeterminateCircularProgressDrawable indeterminateCircularProgressDrawable = new IndeterminateCircularProgressDrawable(ei1Var.getContext());
                            indeterminateCircularProgressDrawable.setTint(ei1Var.widgetColor);
                            horizontalProgressDrawable = indeterminateCircularProgressDrawable;
                        }
                        progressBar.setProgressDrawable(horizontalProgressDrawable);
                        progressBar.setIndeterminateDrawable(horizontalProgressDrawable);
                        if (!ei1Var.indeterminateProgress || ei1Var.indeterminateIsHorizontalProgress) {
                            progressBar.setIndeterminate(ei1Var.indeterminateIsHorizontalProgress);
                            progressBar.setProgress(0);
                            progressBar.setMax(ei1Var.progressMax);
                            TextView textView7 = (TextView) this.f9645.findViewById(R.id.label);
                            this.f9654 = textView7;
                            if (textView7 != null) {
                                textView7.setTextColor(ei1Var.contentColor);
                                m7276(textView7, ei1Var.mediumFont);
                                textView7.setText(ei1Var.progressPercentFormat.format(0L));
                            }
                            TextView textView8 = (TextView) this.f9645.findViewById(R.id.minMax);
                            this.f9655 = textView8;
                            if (textView8 != null) {
                                textView8.setTextColor(ei1Var.contentColor);
                                m7276(textView8, ei1Var.regularFont);
                                if (ei1Var.showMinMax) {
                                    textView8.setVisibility(0);
                                    textView8.setText(ei1Var.showProgressInSizeFormat ? String.format("%1d/%2s", 0, d43.m4704(ei1Var.progressMax, "KB", 1, false)) : String.format(ei1Var.progressNumberFormat, 0, Integer.valueOf(ei1Var.progressMax)));
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) progressBar.getLayoutParams();
                                    marginLayoutParams.leftMargin = 0;
                                    marginLayoutParams.rightMargin = 0;
                                } else {
                                    textView8.setVisibility(8);
                                }
                            } else {
                                ei1Var.showMinMax = false;
                            }
                        }
                    }
                }
                materialEditText = (MaterialEditText) this.f9645.findViewById(android.R.id.input);
                this.f9660 = materialEditText;
                if (materialEditText != null) {
                    if (d43.m4567(getContext()).m7863(null) == null) {
                        if (ei1Var.theme == nm2Var2) {
                            materialEditText.setBaseColor(-1);
                        } else {
                            materialEditText.setBaseColor(-16777216);
                        }
                    }
                    m7276(materialEditText, ei1Var.regularFont);
                    CharSequence charSequence2 = ei1Var.inputPrefill;
                    if (charSequence2 != null) {
                        materialEditText.setText(charSequence2);
                    }
                    materialEditText.addTextChangedListener(new ai1(this, i9));
                    materialEditText.setHint(ei1Var.inputHint);
                    int i13 = ei1Var.inputType;
                    if (i13 != -1) {
                        materialEditText.setInputType(i13);
                        int i14 = ei1Var.inputType;
                        if (i14 != 144 && (i14 & 128) == 128) {
                            materialEditText.setTransformationMethod(PasswordTransformationMethod.getInstance());
                        }
                    }
                    if (ei1Var.inputMatchParent) {
                        materialEditText.setSingleLine(false);
                        materialEditText.setGravity(48);
                        ViewGroup.LayoutParams layoutParams = materialEditText.getLayoutParams();
                        layoutParams.height = -1;
                        materialEditText.setLayoutParams(layoutParams);
                    } else if (ei1Var.lineCount > 0) {
                        materialEditText.setSingleLine(false);
                        materialEditText.setGravity(48);
                        materialEditText.setLines(ei1Var.lineCount);
                        i5 = ei1Var.maxLineCount;
                    } else if (ei1Var.maxLineCount > 0) {
                        materialEditText.setSingleLine(false);
                        materialEditText.setGravity(48);
                        i5 = ei1Var.maxLineCount;
                        materialEditText.setMaxLines(i5);
                    } else {
                        materialEditText.setSingleLine();
                    }
                    ji.m6284(materialEditText, ei1Var.widgetColor);
                    TextView textView9 = (TextView) this.f9645.findViewById(R.id.minMax);
                    this.f9657 = textView9;
                    if (ei1Var.inputMinLength > 0 || ei1Var.inputMaxLength > -1) {
                        m7292(materialEditText.getText().toString().length(), !ei1Var.inputAllowEmpty);
                    } else {
                        textView9.setVisibility(8);
                        this.f9657 = null;
                    }
                }
                if (ei1Var.customView != null) {
                    ((MDRootLayout) this.f9645.findViewById(R.id.root)).f1761 = true;
                    FrameLayout frameLayout = (FrameLayout) this.f9645.findViewById(R.id.customViewFrame);
                    View view2 = ei1Var.customView;
                    if (view2.getParent() != null) {
                        ((ViewGroup) view2.getParent()).removeView(view2);
                    }
                    if (ei1Var.wrapCustomViewInScroll) {
                        Resources resources2 = getContext().getResources();
                        int dimensionPixelSize2 = resources2.getDimensionPixelSize(R.dimen.md_dialog_frame_margin);
                        ScrollView scrollView = new ScrollView(getContext());
                        int dimensionPixelSize3 = resources2.getDimensionPixelSize(R.dimen.md_content_padding_top);
                        int dimensionPixelSize4 = resources2.getDimensionPixelSize(R.dimen.md_content_padding_bottom);
                        scrollView.setClipToPadding(false);
                        if (view2 instanceof EditText) {
                            scrollView.setPadding(dimensionPixelSize2, dimensionPixelSize3, dimensionPixelSize2, dimensionPixelSize4);
                        } else {
                            scrollView.setPadding(0, dimensionPixelSize3, 0, dimensionPixelSize4);
                            view2.setPadding(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
                        }
                        i4 = -2;
                        scrollView.addView(view2, new FrameLayout.LayoutParams(-1, -2));
                        view2 = scrollView;
                    } else {
                        i4 = -2;
                    }
                    frameLayout.addView(view2, new ViewGroup.LayoutParams(-1, i4));
                }
                onShowListener = ei1Var.showListener;
                if (onShowListener != null) {
                    this.f9646 = onShowListener;
                }
                onCancelListener = ei1Var.cancelListener;
                if (onCancelListener != null) {
                    setOnCancelListener(onCancelListener);
                }
                onDismissListener = ei1Var.dismissListener;
                if (onDismissListener != null) {
                    setOnDismissListener(onDismissListener);
                }
                onKeyListener = ei1Var.keyListener;
                if (onKeyListener != null) {
                    setOnKeyListener(onKeyListener);
                }
                super.setOnShowListener(this);
                listView2 = this.f9642;
                if (listView2 != null && (((charSequenceArr = ei1Var.items) != null && charSequenceArr.length != 0) || ei1Var.adapter != null)) {
                    listView2.setAdapter(ei1Var.adapter);
                    if (!ei1Var.disableChoices && (this.f9649 != 0 || ei1Var.listCallbackCustom != null)) {
                        this.f9642.setOnItemClickListener(this);
                    }
                }
                super.setContentView(this.f9645);
                listView3 = this.f9642;
                if (listView3 == null) {
                    listView3.getViewTreeObserver().addOnGlobalLayoutListener(new yh1(this, i9));
                    return;
                }
                return;
            }
            imageView.setVisibility(0);
        }
        imageView.setImageDrawable(m8595);
        i3 = ei1Var.maxIconSize;
        if (i3 == -1) {
        }
        if (ei1Var.limitIconToDefaultSize) {
        }
        if (i3 > -1) {
        }
        if (!ei1Var.dividerColorSet) {
        }
        mDRootLayout.setDividerColor(ei1Var.dividerColor);
        if (ei1Var.listDividerColor != 0) {
            int dividerHeight2 = listView4.getDividerHeight();
            listView4.setDivider(new ColorDrawable(ei1Var.listDividerColor));
            listView4.setDividerHeight(dividerHeight2 <= 0 ? 1 : dividerHeight2);
        }
        textView = this.f9644;
        if (textView != null) {
        }
        textView2 = this.f9659;
        if (textView2 != null) {
        }
        this.f9645.setButtonGravity(ei1Var.buttonsGravity);
        this.f9645.setButtonStackedGravity(ei1Var.btnStackedGravity);
        this.f9645.setForceStack(ei1Var.forceStacking);
        boolean m85992 = qk0.m8599(ei1Var.context, android.R.attr.textAllCaps, true);
        if (m85992) {
        }
        MDButton mDButton42 = this.f9658;
        m7276(mDButton42, ei1Var.mediumFont);
        mDButton42.setAllCapsCompat(m85992);
        mDButton42.setText(ei1Var.positiveText);
        mDButton42.setTextColor(ei1Var.positiveColor);
        MDButton mDButton52 = this.f9658;
        m30 m30Var4 = m30.f9336;
        mDButton52.setStackedSelector(m7295(m30Var4, true));
        this.f9658.setDefaultSelector(m7295(m30Var4, false));
        this.f9658.setTag(m30Var4);
        this.f9658.setOnClickListener(this);
        this.f9658.setVisibility(0);
        MDButton mDButton62 = this.f9652;
        m7276(mDButton62, ei1Var.mediumFont);
        mDButton62.setAllCapsCompat(m85992);
        mDButton62.setText(ei1Var.negativeText);
        mDButton62.setTextColor(ei1Var.negativeColor);
        MDButton mDButton72 = this.f9652;
        m30 m30Var22 = m30.f9339;
        mDButton72.setStackedSelector(m7295(m30Var22, true));
        this.f9652.setDefaultSelector(m7295(m30Var22, false));
        this.f9652.setTag(m30Var22);
        this.f9652.setOnClickListener(this);
        this.f9652.setVisibility(0);
        MDButton mDButton82 = this.f9651;
        m7276(mDButton82, ei1Var.mediumFont);
        mDButton82.setAllCapsCompat(m85992);
        mDButton82.setText(ei1Var.neutralText);
        mDButton82.setTextColor(ei1Var.neutralColor);
        MDButton mDButton92 = this.f9651;
        m30 m30Var32 = m30.f9337;
        mDButton92.setStackedSelector(m7295(m30Var32, true));
        this.f9651.setDefaultSelector(m7295(m30Var32, false));
        this.f9651.setTag(m30Var32);
        this.f9651.setOnClickListener(this);
        this.f9651.setVisibility(0);
        if (ei1Var.listCallbackMultiChoice != null) {
        }
        listView = this.f9642;
        if (listView != null) {
            i6 = ei1Var.listSelector;
            Context context22 = ei1Var.context;
            if (i6 == 0) {
            }
            listView.setSelector(m85952);
            if (ei1Var.adapter == null) {
            }
        }
        if (!ei1Var.indeterminateProgress) {
        }
        progressBar = (ProgressBar) this.f9645.findViewById(android.R.id.progress);
        this.f9656 = progressBar;
        if (progressBar != null) {
        }
        materialEditText = (MaterialEditText) this.f9645.findViewById(android.R.id.input);
        this.f9660 = materialEditText;
        if (materialEditText != null) {
        }
        if (ei1Var.customView != null) {
        }
        onShowListener = ei1Var.showListener;
        if (onShowListener != null) {
        }
        onCancelListener = ei1Var.cancelListener;
        if (onCancelListener != null) {
        }
        onDismissListener = ei1Var.dismissListener;
        if (onDismissListener != null) {
        }
        onKeyListener = ei1Var.keyListener;
        if (onKeyListener != null) {
        }
        super.setOnShowListener(this);
        listView2 = this.f9642;
        if (listView2 != null) {
            listView2.setAdapter(ei1Var.adapter);
            if (!ei1Var.disableChoices) {
                this.f9642.setOnItemClickListener(this);
            }
        }
        super.setContentView(this.f9645);
        listView3 = this.f9642;
        if (listView3 == null) {
        }
    }

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public static void m7276(TextView textView, Typeface typeface) {
        if (typeface != null) {
            textView.setPaintFlags(textView.getPaintFlags() | 128);
            textView.setTypeface(typeface);
        }
    }

    @Override // i.c01
    public final void close() {
        dismiss();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        IBinder windowToken;
        try {
            Window window = getWindow();
            InputMethodManager inputMethodManager = (InputMethodManager) window.getContext().getSystemService("input_method");
            if (inputMethodManager != null && (windowToken = window.getDecorView().getWindowToken()) != null) {
                inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
            }
        } catch (Throwable unused) {
        }
        try {
            super.dismiss();
            try {
                WeakReference weakReference = (WeakReference) f9641.m10255(getActivity2().getClass());
                if (weakReference != null) {
                    weakReference.clear();
                }
            } catch (Throwable unused2) {
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Dialog
    public final View findViewById(int i2) {
        return this.f9645.findViewById(i2);
    }

    @Override // i.c01
    public final Activity getActivity2() {
        ei1 ei1Var = this.f9647;
        if (ei1Var != null) {
            return d43.m4457(ei1Var.getContext());
        }
        return null;
    }

    @Override // i.c01
    public final View getAnchorView() {
        return this.f9645;
    }

    @Override // i.c01
    public final View getDecorView() {
        if (getWindow() == null) {
            return null;
        }
        return getWindow().getDecorView();
    }

    @Override // i.c01
    public final View getElevatedAnchorView() {
        return null;
    }

    @Override // i.c01
    public final Fragment getFragment() {
        return null;
    }

    @Override // i.c01
    public final boolean isActivityDestroyed() {
        Activity activity2 = getActivity2();
        if (activity2 != null) {
            return activity2.isDestroyed();
        }
        return false;
    }

    @Override // i.c01, i.o01
    public final boolean isDarkTheme() {
        ei1 ei1Var = this.f9647;
        return ei1Var != null && ei1Var.theme == nm2.f10308;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        if (this.f9648.get()) {
            return;
        }
        ci1 ci1Var = this.f9647.backPressedListener;
        if (ci1Var == null || !ci1Var.mo3547(this)) {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0024, code lost:
    
        if (r2.autoDismiss != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0068, code lost:
    
        dismiss();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        if (r2.autoDismiss != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0066, code lost:
    
        if (r2.autoDismiss != false) goto L44;
     */
    @Override // android.view.View.OnClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onClick(View view) {
        MaterialEditText materialEditText;
        m30 m30Var = (m30) view.getTag();
        int ordinal = m30Var.ordinal();
        ei1 ei1Var = this.f9647;
        if (ordinal == 0) {
            fi1 fi1Var = ei1Var.callback;
            if (fi1Var != null) {
                fi1Var.mo4014(this);
            }
            li1 li1Var = ei1Var.onPositiveCallback;
            if (li1Var != null) {
                li1Var.onClick(this, m30Var);
            }
            if (!ei1Var.alwaysCallSingleChoiceCallback) {
                m7283(view);
            }
            if (!ei1Var.alwaysCallMultiChoiceCallback) {
                m7282();
            }
            hi1 hi1Var = ei1Var.inputCallback;
            if (hi1Var != null && (materialEditText = this.f9660) != null && !ei1Var.alwaysCallInputCallback) {
                hi1Var.onInput(this, materialEditText.getText());
            }
        } else if (ordinal == 1) {
            fi1 fi1Var2 = ei1Var.callback;
            li1 li1Var2 = ei1Var.onNeutralCallback;
            if (li1Var2 != null) {
                li1Var2.onClick(this, m30Var);
            }
        } else if (ordinal == 2) {
            fi1 fi1Var3 = ei1Var.callback;
            if (fi1Var3 != null) {
                fi1Var3.mo5392();
            }
            li1 li1Var3 = ei1Var.onNegativeCallback;
            if (li1Var3 != null) {
                li1Var3.onClick(this, m30Var);
            }
        }
        li1 li1Var4 = ei1Var.onAnyCallback;
        if (li1Var4 != null) {
            li1Var4.onClick(this, m30Var);
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i2, long j) {
        ei1 ei1Var = this.f9647;
        if (ei1Var.listCallbackCustom != null) {
            ei1Var.listCallbackCustom.mo5475(this, view, i2, view instanceof TextView ? ((TextView) view).getText() : null);
            return;
        }
        int i3 = this.f9649;
        if (i3 == 0 || i3 == 1) {
            if (ei1Var.autoDismiss) {
                dismiss();
            }
            ii1 ii1Var = ei1Var.listCallback;
            if (ii1Var != null) {
                ii1Var.mo5475(this, view, i2, ei1Var.items[i2]);
                return;
            }
            return;
        }
        boolean z = false;
        if (i3 == 3) {
            boolean contains = this.f9650.contains(Integer.valueOf(i2));
            CheckBox checkBox = (CheckBox) view.findViewById(R.id.control);
            ArrayList arrayList = this.f9650;
            if (contains) {
                arrayList.remove(Integer.valueOf(i2));
                checkBox.setChecked(false);
                if (ei1Var.alwaysCallMultiChoiceCallback) {
                    m7282();
                    return;
                }
                return;
            }
            arrayList.add(Integer.valueOf(i2));
            if (!ei1Var.alwaysCallMultiChoiceCallback || m7282()) {
                checkBox.setChecked(true);
                return;
            } else {
                this.f9650.remove(Integer.valueOf(i2));
                return;
            }
        }
        if (i3 == 2) {
            f10 f10Var = (f10) ei1Var.adapter;
            RadioButton radioButton = (RadioButton) view.findViewById(R.id.control);
            if (ei1Var.autoDismiss && ei1Var.positiveText == null) {
                dismiss();
                ei1Var.selectedIndex = i2;
                m7283(view);
            } else if (ei1Var.alwaysCallSingleChoiceCallback) {
                int i4 = ei1Var.selectedIndex;
                ei1Var.selectedIndex = i2;
                boolean m7283 = m7283(view);
                ei1Var.selectedIndex = i4;
                z = m7283;
            } else {
                z = true;
            }
            if (z) {
                ei1Var.selectedIndex = i2;
                radioButton.setChecked(true);
                f10Var.notifyDataSetChanged();
            }
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        MaterialEditText materialEditText = this.f9660;
        if (materialEditText != null) {
            ei1 ei1Var = this.f9647;
            if (ei1Var.showKeyboard) {
                materialEditText.post(new xq0(6, this, ei1Var));
            } else {
                qk0.m8569(this);
            }
            if (materialEditText.getText().length() > 0) {
                materialEditText.setSelection(materialEditText.getText().length());
            }
        } else {
            qk0.m8569(this);
        }
        m7290(dialogInterface);
    }

    @Override // android.app.Dialog
    public final void setContentView(int i2) {
        throw new IllegalAccessError("setContentView() is not supported in MaterialDialog. Specify a custom view in the Builder instead.");
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        throw new IllegalAccessError("setContentView() is not supported in MaterialDialog. Specify a custom view in the Builder instead.");
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        throw new IllegalAccessError("setContentView() is not supported in MaterialDialog. Specify a custom view in the Builder instead.");
    }

    @Override // i.c01
    public final void setDisableBackPress(boolean z) {
        this.f9648.set(z);
    }

    @Override // android.app.Dialog
    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.f9646 = onShowListener;
    }

    @Override // android.app.Dialog
    public final void setTitle(int i2) {
        setTitle(this.f9647.context.getString(i2));
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        this.f9644.setText(charSequence);
    }

    @Override // android.app.Dialog
    public final void show() {
        try {
            getWindow().setSoftInputMode(16);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            try {
                super.show();
                f9641.m10257(d43.m4457(getContext()).getClass(), new WeakReference(this));
            } catch (Throwable th2) {
                Toast.makeText(this.f9647.context.getApplicationContext(), th2.getMessage(), 1).show();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public final void m7277(String str) {
        MDButton mDButton = this.f9651;
        if (mDButton != null) {
            this.f9647.neutralText = str;
            mDButton.setText(str);
            mDButton.setVisibility((str == null || str.length() <= 0) ? 8 : 0);
        }
    }

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public final void m7278(String str) {
        MDButton mDButton = this.f9658;
        if (mDButton != null) {
            this.f9647.positiveText = str;
            mDButton.setText(str);
            mDButton.setVisibility((str == null || str.length() <= 0) ? 8 : 0);
        }
    }

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public final void m7279(int i2) {
        if (this.f9647.progress <= -2) {
            jk.m6318("Cannot use setProgress() on this dialog.");
            return;
        }
        this.f9656.setProgress(i2);
        this.f9653.post(new zh1(this, 0));
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002a, code lost:
    
        r2 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        if (r5 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0028, code lost:
    
        if (r5 == null) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
    
        if (r5 == null) goto L14;
     */
    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m7280(m30 m30Var, CharSequence charSequence) {
        MDButton mDButton;
        int ordinal = m30Var.ordinal();
        ei1 ei1Var = this.f9647;
        int i2 = 0;
        if (ordinal == 1) {
            ei1Var.neutralText = charSequence;
            mDButton = this.f9651;
            mDButton.setText(charSequence);
        } else if (ordinal != 2) {
            ei1Var.positiveText = charSequence;
            mDButton = this.f9658;
            mDButton.setText(charSequence);
        } else {
            ei1Var.negativeText = charSequence;
            mDButton = this.f9652;
            mDButton.setText(charSequence);
        }
        mDButton.setVisibility(i2);
    }

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public final void m7281(int i2) {
        m7285(this.f9647.context.getString(i2));
    }

    /* renamed from: ۦۖۚ, reason: contains not printable characters */
    public final boolean m7282() {
        ei1 ei1Var = this.f9647;
        if (ei1Var.listCallbackMultiChoice == null) {
            return false;
        }
        Collections.sort(this.f9650);
        ArrayList arrayList = new ArrayList();
        Iterator it = this.f9650.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            if (num.intValue() >= 0) {
                int intValue = num.intValue();
                CharSequence[] charSequenceArr = ei1Var.items;
                if (intValue <= charSequenceArr.length - 1) {
                    arrayList.add(charSequenceArr[num.intValue()]);
                }
            }
        }
        ji1 ji1Var = ei1Var.listCallbackMultiChoice;
        ArrayList arrayList2 = this.f9650;
        return ji1Var.mo2111(this, (Integer[]) arrayList2.toArray(new Integer[arrayList2.size()]), (CharSequence[]) arrayList.toArray(new CharSequence[arrayList.size()]));
    }

    /* renamed from: ۦۖۛ, reason: contains not printable characters */
    public final boolean m7283(View view) {
        CharSequence charSequence;
        ei1 ei1Var = this.f9647;
        ki1 ki1Var = ei1Var.listCallbackSingleChoice;
        if (ki1Var == null) {
            return false;
        }
        int i2 = ei1Var.selectedIndex;
        if (i2 >= 0) {
            CharSequence[] charSequenceArr = ei1Var.items;
            if (i2 < charSequenceArr.length) {
                charSequence = charSequenceArr[i2];
                return ki1Var.mo1157(this, view, i2, charSequence);
            }
        }
        charSequence = null;
        return ki1Var.mo1157(this, view, i2, charSequence);
    }

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public final void m7284(int i2) {
        if (this.f9647.progress > -2) {
            this.f9656.setMax(i2);
        } else {
            jk.m6318("Cannot use setMaxProgress() on this dialog.");
        }
    }

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public final void m7285(CharSequence charSequence) {
        this.f9659.setText(charSequence);
        this.f9659.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final int m7286() {
        ei1 ei1Var = this.f9647;
        if (ei1Var.listCallbackSingleChoice != null) {
            return ei1Var.selectedIndex;
        }
        return -1;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final Integer[] m7287() {
        if (this.f9647.listCallbackMultiChoice != null) {
            return (Integer[]) this.f9650.toArray(new Integer[0]);
        }
        return null;
    }

    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public final View m7288() {
        return this.f9647.customView;
    }

    /* renamed from: ۦۖۤ, reason: contains not printable characters */
    public final boolean m7289() {
        return !isShowing();
    }

    /* renamed from: ۦۖۥ, reason: contains not printable characters */
    public final void m7290(DialogInterface dialogInterface) {
        DialogInterface.OnShowListener onShowListener = this.f9646;
        if (onShowListener != null) {
            onShowListener.onShow(dialogInterface);
        }
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public final void m7291() {
        if (this.f9661 != null) {
            try {
                View view = this.f9662;
                if (view != null) {
                    int paddingLeft = view.getPaddingLeft();
                    int paddingLeft2 = this.f9662.getPaddingLeft();
                    int paddingLeft3 = this.f9662.getPaddingLeft();
                    ei1 ei1Var = this.f9647;
                    CharSequence[] charSequenceArr = ei1Var.items;
                    view.setPadding(paddingLeft, paddingLeft2, paddingLeft3, d43.m4435(((charSequenceArr == null || charSequenceArr.length <= 0) && ei1Var.adapter == null) ? 12.0f : 6.0f));
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            this.f9661.setVisibility(8);
        }
    }

    /* renamed from: ۦۖۧ, reason: contains not printable characters */
    public final void m7292(int i2, boolean z) {
        int i3;
        int i4;
        int i5;
        TextView textView = this.f9657;
        if (textView != null) {
            ei1 ei1Var = this.f9647;
            boolean z2 = false;
            if (ei1Var.inputMaxLength > 0) {
                textView.setText(String.format(Locale.getDefault(), "%d/%d", Integer.valueOf(i2), Integer.valueOf(ei1Var.inputMaxLength)));
                textView.setVisibility(0);
            } else {
                textView.setVisibility(8);
            }
            if ((z && i2 == 0) || (((i3 = ei1Var.inputMaxLength) > 0 && i2 > i3) || (!z ? !(i2 <= 0 || i2 >= ei1Var.inputMinLength) : i2 < ei1Var.inputMinLength))) {
                z2 = true;
            }
            if (z2) {
                i4 = ei1Var.inputRangeErrorColor;
                i5 = i4;
            } else {
                i4 = ei1Var.contentColor;
                i5 = ei1Var.widgetColor;
            }
            if (ei1Var.inputMaxLength > 0) {
                textView.setTextColor(i4);
            }
            ji.m6284(this.f9660, i5);
            m7293(m30.f9336).setEnabled(!z2);
        }
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final MDButton m7293(m30 m30Var) {
        int ordinal = m30Var.ordinal();
        return ordinal != 1 ? ordinal != 2 ? this.f9658 : this.f9652 : this.f9651;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m7294(String str, boolean z) {
        CheckBox checkBox = this.O;
        if (checkBox != null) {
            checkBox.setText(str);
            checkBox.setChecked(z);
            checkBox.setOnCheckedChangeListener(new xh1(this, 0));
            View view = this.f9662;
            if (view != null) {
                view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), 0);
            }
            checkBox.setVisibility(0);
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final Drawable m7295(m30 m30Var, boolean z) {
        Drawable m8595;
        int i2;
        Resources resources;
        int i3;
        ei1 ei1Var = this.f9647;
        if (z) {
            int i4 = ei1Var.btnSelectorStacked;
            Context context = ei1Var.context;
            if (i4 == 0) {
                Drawable m85952 = qk0.m8595(context, R.attr.md_btn_stacked_selector);
                return m85952 == null ? qk0.m8595(getContext(), R.attr.md_btn_stacked_selector) : m85952;
            }
            resources = context.getResources();
            i3 = ei1Var.btnSelectorStacked;
        } else {
            int ordinal = m30Var.ordinal();
            if (ordinal == 1) {
                int i5 = ei1Var.btnSelectorNeutral;
                Context context2 = ei1Var.context;
                if (i5 == 0) {
                    Drawable m85953 = qk0.m8595(context2, R.attr.md_btn_neutral_selector);
                    if (m85953 != null) {
                        return m85953;
                    }
                    m8595 = qk0.m8595(getContext(), R.attr.md_btn_neutral_selector);
                    i2 = ei1Var.buttonRippleColor;
                    if (!(m8595 instanceof RippleDrawable)) {
                        return m8595;
                    }
                    ((RippleDrawable) m8595).setColor(ColorStateList.valueOf(i2));
                    return m8595;
                }
                resources = context2.getResources();
                i3 = ei1Var.btnSelectorNeutral;
            } else if (ordinal != 2) {
                int i6 = ei1Var.btnSelectorPositive;
                Context context3 = ei1Var.context;
                if (i6 == 0) {
                    Drawable m85954 = qk0.m8595(context3, R.attr.md_btn_positive_selector);
                    if (m85954 != null) {
                        return m85954;
                    }
                    m8595 = qk0.m8595(getContext(), R.attr.md_btn_positive_selector);
                    i2 = ei1Var.buttonRippleColor;
                    if (!(m8595 instanceof RippleDrawable)) {
                        return m8595;
                    }
                    ((RippleDrawable) m8595).setColor(ColorStateList.valueOf(i2));
                    return m8595;
                }
                resources = context3.getResources();
                i3 = ei1Var.btnSelectorPositive;
            } else {
                int i7 = ei1Var.btnSelectorNegative;
                Context context4 = ei1Var.context;
                if (i7 == 0) {
                    Drawable m85955 = qk0.m8595(context4, R.attr.md_btn_negative_selector);
                    if (m85955 != null) {
                        return m85955;
                    }
                    m8595 = qk0.m8595(getContext(), R.attr.md_btn_negative_selector);
                    i2 = ei1Var.buttonRippleColor;
                    if (!(m8595 instanceof RippleDrawable)) {
                        return m8595;
                    }
                    ((RippleDrawable) m8595).setColor(ColorStateList.valueOf(i2));
                    return m8595;
                }
                resources = context4.getResources();
                i3 = ei1Var.btnSelectorNegative;
            }
        }
        WeakHashMap weakHashMap = t52.f13826;
        return resources.getDrawable(i3, null);
    }
}
