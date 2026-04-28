package i4;

import E4.b0;
import W9.l;
import android.widget.ImageView;
import b4.AbstractC0860L;
import com.formal.shortsky.R;
import com.hjq.shape.view.ShapeTextView;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.jeremyliao.liveeventbus.core.Observable;
import f4.C3451b;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i4.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3678i extends S3.d {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f33225y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C3451b f33226z;

    public C3678i(int i7, C3451b onCoinsUnlock) {
        Intrinsics.checkNotNullParameter(onCoinsUnlock, "onCoinsUnlock");
        this.f33225y = i7;
        this.f33226z = onCoinsUnlock;
    }

    @Override // S3.d
    public int getLayoutId() {
        return R.layout.coins_unlock_dialog;
    }

    public final l getOnCoinsUnlock() {
        return this.f33226z;
    }

    @Override // S3.d
    public final void t() {
        ImageView close = ((AbstractC0860L) getBinding()).f10844r;
        Intrinsics.checkNotNullExpressionValue(close, "close");
        fc.a.A(close, new C3676g(this, 0));
        ShapeTextView openVip = ((AbstractC0860L) getBinding()).f10846t;
        Intrinsics.checkNotNullExpressionValue(openVip, "openVip");
        openVip.setVisibility(!Intrinsics.areEqual(b0.f2233b.getCountry(), "uk") ? 0 : 8);
        ((AbstractC0860L) getBinding()).f10846t.setText(com.example.shortsky.common.language.e.a("drama_vip_button"));
        ((AbstractC0860L) getBinding()).f10845s.setText(String.valueOf(this.f33225y));
        ShapeTextView openVip2 = ((AbstractC0860L) getBinding()).f10846t;
        Intrinsics.checkNotNullExpressionValue(openVip2, "openVip");
        fc.a.A(openVip2, new C3670a(3));
        b0.f2235d.observe(this, new A4.d(new C3676g(this, 1)));
        T3.f fVar = new T3.f(2, new C3676g(this, 2));
        Observable observable = LiveEventBus.get(new String[]{"vip_state_refresh"}[0], Boolean.class);
        Intrinsics.checkNotNullExpressionValue(observable, "get(...)");
        observable.observe(this, fVar);
    }
}
