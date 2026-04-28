package com.mbridge.msdk.foundation.tools;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.b$b, reason: collision with other inner class name */
    public final class C0224b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f25847a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f25848b;

        public C0224b(String str, boolean z3) {
            this.f25847a = str;
            this.f25848b = z3;
        }

        public String a() {
            return this.f25847a;
        }

        public boolean b() {
            return this.f25848b;
        }
    }

    public final class c implements ServiceConnection {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LinkedBlockingQueue<IBinder> f25850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        boolean f25851b;

        private c() {
            this.f25850a = new LinkedBlockingQueue<>(1);
            this.f25851b = false;
        }

        public IBinder a() throws InterruptedException {
            if (this.f25851b) {
                throw new IllegalStateException();
            }
            this.f25851b = true;
            return this.f25850a.take();
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                this.f25850a.put(iBinder);
            } catch (InterruptedException e2) {
                p0.b("AdvertisingIdClient", e2.getMessage());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
        }
    }

    public final class d implements IInterface {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private IBinder f25853a;

        public d(IBinder iBinder) {
            this.f25853a = iBinder;
        }

        public boolean a(boolean z3) throws RemoteException {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                parcelObtain.writeInt(z3 ? 1 : 0);
                this.f25853a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                z = parcelObtain2.readInt() != 0;
            } catch (Throwable th) {
                try {
                    p0.b("AdvertisingIdClient", th.getMessage());
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
            return z;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this.f25853a;
        }

        public String getId() throws RemoteException {
            String string;
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                this.f25853a.transact(1, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                string = parcelObtain2.readString();
            } catch (Throwable th) {
                try {
                    p0.b("AdvertisingIdClient", th.getMessage());
                    string = null;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
            return string;
        }
    }

    public C0224b a(Context context) throws Exception {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException("Cannot be called from the main thread");
        }
        context.getPackageManager().getPackageInfo("com.android.vending", 0);
        c cVar = new c();
        Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
        intent.setPackage("com.google.android.gms");
        if (!context.bindService(intent, cVar, 1)) {
            throw new IOException("Google Play connection failed");
        }
        try {
            try {
                d dVar = new d(cVar.a());
                return new C0224b(dVar.getId(), dVar.a(true));
            } catch (Exception e2) {
                throw e2;
            }
        } finally {
            context.unbindService(cVar);
        }
    }
}
