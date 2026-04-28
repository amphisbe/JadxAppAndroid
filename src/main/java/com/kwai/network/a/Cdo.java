package com.kwai.network.a;

import android.os.CountDownTimer;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.kwai.network.a.do, reason: invalid class name */
/* JADX INFO: loaded from: classes3.dex */
public class Cdo extends ao {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @Nullable
    public List<h1> f21964d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @NonNull
    public final List<CountDownTimer> f21965e;

    /* JADX INFO: renamed from: com.kwai.network.a.do$a */
    public class a extends CountDownTimer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p2 f21966a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final /* synthetic */ h1 f21967b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final /* synthetic */ g2 f21968c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final /* synthetic */ qj f21969d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final /* synthetic */ List f21970e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Cdo cdo, long j, long j9, p2 p2Var, h1 h1Var, g2 g2Var, qj qjVar, List list) {
            super(j, j9);
            this.f21966a = p2Var;
            this.f21967b = h1Var;
            this.f21968c = g2Var;
            this.f21969d = qjVar;
            this.f21970e = list;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            p2 p2Var = this.f21966a;
            p2Var.f22975a = 1.0f;
            g2 g2Var = this.f21968c;
            g2Var.f22115d.f23550c = p2Var;
            this.f21969d.a(this.f21967b.f22225b, this.f21970e, g2Var);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            p2 p2Var = this.f21966a;
            h1 h1Var = this.f21967b;
            p2Var.f22975a = (((r2 - j) * 1.0f) / h1Var.f22227d) * 1.0f;
            g2 g2Var = this.f21968c;
            g2Var.f22115d.f23550c = p2Var;
            this.f21969d.a(h1Var.f22225b, this.f21970e, g2Var);
        }
    }

    public Cdo(@NonNull ul ulVar, @NonNull Map<Integer, ln> map) {
        super(ulVar, map);
        this.f21965e = new ArrayList();
    }

    @Override // com.kwai.network.a.io
    public void a() {
        String str;
        if (this.f21964d == null) {
            gc.c("ADBrowserLogger", "ADLottieTransitionExecutor 执行失败 mADLottieTransitionModels 为空");
            return;
        }
        gc.a("ADBrowserLogger", "ADLottieTransitionExecutor mADLottieTransitionModels: " + u8.c(this.f21964d));
        for (h1 h1Var : this.f21964d) {
            if (h1Var == null) {
                str = "ADLottieTransitionExecutor adLottieTransitionModel为空";
            } else if (this.f21754a.containsKey(Integer.valueOf(h1Var.f22224a))) {
                ln lnVar = this.f21754a.get(Integer.valueOf(h1Var.f22224a));
                xh xhVarJ = lnVar.j();
                if (xhVarJ == null) {
                    str = "ADLottieTransitionExecutor 场景内的Render为空 key: " + lnVar.k();
                } else {
                    qj<?> qjVar = xhVarJ.f23706b;
                    if (qjVar != null) {
                        ArrayList arrayList = new ArrayList();
                        int[] iArr = h1Var.f22226c;
                        if (iArr != null) {
                            for (int i7 : iArr) {
                                arrayList.add(Integer.valueOf(i7));
                            }
                        }
                        g2 g2Var = new g2();
                        g2Var.f22115d = new w2();
                        this.f21965e.add(new a(this, h1Var.f22227d, h1Var.f22228e, new p2(), h1Var, g2Var, qjVar, arrayList).start());
                    }
                }
            }
            gc.c("ADBrowserLogger", str);
        }
    }

    @Override // com.kwai.network.a.ao, com.kwai.network.a.io
    public void b() {
        Iterator<CountDownTimer> it = this.f21965e.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }
}
