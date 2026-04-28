package com.unity3d.services.ads.gmascar.handlers;

import Y8.a;
import com.unity3d.scar.adapter.common.b;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;

/* JADX INFO: loaded from: classes4.dex */
public class SignalsHandler implements a {
    private GMAEventSender _gmaEventSender;

    public SignalsHandler(GMAEventSender gMAEventSender) {
        this._gmaEventSender = gMAEventSender;
    }

    @Override // Y8.a
    public void onSignalsCollected(String str) {
        this._gmaEventSender.send(b.f30823h, str);
    }

    @Override // Y8.a
    public void onSignalsCollectionFailed(String str) {
        this._gmaEventSender.send(b.f30824i, str);
    }
}
