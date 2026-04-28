package com.kwai.network.a;

import com.kwai.network.feature.reward.kwai.KwaiRewardFragment;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
public final class s4 implements dn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p4 f23232a;

    public s4(p4 p4Var) {
        this.f23232a = p4Var;
    }

    @Override // com.kwai.network.a.dn
    public void a(x0 action) {
        p4 p4Var;
        p4 p4Var2;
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
                        if (iHashCode == 1033160996 && key.equals("firstFrameStarted") && (p4Var = this.f23232a) != null) {
                            ((KwaiRewardFragment) p4Var).f23940E = true;
                        }
                    } else if (key.equals("finishActivity") && (p4Var2 = this.f23232a) != null) {
                        ((KwaiRewardFragment) p4Var2).d();
                    }
                }
            }
        }
    }
}
