package com.mbridge.msdk.video.signal.impl;

import com.mbridge.msdk.foundation.tools.p0;
import com.mbridge.msdk.video.module.MBridgeVideoView;

/* JADX INFO: loaded from: classes3.dex */
public class f implements com.mbridge.msdk.video.signal.g {
    @Override // com.mbridge.msdk.video.signal.g
    public void a(int i7) {
        p0.a("DefaultJSNotifyProxy", "onVideoStatusNotify:" + i7);
    }

    @Override // com.mbridge.msdk.video.signal.g
    public void a(int i7, String str) {
        p0.a("DefaultJSNotifyProxy", "onClick:" + i7 + ",pt:" + str);
    }

    @Override // com.mbridge.msdk.video.signal.g
    public void a(MBridgeVideoView.v vVar) {
        p0.a("DefaultJSNotifyProxy", "onProgressNotify:" + vVar.toString());
    }

    @Override // com.mbridge.msdk.video.signal.g
    public void a(Object obj) {
        p0.a("DefaultJSNotifyProxy", "onWebviewShow:" + obj);
    }

    @Override // com.mbridge.msdk.video.signal.g
    public void a(int i7, int i9, int i10, int i11) {
        p0.a("DefaultJSNotifyProxy", "showDataInfo");
    }
}
