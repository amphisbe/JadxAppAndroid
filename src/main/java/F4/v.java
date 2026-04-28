package f4;

import android.view.View;
import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import com.bytedance.sdk.shortplay.api.ShortPlayFragment;
import kotlin.jvm.internal.Intrinsics;
import y2.AbstractC4667b;

/* JADX INFO: loaded from: classes2.dex */
public final class v implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f31901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ShortPlayFragment f31902b;

    public v(Lifecycle lifecycle, ShortPlayFragment shortPlayFragment) {
        this.f31901a = lifecycle;
        this.f31902b = shortPlayFragment;
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (T3.e.f7517a[event.ordinal()]) {
            case 1:
            case 3:
            case 4:
            case 5:
            case 7:
                return;
            case 2:
                View view = this.f31902b.getView();
                if (view != null) {
                    float f5 = 10;
                    float fP = AbstractC4667b.p(f5);
                    float fP2 = AbstractC4667b.p(f5);
                    Intrinsics.checkNotNullParameter(view, "<this>");
                    view.setClipToOutline(true);
                    view.setOutlineProvider(new T3.B(0.0f, 0.0f, fP2, fP, 1));
                    return;
                }
                return;
            case 6:
                this.f31901a.removeObserver(this);
                return;
            default:
                throw new A0.f();
        }
    }
}
