package A0;

import a.AbstractC0687a;
import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.widget.FrameLayout;
import androidx.fragment.app.N;
import com.android.billingclient.api.BillingResult;
import com.example.shortsky.ad.model.AdInfoModel;
import com.facebook.internal.C2997d;
import com.google.android.gms.internal.play_billing.zze;
import com.google.android.gms.internal.play_billing.zzej;
import java.lang.ref.WeakReference;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeoutException;
import java.util.function.Consumer;
import kotlin.jvm.internal.Intrinsics;
import n7.C4041c;
import ob.AbstractC4133C;
import qb.EnumC4291a;
import rb.InterfaceC4368e;

/* JADX INFO: loaded from: classes.dex */
public final class s implements C0.i, N3.a, zzej {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static s f58e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f59a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f60b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f61c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f62d;

    public /* synthetic */ s(int i7, Object obj, Object obj2, Object obj3) {
        this.f60b = obj;
        this.f61c = obj2;
        this.f62d = obj3;
        this.f59a = i7;
    }

    public static void a(s sVar, int i7) {
        synchronized (sVar.f62d) {
            try {
                if (sVar.f59a == i7) {
                    return;
                }
                sVar.f59a = i7;
                for (WeakReference weakReference : (CopyOnWriteArrayList) sVar.f61c) {
                    O0.d dVar = (O0.d) weakReference.get();
                    if (dVar != null) {
                        dVar.a(i7);
                    } else {
                        ((CopyOnWriteArrayList) sVar.f61c).remove(weakReference);
                    }
                }
            } finally {
            }
        }
    }

    @Override // C0.i
    public C0.j createDataSource() {
        C0.n nVar = (C0.n) this.f62d;
        C0.j jVarCreateDataSource = nVar != null ? nVar.createDataSource() : null;
        int i7 = this.f59a;
        D0.u uVar = (D0.u) this.f60b;
        uVar.getClass();
        return new D0.d(uVar, jVarCreateDataSource, ((C0.t) this.f61c).createDataSource(), jVarCreateDataSource != null ? new D0.c(uVar) : null, i7);
    }

    @Override // N3.a
    public void f(AdInfoModel model) {
        Intrinsics.checkNotNullParameter(model, "ad");
        model.setZhanshi(true);
        com.bumptech.glide.d.n0(model);
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(" ", "errMsg");
        AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new O3.a(model, 3, " ", null), 3);
    }

    @Override // N3.a
    public void o(AdInfoModel adInfoModel, boolean z3) {
        com.bumptech.glide.d.i0(adInfoModel);
    }

    @Override // N3.a
    public void q(AdInfoModel model, String errMsg) {
        Intrinsics.checkNotNullParameter(errMsg, "error");
        if (model != null) {
            Intrinsics.checkNotNullParameter(model, "model");
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            AbstractC4133C.w(com.example.shortsky.b.b(), null, null, new O3.a(model, 3, errMsg, null), 3);
        }
        AbstractC0687a.s((N) this.f61c, (FrameLayout) this.f62d, this.f59a + 1, (C4041c) this.f60b);
    }

    @Override // N3.a
    public void r(AdInfoModel adInfoModel) {
        com.bumptech.glide.d.j0(adInfoModel);
    }

    @Override // N3.a
    public void t(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        com.bumptech.glide.d.h0(ad);
    }

    @Override // N3.a
    public void v(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setLaqu(true);
        com.bumptech.glide.d.m0(ad);
    }

    @Override // N3.a
    public void w(AdInfoModel ad) {
        Intrinsics.checkNotNullParameter(ad, "ad");
        ad.setClick(true);
        com.bumptech.glide.d.g0(ad);
    }

    @Override // com.google.android.gms.internal.play_billing.zzej
    public void zza(Throwable th) {
        boolean z3 = th instanceof TimeoutException;
        com.android.billingclient.api.j jVar = (com.android.billingclient.api.j) this.f62d;
        if (z3) {
            jVar.M(114, 28, com.android.billingclient.api.k.f12775G);
            zze.zzm("BillingClientTesting", "Asynchronous call to Billing Override Service timed out.", th);
        } else {
            jVar.M(107, 28, com.android.billingclient.api.k.f12775G);
            zze.zzm("BillingClientTesting", "An error occurred while retrieving billing override.", th);
        }
        ((Runnable) this.f61c).run();
    }

    @Override // com.google.android.gms.internal.play_billing.zzej
    public void zzb(Object obj) {
        Integer num = (Integer) obj;
        if (num.intValue() <= 0) {
            ((Runnable) this.f61c).run();
            return;
        }
        int iIntValue = num.intValue();
        com.android.billingclient.api.j jVar = (com.android.billingclient.api.j) this.f62d;
        jVar.getClass();
        BillingResult billingResultA = com.android.billingclient.api.k.a(iIntValue, "Billing override value was set by a license tester.");
        jVar.M(105, this.f59a, billingResultA);
        ((Consumer) this.f60b).accept(billingResultA);
    }

    public s(Context context) {
        this.f60b = new Handler(Looper.getMainLooper());
        this.f61c = new CopyOnWriteArrayList();
        this.f62d = new Object();
        this.f59a = 0;
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(new C2997d(this, 1), intentFilter);
    }

    public s(int i7, N9.i iVar, EnumC4291a enumC4291a, InterfaceC4368e interfaceC4368e) {
        this.f60b = interfaceC4368e;
        this.f59a = i7;
        this.f61c = enumC4291a;
        this.f62d = iVar;
    }
}
