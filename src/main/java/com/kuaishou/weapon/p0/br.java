package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import java.security.SecureRandom;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class br {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f21145a;

    public static String a(int i7) {
        int iNextInt;
        StringBuilder sb2 = new StringBuilder();
        if (i7 < 3) {
            i7 = 3;
        }
        SecureRandom secureRandom = new SecureRandom();
        for (int i9 = 0; i9 < i7; i9++) {
            int iNextInt2 = secureRandom.nextInt(3);
            if (iNextInt2 != 0) {
                if (iNextInt2 == 1) {
                    iNextInt = secureRandom.nextInt(25) + 65;
                } else if (iNextInt2 == 2) {
                    iNextInt = secureRandom.nextInt(25) + 97;
                }
                sb2.append((char) iNextInt);
            } else {
                sb2.append(secureRandom.nextInt(10));
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static synchronized String a(Context context) {
        if (!TextUtils.isEmpty(f21145a)) {
            return f21145a;
        }
        h hVarA = h.a(context, "re_po_rt");
        boolean zE = hVarA.e("a1_p_s_p_s");
        boolean zE2 = hVarA.e("a1_p_s_p_s_c_b");
        String strA = bs.a(context, dd.a(context));
        if (!TextUtils.isEmpty(strA)) {
            f21145a = strA;
            return strA;
        }
        String strC = "";
        String strF = "";
        if (zE || zE2) {
            strC = bf.c(context);
            strF = bf.f(context);
        }
        String str = (TextUtils.isEmpty(strC) || strC.startsWith("RISK")) ? "0" : strC;
        String strA2 = new bl(context).a(a(context, strC, strF).toUpperCase() + "|" + new StringBuffer(str).reverse().toString().toUpperCase(), bg.f21113u);
        if (!TextUtils.isEmpty(strA2)) {
            bs.a(strA2, context, dd.a(context));
            f21145a = strA2;
            return strA2;
        }
        return "";
    }

    public static String a(Context context, String str, String str2) {
        try {
            String string = UUID.randomUUID().toString();
            String strA = f.a(str + str2 + (context != null ? context.getPackageName() : "") + string);
            return TextUtils.isEmpty(strA) ? "" : strA;
        } catch (Throwable unused) {
            return "";
        }
    }
}
