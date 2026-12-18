package acr.browser.lightning.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aspsine.multithreaddownload.core.BannerInfo;
import com.turbr00t.idm.R;
import i.d43;
import i.r60;
import i.rz0;
import i.tj2;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class BannerView extends FrameLayout {
    private static final int DEFAULT_ACTION_BACKGROUND_COLOR = -16160357;
    private static final int DEFAULT_ACTION_TEXT_COLOR = -1;
    private static final int DEFAULT_BACKGROUND_COLOR = -3355444;
    private static final int DEFAULT_TITLE_TEXT_COLOR = -16777216;
    private Button action;
    private ImageView icon;
    private volatile boolean initialized;
    private TextView title;

    public BannerView(Context context) {
        super(context);
        this.initialized = false;
    }

    public BannerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.initialized = false;
    }

    public BannerView(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.initialized = false;
    }

    public BannerView(Context context, AttributeSet attributeSet, int i2, int i3) {
        super(context, attributeSet, i2, i3);
        this.initialized = false;
    }

    public /* synthetic */ void lambda$setAd$0(BannerInfo bannerInfo, View view) {
        rz0.m9026(getContext(), bannerInfo);
    }

    private void setAd(Integer num, BannerInfo bannerInfo) {
        Drawable background;
        Button button;
        int colorActionBackgroundColor;
        int colorActionBackgroundColor2;
        if (this.icon == null || this.title == null || this.action == null) {
            return;
        }
        Activity m4457 = d43.m4457(getContext());
        if (!BannerManager.getInstance().isNetworkAdShowing(m4457)) {
            if (bannerInfo != null) {
                setBackgroundColor(bannerInfo.getColorBackgroundColor() == 0 ? DEFAULT_BACKGROUND_COLOR : bannerInfo.getColorBackgroundColor());
                Bitmap iconBitmap = bannerInfo.getIconBitmap();
                ImageView imageView = this.icon;
                if (iconBitmap == null) {
                    setVisibilityIfChanged(imageView, 8);
                } else {
                    imageView.setImageBitmap(bannerInfo.getIconBitmap());
                    setVisibilityIfChanged(this.icon, 0);
                }
                if (TextUtils.isEmpty(bannerInfo.getDecodedTitle())) {
                    setVisibilityIfChanged(this.title, 8);
                } else {
                    this.title.setTextColor(bannerInfo.getColorTitleTextColor() == 0 ? DEFAULT_TITLE_TEXT_COLOR : bannerInfo.getColorTitleTextColor());
                    this.title.setText(bannerInfo.getDecodedTitle());
                    setVisibilityIfChanged(this.title, 0);
                }
                if (TextUtils.isEmpty(bannerInfo.getActionText())) {
                    setVisibilityIfChanged(this.action, 8);
                } else {
                    int colorActionBackgroundColor3 = bannerInfo.getColorActionBackgroundColor();
                    Button button2 = this.action;
                    if (colorActionBackgroundColor3 == 0) {
                        background = button2.getBackground();
                        if (background != null) {
                            colorActionBackgroundColor2 = DEFAULT_ACTION_BACKGROUND_COLOR;
                            background.setColorFilter(colorActionBackgroundColor2, PorterDuff.Mode.SRC_IN);
                            this.action.setBackgroundDrawable(background);
                        } else {
                            button = this.action;
                            colorActionBackgroundColor = DEFAULT_ACTION_BACKGROUND_COLOR;
                            button.setBackgroundColor(colorActionBackgroundColor);
                        }
                    } else {
                        background = button2.getBackground();
                        if (background != null) {
                            colorActionBackgroundColor2 = bannerInfo.getColorActionBackgroundColor();
                            background.setColorFilter(colorActionBackgroundColor2, PorterDuff.Mode.SRC_IN);
                            this.action.setBackgroundDrawable(background);
                        } else {
                            button = this.action;
                            colorActionBackgroundColor = bannerInfo.getColorActionBackgroundColor();
                            button.setBackgroundColor(colorActionBackgroundColor);
                        }
                    }
                    this.action.setTextColor(bannerInfo.getColorActionTextColor() == 0 ? -1 : bannerInfo.getColorActionTextColor());
                    this.action.setText(bannerInfo.getActionText());
                    setVisibilityIfChanged(this.action, 0);
                }
                setOnClickListener(new r60(2, this, bannerInfo));
                setVisibilityIfChanged(this, 0);
                return;
            }
            if (num != null && m4457 != null && num.compareTo(Integer.valueOf(m4457.hashCode())) != 0) {
                return;
            }
        }
        setVisibilityIfChanged(this, 8);
    }

    private static void setVisibilityIfChanged(View view, int i2) {
        if (i2 != view.getVisibility()) {
            view.setVisibility(i2);
        }
    }

    private void setupAdView() {
        try {
            if (this.initialized) {
                return;
            }
            this.icon = (ImageView) findViewById(R.id.icon);
            this.title = (TextView) findViewById(R.id.title);
            this.action = (Button) findViewById(R.id.action);
            this.initialized = true;
            setAd(null, BannerManager.getInstance().getCurrentAd());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @tj2
    public void onAdReceived(DefaultBannerCallback defaultBannerCallback) {
        if (defaultBannerCallback != null) {
            setAd(defaultBannerCallback.getActivityHashCode(), defaultBannerCallback.getBannerInfo());
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        setupAdView();
    }
}
