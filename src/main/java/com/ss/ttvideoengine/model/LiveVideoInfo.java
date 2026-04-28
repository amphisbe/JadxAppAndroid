package com.ss.ttvideoengine.model;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class LiveVideoInfo {
    public String mBackupUrl;
    public String mMainUrl;
    public String[] mURLs;

    public void extractFields(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        String strOptString = jSONObject.optString("main_play_url");
        this.mMainUrl = strOptString;
        if (!TextUtils.isEmpty(strOptString)) {
            arrayList.add(this.mMainUrl);
        }
        String strOptString2 = jSONObject.optString("backup_play_url");
        this.mBackupUrl = strOptString2;
        if (!TextUtils.isEmpty(strOptString2)) {
            arrayList.add(this.mBackupUrl);
        }
        String[] strArr = new String[arrayList.size()];
        this.mURLs = strArr;
        arrayList.toArray(strArr);
    }
}
