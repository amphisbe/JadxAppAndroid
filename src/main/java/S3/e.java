package S3;

import androidx.view.Lifecycle;
import androidx.view.LifecycleEventObserver;
import androidx.view.LifecycleOwner;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class e implements LifecycleEventObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f7275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f7276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ f f7277c;

    public e(Lifecycle lifecycle, Lifecycle lifecycle2, f fVar) {
        this.f7275a = lifecycle;
        this.f7276b = lifecycle2;
        this.f7277c = fVar;
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        switch (T3.e.f7517a[event.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
                return;
            case 6:
                this.f7275a.removeObserver(this);
                f.f7278c.remove(this.f7276b);
                ArrayList arrayList = this.f7277c.f7279a;
                if (arrayList.isEmpty()) {
                    return;
                }
                arrayList.clear();
                return;
            default:
                throw new A0.f();
        }
    }
}
