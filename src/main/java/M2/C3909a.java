package m2;

import K9.t;
import Pb.F;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.net.Uri;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mb.u;
import p2.l;
import u2.g;

/* JADX INFO: renamed from: m2.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3909a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34481a;

    public /* synthetic */ C3909a(int i7) {
        this.f34481a = i7;
    }

    public final Object a(Object obj, l lVar) throws PackageManager.NameNotFoundException {
        String authority;
        switch (this.f34481a) {
            case 0:
                return ByteBuffer.wrap((byte[]) obj);
            case 1:
                Uri uri = (Uri) obj;
                if (g.d(uri)) {
                    return null;
                }
                String scheme = uri.getScheme();
                if (scheme != null && !Intrinsics.areEqual(scheme, "file")) {
                    return null;
                }
                String path = uri.getPath();
                if (path == null) {
                    path = "";
                }
                if (!u.h0(path, '/') || ((String) t.E0(uri.getPathSegments())) == null) {
                    return null;
                }
                if (!Intrinsics.areEqual(uri.getScheme(), "file")) {
                    return new File(uri.toString());
                }
                String path2 = uri.getPath();
                if (path2 != null) {
                    return new File(path2);
                }
                return null;
            case 2:
                return ((F) obj).f6421i;
            case 3:
                Context context = lVar.f35894a;
                int iIntValue = ((Number) obj).intValue();
                try {
                    if (context.getResources().getResourceEntryName(iIntValue) != null) {
                        Uri uri2 = Uri.parse("android.resource://" + context.getPackageName() + '/' + iIntValue);
                        Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
                        return uri2;
                    }
                } catch (Resources.NotFoundException unused) {
                }
                return null;
            case 4:
                Uri uri3 = (Uri) obj;
                if (!Intrinsics.areEqual(uri3.getScheme(), "android.resource") || (authority = uri3.getAuthority()) == null || u.R(authority) || uri3.getPathSegments().size() != 2) {
                    return null;
                }
                String authority2 = uri3.getAuthority();
                if (authority2 == null) {
                    authority2 = "";
                }
                Resources resourcesForApplication = lVar.f35894a.getPackageManager().getResourcesForApplication(authority2);
                List<String> pathSegments = uri3.getPathSegments();
                int identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority2);
                if (identifier == 0) {
                    throw new IllegalStateException(("Invalid android.resource URI: " + uri3).toString());
                }
                Uri uri4 = Uri.parse("android.resource://" + authority2 + '/' + identifier);
                Intrinsics.checkNotNullExpressionValue(uri4, "parse(this)");
                return uri4;
            default:
                Uri uri5 = Uri.parse((String) obj);
                Intrinsics.checkNotNullExpressionValue(uri5, "parse(this)");
                return uri5;
        }
    }
}
