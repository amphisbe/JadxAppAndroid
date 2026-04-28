package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.s;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class p extends g {
    public void a(JSONObject jSONObject) {
        try {
            jSONObject.put("device", new s(com.mbridge.msdk.foundation.controller.c.m().d()).a());
        } catch (JSONException e2) {
            throw new RuntimeException(e2);
        }
    }
}
