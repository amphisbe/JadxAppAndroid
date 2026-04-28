package com.bytedance.sdk.openadsdk.core.act;

import android.content.ComponentName;
import o.h;
import o.o;

/* JADX INFO: loaded from: classes.dex */
public class ActServiceConnection extends o {
    private ed mConnectionCallback;

    public ActServiceConnection(ed edVar) {
        this.mConnectionCallback = edVar;
    }

    @Override // o.o
    public void onCustomTabsServiceConnected(ComponentName componentName, h hVar) {
        ed edVar = this.mConnectionCallback;
        if (edVar != null) {
            edVar.ZAy(hVar);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        ed edVar = this.mConnectionCallback;
        if (edVar != null) {
            edVar.ZAy();
        }
    }
}
