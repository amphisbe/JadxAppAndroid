package F0;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;

/* JADX INFO: renamed from: F0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0457d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AudioManager f2754a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0456c f2755b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public T f2756c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2757d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2758e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f2759f = 1.0f;

    public C0457d(Context context, Handler handler, T t10) {
        AudioManager audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
        audioManager.getClass();
        this.f2754a = audioManager;
        this.f2756c = t10;
        this.f2755b = new C0456c(this, handler);
        this.f2757d = 0;
    }

    public final void a() {
        if (this.f2757d == 0) {
            return;
        }
        int i7 = A0.A.f7a;
        AudioManager audioManager = this.f2754a;
        if (i7 < 26) {
            audioManager.abandonAudioFocus(this.f2755b);
        }
        b(0);
    }

    public final void b(int i7) {
        if (this.f2757d == i7) {
            return;
        }
        this.f2757d = i7;
        float f5 = i7 == 3 ? 0.2f : 1.0f;
        if (this.f2759f == f5) {
            return;
        }
        this.f2759f = f5;
        T t10 = this.f2756c;
        if (t10 != null) {
            V v10 = t10.f2706a;
            v10.I0(1, 2, Float.valueOf(v10.f2725t * v10.f2716i.f2759f));
        }
    }

    public final int c(int i7, boolean z3) {
        if (i7 == 1 || this.f2758e != 1) {
            a();
            return z3 ? 1 : -1;
        }
        if (!z3) {
            return -1;
        }
        if (this.f2757d == 1) {
            return 1;
        }
        if (A0.A.f7a < 26) {
            throw null;
        }
        new AudioFocusRequest.Builder(this.f2758e);
        throw null;
    }
}
