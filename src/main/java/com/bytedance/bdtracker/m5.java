package com.bytedance.bdtracker;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.bytedance.applog.log.LoggerImpl;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: loaded from: classes.dex */
public final class m5<SERVICE, RESULT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CountDownLatch f17768a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Intent f17769b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final b<SERVICE, RESULT> f17770c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f17771d;

    public class a implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CountDownLatch f17772a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final b<SERVICE, RESULT> f17773b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public SERVICE f17774c;

        public a(m5 m5Var, CountDownLatch countDownLatch, b<SERVICE, RESULT> bVar) {
            this.f17772a = countDownLatch;
            this.f17773b = bVar;
        }

        @Override // android.content.ServiceConnection
        public void onBindingDied(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            LoggerImpl.global().debug(1, "ServiceBlockBinder#onServiceConnected " + componentName, new Object[0]);
            try {
                this.f17774c = (SERVICE) ((com.bytedance.dr.impl.a) this.f17773b).a(iBinder);
                try {
                    this.f17772a.countDown();
                } catch (Exception e2) {
                    LoggerImpl.global().error(1, "count down failed", e2, new Object[0]);
                }
            } catch (Throwable th) {
                try {
                    LoggerImpl.global().error(1, "ServiceBlockBinder#onServiceConnected", th, new Object[0]);
                    try {
                        this.f17772a.countDown();
                    } catch (Exception e10) {
                        LoggerImpl.global().error(1, "count down failed", e10, new Object[0]);
                    }
                } catch (Throwable th2) {
                    try {
                        this.f17772a.countDown();
                    } catch (Exception e11) {
                        LoggerImpl.global().error(1, "count down failed", e11, new Object[0]);
                    }
                    throw th2;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            LoggerImpl.global().debug(1, "ServiceBlockBinder#onServiceDisconnected" + componentName, new Object[0]);
            try {
                this.f17772a.countDown();
            } catch (Exception e2) {
                LoggerImpl.global().error(1, "countDown failed", e2, new Object[0]);
            }
        }
    }

    public interface b<T, RESULT> {
    }

    public m5(Context context, Intent intent, b<SERVICE, RESULT> bVar) {
        this.f17771d = context;
        this.f17769b = intent;
        this.f17770c = bVar;
    }

    public final void a(m5<SERVICE, RESULT>.a aVar) {
        if (aVar != null) {
            try {
                this.f17771d.unbindService(aVar);
            } catch (Throwable th) {
                LoggerImpl.global().error(1, "Release connection failed", th, new Object[0]);
            }
        }
    }
}
