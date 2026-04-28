package com.ss.ttvideoengine.configcenter;

import com.ss.ttm.player.MediaPlayer;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class OptionHolder {
    private static final String TAG = "OptionHolder";
    private final Map<Integer, Integer> mIntMap = new ConcurrentHashMap();
    private final Map<Integer, Long> mLongMap = new ConcurrentHashMap();
    private final Map<Integer, Float> mFloatMap = new ConcurrentHashMap();
    private final Map<Integer, String> mStringMap = new ConcurrentHashMap();

    public void apply(MediaPlayer mediaPlayer) {
        if (mediaPlayer == null) {
            return;
        }
        try {
            for (Map.Entry<Integer, Integer> entry : this.mIntMap.entrySet()) {
                mediaPlayer.setIntOption(entry.getKey().intValue(), entry.getValue().intValue());
            }
            for (Map.Entry<Integer, Long> entry2 : this.mLongMap.entrySet()) {
                mediaPlayer.setLongOption(entry2.getKey().intValue(), entry2.getValue().longValue());
            }
            for (Map.Entry<Integer, Float> entry3 : this.mFloatMap.entrySet()) {
                mediaPlayer.setFloatOption(entry3.getKey().intValue(), entry3.getValue().floatValue());
            }
            for (Map.Entry<Integer, String> entry4 : this.mStringMap.entrySet()) {
                mediaPlayer.setStringOption(entry4.getKey().intValue(), entry4.getValue());
            }
        } catch (Exception e2) {
            TTVideoEngineLog.e(TAG, e2.getMessage());
        }
    }

    public int getIntOption(int i7, int i9) {
        Integer num;
        return (!this.mIntMap.containsKey(Integer.valueOf(i7)) || (num = this.mIntMap.get(Integer.valueOf(i7))) == null) ? i9 : num.intValue();
    }

    public void setFloatOption(int i7, float f5) {
        this.mFloatMap.put(Integer.valueOf(i7), Float.valueOf(f5));
    }

    public void setIntOption(int i7, int i9) {
        this.mIntMap.put(Integer.valueOf(i7), Integer.valueOf(i9));
    }

    public void setLongOption(int i7, long j) {
        this.mLongMap.put(Integer.valueOf(i7), Long.valueOf(j));
    }

    public void setStringOption(int i7, String str) {
        this.mStringMap.put(Integer.valueOf(i7), str);
    }
}
