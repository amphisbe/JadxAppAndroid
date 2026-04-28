package D9;

import android.webkit.WebView;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import n7.C4039a;
import v7.h;

/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1538c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f1540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f1541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f1542g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f1543h;

    public d(C4039a c4039a, WebView webView, String str, List list, String str2, String str3, v7.c cVar) {
        ArrayList arrayList = new ArrayList();
        this.f1537b = arrayList;
        this.f1539d = new HashMap();
        this.f1536a = c4039a;
        this.f1538c = webView;
        this.f1540e = str;
        this.f1543h = cVar;
        if (list != null) {
            arrayList.addAll(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                ((HashMap) this.f1539d).put(UUID.randomUUID().toString(), hVar);
            }
        }
        this.f1542g = str2;
        this.f1541f = str3;
    }

    public static d a(C4039a c4039a, String str, List list, String str2, String str3) {
        android.support.v4.media.session.a.a(str, "OM SDK JS script content is null");
        android.support.v4.media.session.a.a(list, "VerificationScriptResources is null");
        if (str3 == null || str3.length() <= 256) {
            return new d(c4039a, null, str, list, str2, str3, v7.c.NATIVE);
        }
        throw new IllegalArgumentException("CustomReferenceData is greater than 256 characters");
    }

    public int b(ArrayList arrayList) {
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i7 = 0; i7 < arrayList.size(); i7++) {
            iArr[i7] = ((Integer) arrayList.get(i7)).intValue();
        }
        E9.b bVar = (E9.b) this.f1536a;
        boolean z3 = bVar.f2382f;
        if (z3) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
        if (z3) {
            throw new AssertionError("FlatBuffers: object serialization must not be nested.");
        }
        bVar.k = size;
        int i9 = 4 * size;
        bVar.h(4, i9);
        bVar.h(4, i9);
        bVar.f2382f = true;
        for (int i10 = size - 1; i10 >= 0; i10--) {
            int i11 = iArr[i10];
            bVar.h(4, 0);
            bVar.i((bVar.g() - i11) + 4);
        }
        if (!bVar.f2382f) {
            throw new AssertionError("FlatBuffers: endVector called without startVector");
        }
        bVar.f2382f = false;
        bVar.i(bVar.k);
        return bVar.g();
    }

    public d() {
        this.f1536a = new E9.b();
        this.f1537b = new ArrayList();
    }

    public d(ConstraintLayout constraintLayout, TextView textView, Group group, CircularProgressIndicator circularProgressIndicator, RecyclerView recyclerView, LinearLayoutCompat linearLayoutCompat, ImageButton imageButton, ImageButton imageButton2, TextView textView2) {
        this.f1536a = textView;
        this.f1537b = group;
        this.f1538c = circularProgressIndicator;
        this.f1539d = recyclerView;
        this.f1540e = linearLayoutCompat;
        this.f1541f = imageButton;
        this.f1542g = imageButton2;
        this.f1543h = textView2;
    }

    public d(String str, String str2, ArrayList arrayList, String str3, String str4, String str5, String str6, androidx.viewpager.widget.b bVar) {
        this.f1536a = str;
        this.f1538c = str2;
        this.f1537b = arrayList;
        this.f1539d = str3;
        this.f1540e = str4;
        this.f1541f = str5;
        this.f1542g = str6;
        this.f1543h = bVar;
    }
}
