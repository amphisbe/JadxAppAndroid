package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import com.kuaishou.weapon.p0.g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class YF {
    public static void ZAy() {
        Context contextZAy = com.bytedance.sdk.openadsdk.core.uLe.ZAy();
        if (contextZAy != null && com.bytedance.sdk.component.utils.GEA.pc()) {
            String packageName = contextZAy.getPackageName();
            int i7 = contextZAy.getApplicationInfo().targetSdkVersion;
            try {
                String[] strArr = contextZAy.getPackageManager().getPackageInfo(packageName, 4096).requestedPermissions;
                if (strArr == null || strArr.length <= 0) {
                    return;
                }
                List<String> listEd = ed();
                for (String str : strArr) {
                    if (str != null) {
                        listEd.remove(str);
                    }
                }
                if (listEd.isEmpty()) {
                    return;
                }
                for (String str2 : listEd) {
                }
            } catch (Throwable unused) {
            }
        }
    }

    private static List<String> ed() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(g.f21390a);
        arrayList.add(g.f21391b);
        arrayList.add("android.permission.WAKE_LOCK");
        return arrayList;
    }
}
