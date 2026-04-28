package P2;

import com.facebook.A;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* JADX INFO: loaded from: classes.dex */
public final class c implements A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f6300a;

    public c(int i7) {
        switch (i7) {
            case 1:
                this.f6300a = new ArrayList();
                break;
            default:
                this.f6300a = new ArrayList();
                break;
        }
    }

    @Override // com.facebook.A
    public void a(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "%s=%s", Arrays.copyOf(new Object[]{key, URLEncoder.encode(value, "UTF-8")}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(locale, format, *args)");
        this.f6300a.add(str);
    }

    public synchronized ArrayList b(Class cls, Class cls2) {
        ArrayList arrayList = new ArrayList();
        if (cls2.isAssignableFrom(cls)) {
            arrayList.add(cls2);
            return arrayList;
        }
        for (b bVar : this.f6300a) {
            if (bVar.f6297a.isAssignableFrom(cls) && cls2.isAssignableFrom(bVar.f6298b)) {
                arrayList.add(cls2);
            }
        }
        return arrayList;
    }

    public c(ArrayList arrayList) {
        this.f6300a = arrayList;
    }
}
