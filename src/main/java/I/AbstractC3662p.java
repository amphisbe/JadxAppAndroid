package i;

import android.content.res.Configuration;
import android.os.LocaleList;

/* JADX INFO: renamed from: i.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3662p {
    public static void a(Configuration configuration, Configuration configuration2, Configuration configuration3) {
        LocaleList locales = configuration.getLocales();
        LocaleList locales2 = configuration2.getLocales();
        if (locales.equals(locales2)) {
            return;
        }
        configuration3.setLocales(locales2);
        configuration3.locale = configuration2.locale;
    }

    public static I.m b(Configuration configuration) {
        return I.m.a(configuration.getLocales().toLanguageTags());
    }

    public static void c(I.m mVar) {
        LocaleList.setDefault(LocaleList.forLanguageTags(mVar.f3878a.f3879a.toLanguageTags()));
    }

    public static void d(Configuration configuration, I.m mVar) {
        configuration.setLocales(LocaleList.forLanguageTags(mVar.f3878a.f3879a.toLanguageTags()));
    }
}
