package com.unity3d.services.ads.gmascar.handlers;

import X8.c;
import com.unity3d.scar.adapter.common.b;
import com.unity3d.scar.adapter.common.d;
import com.unity3d.services.ads.gmascar.utils.GMAEventSender;
import com.unity3d.services.core.misc.EventSubject;
import com.unity3d.services.core.misc.IEventListener;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ScarAdHandlerBase implements d {
    protected final EventSubject<b> _eventSubject;
    protected final GMAEventSender _gmaEventSender;
    protected final c _scarAdMetadata;

    public ScarAdHandlerBase(c cVar, EventSubject<b> eventSubject, GMAEventSender gMAEventSender) {
        this._scarAdMetadata = cVar;
        this._eventSubject = eventSubject;
        this._gmaEventSender = gMAEventSender;
    }

    @Override // com.unity3d.scar.adapter.common.d
    public void onAdClicked() {
        this._gmaEventSender.send(b.f30809A, new Object[0]);
    }

    @Override // com.unity3d.scar.adapter.common.d
    public void onAdClosed() {
        this._gmaEventSender.send(b.f30812D, new Object[0]);
        this._eventSubject.unsubscribe();
    }

    @Override // com.unity3d.scar.adapter.common.d
    public void onAdFailedToLoad(int i7, String str) {
        GMAEventSender gMAEventSender = this._gmaEventSender;
        b bVar = b.f30828o;
        c cVar = this._scarAdMetadata;
        gMAEventSender.send(bVar, cVar.f8484a, cVar.f8485b, str, Integer.valueOf(i7));
    }

    @Override // com.unity3d.scar.adapter.common.d
    public void onAdLoaded() {
        GMAEventSender gMAEventSender = this._gmaEventSender;
        b bVar = b.k;
        c cVar = this._scarAdMetadata;
        gMAEventSender.send(bVar, cVar.f8484a, cVar.f8485b);
    }

    @Override // com.unity3d.scar.adapter.common.d
    public void onAdOpened() {
        this._gmaEventSender.send(b.f30830q, new Object[0]);
        this._eventSubject.subscribe(new IEventListener<b>() { // from class: com.unity3d.services.ads.gmascar.handlers.ScarAdHandlerBase.1
            @Override // com.unity3d.services.core.misc.IEventListener
            public void onNextEvent(b bVar) {
                ScarAdHandlerBase.this._gmaEventSender.send(bVar, new Object[0]);
            }
        });
    }
}
