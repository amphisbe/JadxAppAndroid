package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgxh;
import com.google.android.gms.internal.ads.zzgxi;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgxh<MessageType extends zzgxi<MessageType, BuilderType>, BuilderType extends zzgxh<MessageType, BuilderType>> implements zzhar {
    private String zza(String str) {
        return AbstractC4549a.i("Reading ", getClass().getName(), " from a ", str, " threw an IOException (should never happen).");
    }

    private static <T> void zzb(Iterable<T> iterable, List<? super T> list) {
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof zzhbd) {
                ((zzhbd) list).zze(list.size() + size);
            }
        }
        int size2 = list.size();
        if (!(iterable instanceof List) || !(iterable instanceof RandomAccess)) {
            for (Object obj : iterable) {
                if (obj == null) {
                    zzc(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        List list2 = (List) iterable;
        int size3 = list2.size();
        for (int i7 = 0; i7 < size3; i7++) {
            A.a aVar = (Object) list2.get(i7);
            if (aVar == null) {
                zzc(list, size2);
            }
            list.add(aVar);
        }
    }

    public static zzhbw zzbb(zzhas zzhasVar) {
        return new zzhbw(zzhasVar);
    }

    @Deprecated
    public static <T> void zzbc(Iterable<T> iterable, Collection<? super T> collection) {
        zzbd(iterable, (List) collection);
    }

    public static <T> void zzbd(Iterable<T> iterable, List<? super T> list) {
        byte[] bArr = zzgzu.zzb;
        iterable.getClass();
        if (!(iterable instanceof zzhae)) {
            if (iterable instanceof zzhbb) {
                list.addAll((Collection) iterable);
                return;
            } else {
                zzb(iterable, list);
                return;
            }
        }
        List listZza = ((zzhae) iterable).zza();
        zzhae zzhaeVar = (zzhae) list;
        int size = list.size();
        for (Object obj : listZza) {
            if (obj == null) {
                String strE = AbstractC4549a.e(zzhaeVar.size() - size, "Element at index ", " is null.");
                int size2 = zzhaeVar.size();
                while (true) {
                    size2--;
                    if (size2 < size) {
                        throw new NullPointerException(strE);
                    }
                    zzhaeVar.remove(size2);
                }
            } else if (obj instanceof zzgxz) {
                zzhaeVar.zzb();
            } else if (obj instanceof byte[]) {
                byte[] bArr2 = (byte[]) obj;
                zzgxz.zzv(bArr2, 0, bArr2.length);
                zzhaeVar.zzb();
            } else {
                zzhaeVar.add((String) obj);
            }
        }
    }

    private static void zzc(List<?> list, int i7) {
        String strE = AbstractC4549a.e(list.size() - i7, "Element at index ", " is null.");
        int size = list.size();
        while (true) {
            size--;
            if (size < i7) {
                throw new NullPointerException(strE);
            }
            list.remove(size);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzaC, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public abstract BuilderType zzaP();

    public abstract BuilderType zzaD(MessageType messagetype);

    public BuilderType zzaE(zzgxz zzgxzVar) throws zzgzw {
        try {
            zzgyf zzgyfVarZzl = zzgxzVar.zzl();
            zzaR(zzgyfVarZzl);
            zzgyfVarZzl.zzy(0);
            return this;
        } catch (zzgzw e2) {
            throw e2;
        } catch (IOException e10) {
            throw new RuntimeException(zza("ByteString"), e10);
        }
    }

    /* JADX INFO: renamed from: zzaF, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaR(zzgyf zzgyfVar) throws IOException {
        int i7 = zzgyr.zzb;
        int i9 = zzhbc.zza;
        return (BuilderType) zzaW(zzgyfVar, zzgyr.zza);
    }

    /* JADX INFO: renamed from: zzaG, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaS(zzhas zzhasVar) {
        if (zzbt().getClass().isInstance(zzhasVar)) {
            return (BuilderType) zzaD((zzgxi) zzhasVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    public BuilderType zzaH(InputStream inputStream) throws IOException {
        zzgyf zzgyfVarZzG = zzgyf.zzG(inputStream, 4096);
        zzaR(zzgyfVarZzG);
        zzgyfVarZzG.zzy(0);
        return this;
    }

    /* JADX INFO: renamed from: zzaI, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaU(byte[] bArr) throws zzgzw {
        return (BuilderType) zzaZ(bArr, 0, bArr.length);
    }

    public BuilderType zzaJ(zzgxz zzgxzVar, zzgyr zzgyrVar) throws zzgzw {
        try {
            zzgyf zzgyfVarZzl = zzgxzVar.zzl();
            zzaW(zzgyfVarZzl, zzgyrVar);
            zzgyfVarZzl.zzy(0);
            return this;
        } catch (zzgzw e2) {
            throw e2;
        } catch (IOException e10) {
            throw new RuntimeException(zza("ByteString"), e10);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzaK, reason: merged with bridge method [inline-methods] */
    public abstract BuilderType zzaW(zzgyf zzgyfVar, zzgyr zzgyrVar) throws IOException;

    public BuilderType zzaL(InputStream inputStream, zzgyr zzgyrVar) throws IOException {
        zzgyf zzgyfVarZzG = zzgyf.zzG(inputStream, 4096);
        zzaW(zzgyfVarZzG, zzgyrVar);
        zzgyfVarZzG.zzy(0);
        return this;
    }

    /* JADX INFO: renamed from: zzaM, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaY(byte[] bArr, zzgyr zzgyrVar) throws zzgzw {
        return (BuilderType) zzba(bArr, 0, bArr.length, zzgyrVar);
    }

    @Override // 
    /* JADX INFO: renamed from: zzaN, reason: merged with bridge method [inline-methods] */
    public BuilderType zzaZ(byte[] bArr, int i7, int i9) throws zzgzw {
        try {
            zzgyf zzgyfVarZzH = zzgyf.zzH(bArr, i7, i9, false);
            zzaR(zzgyfVarZzH);
            zzgyfVarZzH.zzy(0);
            return this;
        } catch (zzgzw e2) {
            throw e2;
        } catch (IOException e10) {
            throw new RuntimeException(zza("byte array"), e10);
        }
    }

    @Override // 
    /* JADX INFO: renamed from: zzaO, reason: merged with bridge method [inline-methods] */
    public BuilderType zzba(byte[] bArr, int i7, int i9, zzgyr zzgyrVar) throws zzgzw {
        try {
            zzgyf zzgyfVarZzH = zzgyf.zzH(bArr, i7, i9, false);
            zzaW(zzgyfVarZzH, zzgyrVar);
            zzgyfVarZzH.zzy(0);
            return this;
        } catch (zzgzw e2) {
            throw e2;
        } catch (IOException e10) {
            throw new RuntimeException(zza("byte array"), e10);
        }
    }

    public /* bridge */ /* synthetic */ zzhar zzaQ(zzgxz zzgxzVar) throws zzgzw {
        zzaE(zzgxzVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhar zzaT(InputStream inputStream) throws IOException {
        zzaH(inputStream);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhar zzaV(zzgxz zzgxzVar, zzgyr zzgyrVar) throws zzgzw {
        zzaJ(zzgxzVar, zzgyrVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zzhar zzaX(InputStream inputStream, zzgyr zzgyrVar) throws IOException {
        zzaL(inputStream, zzgyrVar);
        return this;
    }

    public boolean zzbe(InputStream inputStream) throws IOException {
        int i7 = zzgyr.zzb;
        int i9 = zzhbc.zza;
        return zzbf(inputStream, zzgyr.zza);
    }

    public boolean zzbf(InputStream inputStream, zzgyr zzgyrVar) throws IOException {
        int i7 = inputStream.read();
        if (i7 == -1) {
            return false;
        }
        zzaL(new zzgxg(inputStream, zzgyf.zzE(i7, inputStream)), zzgyrVar);
        return true;
    }
}
