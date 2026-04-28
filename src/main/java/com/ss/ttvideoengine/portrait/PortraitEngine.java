package com.ss.ttvideoengine.portrait;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ss.ttvideoengine.log.PortraitNetworkScore;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class PortraitEngine {
    public static final String LABEL_DEVICE_SCORE = "device_score";
    public static final String LABEL_FF = "ff_label";
    public static final String LABEL_FIRST_FRAME = "first_frame";
    public static final String LABEL_NET_QUALITY_SPEED = "clinet_quality_speed";
    public static final String LABEL_NET_QUALITY_STABILITY = "clinet_quality_stability";
    public static final String LABEL_REBUF = "rebuf_label";
    public static final String LABEL_REBUFFERING = "rebuffering";
    public static final String LABEL_SCENE_COUNT_PER_100VV = "scene_count_per_100vv";
    public static final String LABEL_SEEK = "seek_label";
    public static final String LABEL_USER_ENGER_FULL_SCREEN = "user_enter_full_screen";
    public static final String LABEL_USER_QUALITY_SENSITIVITY = "user_quality_sensitivity";
    public static final String LABEL_WATCH_DURATION = "watch_duration";
    public static final String PORTRAIT_ENGINE_KEY = "portrait_engine";
    private static final String TAG = "PortraitEngine";
    public static final String VOD_KEY = "vod";
    private final ConcurrentHashMap<String, Object> mLabelMap = new ConcurrentHashMap<>();
    private final CopyOnWriteArrayList<PortraitChangeListener> mListeners = new CopyOnWriteArrayList<>();
    private final IPortrait mPortraitNetwork = PortraitNetworkScore.getInstance();

    public static class Holder {
        private static final PortraitEngine Instance = new PortraitEngine();

        private Holder() {
        }
    }

    public static PortraitEngine getInstance() {
        return Holder.Instance;
    }

    private void notifyPortraitChange(String str, Object obj) {
        Iterator<PortraitChangeListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().onPortraitChange(str, obj);
        }
    }

    public void addPortraitListener(PortraitChangeListener portraitChangeListener) {
        this.mListeners.add(portraitChangeListener);
    }

    @Nullable
    public Map<String, Object> getAllLabels() {
        return new HashMap(this.mLabelMap);
    }

    @Nullable
    public Object getLabel(@NonNull String str) {
        return this.mLabelMap.get(str);
    }

    @NonNull
    public IPortrait getPortrait(int i7) {
        return i7 == 1 ? this.mPortraitNetwork : IPortrait.EMPTY;
    }

    public void removePortraitListener(PortraitChangeListener portraitChangeListener) {
        this.mListeners.remove(portraitChangeListener);
    }

    public void setLabel(@NonNull String str, @NonNull Object obj) {
        if ((!this.mLabelMap.containsKey(str) || this.mLabelMap.get(str) == null || this.mLabelMap.get(str).equals(obj)) && this.mLabelMap.containsKey(str)) {
            TTVideoEngineLog.d(TAG, "same label");
        } else {
            notifyPortraitChange(str, obj);
        }
        this.mLabelMap.put(str, obj);
    }

    public void updateLabelBySettings(String str, String str2) {
        JSONObject jSONObjectOptJSONObject;
        if (TextUtils.isEmpty(str) || !str.equals("vod")) {
            return;
        }
        TTVideoEngineLog.d(TAG, "updateLabelBySettings key: " + str + "value: " + str2);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str2);
            if (!jSONObject.has(PORTRAIT_ENGINE_KEY) || (jSONObjectOptJSONObject = jSONObject.optJSONObject(PORTRAIT_ENGINE_KEY)) == null) {
                return;
            }
            if (jSONObjectOptJSONObject.has(LABEL_NET_QUALITY_SPEED)) {
                setLabel(LABEL_NET_QUALITY_SPEED, Integer.valueOf(jSONObjectOptJSONObject.optInt(LABEL_NET_QUALITY_SPEED)));
            }
            if (jSONObjectOptJSONObject.has(LABEL_NET_QUALITY_STABILITY)) {
                setLabel(LABEL_NET_QUALITY_STABILITY, Integer.valueOf(jSONObjectOptJSONObject.optInt(LABEL_NET_QUALITY_STABILITY)));
            }
            if (jSONObjectOptJSONObject.has(LABEL_REBUF)) {
                setLabel(LABEL_REBUF, Integer.valueOf(jSONObjectOptJSONObject.optInt(LABEL_REBUF)));
            }
            if (jSONObjectOptJSONObject.has(LABEL_FF)) {
                setLabel(LABEL_FF, Integer.valueOf(jSONObjectOptJSONObject.optInt(LABEL_FF)));
            }
            if (jSONObjectOptJSONObject.has(LABEL_SEEK)) {
                setLabel(LABEL_SEEK, Integer.valueOf(jSONObjectOptJSONObject.optInt(LABEL_SEEK)));
            }
            if (jSONObjectOptJSONObject.has(LABEL_WATCH_DURATION)) {
                setLabel(LABEL_WATCH_DURATION, Integer.valueOf(jSONObjectOptJSONObject.optInt(LABEL_WATCH_DURATION)));
            }
            if (jSONObjectOptJSONObject.has(LABEL_FIRST_FRAME)) {
                setLabel(LABEL_FIRST_FRAME, Integer.valueOf(jSONObjectOptJSONObject.optInt(LABEL_FIRST_FRAME)));
            }
            if (jSONObjectOptJSONObject.has(LABEL_REBUFFERING)) {
                setLabel(LABEL_REBUFFERING, Integer.valueOf(jSONObjectOptJSONObject.optInt(LABEL_REBUFFERING)));
            }
            if (jSONObjectOptJSONObject.has("user_enter_full_screen")) {
                setLabel("user_enter_full_screen", Integer.valueOf(jSONObjectOptJSONObject.optInt("user_enter_full_screen")));
            }
            if (jSONObjectOptJSONObject.has(LABEL_SCENE_COUNT_PER_100VV)) {
                setLabel(LABEL_SCENE_COUNT_PER_100VV, Double.valueOf(jSONObjectOptJSONObject.optDouble(LABEL_SCENE_COUNT_PER_100VV)));
            }
            if (jSONObjectOptJSONObject.has(LABEL_USER_QUALITY_SENSITIVITY)) {
                setLabel(LABEL_USER_QUALITY_SENSITIVITY, Double.valueOf(jSONObjectOptJSONObject.optDouble(LABEL_USER_QUALITY_SENSITIVITY)));
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }
}
