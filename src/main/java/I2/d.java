package I2;

import B2.h;
import H2.p;
import H2.q;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.bumptech.glide.g;
import java.io.File;
import java.io.FileNotFoundException;

/* JADX INFO: loaded from: classes.dex */
public final class d implements com.bumptech.glide.load.data.e {
    public static final String[] k = {"_data"};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final q f3899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f3900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Uri f3901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f3904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class f3905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile boolean f3906i;
    public volatile com.bumptech.glide.load.data.e j;

    public d(Context context, q qVar, q qVar2, Uri uri, int i7, int i9, h hVar, Class cls) {
        this.f3898a = context.getApplicationContext();
        this.f3899b = qVar;
        this.f3900c = qVar2;
        this.f3901d = uri;
        this.f3902e = i7;
        this.f3903f = i9;
        this.f3904g = hVar;
        this.f3905h = cls;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        com.bumptech.glide.load.data.e eVar = this.j;
        if (eVar != null) {
            eVar.a();
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final Class b() {
        return this.f3905h;
    }

    @Override // com.bumptech.glide.load.data.e
    public final void c(g gVar, com.bumptech.glide.load.data.d dVar) throws Throwable {
        try {
            com.bumptech.glide.load.data.e eVarD = d();
            if (eVarD == null) {
                dVar.l(new IllegalArgumentException("Failed to build fetcher for: " + this.f3901d));
            } else {
                this.j = eVarD;
                if (this.f3906i) {
                    cancel();
                } else {
                    eVarD.c(gVar, dVar);
                }
            }
        } catch (FileNotFoundException e2) {
            dVar.l(e2);
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        this.f3906i = true;
        com.bumptech.glide.load.data.e eVar = this.j;
        if (eVar != null) {
            eVar.cancel();
        }
    }

    public final com.bumptech.glide.load.data.e d() throws Throwable {
        p pVarB;
        boolean zIsExternalStorageLegacy = Environment.isExternalStorageLegacy();
        Cursor cursor = null;
        h hVar = this.f3904g;
        int i7 = this.f3903f;
        int i9 = this.f3902e;
        Context context = this.f3898a;
        if (zIsExternalStorageLegacy) {
            Uri uri = this.f3901d;
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, k, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data"));
                            if (TextUtils.isEmpty(string)) {
                                throw new FileNotFoundException("File path was empty in media store for: " + uri);
                            }
                            File file = new File(string);
                            cursorQuery.close();
                            pVarB = this.f3899b.b(file, i9, i7, hVar);
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorQuery;
                        if (cursor != null) {
                            cursor.close();
                        }
                        throw th;
                    }
                }
                throw new FileNotFoundException("Failed to media store entry for: " + uri);
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            int iCheckSelfPermission = context.checkSelfPermission("android.permission.ACCESS_MEDIA_LOCATION");
            Uri requireOriginal = this.f3901d;
            if (iCheckSelfPermission == 0) {
                requireOriginal = MediaStore.setRequireOriginal(requireOriginal);
            }
            pVarB = this.f3900c.b(requireOriginal, i9, i7, hVar);
        }
        if (pVarB != null) {
            return pVarB.f3768c;
        }
        return null;
    }

    @Override // com.bumptech.glide.load.data.e
    public final int getDataSource() {
        return 1;
    }
}
