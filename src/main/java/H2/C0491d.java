package H2;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: H2.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0491d implements com.bumptech.glide.load.data.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3743b;

    public /* synthetic */ C0491d(Object obj, int i7) {
        this.f3742a = i7;
        this.f3743b = obj;
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    private final void g() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        int i7 = this.f3742a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        switch (this.f3742a) {
            case 0:
                return ByteBuffer.class;
            default:
                return this.f3743b.getClass();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void c(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d dVar) {
        switch (this.f3742a) {
            case 0:
                try {
                    dVar.w0(X2.b.a((File) this.f3743b));
                } catch (IOException e2) {
                    if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                        Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e2);
                    }
                    dVar.l(e2);
                    return;
                }
                break;
            default:
                dVar.w0(this.f3743b);
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i7 = this.f3742a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int getDataSource() {
        switch (this.f3742a) {
        }
        return 1;
    }
}
