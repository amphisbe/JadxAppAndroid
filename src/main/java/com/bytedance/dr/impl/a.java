package com.bytedance.dr.impl;

import android.os.IBinder;
import android.os.Parcel;
import android.util.Pair;
import com.bytedance.bdtracker.m5;
import com.bytedance.dr.aidl.a;

/* JADX INFO: loaded from: classes.dex */
public class a implements m5.b<com.bytedance.dr.aidl.a, Pair<String, Boolean>> {
    public a(b bVar) {
    }

    public Object a(IBinder iBinder) {
        return a.AbstractBinderC0068a.a(iBinder);
    }

    public Object a(Object obj) {
        com.bytedance.dr.aidl.a aVar = (com.bytedance.dr.aidl.a) obj;
        if (aVar == null) {
            return null;
        }
        a.AbstractBinderC0068a.C0069a c0069a = (a.AbstractBinderC0068a.C0069a) aVar;
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
            c0069a.f18093a.transact(1, parcelObtain, parcelObtain2, 0);
            parcelObtain2.readException();
            String string = parcelObtain2.readString();
            parcelObtain2.recycle();
            parcelObtain.recycle();
            parcelObtain = Parcel.obtain();
            parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInterfaceToken("com.uodis.opendevice.aidl.OpenDeviceIdentifierService");
                c0069a.f18093a.transact(2, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
                boolean z3 = parcelObtain2.readInt() != 0;
                parcelObtain2.recycle();
                parcelObtain.recycle();
                return new Pair(string, Boolean.valueOf(z3));
            } finally {
            }
        } finally {
        }
    }
}
