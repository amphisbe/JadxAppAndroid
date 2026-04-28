package com.mbridge.msdk.videocommon.entity;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f30431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f30432b;

    public a(String str, String str2) {
        this.f30431a = str;
        this.f30432b = str2;
    }

    public static a a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            return new a(jSONObject.optString("appId"), jSONObject.optString(HandleInvocationsFromAdViewer.KEY_PLACEMENT_ID));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
