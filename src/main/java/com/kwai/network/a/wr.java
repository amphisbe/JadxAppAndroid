package com.kwai.network.a;

import android.content.Context;
import android.text.TextUtils;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.b0;
import com.kwai.network.a.l;
import f8.C3473b;
import java.io.IOException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes3.dex */
public final class wr implements b0 {
    @Override // com.kwai.network.a.b0
    public b0.a a(Context context) {
        l.b bVar;
        l.a aVar = new l.a();
        aVar.f22554b = "";
        aVar.f22555c = "";
        if (TextUtils.isEmpty("")) {
            if (TextUtils.isEmpty("")) {
                aVar.f22556d = true;
            } else {
                aVar.f22556d = w7.f23588c.a(context, "");
            }
            bVar = l.b.URL;
        } else {
            aVar.f22556d = ((ArrayList) kp.a("")).size() > 0 ? w7.f23588c.a(context, "") : false;
            bVar = l.b.MANIFEST;
        }
        aVar.f22553a = bVar;
        aVar.f22556d = !kp.a();
        l lVar = new l(aVar);
        C3473b c3473b = new C3473b(ServiceManager.getContext());
        try {
            c3473b.f22377f = lVar;
        } catch (IOException e2) {
            gc.b(e2);
            gc.c("MediaServiceImpl", "setDataSource IOException, reason " + e2);
        }
        return c3473b;
    }
}
