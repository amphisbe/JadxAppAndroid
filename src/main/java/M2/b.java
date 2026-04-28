package M2;

import A2.d;
import B2.h;
import B2.j;
import D.i;
import D.o;
import D2.B;
import K2.C0512c;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.List;
import w2.AbstractC4550a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5623a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5624b;

    public b(E2.a aVar) {
        this.f5624b = aVar;
    }

    @Override // B2.j
    public final boolean a(Object obj, h hVar) {
        switch (this.f5623a) {
            case 0:
                return ((Uri) obj).getScheme().equals("android.resource");
            default:
                return true;
        }
    }

    @Override // B2.j
    public final B b(Object obj, int i7, int i9, h hVar) {
        switch (this.f5623a) {
            case 0:
                return c((Uri) obj);
            default:
                return C0512c.a((E2.a) this.f5624b, ((d) obj).b());
        }
    }

    public B c(Uri uri) {
        Context contextCreatePackageContext;
        int identifier;
        Drawable drawable;
        String authority = uri.getAuthority();
        Context context = (Context) this.f5624b;
        if (authority.equals(context.getPackageName())) {
            contextCreatePackageContext = context;
        } else {
            try {
                contextCreatePackageContext = context.createPackageContext(authority, 0);
            } catch (PackageManager.NameNotFoundException e2) {
                if (!authority.contains(context.getPackageName())) {
                    throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e2);
                }
                contextCreatePackageContext = context;
            }
        }
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            List<String> pathSegments2 = uri.getPathSegments();
            String authority2 = uri.getAuthority();
            String str = pathSegments2.get(0);
            String str2 = pathSegments2.get(1);
            identifier = contextCreatePackageContext.getResources().getIdentifier(str2, str, authority2);
            if (identifier == 0) {
                identifier = Resources.getSystem().getIdentifier(str2, str, "android");
            }
            if (identifier == 0) {
                throw new IllegalArgumentException("Failed to find resource id for: " + uri);
            }
        } else {
            if (pathSegments.size() != 1) {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
            }
            try {
                identifier = Integer.parseInt(uri.getPathSegments().get(0));
            } catch (NumberFormatException e10) {
                throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e10);
            }
        }
        try {
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e11) {
            if (context.getPackageName().equals(contextCreatePackageContext.getPackageName())) {
                throw e11;
            }
            drawable = C.h.getDrawable(contextCreatePackageContext, identifier);
        } catch (NoClassDefFoundError unused2) {
            Yb.d.f8697a = false;
        }
        if (Yb.d.f8697a) {
            drawable = AbstractC4550a.o(contextCreatePackageContext, identifier);
        } else {
            Resources.Theme theme = contextCreatePackageContext.getTheme();
            Resources resources = contextCreatePackageContext.getResources();
            ThreadLocal threadLocal = o.f1132a;
            drawable = i.a(resources, identifier, theme);
        }
        if (drawable != null) {
            return new a(drawable, 0);
        }
        return null;
    }

    public b(Context context) {
        this.f5624b = context.getApplicationContext();
    }
}
