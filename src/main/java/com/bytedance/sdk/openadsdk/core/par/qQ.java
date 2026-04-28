package com.bytedance.sdk.openadsdk.core.par;

import android.util.Pair;
import android.view.View;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import com.iab.omid.library.bytedance2.adsession.media.Position;
import com.iab.omid.library.bytedance2.adsession.media.VastProperties;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class qQ {
    private final AdEvents HFI;
    protected String JXf;

    /* JADX INFO: renamed from: pc, reason: collision with root package name */
    protected VastProperties f18584pc;
    private final AdSession ys;
    private boolean qQ = false;
    protected boolean ZAy = false;
    protected int ed = 0;

    public qQ(AdSession adSession, AdEvents adEvents, View view) {
        this.ys = adSession;
        this.HFI = adEvents;
        this.JXf = adSession.getAdSessionId();
        ZAy(view);
    }

    public void JXf() {
        ZAy(4);
    }

    public void ZAy(float f5, boolean z3) {
    }

    public void ed(int i7) {
    }

    public void pc() {
        ZAy(3);
    }

    public void ZAy(boolean z3) {
    }

    public void ed() {
        ZAy(1);
    }

    public void ZAy(boolean z3, float f5) {
    }

    public void ZAy(View view) {
        AdSession adSession;
        if (view == null || (adSession = this.ys) == null) {
            return;
        }
        adSession.registerAdView(view);
    }

    public void ZAy(View view, FriendlyObstructionPurpose friendlyObstructionPurpose) {
        AdSession adSession = this.ys;
        if (adSession != null) {
            adSession.addFriendlyObstruction(view, friendlyObstructionPurpose, null);
        }
    }

    public boolean ZAy() {
        return this.ZAy;
    }

    public void ZAy(int i7) {
        int i9;
        if (this.ys == null || this.HFI == null || !ys.JXf()) {
            return;
        }
        if (i7 != 1) {
            if (i7 != 2) {
                if (i7 != 3) {
                    if (i7 != 4 || (i9 = this.ed) == 0 || i9 == 4) {
                        return;
                    }
                    this.ys.finish();
                    this.ZAy = false;
                } else {
                    if (this.qQ) {
                        return;
                    }
                    int i10 = this.ed;
                    if (i10 != 1 && i10 != 2) {
                        return;
                    }
                    this.HFI.impressionOccurred();
                    this.qQ = true;
                }
            } else {
                if (this.ed != 0) {
                    return;
                }
                this.ys.start();
                if (this.f18584pc == null) {
                    this.f18584pc = VastProperties.createVastPropertiesForNonSkippableMedia(true, Position.STANDALONE);
                }
                this.HFI.loaded(this.f18584pc);
                this.ZAy = true;
                this.f18584pc = null;
            }
        } else {
            if (this.ed != 0) {
                return;
            }
            this.ys.start();
            this.HFI.loaded();
            this.ZAy = true;
        }
        this.ed = i7;
    }

    public void ZAy(Set<Pair<View, FriendlyObstructionPurpose>> set) {
        for (Pair<View, FriendlyObstructionPurpose> pair : set) {
            ZAy((View) pair.first, (FriendlyObstructionPurpose) pair.second);
        }
    }
}
