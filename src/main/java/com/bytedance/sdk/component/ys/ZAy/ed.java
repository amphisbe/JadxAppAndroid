package com.bytedance.sdk.component.ys.ZAy;

import com.bytedance.sdk.component.utils.NJ;
import com.bytedance.sdk.component.ys.JEb;
import com.bytedance.sdk.component.ys.QgL;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ed {
    public static QgL ZAy() {
        return new QgL() { // from class: com.bytedance.sdk.component.ys.ZAy.ed.1
            private WeakHashMap<String, String> ZAy = new WeakHashMap<>();

            @Override // com.bytedance.sdk.component.ys.QgL
            public String ZAy(JEb jEb) {
                return ZAy(jEb.ZAy() + "#width=" + jEb.ed() + "#height=" + jEb.JXf() + "#scaletype=" + jEb.pc() + "#bitmapConfig=" + jEb.ys());
            }

            @Override // com.bytedance.sdk.component.ys.QgL
            public String ed(JEb jEb) {
                return ZAy(jEb.ZAy());
            }

            private String ZAy(String str) {
                String str2 = this.ZAy.get(str);
                if (str2 != null) {
                    return str2;
                }
                String strZAy = NJ.ZAy(str);
                this.ZAy.put(str, strZAy);
                return strZAy;
            }
        };
    }
}
