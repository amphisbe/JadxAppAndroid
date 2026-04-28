package o3;

import J9.A;
import android.content.ContentResolver;
import android.net.Uri;
import android.util.Log;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import dc.C;
import dc.J;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;
import ob.InterfaceC4131A;
import y6.u0;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f35384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ContentResolver f35385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f35386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ J f35387d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ContentResolver contentResolver, Uri uri, J j, N9.d dVar) {
        super(2, dVar);
        this.f35385b = contentResolver;
        this.f35386c = uri;
        this.f35387d = j;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        g gVar = new g(this.f35385b, this.f35386c, this.f35387d, dVar);
        gVar.f35384a = obj;
        return gVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        Object objE;
        O9.a aVar = O9.a.f6161a;
        I4.d.u(obj);
        ContentResolver contentResolver = this.f35385b;
        Uri uri = this.f35386c;
        J j = this.f35387d;
        try {
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uri);
            objE = null;
            if (outputStreamOpenOutputStream != null) {
                try {
                    C c5 = U8.b.c(U8.b.M(outputStreamOpenOutputStream));
                    try {
                        long jB = c5.B(j);
                        u0.e(c5, null);
                        Long l9 = new Long(jB);
                        u0.e(outputStreamOpenOutputStream, null);
                        objE = l9;
                    } finally {
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            objE = I4.d.e(th);
        }
        Throwable thA = J9.l.a(objE);
        if (thA == null) {
            return Boolean.TRUE;
        }
        Intrinsics.checkNotNullParameter("Failed to save data to a file", PglCryptUtils.KEY_MESSAGE);
        Intrinsics.checkNotNullParameter("Failed to save data to a file", PglCryptUtils.KEY_MESSAGE);
        Log.e("Chucker", "Failed to save data to a file", thA);
        return Boolean.FALSE;
    }
}
