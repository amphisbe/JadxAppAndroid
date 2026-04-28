package com.kwai.network.a;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class zl extends xl<r0> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @NonNull
    public final Map<Integer, ln> f23930c;

    public zl(@NonNull ul ulVar, @NonNull Map<Integer, ln> map, @NonNull r0 r0Var) {
        super(ulVar, r0Var);
        this.f23930c = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.kwai.network.a.wl
    public boolean a() {
        Pair pair;
        Object obj;
        vi viVarC;
        if (!jn.b(((r0) this.f23714b).f23158a)) {
            gc.f("ADBrowserLogger", "ADClickableAction viewKey不合法:" + ((r0) this.f23714b).f23158a);
            return false;
        }
        Map<Integer, ln> map = this.f23930c;
        int i7 = ((r0) this.f23714b).f23158a;
        Iterator<Map.Entry<Integer, ln>> it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                pair = null;
                break;
            }
            ln value = it.next().getValue();
            if (value != null && value.j() != null && (viVarC = value.c(i7)) != null) {
                pair = new Pair(value, viVarC);
                break;
            }
        }
        if (pair == null || (obj = pair.second) == null) {
            gc.f("ADBrowserLogger", "ADClickableAction 没有找到的对应的view:" + ((r0) this.f23714b).f23158a);
            return false;
        }
        View viewA = ((vi) obj).a();
        if (viewA == null) {
            gc.f("ADBrowserLogger", "ADClickableAction 没有找到的对应的可点击的view:" + ((r0) this.f23714b).f23158a);
            return false;
        }
        gc.a("ADBrowserLogger", "ADClickableAction setClickable:" + ((r0) this.f23714b).f23159b + " viewKey: " + ((r0) this.f23714b).f23158a);
        viewA.setClickable(((r0) this.f23714b).f23159b);
        return true;
    }
}
