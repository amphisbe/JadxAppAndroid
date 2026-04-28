package C2;

import H2.z;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.bumptech.glide.g;
import com.bumptech.glide.load.data.e;
import com.ss.ttm.player.C;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f848a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Comparable f849b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f850c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f851d;

    public /* synthetic */ b(int i7, Comparable comparable, Object obj) {
        this.f848a = i7;
        this.f849b = comparable;
        this.f850c = obj;
    }

    private final void d() {
    }

    private final void e() {
    }

    private final void f() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        switch (this.f848a) {
            case 0:
                InputStream inputStream = (InputStream) this.f851d;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                        return;
                    }
                }
                break;
            case 1:
                try {
                    ((ByteArrayInputStream) this.f851d).close();
                } catch (IOException unused2) {
                    return;
                }
                break;
            default:
                Object obj = this.f851d;
                if (obj != null) {
                    try {
                        switch (((z) this.f850c).f3793a) {
                            case 8:
                                ((ParcelFileDescriptor) obj).close();
                                break;
                            default:
                                ((InputStream) obj).close();
                                break;
                        }
                    } catch (IOException unused3) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        switch (this.f848a) {
            case 0:
                return InputStream.class;
            case 1:
                ((z) this.f850c).getClass();
                return InputStream.class;
            default:
                return ((z) this.f850c).b();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void c(g gVar, com.bumptech.glide.load.data.d dVar) throws Throwable {
        Object objOpen;
        switch (this.f848a) {
            case 0:
                try {
                    InputStream inputStreamG = g();
                    this.f851d = inputStreamG;
                    dVar.w0(inputStreamG);
                } catch (FileNotFoundException e2) {
                    if (Log.isLoggable("MediaStoreThumbFetcher", 3)) {
                        Log.d("MediaStoreThumbFetcher", "Failed to find thumbnail file", e2);
                    }
                    dVar.l(e2);
                    return;
                }
                break;
            case 1:
                try {
                    ByteArrayInputStream byteArrayInputStreamA = z.a((String) this.f849b);
                    this.f851d = byteArrayInputStreamA;
                    dVar.w0(byteArrayInputStreamA);
                } catch (IllegalArgumentException e10) {
                    dVar.l(e10);
                }
                break;
            default:
                try {
                    z zVar = (z) this.f850c;
                    File file = (File) this.f849b;
                    switch (zVar.f3793a) {
                        case 8:
                            objOpen = ParcelFileDescriptor.open(file, C.ENCODING_PCM_MU_LAW);
                            break;
                        default:
                            objOpen = new FileInputStream(file);
                            break;
                    }
                    this.f851d = objOpen;
                    dVar.w0(objOpen);
                } catch (FileNotFoundException e11) {
                    if (Log.isLoggable("FileLoader", 3)) {
                        Log.d("FileLoader", "Failed to open file", e11);
                    }
                    dVar.l(e11);
                    return;
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i7 = this.f848a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0026: MOVE (r5 I:??[OBJECT, ARRAY]) = (r6 I:??[OBJECT, ARRAY]), block:B:10:0x0026 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.io.InputStream g() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: C2.b.g():java.io.InputStream");
    }

    @Override // com.bumptech.glide.load.data.e
    public final int getDataSource() {
        switch (this.f848a) {
        }
        return 1;
    }
}
