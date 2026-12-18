package com.google.android.material.button;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.google.android.material.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialSplitButton;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;
import i.i63;
import i.jk;
import i.u53;
import i.v53;

/* compiled from: RBMods */
/* loaded from: classes2.dex */
public class MaterialSplitButton extends MaterialButtonGroup {
    private static final int DEF_STYLE_RES = R.style.Widget_Material3_MaterialSplitButton;
    private static final int REQUIRED_BUTTON_COUNT = 2;

    public MaterialSplitButton(Context context) {
        this(context, null);
    }

    public MaterialSplitButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSplitButtonStyle);
    }

    public MaterialSplitButton(Context context, AttributeSet attributeSet, int i2) {
        super(MaterialThemeOverlay.wrap(context, attributeSet, i2, DEF_STYLE_RES), attributeSet, i2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$addView$0(MaterialButton materialButton, MaterialButton materialButton2, boolean z) {
        String string = getResources().getString(z ? R.string.mtrl_button_expanded_content_description : R.string.mtrl_button_collapsed_content_description);
        u53 u53Var = i63.f7043;
        new v53(com.turbr00t.idm.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m3967(materialButton, string);
    }

    @Override // com.google.android.material.button.MaterialButtonGroup, android.view.ViewGroup
    public void addView(View view, int i2, ViewGroup.LayoutParams layoutParams) {
        String str;
        if (!(view instanceof MaterialButton)) {
            str = "MaterialSplitButton can only hold MaterialButtons.";
        } else {
            if (getChildCount() <= 2) {
                final MaterialButton materialButton = (MaterialButton) view;
                super.addView(view, i2, layoutParams);
                if (indexOfChild(view) == 1) {
                    materialButton.setCheckable(true);
                    materialButton.setA11yClassName(Button.class.getName());
                    String string = getResources().getString(materialButton.isChecked() ? R.string.mtrl_button_expanded_content_description : R.string.mtrl_button_collapsed_content_description);
                    u53 u53Var = i63.f7043;
                    new v53(com.turbr00t.idm.R.id.tag_state_description, CharSequence.class, 64, 30, 2).m3967(materialButton, string);
                    materialButton.addOnCheckedChangeListener(new MaterialButton.OnCheckedChangeListener() { // from class: i.wi1
                        @Override // com.google.android.material.button.MaterialButton.OnCheckedChangeListener
                        public final void onCheckedChanged(MaterialButton materialButton2, boolean z) {
                            MaterialSplitButton.this.lambda$addView$0(materialButton, materialButton2, z);
                        }
                    });
                    return;
                }
                return;
            }
            str = "MaterialSplitButton can only hold two MaterialButtons.";
        }
        jk.m6316(str);
    }
}
