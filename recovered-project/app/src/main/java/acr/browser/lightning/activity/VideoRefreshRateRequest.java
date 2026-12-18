package acr.browser.lightning.activity;

import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import java.util.Arrays;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class VideoRefreshRateRequest {
    private static final double MAX_FRAME_RATE = 250.0d;
    static final float MAX_REFRESH_RATE_HZ = 60.6f;
    private static final double MIN_FRAME_RATE = 5.0d;
    static final float MIN_REFRESH_RATE_HZ = 23.9f;
    private static final double MULTIPLE_TOLERANCE = 0.01d;
    private static final String TAG = "VideoRefreshRate";
    private float mCeiling;
    private Boolean mDisplayHasChoices;
    private boolean mFailed;
    private float mPrevious;
    private float[] mRates;
    private boolean mRatesRead;
    private float mRequested;
    private Window mWindow;

    public static float chooseRefreshRate(double d, double d2, float[] fArr, float f) {
        double d3 = d * d2;
        if (fArr == null || d3 < MIN_FRAME_RATE || d3 > MAX_FRAME_RATE) {
            return 0.0f;
        }
        float f2 = 0.0f;
        float f3 = 0.0f;
        for (float f4 : fArr) {
            if (f4 >= MIN_REFRESH_RATE_HZ && f4 <= f) {
                if (f4 > f3) {
                    f3 = f4;
                }
                double d4 = f4 / d3;
                long round = Math.round(d4);
                if (round >= 1) {
                    double d5 = round;
                    if (Math.abs(d4 - d5) <= d5 * MULTIPLE_TOLERANCE && (f2 == 0.0f || f4 < f2)) {
                        f2 = f4;
                    }
                }
            }
        }
        if (f2 != 0.0f) {
            return f2;
        }
        if (f >= MAX_REFRESH_RATE_HZ || f3 >= d3) {
            return f3;
        }
        return 0.0f;
    }

    private void drop() {
        Window window = this.mWindow;
        float f = this.mRequested;
        this.mWindow = null;
        this.mRequested = 0.0f;
        if (window == null || f == 0.0f) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        if (attributes.preferredRefreshRate == f) {
            attributes.preferredRefreshRate = this.mPrevious;
            window.setAttributes(attributes);
        }
    }

    private static float panelRefreshRate(Window window) {
        Display defaultDisplay = window.getWindowManager().getDefaultDisplay();
        if (defaultDisplay == null) {
            return 0.0f;
        }
        return defaultDisplay.getMode().getRefreshRate();
    }

    public static float[] readSupportedRates(Window window) {
        Display defaultDisplay = window.getWindowManager().getDefaultDisplay();
        if (defaultDisplay != null) {
            Display.Mode mode = defaultDisplay.getMode();
            Display.Mode[] supportedModes = defaultDisplay.getSupportedModes();
            float[] fArr = new float[supportedModes.length];
            int i2 = 0;
            for (Display.Mode mode2 : supportedModes) {
                if (mode2.getPhysicalWidth() == mode.getPhysicalWidth() && mode2.getPhysicalHeight() == mode.getPhysicalHeight()) {
                    float refreshRate = mode2.getRefreshRate();
                    boolean z = false;
                    for (int i3 = 0; i3 < i2 && !z; i3++) {
                        z = fArr[i3] == refreshRate;
                    }
                    if (!z) {
                        fArr[i2] = refreshRate;
                        i2++;
                    }
                }
            }
            if (i2 >= 2) {
                return Arrays.copyOf(fArr, i2);
            }
        }
        return null;
    }

    public boolean canRequest(Window window) {
        if (this.mFailed || window == null) {
            return false;
        }
        Boolean bool = this.mDisplayHasChoices;
        if (bool == null) {
            try {
                bool = Boolean.valueOf(readSupportedRates(window) != null);
                this.mDisplayHasChoices = bool;
            } catch (Throwable unused) {
                bool = Boolean.FALSE;
                this.mDisplayHasChoices = bool;
            }
        }
        return bool.booleanValue();
    }

    public void clear() {
        this.mRates = null;
        this.mRatesRead = false;
        try {
            drop();
        } catch (Throwable th) {
            fail(th);
        }
    }

    public void fail(Throwable th) {
        this.mFailed = true;
        Window window = this.mWindow;
        float f = this.mRequested;
        this.mWindow = null;
        this.mRequested = 0.0f;
        if (window == null || f == 0.0f) {
            return;
        }
        try {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes.preferredRefreshRate == f) {
                attributes.preferredRefreshRate = this.mPrevious;
                window.setAttributes(attributes);
            }
        } catch (Throwable unused) {
        }
    }

    public void update(Window window, double d, double d2) {
        if (this.mFailed || window == null) {
            return;
        }
        try {
            Window window2 = this.mWindow;
            if (window2 != null && window2 != window) {
                clear();
            }
            if (d > 0.0d) {
                if (!this.mRatesRead) {
                    this.mRates = readSupportedRates(window);
                    this.mCeiling = Math.min(MAX_REFRESH_RATE_HZ, panelRefreshRate(window) * 1.01f);
                    this.mRatesRead = true;
                }
                float chooseRefreshRate = chooseRefreshRate(d, d2, this.mRates, this.mCeiling);
                if (chooseRefreshRate != 0.0f) {
                    if (chooseRefreshRate != this.mRequested) {
                        WindowManager.LayoutParams attributes = window.getAttributes();
                        if (this.mRequested == 0.0f) {
                            this.mPrevious = attributes.preferredRefreshRate;
                        }
                        attributes.preferredRefreshRate = chooseRefreshRate;
                        this.mWindow = window;
                        this.mRequested = chooseRefreshRate;
                        window.setAttributes(attributes);
                        return;
                    }
                    return;
                }
            }
            drop();
        } catch (Throwable th) {
            fail(th);
        }
    }
}
