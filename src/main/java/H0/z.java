package H0;

import F0.C0475w;
import android.media.AudioTrack;
import android.media.AudioTrack$StreamEventCallback;

/* JADX INFO: loaded from: classes.dex */
public final class z extends AudioTrack$StreamEventCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.facebook.applinks.a f3699a;

    public z(com.facebook.applinks.a aVar) {
        this.f3699a = aVar;
    }

    public final void onDataRequest(AudioTrack audioTrack, int i7) {
        C0475w c0475w;
        A0.b.g(audioTrack == ((A) this.f3699a.f19559d).f3526s);
        A a3 = (A) this.f3699a.f19559d;
        R1.q qVar = a3.f3523p;
        if (qVar == null || !a3.f3502S || (c0475w = ((C) qVar.f6940b).f3545N0) == null) {
            return;
        }
        c0475w.f2872a.f2594h.c(2);
    }

    public final void onTearDown(AudioTrack audioTrack) {
        C0475w c0475w;
        A0.b.g(audioTrack == ((A) this.f3699a.f19559d).f3526s);
        A a3 = (A) this.f3699a.f19559d;
        R1.q qVar = a3.f3523p;
        if (qVar == null || !a3.f3502S || (c0475w = ((C) qVar.f6940b).f3545N0) == null) {
            return;
        }
        c0475w.f2872a.f2594h.c(2);
    }
}
