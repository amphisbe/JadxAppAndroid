package com.bytedance.dr.aidl;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* JADX INFO: loaded from: classes.dex */
public interface a extends IInterface {

    /* JADX INFO: renamed from: com.bytedance.dr.aidl.a$a, reason: collision with other inner class name */
    public static abstract class AbstractBinderC0068a extends Binder implements a {

        /* JADX INFO: renamed from: com.bytedance.dr.aidl.a$a$a, reason: collision with other inner class name */
        public static class C0069a implements a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public IBinder f18093a;

            public C0069a(IBinder iBinder) {
                this.f18093a = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f18093a;
            }
        }

        public static a a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof a)) ? new C0069a(iBinder) : (a) iInterfaceQueryLocalInterface;
        }
    }
}
