package com.kwai.network.a;

import com.kuaishou.security.kste.export.IKSTECallback;
import com.kuaishou.security.kste.logic.event.KSTEException;

/* JADX INFO: loaded from: classes3.dex */
public class rt implements IKSTECallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ qt f23224a;

    public rt(qt qtVar) {
        this.f23224a = qtVar;
    }

    @Override // com.kuaishou.security.kste.export.IKSTECallback
    public void onError(KSTEException kSTEException) {
        this.f23224a.f23152b = false;
        kSTEException.getMessage();
    }

    @Override // com.kuaishou.security.kste.export.IKSTECallback
    public void onSuccess() {
        this.f23224a.f23152b = false;
        this.f23224a.f23154d.open();
    }

    @Override // com.kuaishou.security.kste.export.IKSTECallback
    public void report(String str, String str2) {
    }
}
