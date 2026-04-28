package H2;

import android.content.res.AssetManager;
import android.content.res.Resources;
import android.net.Uri;
import android.util.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* JADX INFO: renamed from: H2.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0489b implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3737a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f3738b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3739c;

    public /* synthetic */ C0489b(int i7, Object obj, Object obj2) {
        this.f3737a = i7;
        this.f3738b = obj;
        this.f3739c = obj2;
    }

    @Override // H2.q
    public final boolean a(Object obj) {
        switch (this.f3737a) {
            case 0:
                Uri uri = (Uri) obj;
                return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
            case 1:
                Iterator it = ((ArrayList) this.f3738b).iterator();
                while (it.hasNext()) {
                    if (((q) it.next()).a(obj)) {
                        return true;
                    }
                }
                return false;
            default:
                return true;
        }
    }

    /* JADX WARN: Type inference failed for: r9v2, types: [H2.a, java.lang.Object] */
    @Override // H2.q
    public final p b(Object obj, int i7, int i9, B2.h hVar) {
        p pVarB;
        Uri uri;
        switch (this.f3737a) {
            case 0:
                Uri uri2 = (Uri) obj;
                return new p(new W2.b(uri2), this.f3739c.x((AssetManager) this.f3738b, uri2.toString().substring(22)));
            case 1:
                ArrayList arrayList = (ArrayList) this.f3738b;
                int size = arrayList.size();
                ArrayList arrayList2 = new ArrayList(size);
                B2.e eVar = null;
                for (int i10 = 0; i10 < size; i10++) {
                    q qVar = (q) arrayList.get(i10);
                    if (qVar.a(obj) && (pVarB = qVar.b(obj, i7, i9, hVar)) != null) {
                        arrayList2.add(pVarB.f3768c);
                        eVar = pVarB.f3766a;
                    }
                }
                if (arrayList2.isEmpty() || eVar == null) {
                    return null;
                }
                return new p(eVar, new u(arrayList2, (com.facebook.applinks.a) this.f3739c));
            default:
                Integer num = (Integer) obj;
                Resources resources = (Resources) this.f3739c;
                try {
                    uri = Uri.parse("android.resource://" + resources.getResourcePackageName(num.intValue()) + '/' + resources.getResourceTypeName(num.intValue()) + '/' + resources.getResourceEntryName(num.intValue()));
                    break;
                } catch (Resources.NotFoundException e2) {
                    if (Log.isLoggable("ResourceLoader", 5)) {
                        Log.w("ResourceLoader", "Received invalid resource id: " + num, e2);
                    }
                    uri = null;
                }
                if (uri == null) {
                    return null;
                }
                return ((q) this.f3738b).b(uri, i7, i9, hVar);
        }
    }

    public String toString() {
        switch (this.f3737a) {
            case 1:
                return "MultiModelLoader{modelLoaders=" + Arrays.toString(((ArrayList) this.f3738b).toArray()) + '}';
            default:
                return super.toString();
        }
    }

    public C0489b(Resources resources, q qVar) {
        this.f3737a = 2;
        this.f3739c = resources;
        this.f3738b = qVar;
    }
}
