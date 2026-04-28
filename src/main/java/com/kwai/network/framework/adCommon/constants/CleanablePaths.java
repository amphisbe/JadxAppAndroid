package com.kwai.network.framework.adCommon.constants;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.a.C3139f;
import com.kwai.network.a.gc;
import com.mbridge.msdk.video.bt.component.e;
import java.io.File;
import kotlin.Metadata;
import t.AbstractC4428f;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001:\u0001\u0005B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/kwai/network/framework/adCommon/constants/CleanablePaths;", "", "()V", "CACHE_PATH_INIT_CRASH_TAG", "", "SharedPreferencePath", "adCommon_release"}, k = 1, mv = {1, 4, 1})
public final class CleanablePaths {
    public static final String CACHE_PATH_INIT_CRASH_TAG;
    public static final CleanablePaths INSTANCE = new CleanablePaths();

    @Keep
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/kwai/network/framework/adCommon/constants/CleanablePaths$SharedPreferencePath;", "", "()V", "SP_DEBUG", "", "SP_SWITCH", "adCommon_release"}, k = 1, mv = {1, 4, 1})
    public static final class SharedPreferencePath {
        public static final SharedPreferencePath INSTANCE = new SharedPreferencePath();
        public static final String SP_DEBUG = "alliance_sp_debug";
        public static final String SP_SWITCH = "alliance_sp_switch";
    }

    static {
        String strI;
        StringBuilder sb2 = new StringBuilder();
        Context context = ServiceManager.getContext();
        if (TextUtils.isEmpty(C3139f.f22043h)) {
            String path = null;
            if (C3139f.d()) {
                try {
                    File externalFilesDir = context.getExternalFilesDir(null);
                    if (externalFilesDir != null) {
                        path = externalFilesDir.getPath();
                    }
                } catch (Exception e2) {
                    gc.a(e2);
                }
            }
            if (TextUtils.isEmpty(path)) {
                path = context.getFilesDir().getPath();
            }
            strI = e.i(AbstractC4428f.b(path), File.separator, "kwaiadsdk");
            C3139f.f22043h = strI;
        } else {
            strI = C3139f.f22043h;
        }
        CACHE_PATH_INIT_CRASH_TAG = e.i(sb2, strI, "/debug/initCrashTag");
    }
}
