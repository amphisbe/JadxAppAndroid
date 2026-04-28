package com.kwai.network.a;

import androidx.annotation.NonNull;
import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.sdk.api.KwaiAdLoaderManager;
import h8.EnumC3630a;
import j8.C3711b;
import l8.C3852b;

/* JADX INFO: loaded from: classes3.dex */
public class pt implements KwaiAdLoaderManager {
    public final boolean a(@NonNull e0 e0Var, @NonNull h0 h0Var) {
        boolean zA = e0Var.a(h0Var, true);
        gc.a("KwaiAdLoaderManagerImpl", "Service：" + h0Var.a() + " :" + zA);
        return zA;
    }

    @Override // com.kwai.network.sdk.api.KwaiAdLoaderManager
    @NonNull
    public p8.c buildInterstitialAdLoader(@NonNull C3711b c3711b) {
        wp wpVar = (wp) ServiceManager.get(wp.class);
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        if (wpVar != null && e0Var != null) {
            if (a(e0Var, d5.SWITCH_ENABLE_FEATURE_INTERSTITIAL)) {
                gc.d("Interstitial", "get interstitial loader.");
                return wpVar.createKwaiAdLoaderInstance(c3711b);
            }
            gc.d("Interstitial", "interstitial not available.");
            return new ot(c3711b, EnumC3630a.FEATURE_DISABLE);
        }
        gc.d("Interstitial", "Please initialize SDK.");
        gc.a("KwaiAdLoaderManagerImpl", "interstitialAdService:" + wpVar + "switchService:" + e0Var);
        return new ot(c3711b, EnumC3630a.FEATURE_INIT_ERROR);
    }

    @Override // com.kwai.network.sdk.api.KwaiAdLoaderManager
    @NonNull
    public p8.c buildRewardAdLoader(@NonNull C3852b c3852b) {
        tr trVar = (tr) ServiceManager.get(tr.class);
        e0 e0Var = (e0) ServiceManager.get(e0.class);
        if (trVar != null && e0Var != null) {
            if (a(e0Var, d5.SWITCH_ENABLE_FEATURE_REWARD)) {
                gc.d("Reward", "get reward loader.");
                return trVar.createKwaiAdLoaderInstance(c3852b);
            }
            gc.d("Reward", "reward not available.");
            return new ot(c3852b, EnumC3630a.FEATURE_DISABLE);
        }
        gc.d("Reward", "Please initialize SDK.");
        gc.a("KwaiAdLoaderManagerImpl", "rewardAdService:" + trVar + "switchService:" + e0Var);
        return new ot(c3852b, EnumC3630a.FEATURE_INIT_ERROR);
    }
}
