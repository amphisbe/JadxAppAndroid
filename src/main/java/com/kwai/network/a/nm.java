package com.kwai.network.a;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class nm extends xl<c2> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Map<Integer, ln> f22867c;

    public nm(@NonNull ul ulVar, @NonNull Map<Integer, ln> map, @NonNull c2 c2Var) {
        super(ulVar, c2Var);
        this.f22867c = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.wl
    public boolean a() {
        String str;
        if (!jn.b(((c2) this.f23714b).f21855b)) {
            this.f23713a.f23421e.a((c2) this.f23714b);
            return true;
        }
        Pair<ln, View> pairA = tl.a(this.f22867c, ((c2) this.f23714b).f21855b);
        if (pairA == null || ((ln) pairA.first).j() == null || ((ln) pairA.first).j().f23706b == null) {
            gc.c("ADBrowserLogger", "ADVideoAction 查找view失败，viewKey: " + ((c2) this.f23714b).f21855b);
            return false;
        }
        qj<?> qjVar = ((ln) pairA.first).j().f23706b;
        List<Integer> listSingletonList = Collections.singletonList(Integer.valueOf(((c2) this.f23714b).f21855b));
        switch (((c2) this.f23714b).f21854a) {
            case 1:
                str = "VIDEO_REPLAY";
                break;
            case 2:
                str = "VIDEO_RESET";
                break;
            case 3:
                str = "VIDEO_PAUSE";
                break;
            case 4:
                str = "VIDEO_PLAY";
                break;
            case 5:
                str = "VIDEO_SOUND_TURN_ON";
                break;
            case 6:
                str = "VIDEO_SOUND_TURN_OFF";
                break;
            default:
                gc.f("ADBrowserLogger", "ADVideoAction 不支持的视频控制 type: " + ((c2) this.f23714b).f21854a);
                return false;
        }
        qjVar.a(str, listSingletonList, null);
        return true;
    }
}
