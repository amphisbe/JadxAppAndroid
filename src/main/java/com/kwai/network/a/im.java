package com.kwai.network.a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class im extends xl<t1> {
    public im(@NonNull ul ulVar, @NonNull t1 t1Var) {
        super(ulVar, t1Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.wl
    public boolean a() {
        Map<String, String> map = ((t1) this.f23714b).f23281a;
        HashMap map2 = map == null ? null : new HashMap(map);
        Map<String, String> map3 = ((t1) this.f23714b).f23281a;
        if (map3 == null) {
            return false;
        }
        for (Map.Entry<String, String> entry : map3.entrySet()) {
            String strA = u8.a((zk) this.f23713a.f23424h, entry.getValue());
            if (!TextUtils.isEmpty(strA)) {
                entry.setValue(strA);
            }
        }
        this.f23713a.f23421e.a((t1) this.f23714b);
        if (map2 != null && map2.size() > 0) {
            ((t1) this.f23714b).f23281a = map2;
        }
        return true;
    }
}
