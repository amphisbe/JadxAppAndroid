package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;

/* JADX INFO: loaded from: classes3.dex */
public class k7 {
    public static String a(String str, String str2, String str3) {
        if (ServiceManager.getContext() == null) {
            return str3;
        }
        String strB = o7.b(str, str2, str3);
        return s6.c(strB) ? s6.a(strB) : strB;
    }
}
