package com.ss.ttvideoengine.log;

import android.os.Bundle;
import com.ss.texturerender.TextureRenderKeys;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class VideoFilterMonitor {
    private static final String TAG = "VideoFilterMonitor";
    private final ArrayList<String> mHistoryList = new ArrayList<>();
    private boolean mIsFilterOn;

    private boolean isEyeProtectionModeOn(Bundle bundle) {
        int i7 = bundle.getInt(TextureRenderKeys.KEY_IS_ACTION);
        if (bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE) != 2) {
            return false;
        }
        return i7 == 21 ? bundle.getInt(TextureRenderKeys.KEY_IS_USE_EFFECT) == 1 : i7 == 19 && bundle.getInt(TextureRenderKeys.KEY_IS_INT_VALUE) == 1;
    }

    private void updateHistory(boolean z3) {
        HashMap map = new HashMap();
        map.put("on", z3 ? "1" : "0");
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(System.currentTimeMillis()));
        TTVideoEngineUtils.addToList(this.mHistoryList, new JSONObject(map).toString());
    }

    public ArrayList<String> getList() {
        return this.mHistoryList;
    }

    public void setEffect(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        if (bundle.getInt(TextureRenderKeys.KEY_IS_EFFECT_TYPE) != 2) {
            TTVideoEngineLog.d(TAG, "not eye protection filter bundle");
            return;
        }
        boolean zIsEyeProtectionModeOn = isEyeProtectionModeOn(bundle);
        if (zIsEyeProtectionModeOn != this.mIsFilterOn) {
            this.mIsFilterOn = zIsEyeProtectionModeOn;
            updateHistory(zIsEyeProtectionModeOn);
        }
    }
}
