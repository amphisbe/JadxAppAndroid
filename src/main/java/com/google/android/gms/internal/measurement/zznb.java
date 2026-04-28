package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
interface zznb {
    int zza();

    @Deprecated
    void zza(int i7) throws IOException;

    void zza(int i7, double d9) throws IOException;

    void zza(int i7, float f5) throws IOException;

    void zza(int i7, int i9) throws IOException;

    void zza(int i7, long j) throws IOException;

    void zza(int i7, zzik zzikVar) throws IOException;

    <K, V> void zza(int i7, zzkt<K, V> zzktVar, Map<K, V> map) throws IOException;

    void zza(int i7, Object obj) throws IOException;

    @Deprecated
    void zza(int i7, Object obj, zzlu zzluVar) throws IOException;

    void zza(int i7, String str) throws IOException;

    void zza(int i7, List<zzik> list) throws IOException;

    @Deprecated
    void zza(int i7, List<?> list, zzlu zzluVar) throws IOException;

    void zza(int i7, List<Boolean> list, boolean z3) throws IOException;

    void zza(int i7, boolean z3) throws IOException;

    @Deprecated
    void zzb(int i7) throws IOException;

    void zzb(int i7, int i9) throws IOException;

    void zzb(int i7, long j) throws IOException;

    void zzb(int i7, Object obj, zzlu zzluVar) throws IOException;

    void zzb(int i7, List<String> list) throws IOException;

    void zzb(int i7, List<?> list, zzlu zzluVar) throws IOException;

    void zzb(int i7, List<Double> list, boolean z3) throws IOException;

    void zzc(int i7, int i9) throws IOException;

    void zzc(int i7, long j) throws IOException;

    void zzc(int i7, List<Integer> list, boolean z3) throws IOException;

    void zzd(int i7, int i9) throws IOException;

    void zzd(int i7, long j) throws IOException;

    void zzd(int i7, List<Integer> list, boolean z3) throws IOException;

    void zze(int i7, int i9) throws IOException;

    void zze(int i7, long j) throws IOException;

    void zze(int i7, List<Long> list, boolean z3) throws IOException;

    void zzf(int i7, int i9) throws IOException;

    void zzf(int i7, List<Float> list, boolean z3) throws IOException;

    void zzg(int i7, List<Integer> list, boolean z3) throws IOException;

    void zzh(int i7, List<Long> list, boolean z3) throws IOException;

    void zzi(int i7, List<Integer> list, boolean z3) throws IOException;

    void zzj(int i7, List<Long> list, boolean z3) throws IOException;

    void zzk(int i7, List<Integer> list, boolean z3) throws IOException;

    void zzl(int i7, List<Long> list, boolean z3) throws IOException;

    void zzm(int i7, List<Integer> list, boolean z3) throws IOException;

    void zzn(int i7, List<Long> list, boolean z3) throws IOException;
}
