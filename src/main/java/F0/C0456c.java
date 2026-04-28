package F0;

import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: renamed from: F0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0456c implements AudioManager.OnAudioFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Handler f2752a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C0457d f2753b;

    public C0456c(C0457d c0457d, Handler handler) {
        this.f2753b = c0457d;
        this.f2752a = handler;
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i7) {
        this.f2752a.post(new D.m(i7, 1, this));
    }
}
