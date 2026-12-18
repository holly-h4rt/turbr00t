package i;

import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.content.DialogInterface;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.SeekBar;
import android.widget.TextView;
import com.google.android.flexbox.FlexItem;
import com.jaredrummler.android.colorpicker.ColorPanelView;
import com.jaredrummler.android.colorpicker.ColorPickerView;
import com.turbr00t.idm.R;
import java.util.Arrays;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class bs extends DialogFragment implements View.OnTouchListener, es, TextWatcher {

    /* renamed from: ۦۗۜ, reason: contains not printable characters */
    public static final int[] f3385 = {-769226, -1499549, -54125, -6543440, -10011977, -12627531, -14575885, -16537100, -16728876, -16738680, -11751600, -7617718, -3285959, -5317, -16121, -26624, -8825528, -10453621, -6381922};
    public EditText O;

    /* renamed from: ۥۡ۬ۗ, reason: contains not printable characters */
    public int f3386;

    /* renamed from: ۦۖۖ, reason: contains not printable characters */
    public int f3387;

    /* renamed from: ۦۖۗ, reason: contains not printable characters */
    public boolean f3388;

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public cs f3389;

    /* renamed from: ۦۖۙ, reason: contains not printable characters */
    public FrameLayout f3390;

    /* renamed from: ۦۖۜ, reason: contains not printable characters */
    public int f3391;

    /* renamed from: ۦۖ۟, reason: contains not printable characters */
    public int[] f3392;

    /* renamed from: ۦۗۛ, reason: contains not printable characters */
    public boolean f3393;

    /* renamed from: ۦۗۡ, reason: contains not printable characters */
    public LinearLayout f3394;

    /* renamed from: ۦۗۢ, reason: contains not printable characters */
    public SeekBar f3395;

    /* renamed from: ۦۗۤ, reason: contains not printable characters */
    public vr f3396;

    /* renamed from: ۦۗۥ, reason: contains not printable characters */
    public ColorPanelView f3397;

    /* renamed from: ۦۗۦ, reason: contains not printable characters */
    public boolean f3398;

    /* renamed from: ۦۗۧ, reason: contains not printable characters */
    public TextView f3399;

    /* renamed from: ۦۗۨ, reason: contains not printable characters */
    public ColorPickerView f3400;

    /* renamed from: ۦۗ۫, reason: contains not printable characters */
    public int f3401;

    /* renamed from: ۦۗ۬, reason: contains not printable characters */
    public String f3402;

    /* JADX WARN: Type inference failed for: r0v0, types: [i.as, java.lang.Object] */
    /* renamed from: ۦۖۢ, reason: contains not printable characters */
    public static as m3822() {
        ?? obj = new Object();
        obj.f2830 = R.string.cpv_default_title;
        obj.f2829 = 1;
        obj.f2831 = f3385;
        obj.f2824 = -16777216;
        obj.f2822 = 0;
        obj.f2823 = false;
        obj.f2827 = true;
        obj.f2828 = true;
        obj.f2825 = true;
        obj.f2821 = 1;
        return obj;
    }

    /* renamed from: ۦۖۦ, reason: contains not printable characters */
    public static int m3823(int i2, double d) {
        long parseLong = Long.parseLong(String.format("#%06X", Integer.valueOf(16777215 & i2)).substring(1), 16);
        double d2 = 0.0d;
        if (d < 0.0d) {
            d *= -1.0d;
        } else {
            d2 = 255.0d;
        }
        long j = parseLong >> 16;
        long j2 = (parseLong >> 8) & 255;
        long j3 = parseLong & 255;
        return Color.argb(Color.alpha(i2), (int) (Math.round((d2 - j) * d) + j), (int) (Math.round((d2 - j2) * d) + j2), (int) (Math.round((d2 - j3) * d) + j3));
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        int i2;
        int parseInt;
        int parseInt2;
        String substring;
        int i3;
        String substring2;
        if (this.O.isFocused()) {
            String obj = editable.toString();
            if (obj.startsWith("#")) {
                obj = obj.substring(1);
            }
            int i4 = 255;
            int i5 = 0;
            if (obj.length() == 0) {
                i2 = 0;
                i3 = 0;
            } else {
                if (obj.length() <= 2) {
                    i2 = Integer.parseInt(obj, 16);
                } else {
                    if (obj.length() == 3) {
                        i5 = Integer.parseInt(obj.substring(0, 1), 16);
                        i3 = Integer.parseInt(obj.substring(1, 2), 16);
                        substring2 = obj.substring(2, 3);
                    } else if (obj.length() == 4) {
                        i3 = Integer.parseInt(obj.substring(0, 2), 16);
                        substring2 = obj.substring(2, 4);
                    } else if (obj.length() == 5) {
                        i5 = Integer.parseInt(obj.substring(0, 1), 16);
                        i3 = Integer.parseInt(obj.substring(1, 3), 16);
                        substring2 = obj.substring(3, 5);
                    } else if (obj.length() == 6) {
                        i5 = Integer.parseInt(obj.substring(0, 2), 16);
                        i3 = Integer.parseInt(obj.substring(2, 4), 16);
                        substring2 = obj.substring(4, 6);
                    } else {
                        if (obj.length() == 7) {
                            parseInt = Integer.parseInt(obj.substring(0, 1), 16);
                            i5 = Integer.parseInt(obj.substring(1, 3), 16);
                            parseInt2 = Integer.parseInt(obj.substring(3, 5), 16);
                            substring = obj.substring(5, 7);
                        } else if (obj.length() == 8) {
                            parseInt = Integer.parseInt(obj.substring(0, 2), 16);
                            i5 = Integer.parseInt(obj.substring(2, 4), 16);
                            parseInt2 = Integer.parseInt(obj.substring(4, 6), 16);
                            substring = obj.substring(6, 8);
                        } else {
                            i4 = -1;
                            i2 = -1;
                            i5 = -1;
                        }
                        i4 = parseInt;
                        i2 = Integer.parseInt(substring, 16);
                        i3 = parseInt2;
                    }
                    i2 = Integer.parseInt(substring2, 16);
                }
                i3 = i5;
            }
            int argb = Color.argb(i4, i5, i3, i2);
            if (argb != this.f3400.getColor()) {
                this.f3393 = true;
                this.f3400.m3229(argb, true);
            }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.app.Fragment
    public final void onAttach(Activity activity) {
        super.onAttach(activity);
        if (this.f3389 == null && (activity instanceof cs)) {
            this.f3389 = (cs) activity;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ea  */
    @Override // android.app.DialogFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Dialog onCreateDialog(Bundle bundle) {
        View m3828;
        int i2;
        int i3;
        this.f3387 = getArguments().getInt("id");
        this.f3402 = getArguments().getString("reset");
        this.f3398 = getArguments().getBoolean("alpha");
        this.f3388 = getArguments().getBoolean("showColorShades");
        this.f3401 = getArguments().getInt("colorShape");
        if (bundle == null) {
            this.f3391 = getArguments().getInt("color");
            bundle = getArguments();
        } else {
            this.f3391 = bundle.getInt("color");
        }
        this.f3386 = bundle.getInt("dialogType");
        FrameLayout frameLayout = new FrameLayout(getActivity());
        this.f3390 = frameLayout;
        int i4 = this.f3386;
        int i5 = 1;
        if (i4 != 0) {
            if (i4 == 1) {
                m3828 = m3828();
            }
            i2 = 0;
            ei1 onPositive = new ei1(getActivity()).autoDismiss(false).customView((View) this.f3390, false).positiveText(R.string.cpv_select).onPositive(new xr(this, i2));
            i3 = getArguments().getInt("dialogTitle");
            if (i3 != 0) {
                onPositive.title(i3);
            }
            if (this.f3386 != 0 && getArguments().getBoolean("allowPresets")) {
                i2 = R.string.cpv_presets;
            } else if (this.f3386 == 1 && getArguments().getBoolean("allowCustom")) {
                i2 = R.string.cpv_custom;
            }
            if (i2 != 0) {
                onPositive.neutralText(i2);
            }
            onPositive.negativeText(!TextUtils.isEmpty(this.f3402) ? getString(R.string.cpv_cancel) : this.f3402);
            onPositive.onNegative(new xr(this, 2)).onNeutral(new xr(this, i5));
            return onPositive.build();
        }
        m3828 = m3826();
        frameLayout.addView(m3828);
        i2 = 0;
        ei1 onPositive2 = new ei1(getActivity()).autoDismiss(false).customView((View) this.f3390, false).positiveText(R.string.cpv_select).onPositive(new xr(this, i2));
        i3 = getArguments().getInt("dialogTitle");
        if (i3 != 0) {
        }
        if (this.f3386 != 0) {
        }
        if (this.f3386 == 1) {
            i2 = R.string.cpv_custom;
        }
        if (i2 != 0) {
        }
        onPositive2.negativeText(!TextUtils.isEmpty(this.f3402) ? getString(R.string.cpv_cancel) : this.f3402);
        onPositive2.onNegative(new xr(this, 2)).onNeutral(new xr(this, i5));
        return onPositive2.build();
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.f3389.onDialogDismissed(this.f3387);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.putInt("color", this.f3391);
        bundle.putInt("dialogType", this.f3386);
        super.onSaveInstanceState(bundle);
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public final void onStart() {
        super.onStart();
        Dialog dialog = getDialog();
        dialog.getWindow().clearFlags(131080);
        dialog.getWindow().setSoftInputMode(4);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        EditText editText = this.O;
        if (view == editText || !editText.hasFocus()) {
            return false;
        }
        this.O.clearFocus();
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.O.getWindowToken(), 0);
        this.O.clearFocus();
        return true;
    }

    /* renamed from: ۦۖ۠, reason: contains not printable characters */
    public final void m3824(int i2) {
        this.f3391 = i2;
        this.f3397.setColor(i2);
        if (!this.f3393) {
            m3825(i2);
            if (this.O.hasFocus()) {
                ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(this.O.getWindowToken(), 0);
                this.O.clearFocus();
            }
        }
        this.f3393 = false;
    }

    /* renamed from: ۦۖۡ, reason: contains not printable characters */
    public final void m3825(int i2) {
        this.O.setText(this.f3398 ? String.format("%08X", Integer.valueOf(i2)) : String.format("%06X", Integer.valueOf(i2 & FlexItem.MAX_SIZE)));
    }

    /* renamed from: ۦۖۨ, reason: contains not printable characters */
    public final View m3826() {
        View inflate = View.inflate(getActivity(), R.layout.cpv_dialog_color_picker, null);
        this.f3400 = (ColorPickerView) inflate.findViewById(R.id.cpv_color_picker_view);
        ColorPanelView colorPanelView = (ColorPanelView) inflate.findViewById(R.id.cpv_color_panel_old);
        this.f3397 = (ColorPanelView) inflate.findViewById(R.id.cpv_color_panel_new);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.cpv_arrow_right);
        this.O = (EditText) inflate.findViewById(R.id.cpv_hex);
        int i2 = 0;
        try {
            TypedArray obtainStyledAttributes = getActivity().obtainStyledAttributes(new TypedValue().data, new int[]{android.R.attr.textColorPrimary});
            int color = obtainStyledAttributes.getColor(0, -16777216);
            obtainStyledAttributes.recycle();
            imageView.setColorFilter(color);
        } catch (Exception unused) {
        }
        this.f3400.setAlphaSliderVisible(this.f3398);
        colorPanelView.setColor(getArguments().getInt("color"));
        this.f3400.m3229(this.f3391, true);
        this.f3397.setColor(this.f3391);
        m3825(this.f3391);
        if (!this.f3398) {
            this.O.setFilters(new InputFilter[]{new InputFilter.LengthFilter(6)});
        }
        this.f3397.setOnClickListener(new c2(this, 2));
        inflate.setOnTouchListener(this);
        this.f3400.setOnColorChangedListener(this);
        this.O.addTextChangedListener(this);
        this.O.setOnFocusChangeListener(new yr(this, i2));
        return inflate;
    }

    /* renamed from: ۦۖ۫, reason: contains not printable characters */
    public final void m3827(int i2) {
        int[] iArr = {m3823(i2, 0.9d), m3823(i2, 0.7d), m3823(i2, 0.5d), m3823(i2, 0.333d), m3823(i2, 0.166d), m3823(i2, -0.125d), m3823(i2, -0.25d), m3823(i2, -0.375d), m3823(i2, -0.5d), m3823(i2, -0.675d), m3823(i2, -0.7d), m3823(i2, -0.775d)};
        int i3 = 0;
        if (this.f3394.getChildCount() != 0) {
            while (i3 < this.f3394.getChildCount()) {
                FrameLayout frameLayout = (FrameLayout) this.f3394.getChildAt(i3);
                ColorPanelView colorPanelView = (ColorPanelView) frameLayout.findViewById(R.id.cpv_color_panel_view);
                ImageView imageView = (ImageView) frameLayout.findViewById(R.id.cpv_color_image_view);
                colorPanelView.setColor(iArr[i3]);
                colorPanelView.setTag(Boolean.FALSE);
                imageView.setImageDrawable(null);
                i3++;
            }
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.cpv_item_horizontal_padding);
        while (i3 < 12) {
            int i4 = iArr[i3];
            View inflate = View.inflate(getActivity(), this.f3401 == 0 ? R.layout.cpv_color_item_square : R.layout.cpv_color_item_circle, null);
            ColorPanelView colorPanelView2 = (ColorPanelView) inflate.findViewById(R.id.cpv_color_panel_view);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) colorPanelView2.getLayoutParams();
            marginLayoutParams.rightMargin = dimensionPixelSize;
            marginLayoutParams.leftMargin = dimensionPixelSize;
            colorPanelView2.setLayoutParams(marginLayoutParams);
            colorPanelView2.setColor(i4);
            this.f3394.addView(inflate);
            int i5 = 1;
            colorPanelView2.post(new jn(i4, i5, colorPanelView2));
            colorPanelView2.setOnClickListener(new zr(this, colorPanelView2));
            colorPanelView2.setOnLongClickListener(new tr(colorPanelView2, i5));
            i3++;
        }
    }

    /* renamed from: ۦۖ۬, reason: contains not printable characters */
    public final View m3828() {
        int length;
        int[] iArr;
        View inflate = View.inflate(getActivity(), R.layout.cpv_dialog_presets, null);
        this.f3394 = (LinearLayout) inflate.findViewById(R.id.shades_layout);
        this.f3395 = (SeekBar) inflate.findViewById(R.id.transparency_seekbar);
        this.f3399 = (TextView) inflate.findViewById(R.id.transparency_text);
        GridView gridView = (GridView) inflate.findViewById(R.id.gridView);
        int alpha = Color.alpha(this.f3391);
        int[] intArray = getArguments().getIntArray("presets");
        this.f3392 = intArray;
        int[] iArr2 = f3385;
        if (intArray == null) {
            this.f3392 = iArr2;
            intArray = iArr2;
        }
        int i2 = 0;
        boolean z = intArray == iArr2;
        int[] copyOf = Arrays.copyOf(intArray, intArray.length);
        this.f3392 = copyOf;
        if (alpha != 255) {
            int i3 = 0;
            while (true) {
                iArr = this.f3392;
                if (i3 >= iArr.length) {
                    break;
                }
                int i4 = iArr[i3];
                this.f3392[i3] = Color.argb(alpha, Color.red(i4), Color.green(i4), Color.blue(i4));
                i3++;
            }
            copyOf = iArr;
        }
        int i5 = this.f3391;
        int length2 = copyOf.length;
        int i6 = 0;
        while (true) {
            if (i6 >= length2) {
                int[] iArr3 = new int[length2 + 1];
                iArr3[0] = i5;
                System.arraycopy(copyOf, 0, iArr3, 1, length2);
                copyOf = iArr3;
                break;
            }
            if (copyOf[i6] == i5) {
                break;
            }
            i6++;
        }
        this.f3392 = copyOf;
        if (z && (length = copyOf.length) == 19) {
            int argb = Color.argb(alpha, 0, 0, 0);
            int i7 = 0;
            while (true) {
                if (i7 >= length) {
                    int[] iArr4 = new int[length + 1];
                    iArr4[length] = argb;
                    System.arraycopy(copyOf, 0, iArr4, 0, length);
                    copyOf = iArr4;
                    break;
                }
                if (copyOf[i7] == argb) {
                    break;
                }
                i7++;
            }
            this.f3392 = copyOf;
        }
        if (this.f3388) {
            m3827(this.f3391);
        } else {
            this.f3394.setVisibility(8);
            inflate.findViewById(R.id.shades_divider).setVisibility(8);
        }
        xr xrVar = new xr(this, 3);
        int[] iArr5 = this.f3392;
        int i8 = 0;
        while (true) {
            int[] iArr6 = this.f3392;
            if (i8 >= iArr6.length) {
                i8 = -1;
                break;
            }
            if (iArr6[i8] == this.f3391) {
                break;
            }
            i8++;
        }
        vr vrVar = new vr(xrVar, iArr5, i8, this.f3401);
        this.f3396 = vrVar;
        gridView.setAdapter((ListAdapter) vrVar);
        if (this.f3398) {
            int alpha2 = 255 - Color.alpha(this.f3391);
            this.f3395.setMax(255);
            this.f3395.setProgress(alpha2);
            TextView textView = this.f3399;
            Locale locale = Locale.ENGLISH;
            textView.setText(((int) ((alpha2 * 100.0d) / 255.0d)) + "%");
            this.f3395.setOnSeekBarChangeListener(new wr(this, i2));
        } else {
            inflate.findViewById(R.id.transparency_layout).setVisibility(8);
            inflate.findViewById(R.id.transparency_title).setVisibility(8);
        }
        return inflate;
    }
}
