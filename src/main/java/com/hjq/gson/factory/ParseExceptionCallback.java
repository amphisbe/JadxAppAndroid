package com.hjq.gson.factory;

import f7.C3471a;
import g7.EnumC3518b;

/* JADX INFO: loaded from: classes3.dex */
public interface ParseExceptionCallback {
    void onParseListItemException(C3471a<?> c3471a, String str, EnumC3518b enumC3518b);

    void onParseMapItemException(C3471a<?> c3471a, String str, String str2, EnumC3518b enumC3518b);

    void onParseObjectException(C3471a<?> c3471a, String str, EnumC3518b enumC3518b);
}
