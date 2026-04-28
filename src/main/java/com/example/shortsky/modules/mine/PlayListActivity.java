package com.example.shortsky.modules.mine;

import J9.j;
import P3.c;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.view.ViewModelLazy;
import ba.z;
import com.bumptech.glide.d;
import com.bumptech.glide.e;
import com.formal.shortsky.R;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4040b;
import o4.C4118k;
import p4.v;
import v4.n;
import v4.o;
import v4.p;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/mine/PlayListActivity;", "LP3/c;", "Lb4/f1;", "<init>", "()V", "n7/b", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlayListActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlayListActivity.kt\ncom/example/shortsky/modules/mine/PlayListActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n+ 3 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n+ 4 LiveEventBusKtx.kt\ncom/example/shortsky/common/ktx/LiveEventBusKtxKt\n*L\n1#1,70:1\n75#2,13:71\n14#3,11:84\n20#4,2:95\n*S KotlinDebug\n*F\n+ 1 PlayListActivity.kt\ncom/example/shortsky/modules/mine/PlayListActivity\n*L\n27#1:71,13\n29#1:84,11\n57#1:95,2\n*E\n"})
public final class PlayListActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19351d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(p.class), new o(this, 0), new n(this), new o(this, 1));

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D2.n f19352e = e.x(new C4118k(8));

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f19350g = {com.mbridge.msdk.video.bt.component.e.d(PlayListActivity.class, TextureRenderKeys.KEY_IS_INDEX, "getIndex()I", 0)};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4040b f19349f = new C4040b();

    @Override // P3.c
    public final void i() {
        c.q(this, null, 3);
        AbstractC0766i0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C0749a c0749a = new C0749a(supportFragmentManager);
        C4040b c4040b = v.f36013K;
        int iIntValue = ((Number) this.f19352e.b(this, f19350g[0])).intValue();
        c4040b.getClass();
        v vVar = new v();
        d.B0(vVar, new j(TextureRenderKeys.KEY_IS_INDEX, Integer.valueOf(iIntValue)), new j("showBack", Boolean.TRUE));
        c0749a.d(vVar, R.id.fl);
        c0749a.h(true, true);
    }

    @Override // P3.c
    public final void k() {
    }

    @Override // P3.c
    public final P3.e l() {
        return (p) this.f19351d.getValue();
    }

    @Override // P3.c
    public final int m() {
        return R.layout.play_list_activity;
    }

    @Override // P3.c
    public final void n() {
    }

    @Override // d.AbstractActivityC3295p, android.app.Activity
    public final void onBackPressed() {
        LiveEventBus.get("show_hide_bottom_tab").post(Boolean.TRUE);
        super.onBackPressed();
    }
}
