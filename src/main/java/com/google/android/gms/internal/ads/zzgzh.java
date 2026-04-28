package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgzb;
import com.google.android.gms.internal.ads.zzgzh;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import m.AbstractC3879d;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes2.dex */
public abstract class zzgzh<MessageType extends zzgzh<MessageType, BuilderType>, BuilderType extends zzgzb<MessageType, BuilderType>> extends zzgxi<MessageType, BuilderType> {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static Map<Class<?>, zzgzh<?, ?>> zzc = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzd = -1;
    protected zzhby zzt = zzhby.zzc();

    public static zzgzj zzbA() {
        return zzgxp.zzd();
    }

    public static zzgzj zzbB(zzgzj zzgzjVar) {
        int size = zzgzjVar.size();
        return zzgzjVar.zzf(size + size);
    }

    public static zzgzk zzbC() {
        return zzgyo.zze();
    }

    public static zzgzk zzbD(zzgzk zzgzkVar) {
        int size = zzgzkVar.size();
        return zzgzkVar.zzf(size + size);
    }

    public static zzgzo zzbE() {
        return zzgyy.zze();
    }

    public static zzgzo zzbF(zzgzo zzgzoVar) {
        int size = zzgzoVar.size();
        return zzgzoVar.zzf(size + size);
    }

    public static zzgzp zzbG() {
        return zzgzi.zzg();
    }

    public static zzgzp zzbH(zzgzp zzgzpVar) {
        int size = zzgzpVar.size();
        return zzgzpVar.zzf(size + size);
    }

    public static zzgzs zzbI() {
        return zzhah.zzh();
    }

    public static zzgzs zzbJ(zzgzs zzgzsVar) {
        int size = zzgzsVar.size();
        return zzgzsVar.zzf(size + size);
    }

    public static <E> zzgzt<E> zzbK() {
        return zzhbd.zzd();
    }

    public static <E> zzgzt<E> zzbL(zzgzt<E> zzgztVar) {
        int size = zzgztVar.size();
        return zzgztVar.zzf(size + size);
    }

