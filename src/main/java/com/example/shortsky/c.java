package com.example.shortsky;

import com.hjq.language.OnLanguageListener;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements OnLanguageListener {
    @Override // com.hjq.language.OnLanguageListener
    public final void onAppLocaleChange(Locale oldLocale, Locale newLocale) {
        Intrinsics.checkNotNullParameter(oldLocale, "oldLocale");
        Intrinsics.checkNotNullParameter(newLocale, "newLocale");
    }

    @Override // com.hjq.language.OnLanguageListener
    public final void onSystemLocaleChange(Locale oldLocale, Locale newLocale) {
        Intrinsics.checkNotNullParameter(oldLocale, "oldLocale");
        Intrinsics.checkNotNullParameter(newLocale, "newLocale");
        Config.INSTANCE.setSystemLocale(newLocale);
    }
}
