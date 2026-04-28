package H2;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public final class l implements com.bumptech.glide.load.data.e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f3758d = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3761c;

    public /* synthetic */ l(int i7, Object obj, Object obj2) {
        this.f3759a = i7;
        this.f3760b = obj;
        this.f3761c = obj2;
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
        int i7 = this.f3759a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        switch (this.f3759a) {
            case 0:
                return File.class;
            default:
                return ((z) this.f3761c).b();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void c(com.bumptech.glide.g gVar, com.bumptech.glide.load.data.d dVar) {
        Object objWrap;
        switch (this.f3759a) {
            case 0:
                Cursor cursorQuery = ((Context) this.f3760b).getContentResolver().query((Uri) this.f3761c, f3758d, null, null, null);
                if (cursorQuery != null) {
                    try {
                        string = cursorQuery.moveToFirst() ? cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")) : null;
                    } finally {
                        cursorQuery.close();
                    }
                    break;
                }
                if (!TextUtils.isEmpty(string)) {
                    dVar.w0(new File(string));
                    return;
                }
                dVar.l(new FileNotFoundException("Failed to find file path for: " + ((Uri) this.f3761c)));
                return;
            default:
                z zVar = (z) this.f3761c;
                byte[] bArr = (byte[]) this.f3760b;
                switch (zVar.f3793a) {
                    case 1:
                        objWrap = ByteBuffer.wrap(bArr);
                        break;
                    default:
                        objWrap = new ByteArrayInputStream(bArr);
                        break;
                }
                dVar.w0(objWrap);
                return;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i7 = this.f3759a;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int getDataSource() {
        switch (this.f3759a) {
        }
        return 1;
    }
}
