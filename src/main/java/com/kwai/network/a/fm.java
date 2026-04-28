package com.kwai.network.a;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class fm extends xl<g1> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Map<Integer, ln> f22097c;

    public fm(@NonNull ul ulVar, @NonNull Map<Integer, ln> map, @NonNull g1 g1Var) {
        super(ulVar, g1Var);
        this.f22097c = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.wl
    public boolean a() {
        String str;
        if (jn.b(((g1) this.f23714b).f22111b)) {
            Pair<ln, View> pairA = tl.a(this.f22097c, ((g1) this.f23714b).f22111b);
            if (pairA == null || ((ln) pairA.first).j() == null || ((ln) pairA.first).j().f23706b == null) {
                gc.c("ADBrowserLogger", "ADVideoAction 查找view失败，viewKey: " + ((g1) this.f23714b).f22111b);
                return false;
            }
            qj<?> qjVar = ((ln) pairA.first).j().f23706b;
            List<Integer> listSingletonList = Collections.singletonList(Integer.valueOf(((g1) this.f23714b).f22111b));
            int i7 = ((g1) this.f23714b).f22110a;
            if (i7 == 1) {
                str = "LOTTIE_REPLAY";
            } else if (i7 == 2) {
                str = "LOTTIE_RESET";
            } else if (i7 == 3) {
                str = "LOTTIE_PAUSE";
            } else {
                if (i7 != 4) {
                    gc.f("ADBrowserLogger", "ADVideoAction 不支持的Lottie控制 type: " + ((g1) this.f23714b).f22110a);
                    return false;
                }
                str = "LOTTIE_PLAY";
            }
            qjVar.a(str, listSingletonList, null);
        }
        return true;
    }
}
