package com.google.android.gms.ads.internal.client;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.internal.ads.zzayu;
import com.google.android.gms.internal.ads.zzayv;
import com.google.android.gms.internal.ads.zzbgt;
import com.google.android.gms.internal.ads.zzbgz;
import com.google.android.gms.internal.ads.zzbld;
import com.google.android.gms.internal.ads.zzble;
import com.google.android.gms.internal.ads.zzblh;
import com.google.android.gms.internal.ads.zzbpp;
import com.google.android.gms.internal.ads.zzbpq;
import com.google.android.gms.internal.ads.zzbtj;
import com.google.android.gms.internal.ads.zzbtq;
import com.google.android.gms.internal.ads.zzbwf;
import com.google.android.gms.internal.ads.zzbwv;
import com.google.android.gms.internal.ads.zzbza;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzcq extends zzayu implements zzcr {
    public zzcq() {
        super("com.google.android.gms.ads.internal.client.IClientApi");
    }

    @Override // com.google.android.gms.internal.ads.zzayu
    public final boolean zzde(int i7, Parcel parcel, Parcel parcel2, int i9) throws RemoteException {
        switch (i7) {
            case 1:
                IObjectWrapper iObjectWrapperAsInterface = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzr zzrVar = (zzr) zzayv.zza(parcel, zzr.CREATOR);
                String string = parcel.readString();
                zzbpq zzbpqVarZzf = zzbpp.zzf(parcel.readStrongBinder());
                int i10 = parcel.readInt();
                zzayv.zzd(parcel);
                zzbx zzbxVarZzd = zzd(iObjectWrapperAsInterface, zzrVar, string, zzbpqVarZzf, i10);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbxVarZzd);
                return true;
            case 2:
                IObjectWrapper iObjectWrapperAsInterface2 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzr zzrVar2 = (zzr) zzayv.zza(parcel, zzr.CREATOR);
                String string2 = parcel.readString();
                zzbpq zzbpqVarZzf2 = zzbpp.zzf(parcel.readStrongBinder());
                int i11 = parcel.readInt();
                zzayv.zzd(parcel);
                zzbx zzbxVarZze = zze(iObjectWrapperAsInterface2, zzrVar2, string2, zzbpqVarZzf2, i11);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbxVarZze);
                return true;
            case 3:
                IObjectWrapper iObjectWrapperAsInterface3 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                String string3 = parcel.readString();
                zzbpq zzbpqVarZzf3 = zzbpp.zzf(parcel.readStrongBinder());
                int i12 = parcel.readInt();
                zzayv.zzd(parcel);
                zzbt zzbtVarZzb = zzb(iObjectWrapperAsInterface3, string3, zzbpqVarZzf3, i12);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbtVarZzb);
                return true;
            case 4:
                IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzayv.zzd(parcel);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, null);
                return true;
            case 5:
                IObjectWrapper iObjectWrapperAsInterface4 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperAsInterface5 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzayv.zzd(parcel);
                zzbgt zzbgtVarZzj = zzj(iObjectWrapperAsInterface4, iObjectWrapperAsInterface5);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbgtVarZzj);
                return true;
            case 6:
                IObjectWrapper iObjectWrapperAsInterface6 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpq zzbpqVarZzf4 = zzbpp.zzf(parcel.readStrongBinder());
                int i13 = parcel.readInt();
                zzayv.zzd(parcel);
                zzbwf zzbwfVarZzo = zzo(iObjectWrapperAsInterface6, zzbpqVarZzf4, i13);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbwfVarZzo);
                return true;
            case 7:
                IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzayv.zzd(parcel);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, null);
                return true;
            case 8:
                IObjectWrapper iObjectWrapperAsInterface7 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzayv.zzd(parcel);
                zzbtq zzbtqVarZzn = zzn(iObjectWrapperAsInterface7);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbtqVarZzn);
                return true;
            case 9:
                IObjectWrapper iObjectWrapperAsInterface8 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                int i14 = parcel.readInt();
                zzayv.zzd(parcel);
                zzdb zzdbVarZzh = zzh(iObjectWrapperAsInterface8, i14);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzdbVarZzh);
                return true;
            case 10:
                IObjectWrapper iObjectWrapperAsInterface9 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzr zzrVar3 = (zzr) zzayv.zza(parcel, zzr.CREATOR);
                String string4 = parcel.readString();
                int i15 = parcel.readInt();
                zzayv.zzd(parcel);
                zzbx zzbxVarZzf = zzf(iObjectWrapperAsInterface9, zzrVar3, string4, i15);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbxVarZzf);
                return true;
            case 11:
                IObjectWrapper iObjectWrapperAsInterface10 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperAsInterface11 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                IObjectWrapper iObjectWrapperAsInterface12 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzayv.zzd(parcel);
                zzbgz zzbgzVarZzk = zzk(iObjectWrapperAsInterface10, iObjectWrapperAsInterface11, iObjectWrapperAsInterface12);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbgzVarZzk);
                return true;
            case 12:
                IObjectWrapper iObjectWrapperAsInterface13 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                String string5 = parcel.readString();
                zzbpq zzbpqVarZzf5 = zzbpp.zzf(parcel.readStrongBinder());
                int i16 = parcel.readInt();
                zzayv.zzd(parcel);
                zzbwv zzbwvVarZzp = zzp(iObjectWrapperAsInterface13, string5, zzbpqVarZzf5, i16);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbwvVarZzp);
                return true;
            case 13:
                IObjectWrapper iObjectWrapperAsInterface14 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzr zzrVar4 = (zzr) zzayv.zza(parcel, zzr.CREATOR);
                String string6 = parcel.readString();
                zzbpq zzbpqVarZzf6 = zzbpp.zzf(parcel.readStrongBinder());
                int i17 = parcel.readInt();
                zzayv.zzd(parcel);
                zzbx zzbxVarZzc = zzc(iObjectWrapperAsInterface14, zzrVar4, string6, zzbpqVarZzf6, i17);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbxVarZzc);
                return true;
            case 14:
                IObjectWrapper iObjectWrapperAsInterface15 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpq zzbpqVarZzf7 = zzbpp.zzf(parcel.readStrongBinder());
                int i18 = parcel.readInt();
                zzayv.zzd(parcel);
                zzbza zzbzaVarZzq = zzq(iObjectWrapperAsInterface15, zzbpqVarZzf7, i18);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbzaVarZzq);
                return true;
            case 15:
                IObjectWrapper iObjectWrapperAsInterface16 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpq zzbpqVarZzf8 = zzbpp.zzf(parcel.readStrongBinder());
                int i19 = parcel.readInt();
                zzayv.zzd(parcel);
                zzbtj zzbtjVarZzm = zzm(iObjectWrapperAsInterface16, zzbpqVarZzf8, i19);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzbtjVarZzm);
                return true;
            case 16:
                IObjectWrapper iObjectWrapperAsInterface17 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpq zzbpqVarZzf9 = zzbpp.zzf(parcel.readStrongBinder());
                int i20 = parcel.readInt();
                zzble zzbleVarZzc = zzbld.zzc(parcel.readStrongBinder());
                zzayv.zzd(parcel);
                zzblh zzblhVarZzl = zzl(iObjectWrapperAsInterface17, zzbpqVarZzf9, i20, zzbleVarZzc);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzblhVarZzl);
                return true;
            case 17:
                IObjectWrapper iObjectWrapperAsInterface18 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpq zzbpqVarZzf10 = zzbpp.zzf(parcel.readStrongBinder());
                int i21 = parcel.readInt();
                zzayv.zzd(parcel);
                zzdw zzdwVarZzi = zzi(iObjectWrapperAsInterface18, zzbpqVarZzf10, i21);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzdwVarZzi);
                return true;
            case 18:
                IObjectWrapper iObjectWrapperAsInterface19 = IObjectWrapper.Stub.asInterface(parcel.readStrongBinder());
                zzbpq zzbpqVarZzf11 = zzbpp.zzf(parcel.readStrongBinder());
                int i22 = parcel.readInt();
                zzayv.zzd(parcel);
                zzck zzckVarZzg = zzg(iObjectWrapperAsInterface19, zzbpqVarZzf11, i22);
                parcel2.writeNoException();
                zzayv.zzg(parcel2, zzckVarZzg);
                return true;
            default:
                return false;
        }
    }
}
