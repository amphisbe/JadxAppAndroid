package t0;

import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ViewGroup f37413b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Fragment fragment, ViewGroup container, int i7) {
        super(fragment, "Attempting to use <fragment> tag to add fragment " + fragment + " to container " + container);
        switch (i7) {
            case 1:
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Intrinsics.checkNotNullParameter(container, "container");
                super(fragment, "Attempting to add fragment " + fragment + " to container " + container + " which is not a FragmentContainerView");
                this.f37413b = container;
                break;
            default:
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                this.f37413b = container;
                break;
        }
    }
}
