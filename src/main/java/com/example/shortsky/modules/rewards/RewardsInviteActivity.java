package com.example.shortsky.modules.rewards;

import D2.n;
import P3.c;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import ba.z;
import com.formal.shortsky.R;
import com.mbridge.msdk.video.bt.component.e;
import com.ss.texturerender.TextureRenderKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import n7.C4041c;
import o4.C4118k;
import y4.u;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/example/shortsky/modules/rewards/RewardsInviteActivity;", "LP3/c;", "Lb4/f1;", "<init>", "()V", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nRewardsInviteActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RewardsInviteActivity.kt\ncom/example/shortsky/modules/rewards/RewardsInviteActivity\n+ 2 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n*L\n1#1,53:1\n14#2,11:54\n*S KotlinDebug\n*F\n+ 1 RewardsInviteActivity.kt\ncom/example/shortsky/modules/rewards/RewardsInviteActivity\n*L\n23#1:54,11\n*E\n"})
public final class RewardsInviteActivity extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ z[] f19368e = {e.d(RewardsInviteActivity.class, TextureRenderKeys.KEY_IS_INDEX, "getIndex()I", 0)};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f19369d = com.bumptech.glide.e.x(new C4118k(13));

    @Override // P3.c
    public final void i() {
        c.q(this, null, 3);
        AbstractC0766i0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C0749a c0749a = new C0749a(supportFragmentManager);
        C4041c c4041c = u.f39388J;
        int iIntValue = ((Number) this.f19369d.b(this, f19368e[0])).intValue();
        c4041c.getClass();
        c0749a.d(C4041c.l(iIntValue, true), R.id.fl);
        c0749a.h(true, true);
    }

    @Override // P3.c
    public final void k() {
    }

    @Override // P3.c
    public final P3.e l() {
        return null;
    }

    @Override // P3.c
    public final int m() {
        return R.layout.rewards_invite_activity;
    }
}
