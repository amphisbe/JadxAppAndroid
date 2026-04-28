package com.bytedance.bdtracker;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.applog.monitor.MonitorSampling;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class n2 implements i2, Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Handler f17814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j2 f17815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final e0 f17816c;

    public n2(e0 mEngine) {
        Intrinsics.checkParameterIsNotNull(mEngine, "mEngine");
        this.f17816c = mEngine;
        StringBuilder sbA = a.a("bd_tracker_monitor@");
        d dVar = mEngine.f17524d;
        Intrinsics.checkExpressionValueIsNotNull(dVar, "mEngine.appLog");
        sbA.append(dVar.f17470m);
        HandlerThread handlerThread = new HandlerThread(sbA.toString());
        handlerThread.start();
        this.f17814a = new Handler(handlerThread.getLooper(), this);
        Looper looper = this.f17814a.getLooper();
        Intrinsics.checkExpressionValueIsNotNull(looper, "mHandler.looper");
        d dVar2 = mEngine.f17524d;
        Intrinsics.checkExpressionValueIsNotNull(dVar2, "mEngine.appLog");
        String str = dVar2.f17470m;
        Intrinsics.checkExpressionValueIsNotNull(str, "mEngine.appLog.appId");
        Context contextB = mEngine.b();
        Intrinsics.checkExpressionValueIsNotNull(contextB, "mEngine.context");
        this.f17815b = new j2(looper, str, contextB);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message msg) {
        Intrinsics.checkParameterIsNotNull(msg, "msg");
        int i7 = msg.what;
        if (i7 == 1) {
            d dVar = this.f17816c.f17524d;
            Intrinsics.checkExpressionValueIsNotNull(dVar, "mEngine.appLog");
            dVar.f17455D.debug(8, "Monitor trace save:{}", msg.obj);
            z3 z3VarC = this.f17816c.c();
            Object obj = msg.obj;
            if (!TypeIntrinsics.isMutableList(obj)) {
                obj = null;
            }
            z3VarC.f18088c.b((List) obj);
        } else if (i7 == 2) {
            s1 s1Var = this.f17816c.f17529i;
            if (s1Var == null || s1Var.h() != 0) {
                d dVar2 = this.f17816c.f17524d;
                Intrinsics.checkExpressionValueIsNotNull(dVar2, "mEngine.appLog");
                dVar2.f17455D.debug(8, "Monitor report...", new Object[0]);
                z3 z3VarC2 = this.f17816c.c();
                d dVar3 = this.f17816c.f17524d;
                Intrinsics.checkExpressionValueIsNotNull(dVar3, "mEngine.appLog");
                String str = dVar3.f17470m;
                s1 s1Var2 = this.f17816c.f17529i;
                Intrinsics.checkExpressionValueIsNotNull(s1Var2, "mEngine.dm");
                z3VarC2.b(str, s1Var2.e());
                e0 e0Var = this.f17816c;
                e0Var.a(e0Var.f17530l);
            } else {
                this.f17814a.sendEmptyMessageDelayed(2, 500L);
            }
        }
        return true;
    }

    public void a(q2 data) {
        Intrinsics.checkParameterIsNotNull(data, "data");
        q1 q1Var = this.f17816c.f17525e;
        Intrinsics.checkExpressionValueIsNotNull(q1Var, "mEngine.config");
        if (q1Var.i()) {
            if (MonitorSampling.INSTANCE.isSampling$agent_liteGlobalRelease()) {
                d dVar = this.f17816c.f17524d;
                Intrinsics.checkExpressionValueIsNotNull(dVar, "mEngine.appLog");
                dVar.f17455D.debug(8, "Monitor EventTrace hint trace:{}", data);
                this.f17815b.a(data).track(data.g(), data.d());
                return;
            }
            if ((data instanceof z2) || (data instanceof t2)) {
                this.f17815b.a(data).track(data.g(), data.d());
            }
            d dVar2 = this.f17816c.f17524d;
            Intrinsics.checkExpressionValueIsNotNull(dVar2, "mEngine.appLog");
            dVar2.f17455D.debug(8, "Monitor EventTrace not hint trace:{}", data);
        }
    }
}
