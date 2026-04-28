package androidx.loader.content;

import android.os.Handler;
import android.os.Message;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class k extends Handler {
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        CountDownLatch countDownLatch;
        j jVar = (j) message.obj;
        int i7 = message.what;
        if (i7 != 1) {
            if (i7 != 2) {
                return;
            }
            jVar.f10216a.getClass();
            return;
        }
        a aVar = jVar.f10216a;
        Object obj = jVar.f10217b[0];
        if (aVar.f10201d.get()) {
            countDownLatch = aVar.f10203f;
            try {
                aVar.f10205h.dispatchOnCancelled(aVar, obj);
                countDownLatch.countDown();
            } finally {
            }
        } else {
            countDownLatch = aVar.f10203f;
            try {
                aVar.f10205h.dispatchOnLoadComplete(aVar, obj);
            } finally {
            }
        }
        aVar.f10200c = 3;
    }
}
