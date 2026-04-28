package com.example.shortsky.modules.launch;

import J9.j;
import P3.c;
import T3.f;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.view.LifecycleOwnerKt;
import androidx.view.ViewModelLazy;
import c4.C1050O;
import com.adjust.sdk.Adjust;
import com.adjust.sdk.AdjustEvent;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.example.shortsky.App;
import com.example.shortsky.b;
import com.example.shortsky.modules.main.MainActivity;
import com.formal.shortsky.R;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import com.ss.ttm.player.C;
import d6.w;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4041c;
import ob.AbstractC4133C;
import ob.X;
import p4.q;
import r4.C4340a;
import r4.C4341b;
import r4.d;
import r4.e;
import r4.k;
import t4.h;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/launch/LaunchActivity;", "LP3/c;", "Lb4/p;", "Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLaunchActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LaunchActivity.kt\ncom/example/shortsky/modules/launch/LaunchActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,252:1\n75#2,13:253\n35#3,4:266\n39#3:271\n16#3:272\n40#3:273\n41#3:275\n13402#4:270\n13403#4:274\n*S KotlinDebug\n*F\n+ 1 LaunchActivity.kt\ncom/example/shortsky/modules/launch/LaunchActivity\n*L\n47#1:253,13\n103#1:266,4\n103#1:271\n103#1:272\n103#1:273\n103#1:275\n103#1:270\n103#1:274\n*E\n"})
public final class LaunchActivity extends c implements AppLovinCommunicatorSubscriber {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f19337i = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f19338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Handler f19339e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public w f19340f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ViewModelLazy f19341g = new ViewModelLazy(Reflection.getOrCreateKotlinClass(k.class), new e(this, 0), new d(this), new e(this, 1));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F4.k f19342h;

    @Override // com.applovin.communicator.AppLovinCommunicatorEntity
    public final String getCommunicatorId() {
        String packageName = b.a().getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        return packageName;
    }

    @Override // P3.c
    public final boolean h() {
        if (b.f19206c) {
            new C1050O(this, com.example.shortsky.common.language.e.a("error_network"), com.example.shortsky.common.language.e.a("ok"), new X(19), new X(20)).q();
        }
        return b.f19206c;
    }

    @Override // P3.c
    public final void i() {
        AppLovinCommunicator.getInstance().subscribe(this, "max_revenue_events");
        Uri data = getIntent().getData();
        if (data != null) {
            F4.e.a(data);
        }
        c.q(this, null, 3);
        this.f19339e = new Handler(Looper.getMainLooper());
        this.f19340f = new w(this, 4);
        Adjust.trackEvent(new AdjustEvent("4lco0v"));
    }

    @Override // P3.c
    public final void k() {
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new C4341b(this, null), 3);
    }

    @Override // P3.c
    public final P3.e l() {
        return (k) this.f19341g.getValue();
    }

    @Override // P3.c
    public final int m() {
        return R.layout.launch_activity;
    }

    @Override // P3.c
    public final void n() {
        f fVar = new f(0, new C4340a(this, 0));
        Observable observable = LiveEventBus.get(new String[]{"app_open"}[0], Integer.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(this, fVar);
    }

    @Override // P3.c, androidx.fragment.app.N, d.AbstractActivityC3295p, B.AbstractActivityC0336m, android.app.Activity
    public final void onCreate(Bundle bundle) {
        App.f19202a = true;
        super.onCreate(bundle);
    }

    @Override // P3.c, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.N, android.app.Activity
    public final void onDestroy() {
        AppLovinCommunicator.getInstance().unsubscribe(this, "max_revenue_events");
        Handler handler = this.f19339e;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
        super.onDestroy();
    }

    @Override // com.applovin.communicator.AppLovinCommunicatorSubscriber
    public final void onMessageReceived(AppLovinCommunicatorMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        O3.c.e(message);
    }

    public final void s() {
        if (this.f19338d || isDestroyed() || isFinishing()) {
            return;
        }
        h.f37454f.clear();
        q.f36002g = true;
        this.f19338d = true;
        C4041c c4041c = MainActivity.f19344f;
        F4.k kVar = this.f19342h;
        c4041c.getClass();
        Intrinsics.checkNotNullParameter(this, "context");
        j[] jVarArr = (j[]) Arrays.copyOf(new j[]{new j("linkData", kVar)}, 1);
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        if (jVarArr.length != 0) {
            com.bumptech.glide.d.A0(intent, (j[]) Arrays.copyOf(jVarArr, jVarArr.length));
        }
        Intrinsics.checkNotNullParameter(intent, "<this>");
        intent.addFlags(67108864);
        Intrinsics.checkNotNullParameter(intent, "<this>");
        intent.addFlags(C.ENCODING_PCM_A_LAW);
        startActivity(intent);
        finish();
    }

    public final void t() {
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new r4.c(this, null), 3);
    }
}
