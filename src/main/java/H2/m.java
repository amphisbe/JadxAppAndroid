package H2;

import K2.G;
import android.content.Context;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class m implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f3763b;

    public m(Context context, int i7) {
        this.f3762a = i7;
        switch (i7) {
            case 1:
                this.f3763b = context.getApplicationContext();
                break;
            case 2:
                this.f3763b = context.getApplicationContext();
                break;
            default:
                this.f3763b = context;
                break;
        }
    }

    @Override // H2.q
    public final boolean a(Object obj) {
        switch (this.f3762a) {
            case 0:
                return J4.i.q((Uri) obj);
            case 1:
                Uri uri = (Uri) obj;
                return J4.i.q(uri) && !uri.getPathSegments().contains("video");
            default:
                Uri uri2 = (Uri) obj;
                return J4.i.q(uri2) && uri2.getPathSegments().contains("video");
        }
    }

    @Override // H2.q
    public final p b(Object obj, int i7, int i9, B2.h hVar) {
        Long l9;
        switch (this.f3762a) {
            case 0:
                Uri uri = (Uri) obj;
                return new p(new W2.b(uri), new l(0, this.f3763b, uri));
            case 1:
                Uri uri2 = (Uri) obj;
                if (i7 == Integer.MIN_VALUE || i9 == Integer.MIN_VALUE || i7 > 512 || i9 > 384) {
                    return null;
                }
                W2.b bVar = new W2.b(uri2);
                Context context = this.f3763b;
                return new p(bVar, new C2.b(0, uri2, new C2.d(com.bumptech.glide.b.b(context).f16566d.g(), new C2.a(context.getContentResolver(), 0), com.bumptech.glide.b.b(context).f16567e, context.getContentResolver())));
            default:
                Uri uri3 = (Uri) obj;
                if (i7 == Integer.MIN_VALUE || i9 == Integer.MIN_VALUE || i7 > 512 || i9 > 384 || (l9 = (Long) hVar.c(G.f4620d)) == null || l9.longValue() != -1) {
                    return null;
                }
                W2.b bVar2 = new W2.b(uri3);
                Context context2 = this.f3763b;
                return new p(bVar2, new C2.b(0, uri3, new C2.d(com.bumptech.glide.b.b(context2).f16566d.g(), new C2.a(context2.getContentResolver(), 1), com.bumptech.glide.b.b(context2).f16567e, context2.getContentResolver())));
        }
    }
}
