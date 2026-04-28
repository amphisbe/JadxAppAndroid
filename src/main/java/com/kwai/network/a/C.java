package com.kwai.network.a;

import android.view.MotionEvent;
import android.view.View;
import com.example.shortsky.modules.hd.HdActivity;
import kotlin.jvm.internal.Intrinsics;
import n4.C4019d;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class C implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f21682b;

    public /* synthetic */ C(Object obj, int i7) {
        this.f21681a = i7;
        this.f21682b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Object obj = this.f21682b;
        switch (this.f21681a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
            case 3:
                d6.i iVar = (d6.i) obj;
                iVar.getClass();
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - iVar.f31070o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        iVar.f31068m = false;
                    }
                    iVar.u();
                    iVar.f31068m = true;
                    iVar.f31070o = System.currentTimeMillis();
                }
                break;
            default:
                C4019d c4019d = HdActivity.f19303w;
                HdActivity this$0 = (HdActivity) obj;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (motionEvent.getAction() == 1) {
                    this$0.f19313n++;
                }
                break;
        }
        return false;
    }
}
