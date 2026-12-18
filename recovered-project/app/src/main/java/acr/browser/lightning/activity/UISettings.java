package acr.browser.lightning.activity;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import i.d43;
import i.f30;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: RBMods */
/* loaded from: classes.dex */
public final class UISettings {
    private static final String KEY_BRIGHTNESS = "overlay_persist_brightness";
    private static final String KEY_EQ_CUSTOM_PREFIX = "eq_custom_band_";
    private static final String KEY_EQ_ENABLED = "eq_enabled";
    private static final String KEY_EQ_LOUDNESS = "eq_loudness_gain";
    private static final String KEY_EQ_PRESET = "eq_preset_index";
    private static final String KEY_ROTATION = "overlay_persist_rotation";
    private static final String KEY_SCALE = "overlay_persist_scale";
    private static final String KEY_TOOLBAR_POSITION = "overlay_persist_toolbar_position";
    private static final String KEY_VISUAL_BOOST = "overlay_persist_visual_boost";
    private static final String KEY_VOLUME = "overlay_persist_volume";
    public static final String PERSIST_BRIGHTNESS = "brightness";
    public static final String PERSIST_EQUALIZER = "equalizer";
    public static final String PERSIST_ROTATION = "rotation";
    public static final String PERSIST_SCALE = "scale";
    public static final String PERSIST_TOOLBAR_POSITION = "toolbar_position";
    public static final String PERSIST_VISUAL_BOOST = "visual_boost";
    public static final String PERSIST_VOLUME = "volume";
    private static final String PREFS_FILE = "ui_settings";
    private static volatile UISettings instance;
    private String brightness;
    private int[] eqCustomLevels;
    private boolean eqEnabled;
    private int eqLoudnessGain;
    private int eqPresetIndex;
    private final SharedPreferences prefs;
    private String rotation;
    private String scale;
    private String toolbarPosition;
    private String visualBoost;
    private String volume;

    private UISettings(Context context) {
        this.prefs = context.getApplicationContext().getSharedPreferences(PREFS_FILE, 0);
        loadAll();
    }

    private static boolean getBool(Map<String, ?> map, String str, boolean z) {
        Object obj = map.get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
    }

    public static UISettings getInstance(Context context) {
        if (instance == null) {
            synchronized (UISettings.class) {
                if (instance == null) {
                    instance = new UISettings(context);
                }
            }
        }
        return instance;
    }

    private static int getInt(Map<String, ?> map, String str, int i2) {
        Object obj = map.get(str);
        return obj instanceof Integer ? ((Integer) obj).intValue() : i2;
    }

