package com.loongwind.ardf.mock.andserver.processor.generator;

import S3.b;
import android.content.Context;
import com.ss.ttvideoengine.DataLoaderHelper;
import java.util.HashMap;
import java.util.Map;
import q8.e;
import q9.InterfaceC4278a;

/* JADX INFO: loaded from: classes3.dex */
public final class ConverterRegister {
    private Map<String, e> mMap;

    public ConverterRegister() {
        HashMap map = new HashMap();
        this.mMap = map;
        map.put(DataLoaderHelper.PRELOAD_DEFAULT_SCENE, new e());
    }

    public void onRegister(Context context, String str, InterfaceC4278a interfaceC4278a) {
        e eVar = this.mMap.get(str);
        if (eVar == null) {
            eVar = this.mMap.get(DataLoaderHelper.PRELOAD_DEFAULT_SCENE);
        }
        if (eVar != null) {
            ((b) interfaceC4278a).getClass();
        }
    }
}
