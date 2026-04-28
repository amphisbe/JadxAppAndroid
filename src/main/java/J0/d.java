package J0;

import X6.P;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaCodec;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.blankj.utilcode.util.MessengerUtils$ServerService;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import ob.AbstractC4133C;
import x0.C4583a;
import x0.C4584b;

/* JADX INFO: loaded from: classes.dex */
public final class d extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4195a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4196b;

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        String string;
        int size;
        androidx.viewpager.widget.b[] bVarArr;
        String string2;
        e eVar = null;
        switch (this.f4195a) {
            case 0:
                f fVar = (f) this.f4196b;
                fVar.getClass();
                int i7 = msg.what;
                if (i7 == 0) {
                    eVar = (e) msg.obj;
                    try {
                        fVar.f4204a.queueInputBuffer(eVar.f4197a, 0, eVar.f4198b, eVar.f4200d, eVar.f4201e);
                    } catch (RuntimeException e2) {
                        fVar.f4207d.set(e2);
                    }
                    break;
                } else if (i7 == 1) {
                    eVar = (e) msg.obj;
                    int i9 = eVar.f4197a;
                    MediaCodec.CryptoInfo cryptoInfo = eVar.f4199c;
                    long j = eVar.f4200d;
                    int i10 = eVar.f4201e;
                    try {
                        synchronized (f.f4203h) {
                            fVar.f4204a.queueSecureInputBuffer(i9, 0, cryptoInfo, j, i10);
                        }
                    } catch (RuntimeException e10) {
                        fVar.f4207d.set(e10);
                    }
                    break;
                } else if (i7 != 2) {
                    fVar.f4207d.set(new IllegalStateException(String.valueOf(msg.what)));
                } else {
                    fVar.f4208e.c();
                }
                if (eVar != null) {
                    ArrayDeque arrayDeque = f.f4202g;
                    synchronized (arrayDeque) {
                        arrayDeque.add(eVar);
                        break;
                    }
                    return;
                }
                return;
            case 1:
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what != 3) {
                    Log.w("SessionLifecycleClient", "Received unexpected event from the SessionLifecycleService: " + msg);
                    super.handleMessage(msg);
                    return;
                }
                Bundle data = msg.getData();
                if (data == null || (string = data.getString("SessionUpdateExtra")) == null) {
                    string = "";
                }
                Log.d("SessionLifecycleClient", "Session update received.");
                AbstractC4133C.w(AbstractC4133C.b((N9.i) this.f4196b), null, null, new P(string, null), 3);
                return;
            case 2:
                if (Y4.a.b(this)) {
                    return;
                }
                try {
                } catch (Throwable th) {
                    Y4.a.a(this, th);
                    return;
                }
                if (Y4.a.b(this)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(msg, "message");
                    com.facebook.login.m mVar = (com.facebook.login.m) this.f4196b;
                    mVar.getClass();
                    Intrinsics.checkNotNullParameter(msg, "message");
                    if (msg.what == mVar.f19866g) {
                        Bundle data2 = msg.getData();
                        if (data2.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                            mVar.a(null);
                        } else {
                            mVar.a(data2);
                        }
                        try {
                            mVar.f19860a.unbindService(mVar);
                            return;
                        } catch (IllegalArgumentException unused) {
                            return;
                        }
                    }
                    return;
                } catch (Throwable th2) {
                    Y4.a.a(this, th2);
                    return;
                }
                Y4.a.a(this, th);
                return;
            case 3:
                int i11 = msg.what;
                if (i11 == -3 || i11 == -2 || i11 == -1) {
                    ((DialogInterface.OnClickListener) msg.obj).onClick((DialogInterface) ((WeakReference) this.f4196b).get(), msg.what);
                    return;
                } else {
                    if (i11 != 1) {
                        return;
                    }
                    ((DialogInterface) msg.obj).dismiss();
                    return;
                }
            case 4:
                if (msg.what != 1) {
                    super.handleMessage(msg);
                    return;
                }
                C4584b c4584b = (C4584b) this.f4196b;
                while (true) {
                    synchronized (c4584b.f38678b) {
                        try {
                            size = c4584b.f38680d.size();
                            if (size <= 0) {
                                return;
                            }
                            bVarArr = new androidx.viewpager.widget.b[size];
                            c4584b.f38680d.toArray(bVarArr);
                            c4584b.f38680d.clear();
                        } finally {
                        }
                    }
                    for (int i12 = 0; i12 < size; i12++) {
                        androidx.viewpager.widget.b bVar = bVarArr[i12];
                        int size2 = ((ArrayList) bVar.f10327c).size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            C4583a c4583a = (C4583a) ((ArrayList) bVar.f10327c).get(i13);
                            if (!c4583a.f38674d) {
                                c4583a.f38672b.onReceive(c4584b.f38677a, (Intent) bVar.f10326b);
                            }
                        }
                    }
                }
                break;
            default:
                int i14 = msg.what;
                MessengerUtils$ServerService messengerUtils$ServerService = (MessengerUtils$ServerService) this.f4196b;
                if (i14 == 0) {
                    messengerUtils$ServerService.f16556a.put(Integer.valueOf(msg.arg1), msg.replyTo);
                    return;
                }
                if (i14 == 1) {
                    messengerUtils$ServerService.f16556a.remove(Integer.valueOf(msg.arg1));
                    return;
                }
                if (i14 != 2) {
                    super.handleMessage(msg);
                    return;
                }
                int i15 = MessengerUtils$ServerService.f16555d;
                messengerUtils$ServerService.a(msg);
                Bundle data3 = msg.getData();
                if (data3 != null && (string2 = data3.getString("MESSENGER_UTILS")) != null && y2.h.f39274a.get(string2) != null) {
                    throw new ClassCastException();
                }
                return;
        }
    }

    public /* synthetic */ d(Object obj, int i7) {
        this.f4195a = i7;
        this.f4196b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d(Object obj, Looper looper, int i7) {
        super(looper);
        this.f4195a = i7;
        this.f4196b = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(N9.i backgroundDispatcher) {
        super(Looper.getMainLooper());
        this.f4195a = 1;
        Intrinsics.checkNotNullParameter(backgroundDispatcher, "backgroundDispatcher");
        this.f4196b = backgroundDispatcher;
    }
}
