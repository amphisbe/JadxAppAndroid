package com.unity3d.services.ads.gmascar.handlers;

import X8.c;
import com.unity3d.scar.adapter.common.b;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;
import com.unity3d.services.core.misc.EventSubject;

/* JADX INFO: loaded from: classes4.dex */
public class ScarInterstitialAdHandler extends ScarAdHandlerBase {
    public ScarInterstitialAdHandler(c cVar, EventSubject<b> eventSubject, GMAEventSender gMAEventSender) {
        super(cVar, eventSubject, gMAEventSender);
    }

    @Override // com.unity3d.services.ads.gmascar.handlers.ScarAdHandlerBase, com.unity3d.scar.adapter.common.d
    public void onAdClosed() {
        if (!this._eventSubject.eventQueueIsEmpty()) {
            onAdSkipped();
        }
        super.onAdClosed();
    }

    public void onAdFailedToShow(int i7, String str) {
        GMAEventSender gMAEventSender = this._gmaEventSender;
        b bVar = b.f30834u;
        c cVar = this._scarAdMetadata;
        gMAEventSender.send(bVar, cVar.f8484a, cVar.f8485b, str, Integer.valueOf(i7));
    }

    public void onAdImpression() {
        this._gmaEventSender.send(b.f30825l, new Object[0]);
    }

    public void onAdLeftApplication() {
        this._gmaEventSender.send(b.f30811C, new Object[0]);
    }

    public void onAdSkipped() {
        this._gmaEventSender.send(b.f30810B, new Object[0]);
    }
}
