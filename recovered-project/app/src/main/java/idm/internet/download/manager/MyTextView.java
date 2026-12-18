package idm.internet.download.manager;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import i.d43;
import java.util.HashMap;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class MyTextView extends AppCompatTextView {

    /* renamed from: ۦۖۘ, reason: contains not printable characters */
    public boolean f17966;

    public MyTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17966 = false;
        try {
            String attributeValue = attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "textStyle");
            HashMap hashMap = d43.O;
            Integer.valueOf(attributeValue.startsWith("0x") ? attributeValue.substring(2) : attributeValue);
        } catch (Exception unused) {
        }
        mo10461(context, attributeSet);
    }

    public MyTextView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.f17966 = false;
        mo10461(context, attributeSet);
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        try {
            if (parcelable instanceof Bundle) {
                Bundle bundle = (Bundle) parcelable;
                parcelable = bundle.getParcelable("instanceState");
                String string = bundle.getString("text");
                if (string != null && string.length() > 0) {
                    setText(string);
                }
            }
        } catch (Exception unused) {
        }
        super.onRestoreInstanceState(parcelable);
    }

    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("instanceState", super.onSaveInstanceState());
        if (getText() != null && getText().length() > 0) {
            bundle.putString("text", getText().toString());
        }
        return bundle;
    }

    @Override // android.widget.TextView
    public final void setSingleLine() {
        super.setSingleLine();
        this.f17966 = true;
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z) {
        super.setSingleLine(z);
        this.f17966 = z;
    }

    /* renamed from: ۦۖۨ */
    public void mo10461(Context context, AttributeSet attributeSet) {
        try {
            Integer m7879 = d43.m4567(context).m7879(null);
            if (m7879 != null) {
                setTextColor(m7879.intValue());
            }
        } catch (Throwable unused) {
        }
        if (attributeSet != null) {
            try {
                this.f17966 = attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", this.f17966);
            } catch (Throwable unused2) {
            }
        }
    }
}
