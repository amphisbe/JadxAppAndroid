package com.kwai.network.a;

import android.animation.ValueAnimator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.network.a.ln;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class bo extends ao {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public List<n0> f21839d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List<um> f21840e;

    public bo(@NonNull ul ulVar, @NonNull Map<Integer, ln> map) {
        super(ulVar, map);
        this.f21840e = new ArrayList();
    }

    @Override // com.kwai.network.a.io
    public void a() {
        String str;
        List<n0> list = this.f21839d;
        if (list == null) {
            return;
        }
        for (n0 n0Var : list) {
            if (n0Var != null) {
                long j = n0Var.f22776f;
                int i7 = n0Var.f22771a;
                int i9 = n0Var.f22772b;
                if (jn.b(i7) && jn.b(i9) && this.f21754a.containsKey(Integer.valueOf(i7)) && this.f21754a.containsKey(Integer.valueOf(i9))) {
                    ln lnVar = this.f21754a.get(Integer.valueOf(i7));
                    ln lnVar2 = this.f21754a.get(Integer.valueOf(i9));
                    if (lnVar == null || lnVar2 == null) {
                        str = "ADBezierTransitionModel 场景不存在 mADBezierTransitionModels：" + u8.c(this.f21839d);
                        gc.c("ADBrowserLogger", str);
                    } else {
                        final um umVar = new um(this.f21755b.f23417a, n0Var, lnVar.c(), j);
                        this.f21840e.add(umVar);
                        final int i10 = 0;
                        lnVar.a(new ln.a() { // from class: com.kwai.network.a.A
                            @Override // com.kwai.network.a.ln.a
                            public final void a(float f5, float f10, int i11, int i12) {
                                float f11 = i11;
                                float f12 = i12;
                                switch (i10) {
                                    case 0:
                                        umVar.b(f5, f10, f11, f12);
                                        break;
                                    default:
                                        umVar.a(f5, f10, f11, f12);
                                        break;
                                }
                            }
                        });
                        final int i11 = 1;
                        lnVar2.a(new ln.a() { // from class: com.kwai.network.a.A
                            @Override // com.kwai.network.a.ln.a
                            public final void a(float f5, float f10, int i112, int i12) {
                                float f11 = i112;
                                float f12 = i12;
                                switch (i11) {
                                    case 0:
                                        umVar.b(f5, f10, f11, f12);
                                        break;
                                    default:
                                        umVar.a(f5, f10, f11, f12);
                                        break;
                                }
                            }
                        });
                    }
                } else {
                    str = "ADBezierTransitionModel sceneKey无效 mADBezierTransitionModels：" + u8.c(this.f21839d);
                    gc.c("ADBrowserLogger", str);
                }
            }
        }
    }

    @Override // com.kwai.network.a.ao, com.kwai.network.a.io
    public void b() {
        Iterator<um> it = this.f21840e.iterator();
        while (it.hasNext()) {
            ValueAnimator valueAnimator = it.next().k;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
        }
    }
}
