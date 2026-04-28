package F1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2890a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f2891b;

    public a(e registry) {
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.f2891b = new LinkedHashSet();
        registry.c("androidx.savedstate.Restarter", this);
    }

    @Override // F1.d
    public final Bundle saveState() {
        switch (this.f2890a) {
            case 0:
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("classes_to_restore", new ArrayList<>((LinkedHashSet) this.f2891b));
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                ((AppCompatActivity) this.f2891b).getDelegate().getClass();
                return bundle2;
        }
    }

    public a(AppCompatActivity appCompatActivity) {
        this.f2891b = appCompatActivity;
    }
}
