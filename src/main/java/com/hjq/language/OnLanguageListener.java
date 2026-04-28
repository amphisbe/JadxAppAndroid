package com.hjq.language;

import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public interface OnLanguageListener {
    void onAppLocaleChange(Locale locale, Locale locale2);

    void onSystemLocaleChange(Locale locale, Locale locale2);
}
