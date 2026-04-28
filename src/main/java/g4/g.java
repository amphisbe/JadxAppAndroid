package g4;

import J9.A;
import android.view.View;
import android.widget.FrameLayout;
import b4.AbstractC0897h;
import com.applovin.impl.Q0;
import com.bytedance.sdk.shortplay.api.EpisodeData;
import com.bytedance.sdk.shortplay.api.PSSDK;
import com.bytedance.sdk.shortplay.api.ShortPlay;
import com.drake.statelayout.StateLayout;
import com.example.shortsky.modules.drama.custom.CustomOverlayView;
import com.example.shortsky.modules.drama.custom.CustomOverlayView2;
import com.ss.ttvideoengine.Resolution;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f32266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ l f32267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ StateLayout f32268c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(l lVar, StateLayout stateLayout, N9.d dVar) {
        super(2, dVar);
        this.f32267b = lVar;
        this.f32268c = stateLayout;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        return new g(this.f32267b, this.f32268c, dVar);
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f32266a;
        l lVar = this.f32267b;
        if (i7 == 0) {
            I4.d.u(obj);
            r rVarO = lVar.o();
            this.f32266a = 1;
            obj = rVarO.d(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        StateLayout stateLayout = this.f32268c;
        if (zBooleanValue) {
            c cVar = l.f32274T;
            lVar.getClass();
            ShortPlay shortPlayR = l.r();
            List<View> list = lVar.f32281M;
            if (list != null) {
                for (View view : list) {
                    if (view instanceof PSSDK.IControlStatusView) {
                        ((PSSDK.IControlStatusView) view).setCurrentStatus(shortPlayR, lVar.s(), PSSDK.ControlStatus.Normal, new PSSDK.StatusExtraInfo(shortPlayR, new EpisodeData(0)));
                        view.setOnClickListener(new Q0(1, view, shortPlayR, lVar));
                    } else if (view instanceof CustomOverlayView) {
                        ((CustomOverlayView) view).bindItemData(lVar, shortPlayR, lVar.s());
                    } else if (view instanceof CustomOverlayView2) {
                        ((CustomOverlayView2) view).bindItemData(lVar, shortPlayR, lVar.s());
                    }
                }
            }
            lVar.w(Resolution.SuperHigh);
            lVar.u(lVar.o().f32310f);
            StateLayout.g(stateLayout);
            FrameLayout overlays = ((AbstractC0897h) lVar.m()).f11261t;
            Intrinsics.checkNotNullExpressionValue(overlays, "overlays");
            overlays.setVisibility(0);
        } else {
            StateLayout.i(stateLayout);
            FrameLayout overlays2 = ((AbstractC0897h) lVar.m()).f11261t;
            Intrinsics.checkNotNullExpressionValue(overlays2, "overlays");
            overlays2.setVisibility(8);
        }
        return A.f4453a;
    }
}