    private static String getStr(Map<String, ?> map, String str) {
        Object obj = map.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    private void loadAll() {
        Map<String, ?> all = this.prefs.getAll();
        this.scale = getStr(all, KEY_SCALE);
        this.brightness = getStr(all, KEY_BRIGHTNESS);
        this.volume = getStr(all, KEY_VOLUME);
        this.rotation = getStr(all, KEY_ROTATION);
        this.visualBoost = getStr(all, KEY_VISUAL_BOOST);
        this.toolbarPosition = getStr(all, KEY_TOOLBAR_POSITION);
        this.eqEnabled = getBool(all, KEY_EQ_ENABLED, false);
        this.eqLoudnessGain = getInt(all, KEY_EQ_LOUDNESS, 0);
        int i2 = -1;
        this.eqPresetIndex = getInt(all, KEY_EQ_PRESET, -1);
        this.eqCustomLevels = null;
        for (String str : all.keySet()) {
            if (str.startsWith(KEY_EQ_CUSTOM_PREFIX)) {
                try {
                    int parseInt = Integer.parseInt(str.substring(15));
                    if (parseInt > i2) {
                        i2 = parseInt;
                    }
                } catch (NumberFormatException unused) {
                }
            }
        }
        if (i2 >= 0) {
            this.eqCustomLevels = new int[i2 + 1];
            for (int i3 = 0; i3 <= i2; i3++) {
                this.eqCustomLevels[i3] = getInt(all, f30.m5276(i3, KEY_EQ_CUSTOM_PREFIX), 0);
            }
        }
    }

    private void putOrRemove(String str, String str2) {
        SharedPreferences.Editor edit = this.prefs.edit();
        (str2 != null ? edit.putString(str, str2) : edit.remove(str)).apply();
    }

    public String exportToJson() {
        String str;
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, ?> entry : this.prefs.getAll().entrySet()) {
                JSONObject jSONObject2 = new JSONObject();
                Object value = entry.getValue();
                if (value instanceof String) {
                    str = "string";
                } else if (value instanceof Integer) {
                    str = "int";
                } else if (value instanceof Boolean) {
                    str = "boolean";
                } else if (value instanceof Long) {
                    str = "long";
                } else if (value instanceof Float) {
                    str = "float";
                } else if (value instanceof Set) {
                    jSONObject2.put("type", "string_set");
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = ((Set) value).iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    jSONObject2.put("value", jSONArray);
                    jSONObject.put(entry.getKey(), jSONObject2);
                }
                jSONObject2.put("type", str);
                jSONObject2.put("value", value);
                jSONObject.put(entry.getKey(), jSONObject2);
            }
            return jSONObject.toString(2);
        } catch (Exception unused) {
            return "{}";
        }
    }

    public String getBrightness() {
        return this.brightness;
    }

    public int getEqCustomBandLevel(int i2) {
        int[] iArr = this.eqCustomLevels;
        if (iArr == null || i2 < 0 || i2 >= iArr.length) {
            return 0;
        }
        return iArr[i2];
    }

    public int[] getEqCustomLevels() {
        return this.eqCustomLevels;
    }

    public int getEqLoudnessGain() {
        return this.eqLoudnessGain;
    }

    public int getEqPresetIndex() {
        return this.eqPresetIndex;
    }

    public Set<String> getOverlayPersistSet() {
        return d43.m4567(d43.f4112).m7920();
    }

    public String getRotation() {
        return this.rotation;
    }

    public String getScale() {
        return this.scale;
    }

    public String getToolbarPosition() {
        return this.toolbarPosition;
    }

    public String getVisualBoost() {
        return this.visualBoost;
    }

    public String getVolume() {
        return this.volume;
    }

    public void importFromJson(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            SharedPreferences.Editor edit = this.prefs.edit();
            edit.clear();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                String optString = jSONObject2.optString("type", "");
                switch (optString.hashCode()) {
                    case -1572742348:
                        if (optString.equals("string_set")) {
                            JSONArray jSONArray = jSONObject2.getJSONArray("value");
                            LinkedHashSet linkedHashSet = new LinkedHashSet();
                            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                                linkedHashSet.add(jSONArray.getString(i2));
                            }
                            edit.putStringSet(next, linkedHashSet);
                            break;
                        } else {
                            break;
                        }
                    case -891985903:
                        if (optString.equals("string")) {
                            edit.putString(next, jSONObject2.getString("value"));
                            break;
                        } else {
                            break;
                        }
                    case 104431:
                        if (optString.equals("int")) {
                            edit.putInt(next, jSONObject2.getInt("value"));
                            break;
                        } else {
                            break;
                        }
                    case 3327612:
                        if (optString.equals("long")) {
                            edit.putLong(next, jSONObject2.getLong("value"));
                            break;
                        } else {
                            break;
                        }
                    case 64711720:
                        if (optString.equals("boolean")) {
                            edit.putBoolean(next, jSONObject2.getBoolean("value"));
                            break;
                        } else {
                            break;
                        }
                    case 97526364:
                        if (optString.equals("float")) {
                            edit.putFloat(next, (float) jSONObject2.getDouble("value"));
                            break;
                        } else {
                            break;
                        }
                }
            }
            edit.apply();
            loadAll();
        } catch (Exception unused) {
        }
    }

    public boolean isEqEnabled() {
        return this.eqEnabled;
    }

    public boolean isRotationHandled(String str) {
        return d43.m4567(d43.f4112).m7952(str) && shouldPersist("rotation") && !TextUtils.isEmpty(getRotation());
    }

    public void persistEqSettings(boolean z, int i2, int i3, short[] sArr) {
        this.eqEnabled = z;
        this.eqLoudnessGain = i2;
        this.eqPresetIndex = i3;
        SharedPreferences.Editor edit = this.prefs.edit();
        edit.putBoolean(KEY_EQ_ENABLED, z);
        edit.putInt(KEY_EQ_LOUDNESS, i2);
        edit.putInt(KEY_EQ_PRESET, i3);
        if (i3 == -1 && sArr != null) {
            int[] iArr = this.eqCustomLevels;
            if (iArr == null || iArr.length != sArr.length) {
                int length = sArr.length;
                int i4 = length;
                while (true) {
                    int[] iArr2 = this.eqCustomLevels;
                    if (iArr2 == null || i4 >= iArr2.length) {
                        break;
                    }
                    edit.remove(KEY_EQ_CUSTOM_PREFIX + i4);
                    i4++;
                }
                this.eqCustomLevels = new int[length];
            }
            for (int i5 = 0; i5 < sArr.length; i5++) {
                this.eqCustomLevels[i5] = sArr[i5];
                edit.putInt(f30.m5276(i5, KEY_EQ_CUSTOM_PREFIX), sArr[i5]);
            }
        }
        edit.apply();
    }

    public void setBrightness(String str) {
        this.brightness = str;
        putOrRemove(KEY_BRIGHTNESS, str);
    }

    public void setEqCustomBandLevel(int i2, int i3) {
        int[] iArr = this.eqCustomLevels;
        if (iArr == null || i2 >= iArr.length) {
            iArr = new int[Math.max(i2 + 1, iArr == null ? 0 : iArr.length)];
            int[] iArr2 = this.eqCustomLevels;
            if (iArr2 != null) {
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            }
            this.eqCustomLevels = iArr;
        }
        iArr[i2] = i3;
        this.prefs.edit().putInt(KEY_EQ_CUSTOM_PREFIX + i2, i3).apply();
    }

    public void setEqEnabled(boolean z) {
        this.eqEnabled = z;
        this.prefs.edit().putBoolean(KEY_EQ_ENABLED, z).apply();
    }

    public void setEqLoudnessGain(int i2) {
        this.eqLoudnessGain = i2;
        this.prefs.edit().putInt(KEY_EQ_LOUDNESS, i2).apply();
    }

    public void setEqPresetIndex(int i2) {
        this.eqPresetIndex = i2;
        this.prefs.edit().putInt(KEY_EQ_PRESET, i2).apply();
    }

    public void setRotation(String str) {
        this.rotation = str;
        putOrRemove(KEY_ROTATION, str);
    }

    public void setScale(String str) {
        this.scale = str;
        putOrRemove(KEY_SCALE, str);
    }

    public void setToolbarPosition(String str) {
        this.toolbarPosition = str;
        putOrRemove(KEY_TOOLBAR_POSITION, str);
    }

    public void setVisualBoost(String str) {
        this.visualBoost = str;
        putOrRemove(KEY_VISUAL_BOOST, str);
    }

    public void setVolume(String str) {
        this.volume = str;
        putOrRemove(KEY_VOLUME, str);
    }

    public boolean shouldPersist(String str) {
        return ((TreeSet) d43.m4567(d43.f4112).m7920()).contains(str);
    }
}
