package C0;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class C implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f645b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Uri f646c;

    public C(j jVar) {
        jVar.getClass();
        this.f644a = jVar;
        this.f646c = Uri.EMPTY;
        Collections.emptyMap();
    }

    @Override // C0.j
    public final long a(m mVar) {
        this.f646c = mVar.f687a;
        Collections.emptyMap();
        j jVar = this.f644a;
        long jA = jVar.a(mVar);
        Uri uri = jVar.getUri();
        uri.getClass();
        this.f646c = uri;
        jVar.getResponseHeaders();
        return jA;
    }

    @Override // C0.j
    public final void b(E e2) {
        e2.getClass();
        this.f644a.b(e2);
    }

    @Override // C0.j
    public final void close() {
        this.f644a.close();
    }

    @Override // C0.j
    public final Map getResponseHeaders() {
        return this.f644a.getResponseHeaders();
    }

    @Override // C0.j
    public final Uri getUri() {
        return this.f644a.getUri();
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) {
        int i10 = this.f644a.read(bArr, i7, i9);
        if (i10 != -1) {
            this.f645b += (long) i10;
        }
        return i10;
    }
}
