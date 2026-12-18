package acr.browser.lightning.app;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import i.d43;
import java.util.Locale;

/* compiled from: RBMods */
/* loaded from: classes3.dex */
public class IDMContextWrapper {
    private static final String DEFAULT_LANGUAGE = "en";
    private static final String LANGUAGE_PREFERENCE_KEY = "idm_pref_language";

    private static void updateResources(Context context, Locale locale) {
        Configuration configuration = new Configuration(context.getResources().getConfiguration());
        configuration.setLocale(locale);
        context.getResources().updateConfiguration(configuration, context.getResources().getDisplayMetrics());
    }

    public static ContextWrapper wrap(Context context, String str) {
        if (d43.m4749(str) || str.compareToIgnoreCase("default") == 0) {
            return new ContextWrapper(context);
        }
        Locale locale = str.contains("_") ? new Locale(str.split("_")[0], str.split("_")[1]) : new Locale(str);
        Locale.setDefault(locale);
        Configuration configuration = new Configuration();
        configuration.fontScale = 0.0f;
        configuration.setLocale(locale);
        try {
            return new ContextWrapper(context.createConfigurationContext(configuration));
        } catch (Throwable th) {
            th.printStackTrace();
            try {
                updateResources(context, locale);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
            return new ContextWrapper(context);
        }
    }

    public static ContextWrapper wrapWithAppLanguage(Context context) {
        return wrap(context, d43.m4567(context.getApplicationContext()).f11010);
    }

    public static ContextWrapper wrapWithStoredAppLanguage(Context context) {
        return wrap(context, d43.m4566(context.getApplicationContext()).m7603(LANGUAGE_PREFERENCE_KEY, DEFAULT_LANGUAGE));
    }
}
