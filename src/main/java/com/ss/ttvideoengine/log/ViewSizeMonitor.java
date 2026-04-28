package com.ss.ttvideoengine.log;

import com.ss.ttvideoengine.superresolution.SRStrategy;
import com.ss.ttvideoengine.utils.TTVideoEngineUtils;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
class ViewSizeMonitor {
    private int currentHeight;
    private int currentWidth;
    private final ArrayList<String> historyList = new ArrayList<>();
    private int lastValidHeight;
    private int lastValidWidth;

    private void maybeAddToHistory(int i7, int i9) {
        if (i7 <= 0 || i9 <= 0) {
            return;
        }
        HashMap map = new HashMap();
        map.put(SRStrategy.MEDIAINFO_KEY_WIDTH, Integer.valueOf(i7));
        map.put("h", Integer.valueOf(i9));
        map.put(IVideoEventLogger.LOG_CALLBACK_TIME, Long.valueOf(System.currentTimeMillis()));
        try {
            TTVideoEngineUtils.addToList(this.historyList, new JSONObject(map).toString());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.currentWidth = 0;
        this.currentHeight = 0;
    }

    public ArrayList<String> getHistory() {
        return new ArrayList<>(this.historyList);
    }

    public void reset() {
        this.currentWidth = 0;
        this.currentHeight = 0;
        this.historyList.clear();
    }

    public void setSize(int i7, int i9) {
        if (i7 > 0) {
            this.currentWidth = i7;
            this.lastValidWidth = i7;
        }
        if (i9 > 0) {
            this.currentHeight = i9;
            this.lastValidHeight = i9;
        }
        maybeAddToHistory(this.currentWidth, this.currentHeight);
    }

    public void tryAddLastSizeToHistory() {
        if (this.currentWidth > 0 || this.currentHeight > 0) {
            return;
        }
        maybeAddToHistory(this.lastValidWidth, this.lastValidHeight);
    }
}
