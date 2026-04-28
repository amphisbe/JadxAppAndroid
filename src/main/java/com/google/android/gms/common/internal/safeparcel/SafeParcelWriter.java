package com.google.android.gms.common.internal.safeparcel;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import androidx.annotation.NonNull;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class SafeParcelWriter {
    private SafeParcelWriter() {
    }

    public static int beginObjectHeader(@NonNull Parcel parcel) {
        return zza(parcel, 20293);
    }

    public static void finishObjectHeader(@NonNull Parcel parcel, int i7) {
        zzb(parcel, i7);
    }

    public static void writeBigDecimal(@NonNull Parcel parcel, int i7, @NonNull BigDecimal bigDecimal, boolean z3) {
        if (bigDecimal == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            parcel.writeInt(bigDecimal.scale());
            zzb(parcel, iZza);
        }
    }

    public static void writeBigDecimalArray(@NonNull Parcel parcel, int i7, @NonNull BigDecimal[] bigDecimalArr, boolean z3) {
        if (bigDecimalArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int length = bigDecimalArr.length;
        parcel.writeInt(length);
        for (int i9 = 0; i9 < length; i9++) {
            parcel.writeByteArray(bigDecimalArr[i9].unscaledValue().toByteArray());
            parcel.writeInt(bigDecimalArr[i9].scale());
        }
        zzb(parcel, iZza);
    }

    public static void writeBigInteger(@NonNull Parcel parcel, int i7, @NonNull BigInteger bigInteger, boolean z3) {
        if (bigInteger == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeByteArray(bigInteger.toByteArray());
            zzb(parcel, iZza);
        }
    }

    public static void writeBigIntegerArray(@NonNull Parcel parcel, int i7, @NonNull BigInteger[] bigIntegerArr, boolean z3) {
        if (bigIntegerArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        parcel.writeInt(bigIntegerArr.length);
        for (BigInteger bigInteger : bigIntegerArr) {
            parcel.writeByteArray(bigInteger.toByteArray());
        }
        zzb(parcel, iZza);
    }

    public static void writeBoolean(@NonNull Parcel parcel, int i7, boolean z3) {
        zzc(parcel, i7, 4);
        parcel.writeInt(z3 ? 1 : 0);
    }

    public static void writeBooleanArray(@NonNull Parcel parcel, int i7, @NonNull boolean[] zArr, boolean z3) {
        if (zArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeBooleanArray(zArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeBooleanList(@NonNull Parcel parcel, int i7, @NonNull List<Boolean> list, boolean z3) {
        if (list == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(list.get(i9).booleanValue() ? 1 : 0);
        }
        zzb(parcel, iZza);
    }

    public static void writeBooleanObject(@NonNull Parcel parcel, int i7, @NonNull Boolean bool, boolean z3) {
        if (bool != null) {
            zzc(parcel, i7, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else if (z3) {
            zzc(parcel, i7, 0);
        }
    }

    public static void writeBundle(@NonNull Parcel parcel, int i7, @NonNull Bundle bundle, boolean z3) {
        if (bundle == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeBundle(bundle);
            zzb(parcel, iZza);
        }
    }

    public static void writeByte(@NonNull Parcel parcel, int i7, byte b8) {
        zzc(parcel, i7, 4);
        parcel.writeInt(b8);
    }

    public static void writeByteArray(@NonNull Parcel parcel, int i7, @NonNull byte[] bArr, boolean z3) {
        if (bArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeByteArray(bArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeByteArrayArray(@NonNull Parcel parcel, int i7, @NonNull byte[][] bArr, boolean z3) {
        if (bArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        parcel.writeInt(bArr.length);
        for (byte[] bArr2 : bArr) {
            parcel.writeByteArray(bArr2);
        }
        zzb(parcel, iZza);
    }

    public static void writeByteArraySparseArray(@NonNull Parcel parcel, int i7, @NonNull SparseArray<byte[]> sparseArray, boolean z3) {
        if (sparseArray == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(sparseArray.keyAt(i9));
            parcel.writeByteArray(sparseArray.valueAt(i9));
        }
        zzb(parcel, iZza);
    }

    public static void writeChar(@NonNull Parcel parcel, int i7, char c5) {
        zzc(parcel, i7, 4);
        parcel.writeInt(c5);
    }

    public static void writeCharArray(@NonNull Parcel parcel, int i7, @NonNull char[] cArr, boolean z3) {
        if (cArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeCharArray(cArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeDouble(@NonNull Parcel parcel, int i7, double d9) {
        zzc(parcel, i7, 8);
        parcel.writeDouble(d9);
    }

    public static void writeDoubleArray(@NonNull Parcel parcel, int i7, @NonNull double[] dArr, boolean z3) {
        if (dArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeDoubleArray(dArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeDoubleList(@NonNull Parcel parcel, int i7, @NonNull List<Double> list, boolean z3) {
        if (list == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeDouble(list.get(i9).doubleValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeDoubleObject(@NonNull Parcel parcel, int i7, @NonNull Double d9, boolean z3) {
        if (d9 != null) {
            zzc(parcel, i7, 8);
            parcel.writeDouble(d9.doubleValue());
        } else if (z3) {
            zzc(parcel, i7, 0);
        }
    }

    public static void writeDoubleSparseArray(@NonNull Parcel parcel, int i7, @NonNull SparseArray<Double> sparseArray, boolean z3) {
        if (sparseArray == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(sparseArray.keyAt(i9));
            parcel.writeDouble(sparseArray.valueAt(i9).doubleValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeFloat(@NonNull Parcel parcel, int i7, float f5) {
        zzc(parcel, i7, 4);
        parcel.writeFloat(f5);
    }

    public static void writeFloatArray(@NonNull Parcel parcel, int i7, @NonNull float[] fArr, boolean z3) {
        if (fArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeFloatArray(fArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeFloatList(@NonNull Parcel parcel, int i7, @NonNull List<Float> list, boolean z3) {
        if (list == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeFloat(list.get(i9).floatValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeFloatObject(@NonNull Parcel parcel, int i7, @NonNull Float f5, boolean z3) {
        if (f5 != null) {
            zzc(parcel, i7, 4);
            parcel.writeFloat(f5.floatValue());
        } else if (z3) {
            zzc(parcel, i7, 0);
        }
    }

    public static void writeFloatSparseArray(@NonNull Parcel parcel, int i7, @NonNull SparseArray<Float> sparseArray, boolean z3) {
        if (sparseArray == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(sparseArray.keyAt(i9));
            parcel.writeFloat(sparseArray.valueAt(i9).floatValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeIBinder(@NonNull Parcel parcel, int i7, @NonNull IBinder iBinder, boolean z3) {
        if (iBinder == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeStrongBinder(iBinder);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderArray(@NonNull Parcel parcel, int i7, @NonNull IBinder[] iBinderArr, boolean z3) {
        if (iBinderArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeBinderArray(iBinderArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderList(@NonNull Parcel parcel, int i7, @NonNull List<IBinder> list, boolean z3) {
        if (list == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeBinderList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeIBinderSparseArray(@NonNull Parcel parcel, int i7, @NonNull SparseArray<IBinder> sparseArray, boolean z3) {
        if (sparseArray == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(sparseArray.keyAt(i9));
            parcel.writeStrongBinder(sparseArray.valueAt(i9));
        }
        zzb(parcel, iZza);
    }

    public static void writeInt(@NonNull Parcel parcel, int i7, int i9) {
        zzc(parcel, i7, 4);
        parcel.writeInt(i9);
    }

    public static void writeIntArray(@NonNull Parcel parcel, int i7, @NonNull int[] iArr, boolean z3) {
        if (iArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeIntArray(iArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeIntegerList(@NonNull Parcel parcel, int i7, @NonNull List<Integer> list, boolean z3) {
        if (list == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(list.get(i9).intValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeIntegerObject(@NonNull Parcel parcel, int i7, @NonNull Integer num, boolean z3) {
        if (num != null) {
            zzc(parcel, i7, 4);
            parcel.writeInt(num.intValue());
        } else if (z3) {
            zzc(parcel, i7, 0);
        }
    }

    public static void writeList(@NonNull Parcel parcel, int i7, @NonNull List list, boolean z3) {
        if (list == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeLong(@NonNull Parcel parcel, int i7, long j) {
        zzc(parcel, i7, 8);
        parcel.writeLong(j);
    }

    public static void writeLongArray(@NonNull Parcel parcel, int i7, @NonNull long[] jArr, boolean z3) {
        if (jArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeLongArray(jArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeLongList(@NonNull Parcel parcel, int i7, @NonNull List<Long> list, boolean z3) {
        if (list == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeLong(list.get(i9).longValue());
        }
        zzb(parcel, iZza);
    }

    public static void writeLongObject(@NonNull Parcel parcel, int i7, @NonNull Long l9, boolean z3) {
        if (l9 != null) {
            zzc(parcel, i7, 8);
            parcel.writeLong(l9.longValue());
        } else if (z3) {
            zzc(parcel, i7, 0);
        }
    }

    public static void writeParcel(@NonNull Parcel parcel, int i7, @NonNull Parcel parcel2, boolean z3) {
        if (parcel2 == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            zzb(parcel, iZza);
        }
    }

    public static void writeParcelArray(@NonNull Parcel parcel, int i7, @NonNull Parcel[] parcelArr, boolean z3) {
        if (parcelArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        parcel.writeInt(parcelArr.length);
        for (Parcel parcel2 : parcelArr) {
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelList(@NonNull Parcel parcel, int i7, @NonNull List<Parcel> list, boolean z3) {
        if (list == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            Parcel parcel2 = list.get(i9);
            if (parcel2 != null) {
                parcel.writeInt(parcel2.dataSize());
                parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelSparseArray(@NonNull Parcel parcel, int i7, @NonNull SparseArray<Parcel> sparseArray, boolean z3) {
        if (sparseArray == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(sparseArray.keyAt(i9));
            Parcel parcelValueAt = sparseArray.valueAt(i9);
            if (parcelValueAt != null) {
                parcel.writeInt(parcelValueAt.dataSize());
                parcel.appendFrom(parcelValueAt, 0, parcelValueAt.dataSize());
            } else {
                parcel.writeInt(0);
            }
        }
        zzb(parcel, iZza);
    }

    public static void writeParcelable(@NonNull Parcel parcel, int i7, @NonNull Parcelable parcelable, int i9, boolean z3) {
        if (parcelable == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcelable.writeToParcel(parcel, i9);
            zzb(parcel, iZza);
        }
    }

    public static void writePendingIntent(@NonNull Parcel parcel, int i7, @NonNull PendingIntent pendingIntent, boolean z3) {
        if (pendingIntent == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            PendingIntent.writePendingIntentOrNullToParcel(pendingIntent, parcel);
            zzb(parcel, iZza);
        }
    }

    public static void writeShort(@NonNull Parcel parcel, int i7, short s3) {
        zzc(parcel, i7, 4);
        parcel.writeInt(s3);
    }

    public static void writeSparseBooleanArray(@NonNull Parcel parcel, int i7, @NonNull SparseBooleanArray sparseBooleanArray, boolean z3) {
        if (sparseBooleanArray == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeSparseBooleanArray(sparseBooleanArray);
            zzb(parcel, iZza);
        }
    }

    public static void writeSparseIntArray(@NonNull Parcel parcel, int i7, @NonNull SparseIntArray sparseIntArray, boolean z3) {
        if (sparseIntArray == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = sparseIntArray.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(sparseIntArray.keyAt(i9));
            parcel.writeInt(sparseIntArray.valueAt(i9));
        }
        zzb(parcel, iZza);
    }

    public static void writeSparseLongArray(@NonNull Parcel parcel, int i7, @NonNull SparseLongArray sparseLongArray, boolean z3) {
        if (sparseLongArray == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = sparseLongArray.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(sparseLongArray.keyAt(i9));
            parcel.writeLong(sparseLongArray.valueAt(i9));
        }
        zzb(parcel, iZza);
    }

    public static void writeString(@NonNull Parcel parcel, int i7, @NonNull String str, boolean z3) {
        if (str == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeString(str);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringArray(@NonNull Parcel parcel, int i7, @NonNull String[] strArr, boolean z3) {
        if (strArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeStringArray(strArr);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringList(@NonNull Parcel parcel, int i7, @NonNull List<String> list, boolean z3) {
        if (list == null) {
            if (z3) {
                zzc(parcel, i7, 0);
            }
        } else {
            int iZza = zza(parcel, i7);
            parcel.writeStringList(list);
            zzb(parcel, iZza);
        }
    }

    public static void writeStringSparseArray(@NonNull Parcel parcel, int i7, @NonNull SparseArray<String> sparseArray, boolean z3) {
        if (sparseArray == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(sparseArray.keyAt(i9));
            parcel.writeString(sparseArray.valueAt(i9));
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedArray(@NonNull Parcel parcel, int i7, @NonNull T[] tArr, int i9, boolean z3) {
        if (tArr == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        parcel.writeInt(tArr.length);
        for (T t10 : tArr) {
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, t10, i9);
            }
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedList(@NonNull Parcel parcel, int i7, @NonNull List<T> list, boolean z3) {
        if (list == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = list.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            T t10 = list.get(i9);
            if (t10 == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, t10, 0);
            }
        }
        zzb(parcel, iZza);
    }

    public static <T extends Parcelable> void writeTypedSparseArray(@NonNull Parcel parcel, int i7, @NonNull SparseArray<T> sparseArray, boolean z3) {
        if (sparseArray == null) {
            if (z3) {
                zzc(parcel, i7, 0);
                return;
            }
            return;
        }
        int iZza = zza(parcel, i7);
        int size = sparseArray.size();
        parcel.writeInt(size);
        for (int i9 = 0; i9 < size; i9++) {
            parcel.writeInt(sparseArray.keyAt(i9));
            T tValueAt = sparseArray.valueAt(i9);
            if (tValueAt == null) {
                parcel.writeInt(0);
            } else {
                zzd(parcel, tValueAt, 0);
            }
        }
        zzb(parcel, iZza);
    }

    private static int zza(Parcel parcel, int i7) {
        parcel.writeInt(i7 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    private static void zzb(Parcel parcel, int i7) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i7 - 4);
        parcel.writeInt(iDataPosition - i7);
        parcel.setDataPosition(iDataPosition);
    }

    private static void zzc(Parcel parcel, int i7, int i9) {
        parcel.writeInt(i7 | (i9 << 16));
    }

    private static void zzd(Parcel parcel, Parcelable parcelable, int i7) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        parcelable.writeToParcel(parcel, i7);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }
}
