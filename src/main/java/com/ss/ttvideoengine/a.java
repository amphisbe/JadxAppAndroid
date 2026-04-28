package com.ss.ttvideoengine;

import com.bytedance.vodsetting.SettingsListener;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a implements SettingsListener {
    @Override // com.bytedance.vodsetting.SettingsListener
    public final void onNotify(String str, int i7) {
        EngineAdapter.lambda$initSettings$0(str, i7);
    }
}