    public static Object zzbP(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e2) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e2);
        } catch (InvocationTargetException e10) {
            Throwable cause = e10.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    public static Object zzbQ(zzhas zzhasVar, String str, Object[] objArr) {
        return new zzhbe(zzhasVar, str, objArr);
    }

    public static Method zzbR(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e2) {
            throw new RuntimeException(AbstractC4549a.i("Generated message class \"", cls.getName(), "\" missing method \"", str, "\"."), e2);
        }
    }

    public static <T extends zzgzh> void zzbZ(Class<T> cls, T t10) {
        t10.zzbV();
        zzc.put(cls, t10);
    }

    public static <ContainingType extends zzhas, Type> zzgzf<ContainingType, Type> zzbe(ContainingType containingtype, zzhas zzhasVar, zzgzm zzgzmVar, int i7, zzhck zzhckVar, boolean z3, Class cls) {
        return new zzgzf<>(containingtype, zzhbd.zzd(), zzhasVar, new zzgze(zzgzmVar, i7, zzhckVar, true, z3), cls);
    }

    public static <ContainingType extends zzhas, Type> zzgzf<ContainingType, Type> zzbf(ContainingType containingtype, Type type, zzhas zzhasVar, zzgzm zzgzmVar, int i7, zzhck zzhckVar, Class cls) {
        return new zzgzf<>(containingtype, type, zzhasVar, new zzgze(zzgzmVar, i7, zzhckVar, false, false), cls);
    }

    public static <T extends zzgzh> T zzbh(Class<T> cls) {
        zzgzh<?, ?> zzgzhVarZzbt = zzc.get(cls);
        if (zzgzhVarZzbt == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzgzhVarZzbt = zzc.get(cls);
            } catch (ClassNotFoundException e2) {
                throw new IllegalStateException("Class initialization cannot fail.", e2);
            }
        }
        if (zzgzhVarZzbt == null) {
            zzgzhVarZzbt = ((zzgzh) zzhce.zzg(cls)).zzbt();
            if (zzgzhVarZzbt == null) {
                throw new IllegalStateException();
            }
            zzc.put(cls, zzgzhVarZzbt);
        }
        return zzgzhVarZzbt;
    }

    public static <T extends zzgzh<T, ?>> T zzbk(T t10, InputStream inputStream) throws zzgzw {
        int i7 = zzgyr.zzb;
        int i9 = zzhbc.zza;
        T t11 = (T) zzg(t10, inputStream, zzgyr.zza);
        zzf(t11);
        return t11;
    }

    public static <T extends zzgzh<T, ?>> T zzbl(T t10, InputStream inputStream, zzgyr zzgyrVar) throws zzgzw {
        T t11 = (T) zzg(t10, inputStream, zzgyrVar);
        zzf(t11);
        return t11;
    }

    public static <T extends zzgzh<T, ?>> T zzbm(T t10, zzgxz zzgxzVar) throws zzgzw {
        int i7 = zzgyr.zzb;
        int i9 = zzhbc.zza;
        T t11 = (T) zzbr(t10, zzgxzVar, zzgyr.zza);
        zzf(t11);
        return t11;
    }

    public static <T extends zzgzh<T, ?>> T zzbn(T t10, zzgyf zzgyfVar) throws zzgzw {
        int i7 = zzgyr.zzb;
        int i9 = zzhbc.zza;
        return (T) zzbs(t10, zzgyfVar, zzgyr.zza);
    }

    public static <T extends zzgzh<T, ?>> T zzbo(T t10, InputStream inputStream) throws zzgzw {
        zzgyf zzgyfVarZzG = zzgyf.zzG(inputStream, 4096);
        int i7 = zzgyr.zzb;
        int i9 = zzhbc.zza;
        T t11 = (T) zzbz(t10, zzgyfVarZzG, zzgyr.zza);
        zzf(t11);
        return t11;
    }

    public static <T extends zzgzh<T, ?>> T zzbp(T t10, ByteBuffer byteBuffer) throws zzgzw {
        int i7 = zzgyr.zzb;
        int i9 = zzhbc.zza;
        return (T) zzbv(t10, byteBuffer, zzgyr.zza);
    }

    public static <T extends zzgzh<T, ?>> T zzbq(T t10, byte[] bArr) throws zzgzw {
        int length = bArr.length;
        int i7 = zzgyr.zzb;
        int i9 = zzhbc.zza;
        T t11 = (T) zzi(t10, bArr, 0, length, zzgyr.zza);
        zzf(t11);
        return t11;
    }

    public static <T extends zzgzh<T, ?>> T zzbr(T t10, zzgxz zzgxzVar, zzgyr zzgyrVar) throws zzgzw {
        T t11 = (T) zzh(t10, zzgxzVar, zzgyrVar);
        zzf(t11);
        return t11;
    }

    public static <T extends zzgzh<T, ?>> T zzbs(T t10, zzgyf zzgyfVar, zzgyr zzgyrVar) throws zzgzw {
        T t11 = (T) zzbz(t10, zzgyfVar, zzgyrVar);
        zzf(t11);
        return t11;
    }

    public static <T extends zzgzh<T, ?>> T zzbu(T t10, InputStream inputStream, zzgyr zzgyrVar) throws zzgzw {
        T t11 = (T) zzbz(t10, zzgyf.zzG(inputStream, 4096), zzgyrVar);
        zzf(t11);
        return t11;
    }

    public static <T extends zzgzh<T, ?>> T zzbv(T t10, ByteBuffer byteBuffer, zzgyr zzgyrVar) throws zzgzw {
        zzgyf zzgyfVarZzH;
        boolean z3 = false;
        if (byteBuffer.hasArray()) {
            zzgyfVarZzH = zzgyf.zzH(byteBuffer.array(), byteBuffer.position() + byteBuffer.arrayOffset(), byteBuffer.remaining(), false);
        } else if (byteBuffer.isDirect() && zzhce.zzB()) {
            zzgyfVarZzH = new zzgyd(byteBuffer, z3, null);
        } else {
            int iRemaining = byteBuffer.remaining();
            byte[] bArr = new byte[iRemaining];
            byteBuffer.duplicate().get(bArr);
            zzgyfVarZzH = zzgyf.zzH(bArr, 0, iRemaining, true);
        }
        T t11 = (T) zzbs(t10, zzgyfVarZzH, zzgyrVar);
        zzf(t11);
        return t11;
    }

    public static <T extends zzgzh<T, ?>> T zzbx(T t10, byte[] bArr, zzgyr zzgyrVar) throws zzgzw {
        T t11 = (T) zzi(t10, bArr, 0, bArr.length, zzgyrVar);
        zzf(t11);
        return t11;
    }

    public static <T extends zzgzh<T, ?>> T zzby(T t10, zzgyf zzgyfVar) throws zzgzw {
        int i7 = zzgyr.zzb;
        int i9 = zzhbc.zza;
        return (T) zzbz(t10, zzgyfVar, zzgyr.zza);
    }

    public static <T extends zzgzh<T, ?>> T zzbz(T t10, zzgyf zzgyfVar, zzgyr zzgyrVar) throws zzgzw {
        T t11 = (T) t10.zzbj();
        try {
            zzhbl zzhblVarZzb = zzhbc.zza().zzb(t11.getClass());
            zzhblVarZzb.zzh(t11, zzgyg.zzq(zzgyfVar), zzgyrVar);
            zzhblVarZzb.zzf(t11);
            return t11;
        } catch (zzgzw e2) {
            if (e2.zzb()) {
                throw new zzgzw(e2);
            }
            throw e2;
        } catch (zzhbw e10) {
            throw e10.zza();
        } catch (IOException e11) {
            if (e11.getCause() instanceof zzgzw) {
                throw ((zzgzw) e11.getCause());
            }
            throw new zzgzw(e11);
        } catch (RuntimeException e12) {
            if (e12.getCause() instanceof zzgzw) {
                throw ((zzgzw) e12.getCause());
            }
            throw e12;
        }
    }

    private int zzc(zzhbl<?> zzhblVar) {
        if (zzhblVar != null) {
            return zzhblVar.zza(this);
        }
        return zzhbc.zza().zzb(getClass()).zza(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends zzgzd<MessageType, BuilderType>, BuilderType, T> zzgzf<MessageType, T> zzd(zzgyp<MessageType, T> zzgypVar) {
        return (zzgzf) zzgypVar;
    }

    private static <T extends zzgzh<T, ?>> T zzf(T t10) throws zzgzw {
        if (t10 == null || t10.zzbw()) {
            return t10;
        }
        throw t10.zzaP().zza();
    }

    private static <T extends zzgzh<T, ?>> T zzg(T t10, InputStream inputStream, zzgyr zzgyrVar) throws zzgzw {
        try {
            int i7 = inputStream.read();
            if (i7 == -1) {
                return null;
            }
            zzgyf zzgyfVarZzG = zzgyf.zzG(new zzgxg(inputStream, zzgyf.zzE(i7, inputStream)), 4096);
            T t11 = (T) zzbz(t10, zzgyfVarZzG, zzgyrVar);
            zzgyfVarZzG.zzy(0);
            return t11;
        } catch (zzgzw e2) {
            if (e2.zzb()) {
                throw new zzgzw(e2);
            }
            throw e2;
        } catch (IOException e10) {
            throw new zzgzw(e10);
        }
    }

    private static <T extends zzgzh<T, ?>> T zzh(T t10, zzgxz zzgxzVar, zzgyr zzgyrVar) throws zzgzw {
        zzgyf zzgyfVarZzl = zzgxzVar.zzl();
        T t11 = (T) zzbz(t10, zzgyfVarZzl, zzgyrVar);
        zzgyfVarZzl.zzy(0);
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends zzgzh<T, ?>> T zzi(T t10, byte[] bArr, int i7, int i9, zzgyr zzgyrVar) throws zzgzw {
        if (i9 == 0) {
            return t10;
        }
        T t11 = (T) t10.zzbj();
        try {
            zzhbl zzhblVarZzb = zzhbc.zza().zzb(t11.getClass());
            zzhblVarZzb.zzi(t11, bArr, i7, i7 + i9, new zzgxn(zzgyrVar));
            zzhblVarZzb.zzf(t11);
            return t11;
        } catch (zzgzw e2) {
            if (e2.zzb()) {
                throw new zzgzw(e2);
            }
            throw e2;
        } catch (zzhbw e10) {
            throw e10.zza();
        } catch (IOException e11) {
            if (e11.getCause() instanceof zzgzw) {
                throw ((zzgzw) e11.getCause());
            }
            throw new zzgzw(e11);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzgzw("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private void zzj() {
        if (this.zzt == zzhby.zzc()) {
            this.zzt = zzhby.zzf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends zzgzh<T, ?>> boolean zzk(T t10, boolean z3) {
        byte bByteValue = ((Byte) t10.zzdd(zzgzg.GET_MEMOIZED_IS_INITIALIZED, null, null)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = zzhbc.zza().zzb(t10.getClass()).zzl(t10);
        if (z3) {
            t10.zzdd(zzgzg.SET_MEMOIZED_IS_INITIALIZED, true != zZzl ? null : t10, null);
        }
        return zZzl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzhbc.zza().zzb(getClass()).zzk(this, (zzgzh) obj);
    }

    public int hashCode() {
        if (zzcd()) {
            return zzaW();
        }
        if (zzcc()) {
            zzca(zzaW());
        }
        return zzaX();
    }

    public String toString() {
        return zzhau.zza(this, super.toString());
    }

    @Override // com.google.android.gms.internal.ads.zzgxi
    public int zzaL() {
        return this.zzd & Integer.MAX_VALUE;
    }

    @Override // com.google.android.gms.internal.ads.zzgxi
    public int zzaM(zzhbl zzhblVar) {
        if (zzcd()) {
            int iZzc = zzc(zzhblVar);
            if (iZzc >= 0) {
                return iZzc;
            }
            throw new IllegalStateException(AbstractC3879d.k(iZzc, "serialized size must be non-negative, was "));
        }
        if (zzaL() != Integer.MAX_VALUE) {
            return zzaL();
        }
        int iZzc2 = zzc(zzhblVar);
        zzaS(iZzc2);
        return iZzc2;
    }

    @Override // com.google.android.gms.internal.ads.zzgxi
    public zzhax zzaO() {
        throw new UnsupportedOperationException("Lite does not support the mutable API.");
    }

    @Override // com.google.android.gms.internal.ads.zzgxi
    public void zzaS(int i7) {
        if (i7 < 0) {
            throw new IllegalStateException(AbstractC3879d.k(i7, "serialized size must be non-negative, was "));
        }
        this.zzd = i7 | (this.zzd & Integer.MIN_VALUE);
    }

    public int zzaW() {
        return zzhbc.zza().zzb(getClass()).zzb(this);
    }

    public int zzaX() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzhas
    public int zzaY() {
        return zzaM(null);
    }

    public final <MessageType2 extends zzgzh<MessageType2, BuilderType2>, BuilderType2 extends zzgzb<MessageType2, BuilderType2>> BuilderType2 zzaZ() {
        return (BuilderType2) zzdd(zzgzg.NEW_BUILDER, null, null);
    }

    public final zzhba<MessageType> zzbN() {
        return (zzhba) zzdd(zzgzg.GET_PARSER, null, null);
    }

    public Object zzbO() throws Exception {
        return zzdd(zzgzg.BUILD_MESSAGE_INFO, null, null);
    }

    public void zzbS() {
        this.zzq = 0;
    }

    public void zzbT() {
        zzaS(Integer.MAX_VALUE);
    }

    public void zzbU() {
        zzhbc.zza().zzb(getClass()).zzf(this);
        zzbV();
    }

    public void zzbV() {
        this.zzd &= Integer.MAX_VALUE;
    }

    public void zzbW(int i7, zzgxz zzgxzVar) {
        zzj();
        zzhby zzhbyVar = this.zzt;
        zzhbyVar.zzg();
        if (i7 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        zzhbyVar.zzj((i7 << 3) | 2, zzgxzVar);
    }

    public final void zzbX(zzhby zzhbyVar) {
        this.zzt = zzhby.zze(this.zzt, zzhbyVar);
    }

    public void zzbY(int i7, int i9) {
        zzj();
        zzhby zzhbyVar = this.zzt;
        zzhbyVar.zzg();
        if (i7 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
        }
        zzhbyVar.zzj(i7 << 3, Long.valueOf(i9));
    }

    public final <MessageType2 extends zzgzh<MessageType2, BuilderType2>, BuilderType2 extends zzgzb<MessageType2, BuilderType2>> BuilderType2 zzba(MessageType2 messagetype2) {
        BuilderType2 buildertype2 = (BuilderType2) zzaZ();
        buildertype2.zzbj(messagetype2);
        return buildertype2;
    }

    @Override // com.google.android.gms.internal.ads.zzhas
    /* JADX INFO: renamed from: zzbb, reason: merged with bridge method [inline-methods] */
    public final BuilderType zzcY() {
        return (BuilderType) zzdd(zzgzg.NEW_BUILDER, null, null);
    }

    /* JADX INFO: renamed from: zzbc, reason: merged with bridge method [inline-methods] */
    public final BuilderType zzbM() {
        BuilderType buildertype = (BuilderType) zzdd(zzgzg.NEW_BUILDER, null, null);
        buildertype.zzbj(this);
        return buildertype;
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    /* JADX INFO: renamed from: zzbi, reason: merged with bridge method [inline-methods] */
    public final MessageType zzbt() {
        return (MessageType) zzdd(zzgzg.GET_DEFAULT_INSTANCE, null, null);
    }

    public MessageType zzbj() {
        return (MessageType) zzdd(zzgzg.NEW_MUTABLE_INSTANCE, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzhat
    public final boolean zzbw() {
        return zzk(this, true);
    }

    @Override // com.google.android.gms.internal.ads.zzhas
    public void zzcZ(zzgym zzgymVar) throws IOException {
        zzhbc.zza().zzb(getClass()).zzj(this, zzgyn.zza(zzgymVar));
    }

    public void zzca(int i7) {
        this.zzq = i7;
    }

    public boolean zzcc() {
        return zzaX() == 0;
    }

    public boolean zzcd() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public boolean zzce(int i7, zzgyf zzgyfVar) throws IOException {
        if ((i7 & 7) == 4) {
            return false;
        }
        zzj();
        return this.zzt.zzm(i7, zzgyfVar);
    }

    public abstract Object zzdd(zzgzg zzgzgVar, Object obj, Object obj2);
}
