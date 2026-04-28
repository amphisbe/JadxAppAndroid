package F1;

import android.os.Bundle;
import androidx.arch.core.internal.SafeIterableMap;
import androidx.view.LegacySavedStateHandleController;
import java.util.LinkedHashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f2894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f2895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f2897e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SafeIterableMap f2893a = new SafeIterableMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f2898f = true;

    public final Bundle a(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!this.f2896d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f2895c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(key);
        Bundle bundle3 = this.f2895c;
        if (bundle3 != null) {
            bundle3.remove(key);
        }
        Bundle bundle4 = this.f2895c;
        if (bundle4 == null || bundle4.isEmpty()) {
            this.f2895c = null;
        }
        return bundle2;
    }

    public final d b() {
        Intrinsics.checkNotNullParameter("androidx.lifecycle.internal.SavedStateHandlesProvider", "key");
        for (Map.Entry components : this.f2893a) {
            Intrinsics.checkNotNullExpressionValue(components, "components");
            String str = (String) components.getKey();
            d dVar = (d) components.getValue();
            if (Intrinsics.areEqual(str, "androidx.lifecycle.internal.SavedStateHandlesProvider")) {
                return dVar;
            }
        }
        return null;
    }

    public final void c(String key, d provider) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (((d) this.f2893a.putIfAbsent(key, provider)) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void d() {
        Intrinsics.checkNotNullParameter(LegacySavedStateHandleController.OnRecreation.class, "clazz");
        if (!this.f2898f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        a aVar = this.f2897e;
        if (aVar == null) {
            aVar = new a(this);
        }
        this.f2897e = aVar;
        try {
            LegacySavedStateHandleController.OnRecreation.class.getDeclaredConstructor(null);
            a aVar2 = this.f2897e;
            if (aVar2 != null) {
                String className = LegacySavedStateHandleController.OnRecreation.class.getName();
                Intrinsics.checkNotNullExpressionValue(className, "clazz.name");
                Intrinsics.checkNotNullParameter(className, "className");
                ((LinkedHashSet) aVar2.f2891b).add(className);
            }
        } catch (NoSuchMethodException e2) {
            throw new IllegalArgumentException("Class " + LegacySavedStateHandleController.OnRecreation.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e2);
        }
    }
}
