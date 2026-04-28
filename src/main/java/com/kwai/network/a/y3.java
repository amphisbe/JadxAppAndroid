package com.kwai.network.a;

import com.kwai.network.feature.interstitial.kwai.KwaiInterstitialFragment;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class y3 implements dn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v3 f23739a;

    public y3(v3 v3Var) {
        this.f23739a = v3Var;
    }

    @Override // com.kwai.network.a.dn
    public void a(x0 action) {
        v3 v3Var;
        v3 v3Var2;
        Intrinsics.checkNotNullParameter(action, "action");
        Map<String, String> map = action.f23662a;
        if (map != null) {
            Intrinsics.checkNotNullExpressionValue(map, "action.parameters");
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                String key = it.next().getKey();
                if (key != null) {
                    int iHashCode = key.hashCode();
                    if (iHashCode != -869293886) {
                        if (iHashCode == 1033160996 && key.equals("firstFrameStarted") && (v3Var = this.f23739a) != null) {
                            ((KwaiInterstitialFragment) v3Var).f23937E = true;
                        }
                    } else if (key.equals("finishActivity") && (v3Var2 = this.f23739a) != null) {
                        v3Var2.d();
                    }
                }
            }
        }
    }
}
