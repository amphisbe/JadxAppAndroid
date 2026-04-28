package u4;

import E4.C0404b;
import android.app.Activity;
import android.content.Context;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import b4.AbstractC0924n2;
import com.drake.statelayout.StateLayout;
import com.formal.shortsky.R;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import o4.C4113f;
import ob.InterfaceC4150h0;
import ob.X;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends S3.c {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final /* synthetic */ int f37810B = 0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public boolean f37811A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final Activity f37812y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public InterfaceC4150h0 f37813z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(Activity act) {
        super(act);
        Intrinsics.checkNotNullParameter(act, "act");
        this.f37812y = act;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getReward() {
        com.facebook.appevents.g.x(this, new A4.b(this, null, 6));
    }

    public static final void v(j jVar, long j) {
        jVar.getClass();
        Map mapF = C0404b.f(j);
        ((AbstractC0924n2) jVar.getBinding()).f11440s.setText((CharSequence) mapF.get("hours"));
        ((AbstractC0924n2) jVar.getBinding()).f11441t.setText((CharSequence) mapF.get("minutes"));
        ((AbstractC0924n2) jVar.getBinding()).f11445x.setText((CharSequence) mapF.get("seconds"));
    }

    public final Context getAct() {
        return this.f37812y;
    }

    public final boolean getComplete() {
        return this.f37811A;
    }

    public final InterfaceC4150h0 getJob() {
        return this.f37813z;
    }

    @Override // S3.c
    public int getLayoutId() {
        return R.layout.reward_box_dialog;
    }

    @Override // S3.c, t8.f
    public final void n() {
        super.n();
        InterfaceC4150h0 interfaceC4150h0 = this.f37813z;
        if (interfaceC4150h0 != null) {
            interfaceC4150h0.a(null);
        }
    }

    @Override // t8.f
    public final void o() {
        StateLayout stateLayout = ((AbstractC0924n2) getBinding()).f11446y;
        f block = new f(this, 0);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    @Override // S3.c
    public final void s() {
        ImageView close = ((AbstractC0924n2) getBinding()).f11439r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        fc.a.A(close, new g(this, 0));
        RecyclerView rv = ((AbstractC0924n2) getBinding()).f11444w;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 11);
        fc.a.m(rv, new X(28));
        fc.a.C(rv, new f(this, 1));
        StateLayout stateLayout = ((AbstractC0924n2) getBinding()).f11446y;
        C4113f block = new C4113f(16);
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.onLoading = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }

    public final void setComplete(boolean z3) {
        this.f37811A = z3;
    }

    public final void setJob(InterfaceC4150h0 interfaceC4150h0) {
        this.f37813z = interfaceC4150h0;
    }
}
