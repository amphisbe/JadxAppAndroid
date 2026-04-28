package com.bytedance.applog.event;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public interface IEventHandler {
    int acceptType();

    EventPolicy onReceive(int i7, String str, JSONObject jSONObject);
}
