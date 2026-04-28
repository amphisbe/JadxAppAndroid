package com.blankj.utilcode.util;

import B.K;
import J0.d;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import java.util.concurrent.ConcurrentHashMap;
import y2.AbstractC4667b;
import y2.h;
import y2.j;

/* JADX INFO: loaded from: classes.dex */
public class MessengerUtils$ServerService extends Service {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f16555d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ConcurrentHashMap f16556a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f16557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Messenger f16558c;

    public MessengerUtils$ServerService() {
        d dVar = new d(this, 5);
        this.f16557b = dVar;
        this.f16558c = new Messenger(dVar);
    }

    public final void a(Message message) {
        Message messageObtain = Message.obtain(message);
        for (Messenger messenger : this.f16556a.values()) {
            if (messenger != null) {
                try {
                    messenger.send(Message.obtain(messageObtain));
                } catch (RemoteException e2) {
                    e2.printStackTrace();
                }
            }
        }
        messageObtain.recycle();
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return this.f16558c.getBinder();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i7, int i9) {
        Bundle extras;
        String string;
        j jVar = j.f39276b;
        ((NotificationManager) AbstractC4667b.d().getSystemService("notification")).createNotificationChannel(jVar.f39277a);
        K k = new K(AbstractC4667b.d(), null);
        k.f365n = jVar.f39277a.getId();
        startForeground(1, k.a());
        if (intent != null && (extras = intent.getExtras()) != null) {
            Message messageObtain = Message.obtain(this.f16557b, 2);
            messageObtain.replyTo = this.f16558c;
            messageObtain.setData(extras);
            a(messageObtain);
            Bundle data = messageObtain.getData();
            if (data != null && (string = data.getString("MESSENGER_UTILS")) != null && h.f39274a.get(string) != null) {
                throw new ClassCastException();
            }
        }
        return 2;
    }
}
