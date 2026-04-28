package com.example.shortsky.common.language;

import J9.j;
import com.example.shortsky.Config;
import com.example.shortsky.model.LanguageModel;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import mb.u;

/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final String a(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        try {
            LanUtil lanUtil = LanUtil.INSTANCE;
            if (lanUtil.getLan() == null) {
                return str;
            }
            Config config = Config.INSTANCE;
            if (config.getLanguage() == null) {
                return str;
            }
            LanguageModel language = config.getLanguage();
            Intrinsics.checkNotNull(language);
            String name = language.getName();
            b lan = lanUtil.getLan();
            Intrinsics.checkNotNull(lan);
            Map map = (Map) lan.f19208b.get(name);
            if (map == null) {
                return str;
            }
            String str2 = (String) map.get(str);
            return str2 == null ? str : str2;
        } catch (Exception e2) {
            e2.printStackTrace();
            return str;
        }
    }

    public static final String b(String str, String... args) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(args, "args");
        String strA = a(str);
        int i7 = 0;
        for (String str2 : args) {
            i7++;
            strA = u.a0(strA, "@params" + (args.length > 1 ? String.valueOf(i7) : ""), str2);
        }
        return strA;
    }

    public static final String c(String str, j... params) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        String strA = a(str);
        for (j jVar : params) {
            strA = u.a0(strA, "@" + ((String) jVar.f4471a), (String) jVar.f4472b);
        }
        return strA;
    }
}
