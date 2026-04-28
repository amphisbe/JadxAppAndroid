package q3;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.util.Log;
import android.widget.Toast;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.formal.shortsky.R;
import dc.J;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import ob.InterfaceC4131A;
import ob.M;
import vb.C4545e;
import vb.ExecutorC4544d;

/* JADX INFO: loaded from: classes2.dex */
public final class w extends P9.j implements W9.p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f36248a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public /* synthetic */ Object f36249b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Uri f36250c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f36251d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f36252e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HttpTransaction f36253f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(Uri uri, Context context, y yVar, HttpTransaction httpTransaction, N9.d dVar) {
        super(2, dVar);
        this.f36250c = uri;
        this.f36251d = context;
        this.f36252e = yVar;
        this.f36253f = httpTransaction;
    }

    @Override // P9.a
    public final N9.d create(Object obj, N9.d dVar) {
        w wVar = new w(this.f36250c, this.f36251d, this.f36252e, this.f36253f, dVar);
        wVar.f36249b = obj;
        return wVar;
    }

    @Override // W9.p
    public final Object invoke(Object obj, Object obj2) {
        return ((w) create((InterfaceC4131A) obj, (N9.d) obj2)).invokeSuspend(J9.A.f4453a);
    }

    @Override // P9.a
    public final Object invokeSuspend(Object obj) {
        Object objE;
        O9.a aVar = O9.a.f6161a;
        int i7 = this.f36248a;
        J9.A a3 = J9.A.f4453a;
        Context context = this.f36251d;
        if (i7 == 0) {
            I4.d.u(obj);
            y yVar = this.f36252e;
            try {
                objE = y.d(yVar, yVar.l(), this.f36253f);
            } catch (Throwable th) {
                objE = I4.d.e(th);
            }
            Throwable thA = J9.l.a(objE);
            if (thA != null) {
                Intrinsics.checkNotNullParameter("Failed to save transaction to a file", PglCryptUtils.KEY_MESSAGE);
                Intrinsics.checkNotNullParameter("Failed to save transaction to a file", PglCryptUtils.KEY_MESSAGE);
                Log.e("Chucker", "Failed to save transaction to a file", thA);
                return a3;
            }
            ContentResolver contentResolver = context.getContentResolver();
            Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
            this.f36248a = 1;
            C4545e c4545e = M.f35587a;
            obj = AbstractC4133C.G(ExecutorC4544d.f38378a, new o3.g(contentResolver, this.f36250c, (J) objE, null), this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i7 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            I4.d.u(obj);
        }
        Toast.makeText(context, ((Boolean) obj).booleanValue() ? R.string.chucker_file_saved : R.string.chucker_file_not_saved, 0).show();
        return a3;
    }
}
