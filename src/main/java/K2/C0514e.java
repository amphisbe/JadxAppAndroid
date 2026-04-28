package K2;

import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: K2.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0514e implements B2.j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f4636b;

    public /* synthetic */ C0514e(p pVar, int i7) {
        this.f4635a = i7;
        this.f4636b = pVar;
    }

    @Override // B2.j
    public final boolean a(Object obj, B2.h hVar) {
        switch (this.f4635a) {
            case 0:
                break;
            default:
                break;
        }
        return true;
    }

    @Override // B2.j
    public final D2.B b(Object obj, int i7, int i9, B2.h hVar) {
        switch (this.f4635a) {
            case 0:
                AtomicReference atomicReference = X2.b.f8288a;
                X2.a aVar = new X2.a((ByteBuffer) obj);
                Z5.e eVar = p.j;
                p pVar = this.f4636b;
                return pVar.a(new com.facebook.applinks.a(pVar.f4659c, aVar, pVar.f4660d), i7, i9, hVar, eVar);
            default:
                p pVar2 = this.f4636b;
                return pVar2.a(new com.facebook.applinks.a((ParcelFileDescriptor) obj, pVar2.f4660d, pVar2.f4659c), i7, i9, hVar, p.j);
        }
    }
}
