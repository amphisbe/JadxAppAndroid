package com.hjq.language;

import B5.b;
import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
final class LanguagesUtils {
    public static Context attachLanguages(Context context, Locale locale) {
        Resources resources = context.getResources();
        Configuration configuration = new Configuration(resources.getConfiguration());
        setLocale(configuration, locale);
        Context contextCreateConfigurationContext = context.createConfigurationContext(configuration);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
        return contextCreateConfigurationContext;
    }

    public static Resources generateLanguageResources(Context context, Locale locale) {
        Configuration configuration = new Configuration();
        setLocale(configuration, locale);
        return context.createConfigurationContext(configuration).getResources();
    }

    public static Locale getLocale(Context context) {
        return getLocale(context.getResources().getConfiguration());
    }

    public static Locale getSystemLocale(Context context) {
        LocaleManager localeManagerA;
        return (Build.VERSION.SDK_INT < 33 || (localeManagerA = b.a(context.getSystemService(b.p()))) == null) ? getLocale(Resources.getSystem().getConfiguration()) : localeManagerA.getSystemLocales().get(0);
    }

    public static void setDefaultLocale(Context context) {
        LocaleList.setDefault(context.getResources().getConfiguration().getLocales());
    }

    public static void setLocale(Configuration configuration, Locale locale) {
        configuration.setLocales(new LocaleList(locale));
    }

    public static void updateConfigurationChanged(Context context, Configuration configuration, Locale locale) {
        Configuration configuration2 = new Configuration(configuration);
        setLocale(configuration2, locale);
        Resources resources = context.getResources();
        resources.updateConfiguration(configuration2, resources.getDisplayMetrics());
    }

    public static void updateLanguages(Resources resources, Locale locale) {
        Configuration configuration = resources.getConfiguration();
        setLocale(configuration, locale);
        resources.updateConfiguration(configuration, resources.getDisplayMetrics());
    }

    public static Locale getLocale(Configuration configuration) {
        return configuration.getLocales().get(0);
    }
}
