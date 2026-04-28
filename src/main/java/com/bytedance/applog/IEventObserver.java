package com.bytedance.applog;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public interface IEventObserver {
    void onEvent(String str, String str2, String str3, long j, long j9, String str4);

    void onEventV3(String str, JSONObject jSONObject);
}
