package C0;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.playercommon.exoplayer2.upstream.RawResourceDataSource;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class o implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f698a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f699b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f700c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v f701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0350b f702e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public g f703f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public j f704g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public F f705h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public h f706i;
    public B j;
    public j k;

    public o(Context context, j jVar) {
        this.f698a = context.getApplicationContext();
        jVar.getClass();
        this.f700c = jVar;
        this.f699b = new ArrayList();
    }

    public static void d(j jVar, E e2) {
        if (jVar != null) {
            jVar.b(e2);
        }
    }

    @Override // C0.j
    public final long a(m mVar) {
        A0.b.g(this.k == null);
        String scheme = mVar.f687a.getScheme();
        int i7 = A0.A.f7a;
        Uri uri = mVar.f687a;
        String scheme2 = uri.getScheme();
        boolean zIsEmpty = TextUtils.isEmpty(scheme2);
        Context context = this.f698a;
        if (zIsEmpty || "file".equals(scheme2)) {
            String path = uri.getPath();
            if (path == null || !path.startsWith("/android_asset/")) {
                if (this.f701d == null) {
                    v vVar = new v(false);
                    this.f701d = vVar;
                    c(vVar);
                }
                this.k = this.f701d;
            } else {
                if (this.f702e == null) {
                    C0350b c0350b = new C0350b(context);
                    this.f702e = c0350b;
                    c(c0350b);
                }
                this.k = this.f702e;
            }
        } else if ("asset".equals(scheme)) {
            if (this.f702e == null) {
                C0350b c0350b2 = new C0350b(context);
                this.f702e = c0350b2;
                c(c0350b2);
            }
            this.k = this.f702e;
        } else if ("content".equals(scheme)) {
            if (this.f703f == null) {
                g gVar = new g(context);
                this.f703f = gVar;
                c(gVar);
            }
            this.k = this.f703f;
        } else {
            boolean zEquals = "rtmp".equals(scheme);
            j jVar = this.f700c;
            if (zEquals) {
                if (this.f704g == null) {
                    try {
                        j jVar2 = (j) Class.forName("androidx.media3.datasource.rtmp.RtmpDataSource").getConstructor(null).newInstance(null);
                        this.f704g = jVar2;
                        c(jVar2);
                    } catch (ClassNotFoundException unused) {
                        Log.w("DefaultDataSource", "Attempting to play RTMP stream without depending on the RTMP extension");
                    } catch (Exception e2) {
                        throw new RuntimeException("Error instantiating RTMP extension", e2);
                    }
                    if (this.f704g == null) {
                        this.f704g = jVar;
                    }
                }
                this.k = this.f704g;
            } else if ("udp".equals(scheme)) {
                if (this.f705h == null) {
                    F f5 = new F();
                    this.f705h = f5;
                    c(f5);
                }
                this.k = this.f705h;
            } else if ("data".equals(scheme)) {
                if (this.f706i == null) {
                    h hVar = new h(false);
                    this.f706i = hVar;
                    c(hVar);
                }
                this.k = this.f706i;
            } else if (RawResourceDataSource.RAW_RESOURCE_SCHEME.equals(scheme) || "android.resource".equals(scheme)) {
                if (this.j == null) {
                    B b8 = new B(context);
                    this.j = b8;
                    c(b8);
                }
                this.k = this.j;
            } else {
                this.k = jVar;
            }
        }
        return this.k.a(mVar);
    }

    @Override // C0.j
    public final void b(E e2) {
        e2.getClass();
        this.f700c.b(e2);
        this.f699b.add(e2);
        d(this.f701d, e2);
        d(this.f702e, e2);
        d(this.f703f, e2);
        d(this.f704g, e2);
        d(this.f705h, e2);
        d(this.f706i, e2);
        d(this.j, e2);
    }

    public final void c(j jVar) {
        int i7 = 0;
        while (true) {
            ArrayList arrayList = this.f699b;
            if (i7 >= arrayList.size()) {
                return;
            }
            jVar.b((E) arrayList.get(i7));
            i7++;
        }
    }

    @Override // C0.j
    public final void close() {
        j jVar = this.k;
        if (jVar != null) {
            try {
                jVar.close();
            } finally {
                this.k = null;
            }
        }
    }

    @Override // C0.j
    public final Map getResponseHeaders() {
        j jVar = this.k;
        return jVar == null ? Collections.emptyMap() : jVar.getResponseHeaders();
    }

    @Override // C0.j
    public final Uri getUri() {
        j jVar = this.k;
        if (jVar == null) {
            return null;
        }
        return jVar.getUri();
    }

    @Override // y0.InterfaceC4647i
    public final int read(byte[] bArr, int i7, int i9) {
        j jVar = this.k;
        jVar.getClass();
        return jVar.read(bArr, i7, i9);
    }
}
