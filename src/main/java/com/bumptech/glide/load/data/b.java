package com.bumptech.glide.load.data;

import android.content.ContentResolver;
import android.content.res.AssetManager;
import android.net.Uri;
import android.util.Log;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f16614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f16615b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Comparable f16616c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f16617d;

    public /* synthetic */ b(int i7, Comparable comparable, Object obj) {
        this.f16614a = i7;
        this.f16617d = obj;
        this.f16616c = comparable;
    }

    private final void d() {
    }

    private final void e() {
    }

    @Override // com.bumptech.glide.load.data.e
    public final void a() {
        switch (this.f16614a) {
            case 0:
                Object obj = this.f16615b;
                if (obj != null) {
                    try {
                        f(obj);
                    } catch (IOException unused) {
                        return;
                    }
                    break;
                }
                break;
            default:
                Object obj2 = this.f16615b;
                if (obj2 != null) {
                    try {
                        f(obj2);
                    } catch (IOException unused2) {
                        return;
                    }
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void c(com.bumptech.glide.g gVar, d dVar) {
        switch (this.f16614a) {
            case 0:
                try {
                    Object objH = h((AssetManager) this.f16617d, (String) this.f16616c);
                    this.f16615b = objH;
                    dVar.w0(objH);
                } catch (IOException e2) {
                    if (Log.isLoggable("AssetPathFetcher", 3)) {
                        Log.d("AssetPathFetcher", "Failed to load data from asset manager", e2);
                    }
                    dVar.l(e2);
                    return;
                }
                break;
            default:
                try {
                    Object objG = g((ContentResolver) this.f16617d, (Uri) this.f16616c);
                    this.f16615b = objG;
                    dVar.w0(objG);
                } catch (FileNotFoundException e10) {
                    if (Log.isLoggable("LocalUriFetcher", 3)) {
                        Log.d("LocalUriFetcher", "Failed to open Uri", e10);
                    }
                    dVar.l(e10);
                }
                break;
        }
    }

    @Override // com.bumptech.glide.load.data.e
    public final void cancel() {
        int i7 = this.f16614a;
    }

    public abstract void f(Object obj);

    public abstract Object g(ContentResolver contentResolver, Uri uri);

    @Override // com.bumptech.glide.load.data.e
    public final int getDataSource() {
        switch (this.f16614a) {
        }
        return 1;
    }

    public abstract Object h(AssetManager assetManager, String str);
}
