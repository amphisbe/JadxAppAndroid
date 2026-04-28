package com.ss.ttvideoengine;

import androidx.annotation.NonNull;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class SubDesInfoModel implements SubDesInfoModelProvider {
    private final ArrayList<SubModelProvider> mSubModelList = new ArrayList<>();

    public SubDesInfoModel(@NonNull JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (!jSONObject.has("list") || (jSONArrayOptJSONArray = jSONObject.optJSONArray("list")) == null) {
            return;
        }
        for (int i7 = 0; i7 < jSONArrayOptJSONArray.length(); i7++) {
            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i7);
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("language_id") && jSONObjectOptJSONObject.has("format") && jSONObjectOptJSONObject.has("url") && jSONObjectOptJSONObject.has("sub_id")) {
                this.mSubModelList.add(new SubModel(jSONObjectOptJSONObject));
            }
        }
    }

    @Override // com.ss.ttvideoengine.SubDesInfoModelProvider
    public void addSubModel(@NonNull SubModelProvider subModelProvider) {
        JSONObject json = subModelProvider.toJson();
        if (json != null && json.has("url") && json.has("language_id") && json.has("format") && json.has("sub_id")) {
            this.mSubModelList.add(subModelProvider);
        }
    }

    public ArrayList<SubModelProvider> getSubModelList() {
        return this.mSubModelList;
    }

    @Override // com.ss.ttvideoengine.SubDesInfoModelProvider
    public int subtitleCount() {
        return this.mSubModelList.size();
    }

    @Override // com.ss.ttvideoengine.SubDesInfoModelProvider
    public String toString() {
        if (this.mSubModelList.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArray = new JSONArray();
            for (int i7 = 0; i7 < this.mSubModelList.size(); i7++) {
                JSONObject json = this.mSubModelList.get(i7).toJson();
                if (json != null && json.has("url") && json.has("language_id") && json.has("format") && json.has("sub_id")) {
                    jSONArray.put(json);
                }
            }
            try {
                jSONObject.putOpt("list", jSONArray);
                return jSONObject.toString();
            } catch (JSONException e2) {
                TTVideoEngineLog.d(e2);
            }
        }
        return null;
    }

    public SubDesInfoModel(@NonNull ArrayList<SubModelProvider> arrayList) {
        SubModelProvider subModelProvider;
        JSONObject json;
        if (arrayList.size() <= 0) {
            return;
        }
        for (int i7 = 0; i7 < arrayList.size() && (json = (subModelProvider = arrayList.get(i7)).toJson()) != null; i7++) {
            if (json.has("url") && json.has("language_id") && json.has("format") && json.has("sub_id")) {
                this.mSubModelList.add(subModelProvider);
            }
        }
    }
}
