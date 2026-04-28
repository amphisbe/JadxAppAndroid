package com.pandora.vod;

import A6.a;
import B8.b;
import D8.c;
import D8.d;
import M4.l;
import android.content.Context;
import com.bytedance.vcloud.cacheModule.utils.CmLog;
import com.google.android.exoplayer2.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.pandora.ttlicense2.LicenseManager;
import com.ss.mediakit.medialoader.AVMDLLog;
import com.ss.ttvideoengine.AppInfo;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.EngineAdapter;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.setting.SettingsHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class VodSDK {
    private static final String TAG = "VodSDK";

    public static void init(b bVar) {
        EngineAdapter.setsDeviceIdListener(new c());
        HashMap map = new HashMap();
        map.put("appname", bVar.f568c);
        map.put("appid", bVar.f567b);
        map.put("appchannel", bVar.f569d);
        map.put(TtmlNode.TAG_REGION, AppInfo.APP_REGION_SINGAPORE);
        map.put("appversion", null);
        TTVideoEngine.setAppInfo(bVar.f566a, map);
        initMDL(bVar);
        D8.b.a();
    }

    public static void initLog(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            D8.b.j = applicationContext;
        }
        SettingsHelper.helper().addListener(new d());
        D8.b.a();
    }

    private static void initMDL(b bVar) {
        Context context = bVar.f566a;
        a aVar = bVar.f572g;
        int i7 = aVar.f237c;
        TTVideoEngine.setStringValue(0, aVar.f236b);
        TTVideoEngine.setIntValue(1, i7);
        TTVideoEngine.setIntValue(DataLoaderHelper.DATALOADER_KEY_INT_ENABLE_HLS, 1);
        TTVideoEngine.setIntValue(5, 0);
        try {
            TTVideoEngine.startDataLoader(context);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static void openAllVodLog() {
        l.K();
        TTVideoEngineLog.turnOn(1, 1);
        TTVideoEngine.setPlayerOutputLog(1);
        AVMDLLog.turnOn(1, 1);
        try {
            LicenseManager.turnOnLogcat(true);
        } catch (Exception e2) {
            TTVideoEngineLog.d(TAG, "open LicenseLog e:" + e2);
        }
        try {
            CmLog.turnLogLevel(CmLog.LogLevel.V, true);
        } catch (Exception e10) {
            TTVideoEngineLog.d(TAG, "open CacheModule e:" + e10);
        }
        try {
            Log.setLogcatOutPut(true);
        } catch (Throwable th) {
            TTVideoEngineLog.d(TAG, "open exo log e:" + th);
        }
    }

    public static void updateDeviceID(String str) {
        EngineAdapter.updateDeviceId();
        D8.b.a();
    }
}
