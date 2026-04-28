package com.hjq.language;

import B5.b;
import android.app.Application;
import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.os.LocaleList;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.TextUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class MultiLanguages {
    private static Application sApplication;
    private static OnLanguageListener sLanguageListener;

    public static Context attach(Context context) {
        Locale appLanguage = getAppLanguage(context);
        return LanguagesUtils.getLocale(context).equals(appLanguage) ? context : LanguagesUtils.attachLanguages(context, appLanguage);
    }

    public static boolean clearAppLanguage(Context context) {
        LanguagesConfig.clearLanguageSetting(context);
        if (LanguagesUtils.getLocale(context).equals(getSystemLanguage(sApplication))) {
            return false;
        }
        LanguagesUtils.updateLanguages(context.getResources(), getSystemLanguage(sApplication));
        LanguagesUtils.setDefaultLocale(context);
        Application application = sApplication;
        if (context == application) {
            return true;
        }
        LanguagesUtils.updateLanguages(application.getResources(), getSystemLanguage(sApplication));
        return true;
    }

    public static boolean equalsCountry(Locale locale, Locale locale2) {
        return equalsLanguage(locale, locale2) && TextUtils.equals(locale.getCountry(), locale2.getCountry());
    }

    public static boolean equalsLanguage(Locale locale, Locale locale2) {
        return TextUtils.equals(locale.getLanguage(), locale2.getLanguage());
    }

    public static Resources generateLanguageResources(Context context, Locale locale) {
        return LanguagesUtils.generateLanguageResources(context, locale);
    }

    public static Locale getAppLanguage(Context context) {
        return isSystemLanguage(context) ? getSystemLanguage(context) : LanguagesConfig.readAppLanguageSetting(context);
    }

    public static String getLanguageString(Context context, Locale locale, int i7) {
        return generateLanguageResources(context, locale).getString(i7);
    }

    public static OnLanguageListener getOnLanguagesListener() {
        return sLanguageListener;
    }

    public static Locale getSystemLanguage(Context context) {
        return LanguagesUtils.getSystemLocale(context);
    }

    public static void init(Application application) {
        init(application, true);
    }

    public static boolean isSystemLanguage(Context context) {
        return LanguagesConfig.isSystemLanguage(context);
    }

    public static boolean setAppLanguage(Context context, Locale locale) {
        LanguagesConfig.saveAppLanguageSetting(context, locale);
        if (LanguagesUtils.getLocale(context).equals(locale)) {
            return false;
        }
        Locale locale2 = LanguagesUtils.getLocale(context);
        LanguagesUtils.updateLanguages(context.getResources(), locale);
        Application application = sApplication;
        if (context != application) {
            LanguagesUtils.updateLanguages(application.getResources(), locale);
        }
        LanguagesUtils.setDefaultLocale(context);
        OnLanguageListener onLanguageListener = sLanguageListener;
        if (onLanguageListener == null) {
            return true;
        }
        onLanguageListener.onAppLocaleChange(locale2, locale);
        return true;
    }

    public static void setDefaultLanguage(Locale locale) {
        LanguagesConfig.setDefaultLanguage(locale);
    }

    public static void setOnLanguageListener(OnLanguageListener onLanguageListener) {
        sLanguageListener = onLanguageListener;
    }

    public static void setSharedPreferencesName(String str) {
        LanguagesConfig.setSharedPreferencesName(str);
    }

    public static void updateAppLanguage(Context context) {
        updateAppLanguage(context, context.getResources());
    }

    public static void init(final Application application, boolean z3) {
        LocaleManager localeManagerA;
        if (sApplication != null) {
            return;
        }
        sApplication = application;
        LanguagesUtils.setDefaultLocale(application);
        if (z3) {
            ActivityLanguages.inject(application);
        }
        if (Build.VERSION.SDK_INT >= 33 && (localeManagerA = b.a(application.getSystemService(b.p()))) != null) {
            if (isSystemLanguage(application)) {
                localeManagerA.setApplicationLocales(LocaleList.getEmptyLocaleList());
            } else {
                localeManagerA.setApplicationLocales(new LocaleList(getAppLanguage(application)));
            }
        }
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler() { // from class: com.hjq.language.MultiLanguages.1
            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                ConfigurationObserver.register(application);
                LocaleChangeReceiver.register(application);
                return false;
            }
        });
    }

    public static void updateAppLanguage(Context context, Resources resources) {
        if (resources == null || LanguagesUtils.getLocale(resources.getConfiguration()).equals(getAppLanguage(context))) {
            return;
        }
        LanguagesUtils.updateLanguages(resources, getAppLanguage(context));
    }
}
