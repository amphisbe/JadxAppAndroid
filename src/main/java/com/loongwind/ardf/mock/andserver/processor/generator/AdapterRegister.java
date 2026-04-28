package com.loongwind.ardf.mock.andserver.processor.generator;

import M4.l;
import R0.G;
import S3.b;
import Z6.a;
import android.content.Context;
import com.ss.ttvideoengine.DataLoaderHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import n4.C4019d;
import n6.C4034b;
import q8.C4277b;
import q8.c;
import q9.InterfaceC4278a;

/* JADX INFO: loaded from: classes3.dex */
public final class AdapterRegister {
    private Map<String, List<C4277b>> mMap = new HashMap();

    public AdapterRegister() {
        ArrayList arrayList = new ArrayList();
        C4277b c4277b = new C4277b();
        C4019d c4019d = new C4019d();
        if (l.f5694d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mockRepository");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C4034b c4034b = new C4034b();
        a aVar = new a(27);
        aVar.C("/mock/status/get");
        aVar.C("/mock/status/get/");
        new G(26).d("GET");
        linkedHashMap.put(c4034b, new c(c4019d, c4034b));
        C4034b c4034b2 = new C4034b();
        a aVar2 = new a(27);
        aVar2.C("/mock/add/");
        aVar2.C("/mock/add");
        new G(26).d("POST");
        linkedHashMap.put(c4034b2, new c(c4019d, c4034b2));
        C4034b c4034b3 = new C4034b();
        a aVar3 = new a(27);
        aVar3.C("/mock/remove");
        aVar3.C("/mock/remove/");
        new G(26).d("POST");
        linkedHashMap.put(c4034b3, new c(c4019d, c4034b3));
        C4034b c4034b4 = new C4034b();
        a aVar4 = new a(27);
        aVar4.C("/mock/clean");
        aVar4.C("/mock/clean/");
        new G(26).d("POST");
        linkedHashMap.put(c4034b4, new c(c4019d, c4034b4));
        C4034b c4034b5 = new C4034b();
        a aVar5 = new a(27);
        aVar5.C("/mock/list");
        aVar5.C("/mock/list/");
        new G(26).d("POST");
        linkedHashMap.put(c4034b5, new c(c4019d, c4034b5));
        C4034b c4034b6 = new C4034b();
        a aVar6 = new a(27);
        aVar6.C("/mock/status");
        aVar6.C("/mock/status/");
        new G(26).d("POST");
        linkedHashMap.put(c4034b6, new c(c4019d, c4034b6));
        arrayList.add(c4277b);
        this.mMap.put(DataLoaderHelper.PRELOAD_DEFAULT_SCENE, arrayList);
    }

    public void onRegister(Context context, String str, InterfaceC4278a interfaceC4278a) {
        List arrayList = this.mMap.get(str);
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        List<C4277b> list = this.mMap.get(DataLoaderHelper.PRELOAD_DEFAULT_SCENE);
        if (list != null && !list.isEmpty()) {
            arrayList.addAll(list);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            C4277b c4277b = (C4277b) it.next();
            ((b) interfaceC4278a).getClass();
            if (c4277b == null) {
                throw new IllegalArgumentException("The adapter cannot be null.");
            }
            throw null;
        }
    }
}
