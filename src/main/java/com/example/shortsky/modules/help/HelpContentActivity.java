package com.example.shortsky.modules.help;

import D2.n;
import P3.c;
import Z6.a;
import android.view.ViewGroup;
import b4.K0;
import ba.z;
import com.formal.shortsky.R;
import com.hjq.bar.TitleBar;
import com.just.agentweb.AgentWeb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.video.bt.component.e;
import e4.C3355c;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import n4.C4019d;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/help/HelpContentActivity;", "LP3/c;", "Lb4/K0;", "<init>", "()V", "n4/d", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nHelpContentActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HelpContentActivity.kt\ncom/example/shortsky/modules/help/HelpContentActivity\n+ 2 BundleDelegateKtx.kt\ncom/example/shortsky/common/ktx/BundleDelegateKtxKt\n*L\n1#1,70:1\n14#2,11:71\n14#2,11:82\n14#2,11:93\n*S KotlinDebug\n*F\n+ 1 HelpContentActivity.kt\ncom/example/shortsky/modules/help/HelpContentActivity\n*L\n19#1:71,11\n20#1:82,11\n21#1:93,11\n*E\n"})
public final class HelpContentActivity extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final n f19329d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final n f19330e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ z[] f19328g = {e.d(HelpContentActivity.class, "id", "getId()I", 0), e.d(HelpContentActivity.class, CampaignEx.JSON_KEY_TITLE, "getTitle()Ljava/lang/String;", 0), e.d(HelpContentActivity.class, "url", "getUrl()Ljava/lang/String;", 0)};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C4019d f19327f = new C4019d();

    public HelpContentActivity() {
        com.bumptech.glide.e.x(new C3355c(27));
        this.f19329d = com.bumptech.glide.e.x(new C3355c(28));
        this.f19330e = com.bumptech.glide.e.x(new C3355c(29));
    }

    @Override // P3.c
    public final void i() {
        c.q(this, ((K0) j()).f10826r, 1);
        ((K0) j()).f10826r.setOnTitleBarListener(new a(this, 29));
        TitleBar titleBar = ((K0) j()).f10826r;
        z[] zVarArr = f19328g;
        titleBar.setTitle((String) this.f19329d.b(this, zVarArr[1]));
        AgentWeb.with(this).setAgentWebParent(((K0) j()).f10827s, new ViewGroup.LayoutParams(-1, -1)).useDefaultIndicator().createAgentWeb().ready().go((String) this.f19330e.b(this, zVarArr[2]));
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
        return R.layout.help_content_activity;
    }
}
