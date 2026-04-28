package com.bytedance.applog;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public interface IDataObserver {
    void onAbVidsChange(String str, String str2);

    void onIdLoaded(String str, String str2, String str3);

    void onRemoteAbConfigGet(boolean z3, JSONObject jSONObject);

    void onRemoteConfigGet(boolean z3, JSONObject jSONObject);

    void onRemoteIdGet(boolean z3, String str, String str2, String str3, String str4, String str5, String str6);
}
