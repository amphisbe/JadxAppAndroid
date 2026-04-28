package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzjt;
import com.ss.ttm.player.C;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfy {

    public static final class zza extends zzjt<zza, C0181zza> implements zzle {
        private static final zza zzc;
        private static volatile zzll<zza> zzd;
        private int zze;
        private long zzi;
        private long zzm;
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzj = "";
        private String zzk = "";
        private String zzl = "";

        /* JADX INFO: renamed from: com.google.android.gms.internal.measurement.zzfy$zza$zza, reason: collision with other inner class name */
        public static final class C0181zza extends zzjt.zzb<zza, C0181zza> implements zzle {
            public final long zza() {
                return ((zza) this.zza).zza();
            }

            public final long zzb() {
                return ((zza) this.zza).zzb();
            }

            public final C0181zza zzc() {
                zzak();
                zza.zza((zza) this.zza);
                return this;
            }

            public final C0181zza zzd() {
                zzak();
                zza.zzb((zza) this.zza);
                return this;
            }

            public final C0181zza zze() {
                zzak();
                zza.zzc((zza) this.zza);
                return this;
            }

            public final C0181zza zzf() {
                zzak();
                zza.zzd((zza) this.zza);
                return this;
            }

            public final C0181zza zzg() {
                zzak();
                zza.zze((zza) this.zza);
                return this;
            }

            public final C0181zza zzh() {
                zzak();
                zza.zzf((zza) this.zza);
                return this;
            }

            private C0181zza() {
                super(zza.zzc);
            }

            public final C0181zza zza(String str) {
                zzak();
                zza.zza((zza) this.zza, str);
                return this;
            }

            public final C0181zza zzb(String str) {
                zzak();
                zza.zzb((zza) this.zza, str);
                return this;
            }

            public final C0181zza zzc(String str) {
                zzak();
                zza.zzc((zza) this.zza, str);
                return this;
            }

            public final C0181zza zzd(String str) {
                zzak();
                zza.zzd((zza) this.zza, str);
                return this;
            }

            public final C0181zza zze(String str) {
                zzak();
                zza.zze((zza) this.zza, str);
                return this;
            }

            public final C0181zza zzf(String str) {
                zzak();
                zza.zzf((zza) this.zza, str);
                return this;
            }

            public final C0181zza zza(long j) {
                zzak();
                zza.zza((zza) this.zza, j);
                return this;
            }

            public final C0181zza zzb(long j) {
                zzak();
                zza.zzb((zza) this.zza, j);
                return this;
            }
        }

        static {
            zza zzaVar = new zza();
            zzc = zzaVar;
            zzjt.zza((Class<zza>) zza.class, zzaVar);
        }

        private zza() {
        }

        public static C0181zza zzc() {
            return zzc.zzcc();
        }

        public static zza zze() {
            return zzc;
        }

        public final long zza() {
            return this.zzi;
        }

        public final long zzb() {
            return this.zzm;
        }

        public final String zzf() {
            return this.zzh;
        }

        public final String zzg() {
            return this.zzg;
        }

        public final String zzh() {
            return this.zzf;
        }

        public final String zzi() {
            return this.zzl;
        }

        public final String zzj() {
            return this.zzk;
        }

        public final String zzk() {
            return this.zzj;
        }

        public final boolean zzl() {
            return (this.zze & 4) != 0;
        }

        public final boolean zzm() {
            return (this.zze & 2) != 0;
        }

        public final boolean zzn() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzo() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzp() {
            return (this.zze & 128) != 0;
        }

        public final boolean zzq() {
            return (this.zze & 64) != 0;
        }

        public final boolean zzr() {
            return (this.zze & 32) != 0;
        }

        public final boolean zzs() {
            return (this.zze & 16) != 0;
        }

        public static /* synthetic */ void zzb(zza zzaVar) {
            zzaVar.zze &= -3;
            zzaVar.zzg = zzc.zzg;
        }

        public static /* synthetic */ void zzc(zza zzaVar) {
            zzaVar.zze &= -2;
            zzaVar.zzf = zzc.zzf;
        }

        public static /* synthetic */ void zzd(zza zzaVar) {
            zzaVar.zze &= -65;
            zzaVar.zzl = zzc.zzl;
        }

        public static /* synthetic */ void zze(zza zzaVar) {
            zzaVar.zze &= -33;
            zzaVar.zzk = zzc.zzk;
        }

        public static /* synthetic */ void zzf(zza zzaVar) {
            zzaVar.zze &= -17;
            zzaVar.zzj = zzc.zzj;
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zza();
                case 2:
                    return new C0181zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\b\u0000\u0001\u0001\b\b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006\bဂ\u0007", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm"});
                case 4:
                    return zzc;
                case 5:
                    zzll<zza> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zza.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zzb(zza zzaVar, String str) {
            str.getClass();
            zzaVar.zze |= 2;
            zzaVar.zzg = str;
        }

        public static /* synthetic */ void zzc(zza zzaVar, String str) {
            str.getClass();
            zzaVar.zze |= 1;
            zzaVar.zzf = str;
        }

        public static /* synthetic */ void zzd(zza zzaVar, String str) {
            str.getClass();
            zzaVar.zze |= 64;
            zzaVar.zzl = str;
        }

        public static /* synthetic */ void zze(zza zzaVar, String str) {
            str.getClass();
            zzaVar.zze |= 32;
            zzaVar.zzk = str;
        }

        public static /* synthetic */ void zzf(zza zzaVar, String str) {
            str.getClass();
            zzaVar.zze |= 16;
            zzaVar.zzj = str;
        }

        public static /* synthetic */ void zzb(zza zzaVar, long j) {
            zzaVar.zze |= 128;
            zzaVar.zzm = j;
        }

        public static /* synthetic */ void zza(zza zzaVar) {
            zzaVar.zze &= -5;
            zzaVar.zzh = zzc.zzh;
        }

        public static /* synthetic */ void zza(zza zzaVar, String str) {
            str.getClass();
            zzaVar.zze |= 4;
            zzaVar.zzh = str;
        }

        public static /* synthetic */ void zza(zza zzaVar, long j) {
            zzaVar.zze |= 8;
            zzaVar.zzi = j;
        }
    }

    public static final class zzb extends zzjt<zzb, zza> implements zzle {
        private static final zzb zzc;
        private static volatile zzll<zzb> zzd;
        private int zze;
        private String zzf = "";
        private String zzg = "";
        private String zzh = "";
        private String zzi = "";
        private String zzj = "";
        private String zzk = "";
        private String zzl = "";

        public static final class zza extends zzjt.zzb<zzb, zza> implements zzle {
            private zza() {
                super(zzb.zzc);
            }
        }

        static {
            zzb zzbVar = new zzb();
            zzc = zzbVar;
            zzjt.zza((Class<zzb>) zzb.class, zzbVar);
        }

        private zzb() {
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzb();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဈ\u0005\u0007ဈ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzb> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzb.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    public static final class zzc extends zzjt<zzc, zza> implements zzle {
        private static final zzc zzc;
        private static volatile zzll<zzc> zzd;
        private int zze;
        private boolean zzf;
        private boolean zzg;
        private boolean zzh;
        private boolean zzi;
        private boolean zzj;
        private boolean zzk;
        private boolean zzl;

        public static final class zza extends zzjt.zzb<zzc, zza> implements zzle {
            public final zza zza(boolean z3) {
                zzak();
                zzc.zza((zzc) this.zza, z3);
                return this;
            }

            public final zza zzb(boolean z3) {
                zzak();
                zzc.zzb((zzc) this.zza, z3);
                return this;
            }

            public final zza zzc(boolean z3) {
                zzak();
                zzc.zzc((zzc) this.zza, z3);
                return this;
            }

            public final zza zzd(boolean z3) {
                zzak();
                zzc.zzd((zzc) this.zza, z3);
                return this;
            }

            public final zza zze(boolean z3) {
                zzak();
                zzc.zze((zzc) this.zza, z3);
                return this;
            }

            public final zza zzf(boolean z3) {
                zzak();
                zzc.zzf((zzc) this.zza, z3);
                return this;
            }

            public final zza zzg(boolean z3) {
                zzak();
                zzc.zzg((zzc) this.zza, z3);
                return this;
            }

            private zza() {
                super(zzc.zzc);
            }
        }

        static {
            zzc zzcVar = new zzc();
            zzc = zzcVar;
            zzjt.zza((Class<zzc>) zzc.class, zzcVar);
        }

        private zzc() {
        }

        public static zza zza() {
            return zzc.zzcc();
        }

        public static zzc zzc() {
            return zzc;
        }

        public static /* synthetic */ void zzd(zzc zzcVar, boolean z3) {
            zzcVar.zze |= 64;
            zzcVar.zzl = z3;
        }

        public static /* synthetic */ void zze(zzc zzcVar, boolean z3) {
            zzcVar.zze |= 2;
            zzcVar.zzg = z3;
        }

        public static /* synthetic */ void zzf(zzc zzcVar, boolean z3) {
            zzcVar.zze |= 4;
            zzcVar.zzh = z3;
        }

        public static /* synthetic */ void zzg(zzc zzcVar, boolean z3) {
            zzcVar.zze |= 8;
            zzcVar.zzi = z3;
        }

        public final boolean zzh() {
            return this.zzg;
        }

        public final boolean zzi() {
            return this.zzh;
        }

        public final boolean zzj() {
            return this.zzi;
        }

        public static /* synthetic */ void zzb(zzc zzcVar, boolean z3) {
            zzcVar.zze |= 16;
            zzcVar.zzj = z3;
        }

        public static /* synthetic */ void zzc(zzc zzcVar, boolean z3) {
            zzcVar.zze |= 1;
            zzcVar.zzf = z3;
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzc();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0007\u0000\u0001\u0001\u0007\u0007\u0000\u0000\u0000\u0001ဇ\u0000\u0002ဇ\u0001\u0003ဇ\u0002\u0004ဇ\u0003\u0005ဇ\u0004\u0006ဇ\u0005\u0007ဇ\u0006", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl"});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzc> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzc.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public final boolean zzd() {
            return this.zzk;
        }

        public final boolean zze() {
            return this.zzj;
        }

        public final boolean zzf() {
            return this.zzf;
        }

        public final boolean zzg() {
            return this.zzl;
        }

        public static /* synthetic */ void zza(zzc zzcVar, boolean z3) {
            zzcVar.zze |= 32;
            zzcVar.zzk = z3;
        }
    }

    public static final class zzd extends zzjt<zzd, zza> implements zzle {
        private static final zzd zzc;
        private static volatile zzll<zzd> zzd;
        private int zze;
        private int zzf;
        private zzm zzg;
        private zzm zzh;
        private boolean zzi;

        public static final class zza extends zzjt.zzb<zzd, zza> implements zzle {
            public final zza zza(int i7) {
                zzak();
                zzd.zza((zzd) this.zza, i7);
                return this;
            }

            private zza() {
                super(zzd.zzc);
            }

            public final zza zza(zzm.zza zzaVar) {
                zzak();
                zzd.zza((zzd) this.zza, (zzm) ((zzjt) zzaVar.zzai()));
                return this;
            }

            public final zza zza(boolean z3) {
                zzak();
                zzd.zza((zzd) this.zza, z3);
                return this;
            }

            public final zza zza(zzm zzmVar) {
                zzak();
                zzd.zzb((zzd) this.zza, zzmVar);
                return this;
            }
        }

        static {
            zzd zzdVar = new zzd();
            zzc = zzdVar;
            zzjt.zza((Class<zzd>) zzd.class, zzdVar);
        }

        private zzd() {
        }

        public static zza zzb() {
            return zzc.zzcc();
        }

        public final int zza() {
            return this.zzf;
        }

        public final zzm zzd() {
            zzm zzmVar = this.zzg;
            return zzmVar == null ? zzm.zzg() : zzmVar;
        }

        public final zzm zze() {
            zzm zzmVar = this.zzh;
            return zzmVar == null ? zzm.zzg() : zzmVar;
        }

        public final boolean zzf() {
            return this.zzi;
        }

        public final boolean zzg() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzh() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzi() {
            return (this.zze & 4) != 0;
        }

        public static /* synthetic */ void zzb(zzd zzdVar, zzm zzmVar) {
            zzmVar.getClass();
            zzdVar.zzh = zzmVar;
            zzdVar.zze |= 4;
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzd();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0000\u0000\u0001င\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဇ\u0003", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi"});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzd> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzd.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zza(zzd zzdVar, int i7) {
            zzdVar.zze |= 1;
            zzdVar.zzf = i7;
        }

        public static /* synthetic */ void zza(zzd zzdVar, zzm zzmVar) {
            zzmVar.getClass();
            zzdVar.zzg = zzmVar;
            zzdVar.zze |= 2;
        }

        public static /* synthetic */ void zza(zzd zzdVar, boolean z3) {
            zzdVar.zze |= 8;
            zzdVar.zzi = z3;
        }
    }

    public static final class zze extends zzjt<zze, zza> implements zzle {
        private static final zze zzc;
        private static volatile zzll<zze> zzd;
        private int zze;
        private int zzf;
        private long zzg;

        public static final class zza extends zzjt.zzb<zze, zza> implements zzle {
            public final zza zza(long j) {
                zzak();
                zze.zza((zze) this.zza, j);
                return this;
            }

            private zza() {
                super(zze.zzc);
            }

            public final zza zza(int i7) {
                zzak();
                zze.zza((zze) this.zza, i7);
                return this;
            }
        }

        static {
            zze zzeVar = new zze();
            zzc = zzeVar;
            zzjt.zza((Class<zze>) zze.class, zzeVar);
        }

        private zze() {
        }

        public static zza zzc() {
            return zzc.zzcc();
        }

        public final int zza() {
            return this.zzf;
        }

        public final long zzb() {
            return this.zzg;
        }

        public final boolean zze() {
            return (this.zze & 2) != 0;
        }

        public final boolean zzf() {
            return (this.zze & 1) != 0;
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zze();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001င\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    zzll<zze> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zze.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zza(zze zzeVar, long j) {
            zzeVar.zze |= 2;
            zzeVar.zzg = j;
        }

        public static /* synthetic */ void zza(zze zzeVar, int i7) {
            zzeVar.zze |= 1;
            zzeVar.zzf = i7;
        }
    }

    public static final class zzf extends zzjt<zzf, zza> implements zzle {
        private static final zzf zzc;
        private static volatile zzll<zzf> zzd;
        private int zze;
        private zzkc<zzh> zzf = zzjt.zzch();
        private String zzg = "";
        private long zzh;
        private long zzi;
        private int zzj;

        public static final class zza extends zzjt.zzb<zzf, zza> implements zzle {
            public final int zza() {
                return ((zzf) this.zza).zzb();
            }

            public final long zzb() {
                return ((zzf) this.zza).zzc();
            }

            public final long zzc() {
                return ((zzf) this.zza).zzd();
            }

            public final zza zzd() {
                zzak();
                zzf.zza((zzf) this.zza);
                return this;
            }

            public final String zze() {
                return ((zzf) this.zza).zzg();
            }

            public final List<zzh> zzf() {
                return Collections.unmodifiableList(((zzf) this.zza).zzh());
            }

            public final boolean zzg() {
                return ((zzf) this.zza).zzk();
            }

            private zza() {
                super(zzf.zzc);
            }

            public final zza zza(Iterable<? extends zzh> iterable) {
                zzak();
                zzf.zza((zzf) this.zza, iterable);
                return this;
            }

            public final zza zzb(long j) {
                zzak();
                zzf.zzb((zzf) this.zza, j);
                return this;
            }

            public final zza zza(zzh.zza zzaVar) {
                zzak();
                zzf.zza((zzf) this.zza, (zzh) ((zzjt) zzaVar.zzai()));
                return this;
            }

            public final zzh zzb(int i7) {
                return ((zzf) this.zza).zza(i7);
            }

            public final zza zza(zzh zzhVar) {
                zzak();
                zzf.zza((zzf) this.zza, zzhVar);
                return this;
            }

            public final zza zza(int i7) {
                zzak();
                zzf.zza((zzf) this.zza, i7);
                return this;
            }

            public final zza zza(String str) {
                zzak();
                zzf.zza((zzf) this.zza, str);
                return this;
            }

            public final zza zza(int i7, zzh.zza zzaVar) {
                zzak();
                zzf.zza((zzf) this.zza, i7, (zzh) ((zzjt) zzaVar.zzai()));
                return this;
            }

            public final zza zza(int i7, zzh zzhVar) {
                zzak();
                zzf.zza((zzf) this.zza, i7, zzhVar);
                return this;
            }

            public final zza zza(long j) {
                zzak();
                zzf.zza((zzf) this.zza, j);
                return this;
            }
        }

        static {
            zzf zzfVar = new zzf();
            zzc = zzfVar;
            zzjt.zza((Class<zzf>) zzf.class, zzfVar);
        }

        private zzf() {
        }

        public static zza zze() {
            return zzc.zzcc();
        }

        private final void zzl() {
            zzkc<zzh> zzkcVar = this.zzf;
            if (zzkcVar.zzc()) {
                return;
            }
            this.zzf = zzjt.zza(zzkcVar);
        }

        public final int zza() {
            return this.zzj;
        }

        public final int zzb() {
            return this.zzf.size();
        }

        public final long zzc() {
            return this.zzi;
        }

        public final long zzd() {
            return this.zzh;
        }

        public final String zzg() {
            return this.zzg;
        }

        public final List<zzh> zzh() {
            return this.zzf;
        }

        public final boolean zzi() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzj() {
            return (this.zze & 4) != 0;
        }

        public final boolean zzk() {
            return (this.zze & 2) != 0;
        }

        public static /* synthetic */ void zzb(zzf zzfVar, long j) {
            zzfVar.zze |= 2;
            zzfVar.zzh = j;
        }

        public final zzh zza(int i7) {
            return this.zzf.get(i7);
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzf();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0001\u0000\u0001\u001b\u0002ဈ\u0000\u0003ဂ\u0001\u0004ဂ\u0002\u0005င\u0003", new Object[]{"zze", "zzf", zzh.class, "zzg", "zzh", "zzi", "zzj"});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzf> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzf.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zza(zzf zzfVar, Iterable iterable) {
            zzfVar.zzl();
            zzib.zza(iterable, zzfVar.zzf);
        }

        public static /* synthetic */ void zza(zzf zzfVar, zzh zzhVar) {
            zzhVar.getClass();
            zzfVar.zzl();
            zzfVar.zzf.add(zzhVar);
        }

        public static /* synthetic */ void zza(zzf zzfVar) {
            zzfVar.zzf = zzjt.zzch();
        }

        public static /* synthetic */ void zza(zzf zzfVar, int i7) {
            zzfVar.zzl();
            zzfVar.zzf.remove(i7);
        }

        public static /* synthetic */ void zza(zzf zzfVar, String str) {
            str.getClass();
            zzfVar.zze |= 1;
            zzfVar.zzg = str;
        }

        public static /* synthetic */ void zza(zzf zzfVar, int i7, zzh zzhVar) {
            zzhVar.getClass();
            zzfVar.zzl();
            zzfVar.zzf.set(i7, zzhVar);
        }

        public static /* synthetic */ void zza(zzf zzfVar, long j) {
            zzfVar.zze |= 4;
            zzfVar.zzi = j;
        }
    }

    public static final class zzg extends zzjt<zzg, zza> implements zzle {
        private static final zzg zzc;
        private static volatile zzll<zzg> zzd;
        private int zze;
        private String zzf = "";
        private long zzg;

        public static final class zza extends zzjt.zzb<zzg, zza> implements zzle {
            public final zza zza(long j) {
                zzak();
                zzg.zza((zzg) this.zza, j);
                return this;
            }

            private zza() {
                super(zzg.zzc);
            }

            public final zza zza(String str) {
                zzak();
                zzg.zza((zzg) this.zza, str);
                return this;
            }
        }

        static {
            zzg zzgVar = new zzg();
            zzc = zzgVar;
            zzjt.zza((Class<zzg>) zzg.class, zzgVar);
        }

        private zzg() {
        }

        public static zza zza() {
            return zzc.zzcc();
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzg();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဂ\u0001", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzg> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzg.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zza(zzg zzgVar, long j) {
            zzgVar.zze |= 2;
            zzgVar.zzg = j;
        }

        public static /* synthetic */ void zza(zzg zzgVar, String str) {
            str.getClass();
            zzgVar.zze |= 1;
            zzgVar.zzf = str;
        }
    }

    public static final class zzh extends zzjt<zzh, zza> implements zzle {
        private static final zzh zzc;
        private static volatile zzll<zzh> zzd;
        private int zze;
        private long zzh;
        private float zzi;
        private double zzj;
        private String zzf = "";
        private String zzg = "";
        private zzkc<zzh> zzk = zzjt.zzch();

        public static final class zza extends zzjt.zzb<zzh, zza> implements zzle {
            public final int zza() {
                return ((zzh) this.zza).zzc();
            }

            public final zza zzb() {
                zzak();
                zzh.zza((zzh) this.zza);
                return this;
            }

            public final zza zzc() {
                zzak();
                zzh.zzb((zzh) this.zza);
                return this;
            }

            public final zza zzd() {
                zzak();
                zzh.zzc((zzh) this.zza);
                return this;
            }

            public final zza zze() {
                zzak();
                zzh.zzd((zzh) this.zza);
                return this;
            }

            public final String zzf() {
                return ((zzh) this.zza).zzg();
            }

            public final String zzg() {
                return ((zzh) this.zza).zzh();
            }

            private zza() {
                super(zzh.zzc);
            }

            public final zza zza(Iterable<? extends zzh> iterable) {
                zzak();
                zzh.zza((zzh) this.zza, iterable);
                return this;
            }

            public final zza zzb(String str) {
                zzak();
                zzh.zzb((zzh) this.zza, str);
                return this;
            }

            public final zza zza(zza zzaVar) {
                zzak();
                zzh.zza((zzh) this.zza, (zzh) ((zzjt) zzaVar.zzai()));
                return this;
            }

            public final zza zza(double d9) {
                zzak();
                zzh.zza((zzh) this.zza, d9);
                return this;
            }

            public final zza zza(long j) {
                zzak();
                zzh.zza((zzh) this.zza, j);
                return this;
            }

            public final zza zza(String str) {
                zzak();
                zzh.zza((zzh) this.zza, str);
                return this;
            }
        }

        static {
            zzh zzhVar = new zzh();
            zzc = zzhVar;
            zzjt.zza((Class<zzh>) zzh.class, zzhVar);
        }

        private zzh() {
        }

        public static zza zze() {
            return zzc.zzcc();
        }

        private final void zzo() {
            zzkc<zzh> zzkcVar = this.zzk;
            if (zzkcVar.zzc()) {
                return;
            }
            this.zzk = zzjt.zza(zzkcVar);
        }

        public final double zza() {
            return this.zzj;
        }

        public final float zzb() {
            return this.zzi;
        }

        public final int zzc() {
            return this.zzk.size();
        }

        public final long zzd() {
            return this.zzh;
        }

        public final String zzg() {
            return this.zzf;
        }

        public final String zzh() {
            return this.zzg;
        }

        public final List<zzh> zzi() {
            return this.zzk;
        }

        public final boolean zzj() {
            return (this.zze & 16) != 0;
        }

        public final boolean zzk() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzl() {
            return (this.zze & 4) != 0;
        }

        public final boolean zzm() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzn() {
            return (this.zze & 2) != 0;
        }

        public static /* synthetic */ void zzb(zzh zzhVar) {
            zzhVar.zze &= -5;
            zzhVar.zzh = 0L;
        }

        public static /* synthetic */ void zzc(zzh zzhVar) {
            zzhVar.zzk = zzjt.zzch();
        }

        public static /* synthetic */ void zzd(zzh zzhVar) {
            zzhVar.zze &= -3;
            zzhVar.zzg = zzc.zzg;
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzh();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဂ\u0002\u0004ခ\u0003\u0005က\u0004\u0006\u001b", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", zzh.class});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzh> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzh.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zzb(zzh zzhVar, String str) {
            str.getClass();
            zzhVar.zze |= 2;
            zzhVar.zzg = str;
        }

        public static /* synthetic */ void zza(zzh zzhVar, Iterable iterable) {
            zzhVar.zzo();
            zzib.zza(iterable, zzhVar.zzk);
        }

        public static /* synthetic */ void zza(zzh zzhVar, zzh zzhVar2) {
            zzhVar2.getClass();
            zzhVar.zzo();
            zzhVar.zzk.add(zzhVar2);
        }

        public static /* synthetic */ void zza(zzh zzhVar) {
            zzhVar.zze &= -17;
            zzhVar.zzj = 0.0d;
        }

        public static /* synthetic */ void zza(zzh zzhVar, double d9) {
            zzhVar.zze |= 16;
            zzhVar.zzj = d9;
        }

        public static /* synthetic */ void zza(zzh zzhVar, long j) {
            zzhVar.zze |= 4;
            zzhVar.zzh = j;
        }

        public static /* synthetic */ void zza(zzh zzhVar, String str) {
            str.getClass();
            zzhVar.zze |= 1;
            zzhVar.zzf = str;
        }
    }

    public static final class zzi extends zzjt<zzi, zza> implements zzle {
        private static final zzi zzc;
        private static volatile zzll<zzi> zzd;
        private int zze;
        private String zzf = "";
        private String zzg = "";
        private zzb zzh;

        public static final class zza extends zzjt.zzb<zzi, zza> implements zzle {
            private zza() {
                super(zzi.zzc);
            }
        }

        static {
            zzi zziVar = new zzi();
            zzc = zziVar;
            zzjt.zza((Class<zzi>) zzi.class, zziVar);
        }

        private zzi() {
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzi();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003ဉ\u0002", new Object[]{"zze", "zzf", "zzg", "zzh"});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzi> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzi.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }
    }

    public static final class zzj extends zzjt<zzj, zza> implements zzle {
        private static final zzj zzc;
        private static volatile zzll<zzj> zzd;
        private int zze;
        private zzkc<zzk> zzf = zzjt.zzch();
        private String zzg = "";
        private String zzh = "";
        private int zzi;

        public static final class zza extends zzjt.zzb<zzj, zza> implements zzle {
            public final int zza() {
                return ((zzj) this.zza).zza();
            }

            public final zza zzb() {
                zzak();
                zzj.zzb((zzj) this.zza);
                return this;
            }

            public final String zzc() {
                return ((zzj) this.zza).zzd();
            }

            public final List<zzk> zzd() {
                return Collections.unmodifiableList(((zzj) this.zza).zzf());
            }

            private zza() {
                super(zzj.zzc);
            }

            public final zza zza(Iterable<? extends zzk> iterable) {
                zzak();
                zzj.zza((zzj) this.zza, iterable);
                return this;
            }

            public final zza zzb(String str) {
                zzak();
                zzj.zzb((zzj) this.zza, str);
                return this;
            }

            public final zza zza(zzk.zza zzaVar) {
                zzak();
                zzj.zza((zzj) this.zza, (zzk) ((zzjt) zzaVar.zzai()));
                return this;
            }

            public final zza zza(String str) {
                zzak();
                zzj.zza((zzj) this.zza, str);
                return this;
            }

            public final zzk zza(int i7) {
                return ((zzj) this.zza).zza(0);
            }
        }

        public enum zzb implements zzjy {
            SDK(0),
            SGTM(1);

            private final int zzd;

            zzb(int i7) {
                this.zzd = i7;
            }

            public static zzjx zzb() {
                return zzgb.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.measurement.zzjy
            public final int zza() {
                return this.zzd;
            }

            public static zzb zza(int i7) {
                if (i7 == 0) {
                    return SDK;
                }
                if (i7 != 1) {
                    return null;
                }
                return SGTM;
            }
        }

        static {
            zzj zzjVar = new zzj();
            zzc = zzjVar;
            zzjt.zza((Class<zzj>) zzj.class, zzjVar);
        }

        private zzj() {
        }

        public static zza zzb() {
            return zzc.zzcc();
        }

        private final void zzi() {
            zzkc<zzk> zzkcVar = this.zzf;
            if (zzkcVar.zzc()) {
                return;
            }
            this.zzf = zzjt.zza(zzkcVar);
        }

        public final int zza() {
            return this.zzf.size();
        }

        public final String zzd() {
            return this.zzg;
        }

        public final String zze() {
            return this.zzh;
        }

        public final List<zzk> zzf() {
            return this.zzf;
        }

        public final boolean zzg() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzh() {
            return (this.zze & 2) != 0;
        }

        public static zza zza(zzj zzjVar) {
            return zzc.zza(zzjVar);
        }

        public static /* synthetic */ void zzb(zzj zzjVar) {
            zzjVar.zzf = zzjt.zzch();
        }

        public static /* synthetic */ void zzb(zzj zzjVar, String str) {
            str.getClass();
            zzjVar.zze |= 2;
            zzjVar.zzh = str;
        }

        public final zzk zza(int i7) {
            return this.zzf.get(0);
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzj();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0004\u0000\u0001\u0001\t\u0004\u0000\u0001\u0000\u0001\u001b\u0007ဈ\u0000\bဈ\u0001\t᠌\u0002", new Object[]{"zze", "zzf", zzk.class, "zzg", "zzh", "zzi", zzb.zzb()});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzj> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzj.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zza(zzj zzjVar, Iterable iterable) {
            zzjVar.zzi();
            zzib.zza(iterable, zzjVar.zzf);
        }

        public static /* synthetic */ void zza(zzj zzjVar, zzk zzkVar) {
            zzkVar.getClass();
            zzjVar.zzi();
            zzjVar.zzf.add(zzkVar);
        }

        public static /* synthetic */ void zza(zzj zzjVar, String str) {
            str.getClass();
            zzjVar.zze |= 1;
            zzjVar.zzg = str;
        }
    }

    public static final class zzk extends zzjt<zzk, zza> implements zzle {
        private static final zzk zzc;
        private static volatile zzll<zzk> zzd;
        private long zzab;
        private int zzac;
        private boolean zzaf;
        private int zzai;
        private int zzaj;
        private int zzak;
        private long zzam;
        private long zzan;
        private int zzaq;
        private zzl zzas;
        private long zzau;
        private long zzav;
        private int zzay;
        private boolean zzaz;
        private boolean zzbb;
        private zzi zzbc;
        private long zzbg;
        private boolean zzbh;
        private boolean zzbj;
        private int zzbl;
        private zzc zzbn;
        private int zzbo;
        private zza zzbp;
        private int zze;
        private int zzf;
        private int zzg;
        private long zzj;
        private long zzk;
        private long zzl;
        private long zzm;
        private long zzn;
        private int zzs;
        private long zzw;
        private long zzx;
        private boolean zzz;
        private zzkc<zzf> zzh = zzjt.zzch();
        private zzkc<zzo> zzi = zzjt.zzch();
        private String zzo = "";
        private String zzp = "";
        private String zzq = "";
        private String zzr = "";
        private String zzt = "";
        private String zzu = "";
        private String zzv = "";
        private String zzy = "";
        private String zzaa = "";
        private String zzad = "";
        private String zzae = "";
        private zzkc<zzd> zzag = zzjt.zzch();
        private String zzah = "";
        private String zzal = "";
        private String zzao = "";
        private String zzap = "";
        private String zzar = "";
        private zzka zzat = zzjt.zzcf();
        private String zzaw = "";
        private String zzax = "";
        private String zzba = "";
        private String zzbd = "";
        private zzkc<String> zzbe = zzjt.zzch();
        private String zzbf = "";
        private String zzbi = "";
        private String zzbk = "";
        private String zzbm = "";
        private String zzbq = "";

        public static final class zza extends zzjt.zzb<zzk, zza> implements zzle {
            public final int zza() {
                return ((zzk) this.zza).zza();
            }

            public final List<zzf> zzaa() {
                return Collections.unmodifiableList(((zzk) this.zza).zzar());
            }

            public final List<zzo> zzab() {
                return Collections.unmodifiableList(((zzk) this.zza).zzas());
            }

            public final boolean zzac() {
                return ((zzk) this.zza).zzau();
            }

            public final boolean zzad() {
                return ((zzk) this.zza).zzav();
            }

            public final boolean zzae() {
                return ((zzk) this.zza).zzax();
            }

            public final int zzb() {
                return ((zzk) this.zza).zzb();
            }

            public final int zzc() {
                return ((zzk) this.zza).zze();
            }

            public final int zzd() {
                return ((zzk) this.zza).zzi();
            }

            public final long zze() {
                return ((zzk) this.zza).zzm();
            }

            public final long zzf() {
                return ((zzk) this.zza).zzq();
            }

            public final zza zzg() {
                return ((zzk) this.zza).zzu();
            }

            public final zza zzh() {
                zzak();
                zzk.zzb((zzk) this.zza);
                return this;
            }

            public final zza zzi() {
                zzak();
                zzk.zzc((zzk) this.zza);
                return this;
            }

            public final zza zzj() {
                zzak();
                zzk.zzd((zzk) this.zza);
                return this;
            }

            public final zza zzk() {
                zzak();
                zzk.zze((zzk) this.zza);
                return this;
            }

            public final zza zzl() {
                zzak();
                zzk.zzf((zzk) this.zza);
                return this;
            }

            public final zza zzm() {
                zzak();
                zzk.zzg((zzk) this.zza);
                return this;
            }

            public final zza zzn() {
                zzak();
                zzk.zzh((zzk) this.zza);
                return this;
            }

            public final zza zzo() {
                zzak();
                zzk.zzi((zzk) this.zza);
                return this;
            }

            public final zza zzp() {
                zzak();
                zzk.zzj((zzk) this.zza);
                return this;
            }

            public final zza zzq() {
                zzak();
                zzk.zzk((zzk) this.zza);
                return this;
            }

            public final zza zzr() {
                zzak();
                zzk.zzl((zzk) this.zza);
                return this;
            }

            public final zza zzs() {
                zzak();
                zzk.zzm((zzk) this.zza);
                return this;
            }

            public final String zzt() {
                return ((zzk) this.zza).zzz();
            }

            public final String zzu() {
                return ((zzk) this.zza).zzaa();
            }

            public final String zzv() {
                return ((zzk) this.zza).zzad();
            }

            public final String zzw() {
                return ((zzk) this.zza).zzaf();
            }

            public final String zzx() {
                return ((zzk) this.zza).zzaj();
            }

            public final String zzy() {
                return ((zzk) this.zza).zzal();
            }

            public final String zzz() {
                return ((zzk) this.zza).zzan();
            }

            private zza() {
                super(zzk.zzc);
            }

            public final zzf zza(int i7) {
                return ((zzk) this.zza).zza(i7);
            }

            public final zza zzb(Iterable<? extends zzf> iterable) {
                zzak();
                zzk.zzb((zzk) this.zza, iterable);
                return this;
            }

            public final zza zzc(Iterable<? extends Integer> iterable) {
                zzak();
                zzk.zzc((zzk) this.zza, iterable);
                return this;
            }

            public final zza zzd(Iterable<String> iterable) {
                zzak();
                zzk.zzd((zzk) this.zza, iterable);
                return this;
            }

            public final zza zze(Iterable<? extends zzo> iterable) {
                zzak();
                zzk.zze((zzk) this.zza, iterable);
                return this;
            }

            public final zza zzf(int i7) {
                zzak();
                zzk.zze((zzk) this.zza, i7);
                return this;
            }

            public final zza zzg(String str) {
                zzak();
                zzk.zzg((zzk) this.zza, str);
                return this;
            }

            public final zza zza(Iterable<? extends zzd> iterable) {
                zzak();
                zzk.zza((zzk) this.zza, iterable);
                return this;
            }

            public final zza zzh(String str) {
                zzak();
                zzk.zzh((zzk) this.zza, str);
                return this;
            }

            public final zza zzi(String str) {
                zzak();
                zzk.zzi((zzk) this.zza, str);
                return this;
            }

            public final zza zzj(String str) {
                zzak();
                zzk.zzj((zzk) this.zza, str);
                return this;
            }

            public final zza zzk(String str) {
                zzak();
                zzk.zzk((zzk) this.zza, str);
                return this;
            }

            public final zza zzl(String str) {
                zzak();
                zzk.zzl((zzk) this.zza, str);
                return this;
            }

            public final zza zzm(String str) {
                zzak();
                zzk.zzm((zzk) this.zza, str);
                return this;
            }

            public final zza zzn(String str) {
                zzak();
                zzk.zzn((zzk) this.zza, str);
                return this;
            }

            public final zza zzo(String str) {
                zzak();
                zzk.zzo((zzk) this.zza, str);
                return this;
            }

            public final zza zzp(String str) {
                zzak();
                zzk.zzp((zzk) this.zza, str);
                return this;
            }

            public final zza zzq(String str) {
                zzak();
                zzk.zzq((zzk) this.zza, str);
                return this;
            }

            public final zza zzr(String str) {
                zzak();
                zzk.zzr((zzk) this.zza, str);
                return this;
            }

            public final zza zzs(String str) {
                zzak();
                zzk.zzs((zzk) this.zza, str);
                return this;
            }

            public final zza zzb(int i7) {
                zzak();
                zzk.zza((zzk) this.zza, i7);
                return this;
            }

            public final zza zzc(int i7) {
                zzak();
                zzk.zzb((zzk) this.zza, i7);
                return this;
            }

            public final zza zzd(int i7) {
                zzak();
                zzk.zzc((zzk) this.zza, i7);
                return this;
            }

            public final zza zze(String str) {
                zzak();
                zzk.zze((zzk) this.zza, str);
                return this;
            }

            public final zza zzf(String str) {
                zzak();
                zzk.zzf((zzk) this.zza, str);
                return this;
            }

            public final zza zzg(int i7) {
                zzak();
                zzk.zzf((zzk) this.zza, i7);
                return this;
            }

            public final zza zza(zzf.zza zzaVar) {
                zzak();
                zzk.zza((zzk) this.zza, (zzf) ((zzjt) zzaVar.zzai()));
                return this;
            }

            public final zza zzh(long j) {
                zzak();
                zzk.zzh((zzk) this.zza, j);
                return this;
            }

            public final zza zzi(int i7) {
                zzak();
                zzk.zzh((zzk) this.zza, i7);
                return this;
            }

            public final zza zzj(long j) {
                zzak();
                zzk.zzj((zzk) this.zza, j);
                return this;
            }

            public final zza zzk(long j) {
                zzak();
                zzk.zzk((zzk) this.zza, j);
                return this;
            }

            public final zza zzl(long j) {
                zzak();
                zzk.zzl((zzk) this.zza, j);
                return this;
            }

            public final zza zzb(String str) {
                zzak();
                zzk.zzb((zzk) this.zza, str);
                return this;
            }

            public final zza zzc(String str) {
                zzak();
                zzk.zzc((zzk) this.zza, str);
                return this;
            }

            public final zza zzd(String str) {
                zzak();
                zzk.zzd((zzk) this.zza, str);
                return this;
            }

            public final zza zze(int i7) {
                zzak();
                zzk.zzd((zzk) this.zza, i7);
                return this;
            }

            public final zza zzf(long j) {
                zzak();
                zzk.zzf((zzk) this.zza, j);
                return this;
            }

            public final zza zzg(long j) {
                zzak();
                zzk.zzg((zzk) this.zza, j);
                return this;
            }

            public final zza zza(zzo.zza zzaVar) {
                zzak();
                zzk.zza((zzk) this.zza, (zzo) ((zzjt) zzaVar.zzai()));
                return this;
            }

            public final zza zzh(int i7) {
                zzak();
                zzk.zzg((zzk) this.zza, 1);
                return this;
            }

            public final zza zzi(long j) {
                zzak();
                zzk.zzi((zzk) this.zza, j);
                return this;
            }

            public final zza zzj(int i7) {
                zzak();
                zzk.zzi((zzk) this.zza, i7);
                return this;
            }

            public final zzo zzk(int i7) {
                return ((zzk) this.zza).zzb(i7);
            }

            public final zza zzb(long j) {
                zzak();
                zzk.zzb((zzk) this.zza, j);
                return this;
            }

            public final zza zzc(long j) {
                zzak();
                zzk.zzc((zzk) this.zza, j);
                return this;
            }

            public final zza zzd(long j) {
                zzak();
                zzk.zzd((zzk) this.zza, j);
                return this;
            }

            public final zza zze(long j) {
                zzak();
                zzk.zze((zzk) this.zza, j);
                return this;
            }

            public final zza zza(zzo zzoVar) {
                zzak();
                zzk.zza((zzk) this.zza, zzoVar);
                return this;
            }

            public final zza zzb(boolean z3) {
                zzak();
                zzk.zzb((zzk) this.zza, z3);
                return this;
            }

            public final zza zzc(boolean z3) {
                zzak();
                zzk.zzc((zzk) this.zza, z3);
                return this;
            }

            public final zza zzd(boolean z3) {
                zzak();
                zzk.zzd((zzk) this.zza, z3);
                return this;
            }

            public final zza zza(zza zzaVar) {
                zzak();
                zzk.zza((zzk) this.zza, zzaVar);
                return this;
            }

            public final zza zza(String str) {
                zzak();
                zzk.zza((zzk) this.zza, str);
                return this;
            }

            public final zza zza(zzc zzcVar) {
                zzak();
                zzk.zza((zzk) this.zza, zzcVar);
                return this;
            }

            public final zza zza(long j) {
                zzak();
                zzk.zza((zzk) this.zza, j);
                return this;
            }

            public final zza zza(boolean z3) {
                zzak();
                zzk.zza((zzk) this.zza, z3);
                return this;
            }

            public final zza zza(int i7, zzf.zza zzaVar) {
                zzak();
                zzk.zza((zzk) this.zza, i7, (zzf) ((zzjt) zzaVar.zzai()));
                return this;
            }

            public final zza zza(int i7, zzf zzfVar) {
                zzak();
                zzk.zza((zzk) this.zza, i7, zzfVar);
                return this;
            }

            public final zza zza(zzl.zza zzaVar) {
                zzak();
                zzk.zza((zzk) this.zza, (zzl) ((zzjt) zzaVar.zzai()));
                return this;
            }

            public final zza zza(int i7, zzo zzoVar) {
                zzak();
                zzk.zza((zzk) this.zza, i7, zzoVar);
                return this;
            }
        }

        static {
            zzk zzkVar = new zzk();
            zzc = zzkVar;
            zzjt.zza((Class<zzk>) zzk.class, zzkVar);
        }

        private zzk() {
        }

        private final void zzcp() {
            zzkc<zzf> zzkcVar = this.zzh;
            if (zzkcVar.zzc()) {
                return;
            }
            this.zzh = zzjt.zza(zzkcVar);
        }

        private final void zzcq() {
            zzkc<zzo> zzkcVar = this.zzi;
            if (zzkcVar.zzc()) {
                return;
            }
            this.zzi = zzjt.zza(zzkcVar);
        }

        public static zza zzw() {
            return zzc.zzcc();
        }

        public final int zza() {
            return this.zzbl;
        }

        public final String zzaa() {
            return this.zzaa;
        }

        public final String zzab() {
            return this.zzt;
        }

        public final String zzac() {
            return this.zzv;
        }

        public final String zzad() {
            return this.zzbi;
        }

        public final String zzae() {
            return this.zzax;
        }

        public final String zzaf() {
            return this.zzbk;
        }

        public final String zzag() {
            return this.zzq;
        }

        public final String zzah() {
            return this.zzao;
        }

        public final String zzai() {
            return this.zzah;
        }

        public final String zzaj() {
            return this.zzae;
        }

        public final String zzak() {
            return this.zzad;
        }

        public final String zzal() {
            return this.zzp;
        }

        public final String zzam() {
            return this.zzo;
        }

        public final String zzan() {
            return this.zzy;
        }

        public final String zzao() {
            return this.zzbd;
        }

        public final String zzap() {
            return this.zzr;
        }

        public final List<zzd> zzaq() {
            return this.zzag;
        }

        public final List<zzf> zzar() {
            return this.zzh;
        }

        public final List<zzo> zzas() {
            return this.zzi;
        }

        public final boolean zzat() {
            return this.zzbh;
        }

        public final boolean zzau() {
            return this.zzbj;
        }

        public final boolean zzav() {
            return this.zzz;
        }

        public final boolean zzaw() {
            return this.zzaf;
        }

        public final boolean zzax() {
            return (this.zzf & 16777216) != 0;
        }

        public final boolean zzay() {
            return (this.zze & 33554432) != 0;
        }

        public final boolean zzaz() {
            return (this.zzf & 4194304) != 0;
        }

        public final int zzb() {
            return this.zzai;
        }

        public final boolean zzba() {
            return (this.zze & 1048576) != 0;
        }

        public final boolean zzbb() {
            return (this.zze & C.ENCODING_PCM_A_LAW) != 0;
        }

        public final boolean zzbc() {
            return (this.zzf & 131072) != 0;
        }

        public final boolean zzbd() {
            return (this.zzf & 128) != 0;
        }

        public final boolean zzbe() {
            return (this.zzf & 524288) != 0;
        }

        public final boolean zzbf() {
            return (this.zzf & 8388608) != 0;
        }

        public final boolean zzbg() {
            return (this.zze & 524288) != 0;
        }

        public final boolean zzbh() {
            return (this.zze & Integer.MIN_VALUE) != 0;
        }

        public final boolean zzbi() {
            return (this.zzf & 16) != 0;
        }

        public final boolean zzbj() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzbk() {
            return (this.zze & 16384) != 0;
        }

        public final boolean zzbl() {
            return (this.zzf & 262144) != 0;
        }

        public final boolean zzbm() {
            return (this.zze & 131072) != 0;
        }

        public final boolean zzbn() {
            return (this.zze & 32) != 0;
        }

        public final boolean zzbo() {
            return (this.zze & 16) != 0;
        }

        public final boolean zzbp() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzbq() {
            return (this.zzf & 2) != 0;
        }

        public final boolean zzbr() {
            return (this.zze & 8388608) != 0;
        }

        public final boolean zzbs() {
            return (this.zzf & 8192) != 0;
        }

        public final boolean zzbt() {
            return (this.zze & 4) != 0;
        }

        public final boolean zzbu() {
            return (this.zzf & 32768) != 0;
        }

        public final boolean zzbv() {
            return (this.zze & 1024) != 0;
        }

        public final boolean zzbw() {
            return (this.zze & 2) != 0;
        }

        public final boolean zzbx() {
            return (this.zze & 32768) != 0;
        }

        public final int zzc() {
            return this.zzac;
        }

        public final int zzd() {
            return this.zzbo;
        }

        public final int zze() {
            return this.zzh.size();
        }

        public final int zzf() {
            return this.zzg;
        }

        public final int zzg() {
            return this.zzaq;
        }

        public final int zzh() {
            return this.zzs;
        }

        public final int zzi() {
            return this.zzi.size();
        }

        public final long zzj() {
            return this.zzam;
        }

        public final long zzk() {
            return this.zzab;
        }

        public final long zzl() {
            return this.zzau;
        }

        public final long zzm() {
            return this.zzl;
        }

        public final long zzn() {
            return this.zzw;
        }

        public final long zzo() {
            return this.zzn;
        }

        public final long zzp() {
            return this.zzm;
        }

        public final long zzq() {
            return this.zzk;
        }

        public final long zzr() {
            return this.zzbg;
        }

        public final long zzs() {
            return this.zzj;
        }

        public final long zzt() {
            return this.zzx;
        }

        public final zza zzu() {
            zza zzaVar = this.zzbp;
            return zzaVar == null ? zza.zze() : zzaVar;
        }

        public final zzc zzv() {
            zzc zzcVar = this.zzbn;
            return zzcVar == null ? zzc.zzc() : zzcVar;
        }

        public final String zzy() {
            return this.zzar;
        }

        public final String zzz() {
            return this.zzu;
        }

        public static /* synthetic */ void zzc(zzk zzkVar, Iterable iterable) {
            zzka zzkaVar = zzkVar.zzat;
            if (!zzkaVar.zzc()) {
                zzkVar.zzat = zzkaVar.zzc(zzkaVar.size() << 1);
            }
            zzib.zza(iterable, zzkVar.zzat);
        }

        public static /* synthetic */ void zzd(zzk zzkVar, Iterable iterable) {
            zzkc<String> zzkcVar = zzkVar.zzbe;
            if (!zzkcVar.zzc()) {
                zzkVar.zzbe = zzjt.zza(zzkcVar);
            }
            zzib.zza(iterable, zzkVar.zzbe);
        }

        public static /* synthetic */ void zze(zzk zzkVar, Iterable iterable) {
            zzkVar.zzcq();
            zzib.zza(iterable, zzkVar.zzi);
        }

        public static /* synthetic */ void zzf(zzk zzkVar) {
            zzkVar.zzh = zzjt.zzch();
        }

        public static /* synthetic */ void zzg(zzk zzkVar) {
            zzkVar.zze &= -2097153;
            zzkVar.zzad = zzc.zzad;
        }

        public static /* synthetic */ void zzh(zzk zzkVar) {
            zzkVar.zze &= -131073;
            zzkVar.zzz = false;
        }

        public static /* synthetic */ void zzi(zzk zzkVar) {
            zzkVar.zze &= -33;
            zzkVar.zzn = 0L;
        }

        public static /* synthetic */ void zzj(zzk zzkVar) {
            zzkVar.zze &= -17;
            zzkVar.zzm = 0L;
        }

        public static /* synthetic */ void zzk(zzk zzkVar) {
            zzkVar.zze &= -65537;
            zzkVar.zzy = zzc.zzy;
        }

        public static /* synthetic */ void zzl(zzk zzkVar) {
            zzkVar.zzf &= -8193;
            zzkVar.zzbd = zzc.zzbd;
        }

        public static /* synthetic */ void zzm(zzk zzkVar) {
            zzkVar.zze &= -268435457;
            zzkVar.zzal = zzc.zzal;
        }

        public static /* synthetic */ void zzn(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 2097152;
            zzkVar.zzad = str;
        }

        public static /* synthetic */ void zzo(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 128;
            zzkVar.zzp = str;
        }

        public static /* synthetic */ void zzp(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 64;
            zzkVar.zzo = str;
        }

        public static /* synthetic */ void zzq(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 65536;
            zzkVar.zzy = str;
        }

        public static /* synthetic */ void zzr(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zzf |= 8192;
            zzkVar.zzbd = str;
        }

        public static /* synthetic */ void zzs(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 512;
            zzkVar.zzr = str;
        }

        public final zzf zza(int i7) {
            return this.zzh.get(i7);
        }

        public final zzo zzb(int i7) {
            return this.zzi.get(i7);
        }

        public static zza zza(zzk zzkVar) {
            return zzc.zza(zzkVar);
        }

        public static /* synthetic */ void zzb(zzk zzkVar, Iterable iterable) {
            zzkVar.zzcp();
            zzib.zza(iterable, zzkVar.zzh);
        }

        public static /* synthetic */ void zzf(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zzf |= 131072;
            zzkVar.zzbi = str;
        }

        public static /* synthetic */ void zze(zzk zzkVar) {
            zzkVar.zze &= Integer.MAX_VALUE;
            zzkVar.zzao = zzc.zzao;
        }

        public static /* synthetic */ void zzh(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zzf |= 524288;
            zzkVar.zzbk = str;
        }

        public static /* synthetic */ void zzi(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 256;
            zzkVar.zzq = str;
        }

        public static /* synthetic */ void zzj(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= Integer.MIN_VALUE;
            zzkVar.zzao = str;
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzk();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004?\u0000\u0002\u0001P?\u0000\u0005\u0000\u0001င\u0000\u0002\u001b\u0003\u001b\u0004ဂ\u0001\u0005ဂ\u0002\u0006ဂ\u0003\u0007ဂ\u0005\bဈ\u0006\tဈ\u0007\nဈ\b\u000bဈ\t\fင\n\rဈ\u000b\u000eဈ\f\u0010ဈ\r\u0011ဂ\u000e\u0012ဂ\u000f\u0013ဈ\u0010\u0014ဇ\u0011\u0015ဈ\u0012\u0016ဂ\u0013\u0017င\u0014\u0018ဈ\u0015\u0019ဈ\u0016\u001aဂ\u0004\u001cဇ\u0017\u001d\u001b\u001eဈ\u0018\u001fင\u0019 င\u001a!င\u001b\"ဈ\u001c#ဂ\u001d$ဂ\u001e%ဈ\u001f&ဈ 'င!)ဈ\",ဉ#-\u001d.ဂ$/ဂ%2ဈ&4ဈ'5᠌(7ဇ)9ဈ*:ဇ+;ဉ,?ဈ-@\u001aAဈ.Cဂ/Dဇ0Gဈ1Hဇ2Iဈ3Jင4Kဈ5Lဉ6Mင7Oဉ8Pဈ9", new Object[]{"zze", "zzf", "zzg", "zzh", zzf.class, "zzi", zzo.class, "zzj", "zzk", "zzl", "zzn", "zzo", "zzp", "zzq", "zzr", "zzs", "zzt", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzaa", "zzab", "zzac", "zzad", "zzae", "zzm", "zzaf", "zzag", zzd.class, "zzah", "zzai", "zzaj", "zzak", "zzal", "zzam", "zzan", "zzao", "zzap", "zzaq", "zzar", "zzas", "zzat", "zzau", "zzav", "zzaw", "zzax", "zzay", zzga.zzb(), "zzaz", "zzba", "zzbb", "zzbc", "zzbd", "zzbe", "zzbf", "zzbg", "zzbh", "zzbi", "zzbj", "zzbk", "zzbl", "zzbm", "zzbn", "zzbo", "zzbp", "zzbq"});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzk> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzk.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zzb(zzk zzkVar) {
            zzkVar.zze &= -262145;
            zzkVar.zzaa = zzc.zzaa;
        }

        public static /* synthetic */ void zzd(zzk zzkVar) {
            zzkVar.zze &= -257;
            zzkVar.zzq = zzc.zzq;
        }

        public static /* synthetic */ void zzf(zzk zzkVar, int i7) {
            zzkVar.zzf |= 8388608;
            zzkVar.zzbo = i7;
        }

        public static /* synthetic */ void zzg(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zzf |= 128;
            zzkVar.zzax = str;
        }

        public static /* synthetic */ void zzk(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zzf |= 16384;
            zzkVar.zzbf = str;
        }

        public static /* synthetic */ void zzl(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 16777216;
            zzkVar.zzah = str;
        }

        public static /* synthetic */ void zzm(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 4194304;
            zzkVar.zzae = str;
        }

        public static /* synthetic */ void zzh(zzk zzkVar, long j) {
            zzkVar.zze |= 16;
            zzkVar.zzm = j;
        }

        public static /* synthetic */ void zzi(zzk zzkVar, long j) {
            zzkVar.zze |= 4;
            zzkVar.zzk = j;
        }

        public static /* synthetic */ void zzj(zzk zzkVar, long j) {
            zzkVar.zzf |= 32768;
            zzkVar.zzbg = j;
        }

        public static /* synthetic */ void zzc(zzk zzkVar) {
            zzkVar.zzag = zzjt.zzch();
        }

        public static /* synthetic */ void zze(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 8192;
            zzkVar.zzv = str;
        }

        public static /* synthetic */ void zzf(zzk zzkVar, long j) {
            zzkVar.zze |= 16384;
            zzkVar.zzw = j;
        }

        public static /* synthetic */ void zzb(zzk zzkVar, int i7) {
            zzkVar.zzcq();
            zzkVar.zzi.remove(i7);
        }

        public static /* synthetic */ void zzc(zzk zzkVar, int i7) {
            zzkVar.zzf |= 1048576;
            zzkVar.zzbl = i7;
        }

        public static /* synthetic */ void zzg(zzk zzkVar, long j) {
            zzkVar.zze |= 32;
            zzkVar.zzn = j;
        }

        public static /* synthetic */ void zzh(zzk zzkVar, int i7) {
            zzkVar.zzf |= 2;
            zzkVar.zzaq = i7;
        }

        public static /* synthetic */ void zzi(zzk zzkVar, int i7) {
            zzkVar.zze |= 1024;
            zzkVar.zzs = i7;
        }

        public static /* synthetic */ void zzk(zzk zzkVar, long j) {
            zzkVar.zze |= 2;
            zzkVar.zzj = j;
        }

        public static /* synthetic */ void zzl(zzk zzkVar, long j) {
            zzkVar.zze |= 32768;
            zzkVar.zzx = j;
        }

        public static /* synthetic */ void zzd(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 2048;
            zzkVar.zzt = str;
        }

        public static /* synthetic */ void zzb(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 4096;
            zzkVar.zzu = str;
        }

        public static /* synthetic */ void zzc(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zze |= 262144;
            zzkVar.zzaa = str;
        }

        public static /* synthetic */ void zze(zzk zzkVar, int i7) {
            zzkVar.zze |= 1048576;
            zzkVar.zzac = i7;
        }

        public static /* synthetic */ void zzg(zzk zzkVar, int i7) {
            zzkVar.zze |= 1;
            zzkVar.zzg = 1;
        }

        public static /* synthetic */ void zzd(zzk zzkVar, int i7) {
            zzkVar.zze |= 33554432;
            zzkVar.zzai = i7;
        }

        public static /* synthetic */ void zze(zzk zzkVar, long j) {
            zzkVar.zze |= 8;
            zzkVar.zzl = j;
        }

        public static /* synthetic */ void zzb(zzk zzkVar, long j) {
            zzkVar.zze |= C.ENCODING_PCM_A_LAW;
            zzkVar.zzam = j;
        }

        public static /* synthetic */ void zzc(zzk zzkVar, long j) {
            zzkVar.zze |= 524288;
            zzkVar.zzab = j;
        }

        public static /* synthetic */ void zzd(zzk zzkVar, long j) {
            zzkVar.zzf |= 16;
            zzkVar.zzau = j;
        }

        public static /* synthetic */ void zzb(zzk zzkVar, boolean z3) {
            zzkVar.zzf |= 262144;
            zzkVar.zzbj = z3;
        }

        public static /* synthetic */ void zzc(zzk zzkVar, boolean z3) {
            zzkVar.zze |= 131072;
            zzkVar.zzz = z3;
        }

        public static /* synthetic */ void zzd(zzk zzkVar, boolean z3) {
            zzkVar.zze |= 8388608;
            zzkVar.zzaf = z3;
        }

        public static /* synthetic */ void zza(zzk zzkVar, Iterable iterable) {
            zzkc<zzd> zzkcVar = zzkVar.zzag;
            if (!zzkcVar.zzc()) {
                zzkVar.zzag = zzjt.zza(zzkcVar);
            }
            zzib.zza(iterable, zzkVar.zzag);
        }

        public static /* synthetic */ void zza(zzk zzkVar, zzf zzfVar) {
            zzfVar.getClass();
            zzkVar.zzcp();
            zzkVar.zzh.add(zzfVar);
        }

        public static /* synthetic */ void zza(zzk zzkVar, zzo zzoVar) {
            zzoVar.getClass();
            zzkVar.zzcq();
            zzkVar.zzi.add(zzoVar);
        }

        public static /* synthetic */ void zza(zzk zzkVar, int i7) {
            zzkVar.zzcp();
            zzkVar.zzh.remove(i7);
        }

        public static /* synthetic */ void zza(zzk zzkVar, zza zzaVar) {
            zzaVar.getClass();
            zzkVar.zzbp = zzaVar;
            zzkVar.zzf |= 16777216;
        }

        public static /* synthetic */ void zza(zzk zzkVar, String str) {
            str.getClass();
            zzkVar.zzf |= 4;
            zzkVar.zzar = str;
        }

        public static /* synthetic */ void zza(zzk zzkVar, zzc zzcVar) {
            zzcVar.getClass();
            zzkVar.zzbn = zzcVar;
            zzkVar.zzf |= 4194304;
        }

        public static /* synthetic */ void zza(zzk zzkVar, long j) {
            zzkVar.zzf |= 32;
            zzkVar.zzav = j;
        }

        public static /* synthetic */ void zza(zzk zzkVar, boolean z3) {
            zzkVar.zzf |= 65536;
            zzkVar.zzbh = z3;
        }

        public static /* synthetic */ void zza(zzk zzkVar, int i7, zzf zzfVar) {
            zzfVar.getClass();
            zzkVar.zzcp();
            zzkVar.zzh.set(i7, zzfVar);
        }

        public static /* synthetic */ void zza(zzk zzkVar, zzl zzlVar) {
            zzlVar.getClass();
            zzkVar.zzas = zzlVar;
            zzkVar.zzf |= 8;
        }

        public static /* synthetic */ void zza(zzk zzkVar, int i7, zzo zzoVar) {
            zzoVar.getClass();
            zzkVar.zzcq();
            zzkVar.zzi.set(i7, zzoVar);
        }
    }

    public static final class zzl extends zzjt<zzl, zza> implements zzle {
        private static final zzl zzc;
        private static volatile zzll<zzl> zzd;
        private int zze;
        private int zzf = 1;
        private zzkc<zzg> zzg = zzjt.zzch();

        public static final class zza extends zzjt.zzb<zzl, zza> implements zzle {
            public final zza zza(zzg.zza zzaVar) {
                zzak();
                zzl.zza((zzl) this.zza, (zzg) ((zzjt) zzaVar.zzai()));
                return this;
            }

            private zza() {
                super(zzl.zzc);
            }
        }

        public enum zzb implements zzjy {
            RADS(1),
            PROVISIONING(2);

            private final int zzd;

            zzb(int i7) {
                this.zzd = i7;
            }

            public static zzjx zzb() {
                return zzgc.zza;
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "<" + zzb.class.getName() + '@' + Integer.toHexString(System.identityHashCode(this)) + " number=" + this.zzd + " name=" + name() + '>';
            }

            @Override // com.google.android.gms.internal.measurement.zzjy
            public final int zza() {
                return this.zzd;
            }

            public static zzb zza(int i7) {
                if (i7 == 1) {
                    return RADS;
                }
                if (i7 != 2) {
                    return null;
                }
                return PROVISIONING;
            }
        }

        static {
            zzl zzlVar = new zzl();
            zzc = zzlVar;
            zzjt.zza((Class<zzl>) zzl.class, zzlVar);
        }

        private zzl() {
        }

        public static zza zza() {
            return zzc.zzcc();
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzl();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001᠌\u0000\u0002\u001b", new Object[]{"zze", "zzf", zzb.zzb(), "zzg", zzg.class});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzl> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzl.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zza(zzl zzlVar, zzg zzgVar) {
            zzgVar.getClass();
            zzkc<zzg> zzkcVar = zzlVar.zzg;
            if (!zzkcVar.zzc()) {
                zzlVar.zzg = zzjt.zza(zzkcVar);
            }
            zzlVar.zzg.add(zzgVar);
        }
    }

    public static final class zzm extends zzjt<zzm, zza> implements zzle {
        private static final zzm zzc;
        private static volatile zzll<zzm> zzd;
        private zzjz zze = zzjt.zzcg();
        private zzjz zzf = zzjt.zzcg();
        private zzkc<zze> zzg = zzjt.zzch();
        private zzkc<zzn> zzh = zzjt.zzch();

        public static final class zza extends zzjt.zzb<zzm, zza> implements zzle {
            public final zza zza(Iterable<? extends zze> iterable) {
                zzak();
                zzm.zza((zzm) this.zza, iterable);
                return this;
            }

            public final zza zzb(Iterable<? extends Long> iterable) {
                zzak();
                zzm.zzb((zzm) this.zza, iterable);
                return this;
            }

            public final zza zzc(Iterable<? extends zzn> iterable) {
                zzak();
                zzm.zzc((zzm) this.zza, iterable);
                return this;
            }

            public final zza zzd(Iterable<? extends Long> iterable) {
                zzak();
                zzm.zzd((zzm) this.zza, iterable);
                return this;
            }

            private zza() {
                super(zzm.zzc);
            }

            public final zza zza() {
                zzak();
                zzm.zza((zzm) this.zza);
                return this;
            }

            public final zza zzb() {
                zzak();
                zzm.zzb((zzm) this.zza);
                return this;
            }

            public final zza zzc() {
                zzak();
                zzm.zzc((zzm) this.zza);
                return this;
            }

            public final zza zzd() {
                zzak();
                zzm.zzd((zzm) this.zza);
                return this;
            }
        }

        static {
            zzm zzmVar = new zzm();
            zzc = zzmVar;
            zzjt.zza((Class<zzm>) zzm.class, zzmVar);
        }

        private zzm() {
        }

        public static zza zze() {
            return zzc.zzcc();
        }

        public static zzm zzg() {
            return zzc;
        }

        public final int zza() {
            return this.zzg.size();
        }

        public final int zzb() {
            return this.zzf.size();
        }

        public final int zzc() {
            return this.zzh.size();
        }

        public final int zzd() {
            return this.zze.size();
        }

        public final List<zze> zzh() {
            return this.zzg;
        }

        public final List<Long> zzi() {
            return this.zzf;
        }

        public final List<zzn> zzj() {
            return this.zzh;
        }

        public final List<Long> zzk() {
            return this.zze;
        }

        public static /* synthetic */ void zzb(zzm zzmVar, Iterable iterable) {
            zzjz zzjzVar = zzmVar.zzf;
            if (!zzjzVar.zzc()) {
                zzmVar.zzf = zzjt.zza(zzjzVar);
            }
            zzib.zza(iterable, zzmVar.zzf);
        }

        public static /* synthetic */ void zzc(zzm zzmVar, Iterable iterable) {
            zzkc<zzn> zzkcVar = zzmVar.zzh;
            if (!zzkcVar.zzc()) {
                zzmVar.zzh = zzjt.zza(zzkcVar);
            }
            zzib.zza(iterable, zzmVar.zzh);
        }

        public static /* synthetic */ void zzd(zzm zzmVar, Iterable iterable) {
            zzjz zzjzVar = zzmVar.zze;
            if (!zzjzVar.zzc()) {
                zzmVar.zze = zzjt.zza(zzjzVar);
            }
            zzib.zza(iterable, zzmVar.zze);
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzm();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0004\u0000\u0001\u0015\u0002\u0015\u0003\u001b\u0004\u001b", new Object[]{"zze", "zzf", "zzg", zze.class, "zzh", zzn.class});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzm> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzm.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zzb(zzm zzmVar) {
            zzmVar.zzf = zzjt.zzcg();
        }

        public static /* synthetic */ void zzc(zzm zzmVar) {
            zzmVar.zzh = zzjt.zzch();
        }

        public static /* synthetic */ void zzd(zzm zzmVar) {
            zzmVar.zze = zzjt.zzcg();
        }

        public static /* synthetic */ void zza(zzm zzmVar, Iterable iterable) {
            zzkc<zze> zzkcVar = zzmVar.zzg;
            if (!zzkcVar.zzc()) {
                zzmVar.zzg = zzjt.zza(zzkcVar);
            }
            zzib.zza(iterable, zzmVar.zzg);
        }

        public static /* synthetic */ void zza(zzm zzmVar) {
            zzmVar.zzg = zzjt.zzch();
        }
    }

    public static final class zzn extends zzjt<zzn, zza> implements zzle {
        private static final zzn zzc;
        private static volatile zzll<zzn> zzd;
        private int zze;
        private int zzf;
        private zzjz zzg = zzjt.zzcg();

        public static final class zza extends zzjt.zzb<zzn, zza> implements zzle {
            public final zza zza(Iterable<? extends Long> iterable) {
                zzak();
                zzn.zza((zzn) this.zza, iterable);
                return this;
            }

            private zza() {
                super(zzn.zzc);
            }

            public final zza zza(int i7) {
                zzak();
                zzn.zza((zzn) this.zza, i7);
                return this;
            }
        }

        static {
            zzn zznVar = new zzn();
            zzc = zznVar;
            zzjt.zza((Class<zzn>) zzn.class, zznVar);
        }

        private zzn() {
        }

        public static zza zzc() {
            return zzc.zzcc();
        }

        public final int zza() {
            return this.zzg.size();
        }

        public final int zzb() {
            return this.zzf;
        }

        public final List<Long> zze() {
            return this.zzg;
        }

        public final boolean zzf() {
            return (this.zze & 1) != 0;
        }

        public final long zza(int i7) {
            return this.zzg.zzb(i7);
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzn();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001င\u0000\u0002\u0014", new Object[]{"zze", "zzf", "zzg"});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzn> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzn.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zza(zzn zznVar, Iterable iterable) {
            zzjz zzjzVar = zznVar.zzg;
            if (!zzjzVar.zzc()) {
                zznVar.zzg = zzjt.zza(zzjzVar);
            }
            zzib.zza(iterable, zznVar.zzg);
        }

        public static /* synthetic */ void zza(zzn zznVar, int i7) {
            zznVar.zze |= 1;
            zznVar.zzf = i7;
        }
    }

    public static final class zzo extends zzjt<zzo, zza> implements zzle {
        private static final zzo zzc;
        private static volatile zzll<zzo> zzd;
        private int zze;
        private long zzf;
        private String zzg = "";
        private String zzh = "";
        private long zzi;
        private float zzj;
        private double zzk;

        public static final class zza extends zzjt.zzb<zzo, zza> implements zzle {
            public final zza zza() {
                zzak();
                zzo.zza((zzo) this.zza);
                return this;
            }

            public final zza zzb() {
                zzak();
                zzo.zzb((zzo) this.zza);
                return this;
            }

            public final zza zzc() {
                zzak();
                zzo.zzc((zzo) this.zza);
                return this;
            }

            private zza() {
                super(zzo.zzc);
            }

            public final zza zza(double d9) {
                zzak();
                zzo.zza((zzo) this.zza, d9);
                return this;
            }

            public final zza zzb(long j) {
                zzak();
                zzo.zzb((zzo) this.zza, j);
                return this;
            }

            public final zza zza(long j) {
                zzak();
                zzo.zza((zzo) this.zza, j);
                return this;
            }

            public final zza zzb(String str) {
                zzak();
                zzo.zzb((zzo) this.zza, str);
                return this;
            }

            public final zza zza(String str) {
                zzak();
                zzo.zza((zzo) this.zza, str);
                return this;
            }
        }

        static {
            zzo zzoVar = new zzo();
            zzc = zzoVar;
            zzjt.zza((Class<zzo>) zzo.class, zzoVar);
        }

        private zzo() {
        }

        public static zza zze() {
            return zzc.zzcc();
        }

        public final double zza() {
            return this.zzk;
        }

        public final float zzb() {
            return this.zzj;
        }

        public final long zzc() {
            return this.zzi;
        }

        public final long zzd() {
            return this.zzf;
        }

        public final String zzg() {
            return this.zzg;
        }

        public final String zzh() {
            return this.zzh;
        }

        public final boolean zzi() {
            return (this.zze & 32) != 0;
        }

        public final boolean zzj() {
            return (this.zze & 16) != 0;
        }

        public final boolean zzk() {
            return (this.zze & 8) != 0;
        }

        public final boolean zzl() {
            return (this.zze & 1) != 0;
        }

        public final boolean zzm() {
            return (this.zze & 4) != 0;
        }

        public static /* synthetic */ void zzb(zzo zzoVar) {
            zzoVar.zze &= -9;
            zzoVar.zzi = 0L;
        }

        public static /* synthetic */ void zzc(zzo zzoVar) {
            zzoVar.zze &= -5;
            zzoVar.zzh = zzc.zzh;
        }

        @Override // com.google.android.gms.internal.measurement.zzjt
        public final Object zza(int i7, Object obj, Object obj2) {
            switch (zzfx.zza[i7 - 1]) {
                case 1:
                    return new zzo();
                case 2:
                    return new zza();
                case 3:
                    return zzjt.zza(zzc, "\u0004\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဈ\u0001\u0003ဈ\u0002\u0004ဂ\u0003\u0005ခ\u0004\u0006က\u0005", new Object[]{"zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk"});
                case 4:
                    return zzc;
                case 5:
                    zzll<zzo> zzaVar = zzd;
                    if (zzaVar == null) {
                        synchronized (zzo.class) {
                            try {
                                zzaVar = zzd;
                                if (zzaVar == null) {
                                    zzaVar = new zzjt.zza<>(zzc);
                                    zzd = zzaVar;
                                }
                            } finally {
                            }
                            break;
                        }
                    }
                    return zzaVar;
                case 6:
                    return (byte) 1;
                case 7:
                    return null;
                default:
                    throw new UnsupportedOperationException();
            }
        }

        public static /* synthetic */ void zzb(zzo zzoVar, long j) {
            zzoVar.zze |= 1;
            zzoVar.zzf = j;
        }

        public static /* synthetic */ void zzb(zzo zzoVar, String str) {
            str.getClass();
            zzoVar.zze |= 4;
            zzoVar.zzh = str;
        }

        public static /* synthetic */ void zza(zzo zzoVar) {
            zzoVar.zze &= -33;
            zzoVar.zzk = 0.0d;
        }

        public static /* synthetic */ void zza(zzo zzoVar, double d9) {
            zzoVar.zze |= 32;
            zzoVar.zzk = d9;
        }

        public static /* synthetic */ void zza(zzo zzoVar, long j) {
            zzoVar.zze |= 8;
            zzoVar.zzi = j;
        }

        public static /* synthetic */ void zza(zzo zzoVar, String str) {
            str.getClass();
            zzoVar.zze |= 2;
            zzoVar.zzg = str;
        }
    }
}
