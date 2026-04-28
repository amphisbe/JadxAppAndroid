package com.bytedance.vcloud.networkpredictor;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SpeedPredictorRecord {
    private String mFileId = "";
    private ArrayList<SpeedPredictorRecordItem> mSpeedRecordItems;

    public void extractFields(JSONObject jSONObject) throws Throwable {
        if (jSONObject == null) {
            return;
        }
        this.mFileId = jSONObject.optString("stream_id");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("downinfo");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            return;
        }
        this.mSpeedRecordItems = new ArrayList<>();
        for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i7);
            SpeedPredictorRecordItem speedPredictorRecordItem = new SpeedPredictorRecordItem();
            speedPredictorRecordItem.extractFields(jSONObject2);
            this.mSpeedRecordItems.add(speedPredictorRecordItem);
        }
    }

    public String getFileId() {
        return this.mFileId;
    }

    public ArrayList<SpeedPredictorRecordItem> getSpeedRecordItems() {
        return this.mSpeedRecordItems;
    }

    public void setFileId(String str) {
        this.mFileId = str;
    }

    public void setSpeedRecordItems(ArrayList<SpeedPredictorRecordItem> arrayList) {
        this.mSpeedRecordItems = arrayList;
    }
}
