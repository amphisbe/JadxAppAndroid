package com.ss.ttvideoengine.portrait;

import android.text.TextUtils;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class LabelUsage {
    public static final String KEY_LABEL_USAGE = "label_usage";
    private static final String TAG = "LabelUsage";
    private final ConcurrentHashMap<String, Object> mLabelUsage = new ConcurrentHashMap<>(3);

    private Map<String, Object> jsonToMap(JSONObject jSONObject) {
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt != null) {
                map.put(next, objOpt);
            }
        }
        return map;
    }

    public void addUsage(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        this.mLabelUsage.putAll(map);
    }

    public HashMap<String, Object> get(Map<String, Object> map) {
        Map<String, Object> mapJsonToMap;
        HashMap<String, Object> map2 = new HashMap<>(this.mLabelUsage);
        if (map.containsKey(KEY_LABEL_USAGE)) {
            try {
                Object obj = map.get(KEY_LABEL_USAGE);
                if (obj instanceof JSONObject) {
                    mapJsonToMap = jsonToMap((JSONObject) obj);
                } else if (obj instanceof Map) {
                    mapJsonToMap = (Map) obj;
                } else {
                    TTVideoEngineLog.e(TAG, "invalid parameter type");
                    mapJsonToMap = null;
                }
                if (mapJsonToMap != null) {
                    map2.putAll(mapJsonToMap);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return map2;
    }

    public void updateByVideoModel(IVideoModel iVideoModel) {
        String videoRefStr = iVideoModel.getVideoRefStr(245);
        if (TextUtils.isEmpty(videoRefStr)) {
            return;
        }
        try {
            this.mLabelUsage.putAll(jsonToMap(new JSONObject(videoRefStr)));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
