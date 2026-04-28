package com.bytedance.sdk.openadsdk.core.par;

import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.media.InteractionType;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import com.iab.omid.library.bytedance2.adsession.media.PlayerState;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends qQ {
    private boolean HFI;
    private final MediaEvents ys;

    public JEb(AdSession adSession, AdEvents adEvents, View view, MediaEvents mediaEvents) {
        super(adSession, adEvents, view);
        this.ys = mediaEvents;
    }

    @Override // com.bytedance.sdk.openadsdk.core.par.qQ
    public void ZAy(boolean z3, float f5) {
        if (z3) {
            this.f18584pc = VastProperties.createVastPropertiesForSkippableMedia(f5, true, Position.STANDALONE);
        } else {
            this.f18584pc = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
        }
        ZAy(2);
    }

    @Override // com.bytedance.sdk.openadsdk.core.par.qQ
    public void ed(int i7) {
        if (ZAy()) {
            switch (i7) {
                case 0:
                    this.ys.pause();
                    break;
                case 1:
                    this.ys.resume();
                    break;
                case 2:
                case 14:
                    this.ys.skipped();
                    break;
                case 4:
                    this.ys.bufferStart();
                    break;
                case 5:
                    this.ys.bufferFinish();
                    break;
                case 6:
                    this.ys.firstQuartile();
                    break;
                case 7:
                    this.ys.midpoint();
                    break;
                case 8:
                    this.ys.thirdQuartile();
                    break;
                case 9:
                    this.ys.complete();
                    break;
                case 10:
                    this.ys.playerStateChange(PlayerState.FULLSCREEN);
                    break;
                case 11:
                    this.ys.playerStateChange(PlayerState.NORMAL);
                    break;
                case 12:
                    this.ys.volumeChange(this.HFI ? 0.0f : 1.0f);
                    break;
                case 13:
                    this.ys.adUserInteraction(InteractionType.CLICK);
                    break;
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.par.qQ
    public void ZAy(float f5, boolean z3) {
        if (ZAy()) {
            this.ys.start(f5, z3 ? 0.0f : 1.0f);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.par.qQ
    public void ZAy(boolean z3) {
        this.HFI = z3;
        ed(12);
    }
}
