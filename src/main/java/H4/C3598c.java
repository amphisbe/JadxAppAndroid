package h4;

import E4.r;
import J9.A;
import W9.q;
import com.example.shortsky.modules.drama.custom.CustomOverlayView;
import com.example.shortsky.modules.drama.custom.CustomOverlayView2;
import com.litao.slider.NiftySlider;
import i4.C3679j;
import kotlin.jvm.internal.Intrinsics;
import qb.j;
import tb.AbstractC4469g;
import wb.C4577e;
import wb.InterfaceC4578f;
import xb.h;

/* JADX INFO: renamed from: h4.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C3598c implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32630b;

    public /* synthetic */ C3598c(Object obj, int i7) {
        this.f32629a = i7;
        this.f32630b = obj;
    }

    @Override // W9.q
    public final Object invoke(Object obj, Object obj2, final Object obj3) {
        switch (this.f32629a) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                return CustomOverlayView._init_$lambda$7((CustomOverlayView) this.f32630b, (NiftySlider) obj, iIntValue, zBooleanValue);
            case 1:
                int iIntValue2 = ((Integer) obj2).intValue();
                boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
                return CustomOverlayView2._init_$lambda$4((CustomOverlayView2) this.f32630b, (NiftySlider) obj, iIntValue2, zBooleanValue2);
            case 2:
                Integer num = (Integer) obj;
                num.intValue();
                ((Boolean) obj2).booleanValue();
                ((Boolean) obj3).booleanValue();
                C3679j this$0 = (C3679j) this.f32630b;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.f33229B.invoke(num);
                this$0.c();
                return A.f4453a;
            case 3:
                ((r) this.f32630b).invoke((Throwable) obj);
                return A.f4453a;
            case 4:
                final InterfaceC4578f interfaceC4578f = (InterfaceC4578f) obj;
                final j jVar = (j) this.f32630b;
                return new q() { // from class: qb.c
                    @Override // W9.q
                    public final Object invoke(Object obj4, Object obj5, Object obj6) {
                        G1.a aVar = l.f36498l;
                        Object obj7 = obj3;
                        if (obj7 != aVar) {
                            AbstractC4469g.a(jVar.f36486b, obj7, ((C4577e) interfaceC4578f).f38646a);
                        }
                        return J9.A.f4453a;
                    }
                };
            default:
                ((h) this.f32630b).b();
                return A.f4453a;
        }
    }
}
