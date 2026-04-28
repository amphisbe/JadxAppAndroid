package w0;

import androidx.view.Observer;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.loader.content.g f38441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC4548a f38442b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f38443c = false;

    public d(androidx.loader.content.g gVar, InterfaceC4548a interfaceC4548a) {
        this.f38441a = gVar;
        this.f38442b = interfaceC4548a;
    }

    @Override // androidx.view.Observer
    public final void onChanged(Object obj) {
        this.f38442b.onLoadFinished(this.f38441a, obj);
        this.f38443c = true;
    }

    public final String toString() {
        return this.f38442b.toString();
    }
}
