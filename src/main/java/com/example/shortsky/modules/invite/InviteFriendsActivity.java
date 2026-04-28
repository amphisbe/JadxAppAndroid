package com.example.shortsky.modules.invite;

import J9.j;
import P3.c;
import P3.e;
import androidx.fragment.app.AbstractC0766i0;
import androidx.fragment.app.C0749a;
import androidx.view.ViewModelLazy;
import com.bumptech.glide.d;
import com.formal.shortsky.R;
import kotlin.Metadata;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import q4.C4270g;
import q4.h;
import q4.x;
import q4.y;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/example/shortsky/modules/invite/InviteFriendsActivity;", "LP3/c;", "Lb4/f1;", "<init>", "()V", "J4/i", "app_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nInviteFriendsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InviteFriendsActivity.kt\ncom/example/shortsky/modules/invite/InviteFriendsActivity\n+ 2 ActivityViewModelLazy.kt\nandroidx/activity/ActivityViewModelLazyKt\n*L\n1#1,34:1\n75#2,13:35\n*S KotlinDebug\n*F\n+ 1 InviteFriendsActivity.kt\ncom/example/shortsky/modules/invite/InviteFriendsActivity\n*L\n12#1:35,13\n*E\n"})
public final class InviteFriendsActivity extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f19335e = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ViewModelLazy f19336d = new ViewModelLazy(Reflection.getOrCreateKotlinClass(y.class), new h(this, 0), new C4270g(this), new h(this, 1));

    @Override // P3.c
    public final void i() {
        c.q(this, null, 3);
        AbstractC0766i0 supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        C0749a c0749a = new C0749a(supportFragmentManager);
        x.f36333J.getClass();
        x xVar = new x();
        d.B0(xVar, new j("showBack", Boolean.TRUE));
        c0749a.d(xVar, R.id.fl);
        c0749a.h(true, true);
    }

    @Override // P3.c
    public final void k() {
    }

    @Override // P3.c
    public final e l() {
        return (y) this.f19336d.getValue();
    }

    @Override // P3.c
    public final int m() {
        return R.layout.invite_friends_activity;
    }
}
