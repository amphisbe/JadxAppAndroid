package com.bytedance.sdk.openadsdk.core.settings;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.uLe;
import com.bytedance.sdk.openadsdk.utils.pOH;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.android.gms.tasks.OnSuccessListener;

/* JADX INFO: loaded from: classes.dex */
public class pc {
    private static String JXf = null;
    private static volatile String ZAy = "";
    private static volatile String ed = "";

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    private static volatile int f18592pc;

    public static String JXf() {
        if (f18592pc != 0) {
            return ed;
        }
        ZAy();
        return ed;
    }

    public static String pc() {
        if (TextUtils.isEmpty(JXf)) {
            JXf = uLe.ZAy().getPackageManager().getInstallerPackageName(pOH.HFI());
        }
        if (JXf == null) {
            JXf = "";
        }
        return JXf;
    }

    public static String ed() {
        if (f18592pc != 0) {
            return ZAy;
        }
        ZAy();
        return ZAy;
    }

    public static void ZAy() {
        try {
            AppSet.getClient(uLe.ZAy()).getAppSetIdInfo().addOnSuccessListener(new OnSuccessListener<AppSetIdInfo>() { // from class: com.bytedance.sdk.openadsdk.core.settings.AppSetIdAndScope$1
                @Override // com.google.android.gms.tasks.OnSuccessListener
                public void onSuccess(AppSetIdInfo appSetIdInfo) {
                    String unused = pc.ZAy = Integer.toString(appSetIdInfo.getScope());
                    String unused2 = pc.ed = appSetIdInfo.getId();
                    int unused3 = pc.f18592pc = 1;
                }
            });
        } catch (Throwable unused) {
            f18592pc = 2;
        }
    }
}
