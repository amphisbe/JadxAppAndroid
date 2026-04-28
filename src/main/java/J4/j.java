package J4;

import I.o;
import R1.n;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Binder;
import android.os.Process;
import android.util.Base64;
import android.view.View;
import com.chuckerteam.chucker.internal.data.room.ChuckerDatabase_Impl;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import n3.C4015c;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* JADX INFO: loaded from: classes2.dex */
public final class j implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4387a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f4388b;

    public /* synthetic */ j(Object obj, int i7) {
        this.f4387a = i7;
        this.f4388b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f4387a) {
            case 0:
                View view = (View) ((WeakReference) this.f4388b).get();
                if (view == null || view.getWidth() == 0 || view.getHeight() == 0) {
                    return "";
                }
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
                view.draw(new Canvas(bitmapCreateBitmap));
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, 10, byteArrayOutputStream);
                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(outputStream.toByteArray(), Base64.NO_WRAP)");
                return strEncodeToString;
            case 1:
                n nVar = new n();
                nVar.f6935a = (JsReplyProxyBoundaryInterface) this.f4388b;
                return nVar;
            case 2:
                androidx.loader.content.a aVar = (androidx.loader.content.a) this.f4388b;
                AtomicBoolean atomicBoolean = aVar.f10202e;
                AtomicBoolean atomicBoolean2 = aVar.f10201d;
                atomicBoolean.set(true);
                Object objOnLoadInBackground = null;
                try {
                    Process.setThreadPriority(10);
                    try {
                        objOnLoadInBackground = aVar.f10205h.onLoadInBackground();
                        break;
                    } catch (o e2) {
                        if (!atomicBoolean2.get()) {
                            throw e2;
                        }
                    }
                    Binder.flushPendingCommands();
                    return objOnLoadInBackground;
                } catch (Throwable th) {
                    try {
                        atomicBoolean2.set(true);
                        throw th;
                    } finally {
                        aVar.a(null);
                    }
                }
            case 3:
                C4015c c4015c = (C4015c) this.f4388b;
                ChuckerDatabase_Impl chuckerDatabase_Impl = (ChuckerDatabase_Impl) c4015c.f34895b;
                a2.e eVar = (a2.e) c4015c.f34896c;
                H1.k kVarA = eVar.a();
                try {
                    chuckerDatabase_Impl.c();
                    try {
                        Integer numValueOf = Integer.valueOf(kVarA.d());
                        chuckerDatabase_Impl.n();
                        return numValueOf;
                    } finally {
                        chuckerDatabase_Impl.j();
                    }
                } finally {
                    eVar.d(kVarA);
                }
            default:
                synchronized (((z2.c) this.f4388b)) {
                    try {
                        z2.c cVar = (z2.c) this.f4388b;
                        if (cVar.f39895i == null) {
                            return null;
                        }
                        cVar.s();
                        if (((z2.c) this.f4388b).k()) {
                            ((z2.c) this.f4388b).p();
                            ((z2.c) this.f4388b).k = 0;
                        }
                        return null;
                    } finally {
                    }
                }
        }
    }

    public j(View rootView) {
        this.f4387a = 0;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f4388b = new WeakReference(rootView);
    }
}
