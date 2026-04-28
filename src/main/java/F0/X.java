package F0;

import android.content.Context;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Handler;
import androidx.media3.common.Player$Listener;
import com.facebook.internal.C2997d;
import java.util.Iterator;
import y0.C4648j;

/* JADX INFO: loaded from: classes.dex */
public final class X {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Handler f2738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final T f2739c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AudioManager f2740d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C2997d f2741e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f2742f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2744h;

    public X(Context context, Handler handler, T t10) {
        Context applicationContext = context.getApplicationContext();
        this.f2737a = applicationContext;
        this.f2738b = handler;
        this.f2739c = t10;
        AudioManager audioManager = (AudioManager) applicationContext.getSystemService("audio");
        A0.b.h(audioManager);
        this.f2740d = audioManager;
        this.f2742f = 3;
        this.f2743g = a(audioManager, 3);
        int i7 = this.f2742f;
        this.f2744h = A0.A.f7a >= 23 ? audioManager.isStreamMute(i7) : a(audioManager, i7) == 0;
        C2997d c2997d = new C2997d(this, 2);
        try {
            applicationContext.registerReceiver(c2997d, new IntentFilter("android.media.VOLUME_CHANGED_ACTION"));
            this.f2741e = c2997d;
        } catch (RuntimeException e2) {
            A0.b.s("StreamVolumeManager", "Error registering stream volume receiver", e2);
        }
    }

    public static int a(AudioManager audioManager, int i7) {
        try {
            return audioManager.getStreamVolume(i7);
        } catch (RuntimeException e2) {
            StringBuilder sb2 = new StringBuilder(60);
            sb2.append("Could not retrieve stream volume for stream type ");
            sb2.append(i7);
            A0.b.s("StreamVolumeManager", sb2.toString(), e2);
            return audioManager.getStreamMaxVolume(i7);
        }
    }

    public final void b(int i7) {
        if (this.f2742f == i7) {
            return;
        }
        this.f2742f = i7;
        c();
        V v10 = this.f2739c.f2706a;
        C4648j c4648jE0 = V.E0(v10.j);
        if (c4648jE0.equals(v10.f2730y)) {
            return;
        }
        v10.f2730y = c4648jE0;
        Iterator it = v10.f2713f.iterator();
        while (it.hasNext()) {
            ((Player$Listener) it.next()).onDeviceInfoChanged(c4648jE0);
        }
    }

    public final void c() {
        int i7 = this.f2742f;
        AudioManager audioManager = this.f2740d;
        int iA = a(audioManager, i7);
        int i9 = this.f2742f;
        boolean zIsStreamMute = A0.A.f7a >= 23 ? audioManager.isStreamMute(i9) : a(audioManager, i9) == 0;
        if (this.f2743g == iA && this.f2744h == zIsStreamMute) {
            return;
        }
        this.f2743g = iA;
        this.f2744h = zIsStreamMute;
        Iterator it = this.f2739c.f2706a.f2713f.iterator();
        while (it.hasNext()) {
            ((Player$Listener) it.next()).onDeviceVolumeChanged(iA, zIsStreamMute);
        }
    }
}
