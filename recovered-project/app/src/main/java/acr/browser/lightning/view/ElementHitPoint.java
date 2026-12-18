package acr.browser.lightning.view;

import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class ElementHitPoint {
    private static final long CLOCK_ROUNDING_MS = 5;
    private static final long LONG_PRESS_TIME_TOLERANCE_MS = 32;
    static final long MAX_CAPTURE_AGE_MS = 250;
    final long capturedUptime;
    final String document;
    final double eventUptime;
    final boolean mainFrame;
    final boolean press;
    public final float x;
    public final float y;

    private ElementHitPoint(float f, float f2, double d, long j, String str, boolean z, boolean z2) {
        this.x = f;
        this.y = f2;
        this.eventUptime = d;
        this.capturedUptime = j;
        this.document = str;
        this.mainFrame = z;
        this.press = z2;
    }

    private static boolean finite(double d) {
        return (Double.isNaN(d) || Double.isInfinite(d)) ? false : true;
    }

    public static ElementHitPoint fromJson(String str, long j, long j2) {
        if (str != null && str.length() <= 1024) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                double number = number(jSONObject, "x");
                double number2 = number(jSONObject, "y");
                double number3 = number(jSONObject, "eventAge");
                double number4 = number(jSONObject, "capturedAt");
                Object obj = jSONObject.get("document");
                Object obj2 = jSONObject.get("mainFrame");
                Object obj3 = jSONObject.has("press") ? jSONObject.get("press") : Boolean.FALSE;
                float f = (float) number;
                if (isFraction(f)) {
                    float f2 = (float) number2;
                    if (isFraction(f2) && finite(number3) && number3 >= 0.0d && finite(number4) && (obj instanceof String) && !((String) obj).isEmpty() && ((String) obj).length() <= 128 && (obj2 instanceof Boolean) && (obj3 instanceof Boolean)) {
                        double d = j2 - number4;
                        if (d >= -5.0d && d <= 250.0d) {
                            long round = j - Math.round(Math.max(0.0d, d));
                            double d2 = round - number3;
                            if (d2 >= 0.0d && finite(d2)) {
                                return new ElementHitPoint(f, f2, d2, round, (String) obj, ((Boolean) obj2).booleanValue(), ((Boolean) obj3).booleanValue());
                            }
                        }
                    }
                }
            } catch (JSONException unused) {
            }
        }
        return null;
    }

    public static ElementHitPoint fromView(float f, float f2, int i2, int i3, long j, long j2) {
        if (i2 <= 0 || i3 <= 0 || j < 0 || j > j2) {
            return null;
        }
        float f3 = f / i2;
        float f4 = f2 / i3;
        if (isFraction(f3) && isFraction(f4)) {
            return new ElementHitPoint(f3, f4, j, j2, null, true, true);
        }
        return null;
    }

    private static boolean isFraction(double d) {
        return finite(d) && d >= 0.0d && d < 1.0d;
    }

    private static double number(JSONObject jSONObject, String str) {
        Object obj = jSONObject.get(str);
        if (obj instanceof Number) {
            return ((Number) obj).doubleValue();
        }
        return Double.NaN;
    }

    public boolean isForPress(long j, long j2) {
        if (this.press) {
            long j3 = this.capturedUptime;
            if (j2 < j3 || j3 < j || Math.abs(this.eventUptime - j) > 32.0d) {
                return false;
            }
        } else {
            if (!isFresh(j2)) {
                return false;
            }
            double d = this.eventUptime;
            if (d < j || d > j2) {
                return false;
            }
        }
        return true;
    }

    public boolean isFresh(long j) {
        long j2 = this.capturedUptime;
        return j >= j2 && j - j2 <= MAX_CAPTURE_AGE_MS;
    }

    public boolean isLongPress(long j, long j2) {
        return isFresh(j2) && this.capturedUptime >= j && Math.abs(this.eventUptime - ((double) j)) <= 32.0d;
    }
}
