package com.mbridge.msdk.video.module.listener.impl;

import com.mbridge.msdk.foundation.tools.p0;

/* JADX INFO: loaded from: classes3.dex */
public class f implements com.mbridge.msdk.video.module.listener.a {
    @Override // com.mbridge.msdk.video.module.listener.a
    public void a(int i7, Object obj) {
        p0.b("NotifyListener", "onNotify,type=" + i7 + ",pt=" + obj);
    }
}
