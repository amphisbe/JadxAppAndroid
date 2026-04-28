package com.bytedance.sdk.openadsdk.api;

import android.os.Bundle;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class PAGRequest {
    private Bundle JXf = null;
    private String ZAy;
    private Map<String, Object> ed;

    public final void addNetworkExtrasBundle(Class<?> cls, Bundle bundle) {
        if (this.JXf == null) {
            this.JXf = new Bundle();
        }
        this.JXf.putBundle(cls.getName(), bundle);
    }

    public String getAdString() {
        return this.ZAy;
    }

    public Map<String, Object> getExtraInfo() {
        return this.ed;
    }

    public Bundle getNetworkExtrasBundle() {
        return this.JXf;
    }

    public void setAdString(String str) {
        this.ZAy = str;
    }

    public void setExtraInfo(Map<String, Object> map) {
        this.ed = map;
    }
}
