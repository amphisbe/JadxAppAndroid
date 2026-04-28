package p0;

import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.emoji2.text.EmojiCompatInitializer;
import androidx.view.DefaultLifecycleObserver;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;

/* JADX INFO: renamed from: p0.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4180i implements DefaultLifecycleObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Lifecycle f35779a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ EmojiCompatInitializer f35780b;

    public C4180i(EmojiCompatInitializer emojiCompatInitializer, Lifecycle lifecycle) {
        this.f35780b = emojiCompatInitializer;
        this.f35779a = lifecycle;
    }

    @Override // androidx.view.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        this.f35780b.getClass();
        (Build.VERSION.SDK_INT >= 28 ? AbstractC4172a.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new C7.a(7), 500L);
        this.f35779a.removeObserver(this);
    }
}
