package C4;

import E4.C0404b;
import J9.A;
import android.content.Context;
import android.os.SystemClock;
import android.text.style.UnderlineSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.LifecycleOwnerKt;
import b4.AbstractC0964y;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.Config;
import com.example.shortsky.model.VipItemModel;
import com.example.shortsky.modules.h5.H5Activity;
import com.formal.shortsky.R;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import java.lang.reflect.Modifier;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import ob.AbstractC4133C;
import r6.C4350b;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends S3.d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f890y = 0;

    public static final void v(k kVar, long j) {
        kVar.getClass();
        Map mapF = C0404b.f(j);
        ((AbstractC0964y) kVar.getBinding()).f11687s.setText((CharSequence) mapF.get("hours"));
        ((AbstractC0964y) kVar.getBinding()).f11688t.setText((CharSequence) mapF.get("minutes"));
        ((AbstractC0964y) kVar.getBinding()).f11691w.setText((CharSequence) mapF.get("seconds"));
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.buy_vip_dialog;
    }

    @Override // S3.d
    public final void t() {
        Config config = Config.INSTANCE;
        long j = 1000;
        if (config.getVipBuyExpirationTime() - (SystemClock.elapsedRealtime() / j) <= 0) {
            config.setVipBuyExpirationTime((SystemClock.elapsedRealtime() / j) + 86400);
        }
        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this), null, null, new h(this, null), 3);
        ((AbstractC0964y) getBinding()).f11692x.setText(C8.a.x(com.example.shortsky.common.language.e.a("set_service"), new UnderlineSpan()));
        TextView service = ((AbstractC0964y) getBinding()).f11692x;
        Intrinsics.checkNotNullExpressionValue(service, "service");
        final int i7 = 0;
        fc.a.A(service, new W9.l(this) { // from class: C4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f880b;

            {
                this.f880b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i7) {
                    case 0:
                        View it = (View) obj;
                        k this$0 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        String strA = com.example.shortsky.common.language.e.a("set_service");
                        c4350b.getClass();
                        C4350b.w(context, Config.SERVICE_URL, strA);
                        break;
                    case 1:
                        View it2 = (View) obj;
                        k this$02 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        C4350b c4350b2 = H5Activity.f19297h;
                        Context context2 = this$02.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String strA2 = com.example.shortsky.common.language.e.a("set_service");
                        c4350b2.getClass();
                        C4350b.w(context2, Config.POLICY_URL, strA2);
                        break;
                    case 2:
                        View it3 = (View) obj;
                        k this$03 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it3, "it");
                        this$03.c();
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        k this$04 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$04, "this$0");
                        if (zBooleanValue) {
                            this$04.c();
                        }
                        break;
                }
                return A.f4453a;
            }
        });
        ((AbstractC0964y) getBinding()).f11689u.setText(C8.a.x(com.example.shortsky.common.language.e.a("set_privacy"), new UnderlineSpan()));
        TextView privacy = ((AbstractC0964y) getBinding()).f11689u;
        Intrinsics.checkNotNullExpressionValue(privacy, "privacy");
        final int i9 = 1;
        fc.a.A(privacy, new W9.l(this) { // from class: C4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f880b;

            {
                this.f880b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i9) {
                    case 0:
                        View it = (View) obj;
                        k this$0 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        String strA = com.example.shortsky.common.language.e.a("set_service");
                        c4350b.getClass();
                        C4350b.w(context, Config.SERVICE_URL, strA);
                        break;
                    case 1:
                        View it2 = (View) obj;
                        k this$02 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        C4350b c4350b2 = H5Activity.f19297h;
                        Context context2 = this$02.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String strA2 = com.example.shortsky.common.language.e.a("set_service");
                        c4350b2.getClass();
                        C4350b.w(context2, Config.POLICY_URL, strA2);
                        break;
                    case 2:
                        View it3 = (View) obj;
                        k this$03 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it3, "it");
                        this$03.c();
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        k this$04 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$04, "this$0");
                        if (zBooleanValue) {
                            this$04.c();
                        }
                        break;
                }
                return A.f4453a;
            }
        });
        TextView textView = ((AbstractC0964y) getBinding()).f11694z;
        if (B3.a.f481a == null) {
            B3.a.f481a = new B3.a();
        }
        textView.setMovementMethod(B3.a.f481a);
        ((AbstractC0964y) getBinding()).f11694z.setText(C8.a.u(com.example.shortsky.common.language.e.a("vip_renew_desc"), "Google Play", new A4.e(3)));
        ImageView close = ((AbstractC0964y) getBinding()).f11686r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        final int i10 = 2;
        fc.a.A(close, new W9.l(this) { // from class: C4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f880b;

            {
                this.f880b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        View it = (View) obj;
                        k this$0 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        String strA = com.example.shortsky.common.language.e.a("set_service");
                        c4350b.getClass();
                        C4350b.w(context, Config.SERVICE_URL, strA);
                        break;
                    case 1:
                        View it2 = (View) obj;
                        k this$02 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        C4350b c4350b2 = H5Activity.f19297h;
                        Context context2 = this$02.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String strA2 = com.example.shortsky.common.language.e.a("set_service");
                        c4350b2.getClass();
                        C4350b.w(context2, Config.POLICY_URL, strA2);
                        break;
                    case 2:
                        View it3 = (View) obj;
                        k this$03 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it3, "it");
                        this$03.c();
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        k this$04 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$04, "this$0");
                        if (zBooleanValue) {
                            this$04.c();
                        }
                        break;
                }
                return A.f4453a;
            }
        });
        RecyclerView rv = ((AbstractC0964y) getBinding()).f11690v;
        Intrinsics.checkNotNullExpressionValue(rv, "rv");
        fc.a.v(rv, 15);
        final int i11 = 0;
        fc.a.C(rv, new W9.p(this) { // from class: C4.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f882b;

            {
                this.f882b = this;
            }

            @Override // W9.p
            public final Object invoke(Object obj, Object obj2) {
                switch (i11) {
                    case 0:
                        r3.d setup = (r3.d) obj;
                        RecyclerView it = (RecyclerView) obj2;
                        k this$0 = this.f882b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(setup, "$this$setup");
                        Intrinsics.checkNotNullParameter(it, "it");
                        setup.r(true);
                        if (Modifier.isInterface(VipItemModel.class.getModifiers())) {
                            setup.f36898s.put(Reflection.typeOf(VipItemModel.class), new A4.k(2, 6));
                        } else {
                            setup.f36897r.put(Reflection.typeOf(VipItemModel.class), new A4.k(2, 7));
                        }
                        A4.g block = new A4.g(setup, 2);
                        Intrinsics.checkNotNullParameter(block, "block");
                        setup.f36894o = block;
                        setup.o(new int[]{R.id.item}, new A4.h(setup, this$0, 1));
                        break;
                    default:
                        StateLayout onRefresh = (StateLayout) obj;
                        k this$02 = this.f882b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$02), null, null, new j(onRefresh, this$02, null), 3);
                        break;
                }
                return A.f4453a;
            }
        });
        final int i12 = 3;
        T3.f fVar = new T3.f(2, new W9.l(this) { // from class: C4.f

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f880b;

            {
                this.f880b = this;
            }

            @Override // W9.l
            public final Object invoke(Object obj) {
                switch (i12) {
                    case 0:
                        View it = (View) obj;
                        k this$0 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(it, "it");
                        C4350b c4350b = H5Activity.f19297h;
                        Context context = this$0.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        String strA = com.example.shortsky.common.language.e.a("set_service");
                        c4350b.getClass();
                        C4350b.w(context, Config.SERVICE_URL, strA);
                        break;
                    case 1:
                        View it2 = (View) obj;
                        k this$02 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(it2, "it");
                        C4350b c4350b2 = H5Activity.f19297h;
                        Context context2 = this$02.getContext();
                        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                        String strA2 = com.example.shortsky.common.language.e.a("set_service");
                        c4350b2.getClass();
                        C4350b.w(context2, Config.POLICY_URL, strA2);
                        break;
                    case 2:
                        View it3 = (View) obj;
                        k this$03 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$03, "this$0");
                        Intrinsics.checkNotNullParameter(it3, "it");
                        this$03.c();
                        break;
                    default:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        k this$04 = this.f880b;
                        Intrinsics.checkNotNullParameter(this$04, "this$0");
                        if (zBooleanValue) {
                            this$04.c();
                        }
                        break;
                }
                return A.f4453a;
            }
        });
        Observable observable = LiveEventBus.get(new String[]{"vip_state_refresh"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(this, fVar);
        StateLayout stateLayout = ((AbstractC0964y) getBinding()).f11693y;
        final int i13 = 1;
        W9.p block = new W9.p(this) { // from class: C4.g

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ k f882b;

            {
                this.f882b = this;
            }

            @Override // W9.p
            public final Object invoke(Object obj, Object obj2) {
                switch (i13) {
                    case 0:
                        r3.d setup = (r3.d) obj;
                        RecyclerView it = (RecyclerView) obj2;
                        k this$0 = this.f882b;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(setup, "$this$setup");
                        Intrinsics.checkNotNullParameter(it, "it");
                        setup.r(true);
                        if (Modifier.isInterface(VipItemModel.class.getModifiers())) {
                            setup.f36898s.put(Reflection.typeOf(VipItemModel.class), new A4.k(2, 6));
                        } else {
                            setup.f36897r.put(Reflection.typeOf(VipItemModel.class), new A4.k(2, 7));
                        }
                        A4.g block2 = new A4.g(setup, 2);
                        Intrinsics.checkNotNullParameter(block2, "block");
                        setup.f36894o = block2;
                        setup.o(new int[]{R.id.item}, new A4.h(setup, this$0, 1));
                        break;
                    default:
                        StateLayout onRefresh = (StateLayout) obj;
                        k this$02 = this.f882b;
                        Intrinsics.checkNotNullParameter(this$02, "this$0");
                        Intrinsics.checkNotNullParameter(onRefresh, "$this$onRefresh");
                        AbstractC4133C.w(LifecycleOwnerKt.getLifecycleScope(this$02), null, null, new j(onRefresh, this$02, null), 3);
                        break;
                }
                return A.f4453a;
            }
        };
        stateLayout.getClass();
        Intrinsics.checkNotNullParameter(block, "block");
        stateLayout.f19196e = block;
        StateLayout.j(stateLayout, null, false, false, 7);
    }
}
