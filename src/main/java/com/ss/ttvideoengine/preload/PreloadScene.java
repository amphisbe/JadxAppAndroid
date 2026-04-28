package com.ss.ttvideoengine.preload;

import android.text.TextUtils;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PreloadScene {
    public String mSceneId;
    public String mBriefSceneId = null;
    public int mAutoPlay = 0;
    public int mMute = 0;
    public int mMaxVisibleCardCnt = 1;
    private String mConfigString = null;
    private String mAlgorithmName = null;
    private List<PreloadTaskConfig> configs = null;

    public PreloadScene(String str) {
        this.mSceneId = str;
    }

    public void setAlgorithmName(String str) {
        this.mAlgorithmName = str;
    }

    public void setConfigJsonString(String str) {
        this.mConfigString = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            this.mAlgorithmName = new JSONObject(str).getJSONObject("preload_strategy").getString("name");
        } catch (JSONException e2) {
            TTVideoEngineLog.i("Scene", e2.toString());
        }
    }

    public void setConfigs(List<PreloadTaskConfig> list) {
        this.configs = list;
    }

    public String toJsonString() {
        HashMap map = new HashMap();
        map.put("scene_id", this.mSceneId);
        map.put("brief_scene_id", this.mBriefSceneId);
        map.put("auto_play", Integer.valueOf(this.mAutoPlay));
        map.put("mute", Integer.valueOf(this.mMute));
        map.put("card_cnt", Integer.valueOf(this.mMaxVisibleCardCnt));
        map.put("json", this.mConfigString);
        return new JSONObject(map).toString();
    }
}
