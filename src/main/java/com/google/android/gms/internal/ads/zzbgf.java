package com.google.android.gms.internal.ads;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

/* JADX INFO: loaded from: classes2.dex */
public final class zzbgf implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final /* bridge */ /* synthetic */ Object createFromParcel(Parcel parcel) {
        int iValidateObjectHeader = SafeParcelReader.validateObjectHeader(parcel);
        int i7 = 0;
        boolean z3 = false;
        int i9 = 0;
        boolean z7 = false;
        int i10 = 0;
        boolean z10 = false;
        int i11 = 0;
        int i12 = 0;
        boolean z11 = false;
        int i13 = 0;
        com.google.android.gms.ads.internal.client.zzgc zzgcVar = null;
        while (parcel.dataPosition() < iValidateObjectHeader) {
            int header = SafeParcelReader.readHeader(parcel);
            switch (SafeParcelReader.getFieldId(header)) {
                case 1:
                    i7 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 2:
                    z3 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 3:
                    i9 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 4:
                    z7 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 5:
                    i10 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 6:
                    zzgcVar = (com.google.android.gms.ads.internal.client.zzgc) SafeParcelReader.createParcelable(parcel, header, com.google.android.gms.ads.internal.client.zzgc.CREATOR);
                    break;
                case 7:
                    z10 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 8:
                    i11 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 9:
                    i12 = SafeParcelReader.readInt(parcel, header);
                    break;
                case 10:
                    z11 = SafeParcelReader.readBoolean(parcel, header);
                    break;
                case 11:
                    i13 = SafeParcelReader.readInt(parcel, header);
                    break;
                default:
                    SafeParcelReader.skipUnknownField(parcel, header);
                    break;
            }
        }
        SafeParcelReader.ensureAtEnd(parcel, iValidateObjectHeader);
        return new zzbge(i7, z3, i9, z7, i10, zzgcVar, z10, i11, i12, z11, i13);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i7) {
        return new zzbge[i7];
    }
}
