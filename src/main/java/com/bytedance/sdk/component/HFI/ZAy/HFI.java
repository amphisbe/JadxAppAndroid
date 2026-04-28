package com.bytedance.sdk.component.HFI.ZAy;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface HFI extends IInterface {
    int ZAy(Uri uri, ContentValues contentValues, String str, String[] strArr) throws RemoteException;

    int ZAy(Uri uri, String str, String[] strArr) throws RemoteException;

    String ZAy(Uri uri) throws RemoteException;

    String ZAy(Uri uri, ContentValues contentValues) throws RemoteException;

    Map ZAy(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws RemoteException;

    public static abstract class ZAy extends Binder implements HFI {
        public ZAy() {
            attachInterface(this, "com.bytedance.sdk.component.log.impl.IListenerEventManager");
        }

        public static HFI ZAy(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof HFI)) ? new C0072ZAy(iBinder) : (HFI) iInterfaceQueryLocalInterface;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public boolean onTransact(int i7, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
            if (i7 == 1) {
                parcel.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                Map mapZAy = ZAy(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.createStringArray(), parcel.readString(), parcel.createStringArray(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeMap(mapZAy);
                return true;
            }
            if (i7 == 2) {
                parcel.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                String strZAy = ZAy(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeString(strZAy);
                return true;
            }
            if (i7 == 3) {
                parcel.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                String strZAy2 = ZAy(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (ContentValues) ContentValues.CREATOR.createFromParcel(parcel) : null);
                parcel2.writeNoException();
                parcel2.writeString(strZAy2);
                return true;
            }
            if (i7 == 4) {
                parcel.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                int iZAy = ZAy(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.createStringArray());
                parcel2.writeNoException();
                parcel2.writeInt(iZAy);
                return true;
            }
            if (i7 != 5) {
                if (i7 != 1598968902) {
                    return super.onTransact(i7, parcel, parcel2, i9);
                }
                parcel2.writeString("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                return true;
            }
            parcel.enforceInterface("com.bytedance.sdk.component.log.impl.IListenerEventManager");
            int iZAy2 = ZAy(parcel.readInt() != 0 ? (Uri) Uri.CREATOR.createFromParcel(parcel) : null, parcel.readInt() != 0 ? (ContentValues) ContentValues.CREATOR.createFromParcel(parcel) : null, parcel.readString(), parcel.createStringArray());
            parcel2.writeNoException();
            parcel2.writeInt(iZAy2);
            return true;
        }

        public static HFI ZAy() {
            return C0072ZAy.ZAy;
        }

        /* JADX INFO: renamed from: com.bytedance.sdk.component.HFI.ZAy.HFI$ZAy$ZAy, reason: collision with other inner class name */
        public static class C0072ZAy implements HFI {
            public static HFI ZAy;
            private IBinder ed;

            public C0072ZAy(IBinder iBinder) {
                this.ed = iBinder;
            }

            @Override // com.bytedance.sdk.component.HFI.ZAy.HFI
            public Map ZAy(Uri uri, String[] strArr, String str, String[] strArr2, String str2) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                    if (uri != null) {
                        parcelObtain.writeInt(1);
                        uri.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeStringArray(strArr);
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringArray(strArr2);
                    parcelObtain.writeString(str2);
                    if (!this.ed.transact(1, parcelObtain, parcelObtain2, 0) && ZAy.ZAy() != null) {
                        Map mapZAy = ZAy.ZAy().ZAy(uri, strArr, str, strArr2, str2);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return mapZAy;
                    }
                    parcelObtain2.readException();
                    HashMap hashMap = parcelObtain2.readHashMap(getClass().getClassLoader());
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return hashMap;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.ed;
            }

            @Override // com.bytedance.sdk.component.HFI.ZAy.HFI
            public String ZAy(Uri uri) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                    if (uri != null) {
                        parcelObtain.writeInt(1);
                        uri.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.ed.transact(2, parcelObtain, parcelObtain2, 0) && ZAy.ZAy() != null) {
                        String strZAy = ZAy.ZAy().ZAy(uri);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strZAy;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.bytedance.sdk.component.HFI.ZAy.HFI
            public String ZAy(Uri uri, ContentValues contentValues) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                    if (uri != null) {
                        parcelObtain.writeInt(1);
                        uri.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (contentValues != null) {
                        parcelObtain.writeInt(1);
                        contentValues.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (!this.ed.transact(3, parcelObtain, parcelObtain2, 0) && ZAy.ZAy() != null) {
                        String strZAy = ZAy.ZAy().ZAy(uri, contentValues);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return strZAy;
                    }
                    parcelObtain2.readException();
                    String string = parcelObtain2.readString();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return string;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.bytedance.sdk.component.HFI.ZAy.HFI
            public int ZAy(Uri uri, String str, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                    if (uri != null) {
                        parcelObtain.writeInt(1);
                        uri.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringArray(strArr);
                    if (!this.ed.transact(4, parcelObtain, parcelObtain2, 0) && ZAy.ZAy() != null) {
                        int iZAy = ZAy.ZAy().ZAy(uri, str, strArr);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return iZAy;
                    }
                    parcelObtain2.readException();
                    int i7 = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i7;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }

            @Override // com.bytedance.sdk.component.HFI.ZAy.HFI
            public int ZAy(Uri uri, ContentValues contentValues, String str, String[] strArr) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.bytedance.sdk.component.log.impl.IListenerEventManager");
                    if (uri != null) {
                        parcelObtain.writeInt(1);
                        uri.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    if (contentValues != null) {
                        parcelObtain.writeInt(1);
                        contentValues.writeToParcel(parcelObtain, 0);
                    } else {
                        parcelObtain.writeInt(0);
                    }
                    parcelObtain.writeString(str);
                    parcelObtain.writeStringArray(strArr);
                    if (!this.ed.transact(5, parcelObtain, parcelObtain2, 0) && ZAy.ZAy() != null) {
                        int iZAy = ZAy.ZAy().ZAy(uri, contentValues, str, strArr);
                        parcelObtain2.recycle();
                        parcelObtain.recycle();
                        return iZAy;
                    }
                    parcelObtain2.readException();
                    int i7 = parcelObtain2.readInt();
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    return i7;
                } catch (Throwable th) {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    throw th;
                }
            }
        }
    }
}
