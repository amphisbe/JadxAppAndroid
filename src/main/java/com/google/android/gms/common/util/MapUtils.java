package com.google.android.gms.common.util;

import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;
import m.AbstractC3879d;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class MapUtils {
    @KeepForSdk
    public static void writeStringMapToJson(@NonNull StringBuilder sb2, @NonNull HashMap<String, String> map) {
        sb2.append("{");
        boolean z3 = true;
        for (String str : map.keySet()) {
            if (!z3) {
                sb2.append(",");
            }
            String str2 = map.get(str);
            AbstractC3879d.v(sb2, "\"", str, "\":");
            if (str2 == null) {
                sb2.append("null");
            } else {
                AbstractC3879d.v(sb2, "\"", str2, "\"");
            }
            z3 = false;
        }
        sb2.append("}");
    }
}
