package Gb;

import android.os.Looper;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.formal.shortsky.R;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class k extends FunctionReferenceImpl implements W9.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3430a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(int i7) {
        super(0, w6.e.f38554d, w6.d.class, "isBackgroundThread", "isBackgroundThread()Z", 0);
        this.f3430a = i7;
        switch (i7) {
            case 6:
                super(0, w6.e.f38554d, w6.d.class, "isBlockingThread", "isBlockingThread()Z", 0);
                break;
            case 7:
                super(0, w6.e.f38554d, w6.d.class, "isNotMainThread", "isNotMainThread()Z", 0);
                break;
            default:
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // W9.a
    public final Object invoke() {
        String responseBody;
        String requestBody;
        switch (this.f3430a) {
            case 0:
                return l.e((Cb.g) this.receiver);
            case 1:
                return l.e((Cb.g) this.receiver);
            case 2:
                ((d.z) this.receiver).d();
                return J9.A.f4453a;
            case 3:
                ((d.z) this.receiver).d();
                return J9.A.f4453a;
            case 4:
                q3.y yVar = (q3.y) this.receiver;
                HttpTransaction httpTransaction = (HttpTransaction) yVar.m().f36191f.getValue();
                String strName = yVar.l().name();
                if (Intrinsics.areEqual(strName, "REQUEST")) {
                    if (httpTransaction != null && (requestBody = httpTransaction.getRequestBody()) != null) {
                        String string = yVar.getString(R.string.chucker_request);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = yVar.getString(R.string.chucker_request_copied);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        yVar.e(requestBody, string, string2);
                    }
                } else if (Intrinsics.areEqual(strName, "RESPONSE") && httpTransaction != null && (responseBody = httpTransaction.getResponseBody()) != null) {
                    String string3 = yVar.getString(R.string.chucker_response);
                    Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                    String string4 = yVar.getString(R.string.chucker_response_copied);
                    Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                    yVar.e(responseBody, string3, string4);
                }
                return J9.A.f4453a;
            case 5:
                ((w6.d) this.receiver).getClass();
                String threadName = Thread.currentThread().getName();
                Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
                return Boolean.valueOf(mb.u.F(threadName, "Firebase Background Thread #", false));
            case 6:
                ((w6.d) this.receiver).getClass();
                String threadName2 = Thread.currentThread().getName();
                Intrinsics.checkNotNullExpressionValue(threadName2, "threadName");
                return Boolean.valueOf(mb.u.F(threadName2, "Firebase Blocking Thread #", false));
            default:
                ((w6.d) this.receiver).getClass();
                return Boolean.valueOf(!Looper.getMainLooper().isCurrentThread());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(int i7, Object obj, Class cls, String str, String str2, int i9, int i10) {
        super(i7, obj, cls, str, str2, i9);
        this.f3430a = i10;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Object obj) {
        super(0, obj, d.z.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0);
        this.f3430a = 3;
    }
}
