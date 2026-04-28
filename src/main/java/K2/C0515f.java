package K2;

import android.graphics.ImageDecoder;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: K2.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0515f implements B2.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0510a f4638b;

    public C0515f(int i7) {
        this.f4637a = i7;
        switch (i7) {
            case 1:
                this.f4638b = new C0510a();
                break;
            default:
                this.f4638b = new C0510a();
                break;
        }
    }

    @Override // B2.j
    public final /* bridge */ /* synthetic */ boolean a(Object obj, B2.h hVar) {
        switch (this.f4637a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // B2.j
    public final D2.B b(Object obj, int i7, int i9, B2.h hVar) throws IOException {
        C0510a c0510a = this.f4638b;
        switch (this.f4637a) {
            case 0:
                return c0510a.c(ImageDecoder.createSource((ByteBuffer) obj), i7, i9, hVar);
            default:
                InputStream inputStream = (InputStream) obj;
                AtomicReference atomicReference = X2.b.f8288a;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
                AtomicReference atomicReference2 = X2.b.f8288a;
                byte[] bArr = (byte[]) atomicReference2.getAndSet(null);
                if (bArr == null) {
                    bArr = new byte[16384];
                }
                while (true) {
                    int i10 = inputStream.read(bArr);
                    if (i10 < 0) {
                        atomicReference2.set(bArr);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        return c0510a.c(ImageDecoder.createSource((ByteBuffer) ByteBuffer.allocateDirect(byteArray.length).put(byteArray).position(0)), i7, i9, hVar);
                    }
                    byteArrayOutputStream.write(bArr, 0, i10);
                }
                break;
        }
    }
}
