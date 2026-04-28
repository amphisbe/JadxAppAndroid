package com.applovin.impl;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.View;
import com.bytedance.sdk.shortplay.api.EpisodeData;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class Q0 implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f13441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f13442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f13443c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f13444d;

    public /* synthetic */ Q0(int i7, Object obj, Object obj2, Object obj3) {
        this.f13441a = i7;
        this.f13442b = obj;
        this.f13443c = obj2;
        this.f13444d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Object obj = this.f13442b;
        Object obj2 = this.f13444d;
        Object obj3 = this.f13443c;
        switch (this.f13441a) {
            case 0:
                ((u1) obj).a((Activity) obj3, (com.applovin.impl.sdk.k) obj2, view);
                break;
            case 1:
                g4.c cVar = g4.l.f32274T;
                KeyEvent.Callback controlView = (View) obj;
                Intrinsics.checkNotNullParameter(controlView, "$controlView");
                ShortPlay shortPlay = (ShortPlay) obj3;
                Intrinsics.checkNotNullParameter(shortPlay, "$shortPlay");
                g4.l this$0 = (g4.l) obj2;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                PSSDK.IControlStatusView iControlStatusView = (PSSDK.IControlStatusView) controlView;
                iControlStatusView.setCurrentStatus(shortPlay, this$0.s(), iControlStatusView.onClicked(shortPlay, this$0.s(), iControlStatusView.getCurrentStatus(shortPlay, this$0.s())), new PSSDK.StatusExtraInfo(shortPlay, new EpisodeData(0)));
                break;
            default:
                r3.b.a((Map.Entry) obj, (r3.d) obj3, (r3.b) obj2, view);
                break;
        }
    }
}
