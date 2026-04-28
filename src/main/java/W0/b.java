package w0;

import androidx.view.LifecycleOwner;
import androidx.view.ViewModelStoreOwner;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static g a(LifecycleOwner lifecycleOwner) {
        return new g(lifecycleOwner, ((ViewModelStoreOwner) lifecycleOwner).getViewModelStore());
    }
}
