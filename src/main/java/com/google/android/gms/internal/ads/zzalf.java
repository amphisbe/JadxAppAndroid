package com.google.android.gms.internal.ads;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class zzalf implements zzakt {
    private static final byte[] zza = {0, 7, 8, 15};
    private static final byte[] zzb = {0, 119, -120, -1};
    private static final byte[] zzc = {0, 17, 34, 51, 68, 85, 102, 119, -120, -103, -86, -69, -52, -35, -18, -1};
    private final Paint zzd;
    private final Paint zze;
    private final Canvas zzf;
    private final zzaky zzg;
    private final zzakx zzh;
    private final zzale zzi;
    private Bitmap zzj;

    public zzalf(List list) {
        zzen zzenVar = new zzen((byte[]) list.get(0));
        int iZzq = zzenVar.zzq();
        int iZzq2 = zzenVar.zzq();
        Paint paint = new Paint();
        this.zzd = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        paint.setPathEffect(null);
        Paint paint2 = new Paint();
        this.zze = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OVER));
        paint2.setPathEffect(null);
        this.zzf = new Canvas();
        this.zzg = new zzaky(719, 575, 0, 719, 0, 575);
        this.zzh = new zzakx(0, zzg(), zzh(), zzi());
        this.zzi = new zzale(iZzq, iZzq2);
    }

    private static int zzb(int i7, int i9, int i10, int i11) {
        return (i7 << 24) | (i9 << 16) | (i10 << 8) | i11;
    }

    private static zzakx zzc(zzem zzemVar, int i7) {
        int iZzd;
        int iZzd2;
        int iZzd3;
        int iZzd4;
        int i9 = 8;
        int iZzd5 = zzemVar.zzd(8);
        zzemVar.zzn(8);
        int[] iArrZzg = zzg();
        int[] iArrZzh = zzh();
        int[] iArrZzi = zzi();
        int i10 = i7 - 2;
        while (i10 > 0) {
            int iZzd6 = zzemVar.zzd(i9);
            int iZzd7 = zzemVar.zzd(i9);
            int[] iArr = (iZzd7 & 128) != 0 ? iArrZzg : (iZzd7 & 64) != 0 ? iArrZzh : iArrZzi;
            if ((iZzd7 & 1) != 0) {
                iZzd3 = zzemVar.zzd(i9);
                iZzd4 = zzemVar.zzd(i9);
                iZzd = zzemVar.zzd(i9);
                iZzd2 = zzemVar.zzd(i9);
                i10 -= 6;
            } else {
                int iZzd8 = zzemVar.zzd(6) << 2;
                int iZzd9 = zzemVar.zzd(4) << 4;
                i10 -= 4;
                iZzd = zzemVar.zzd(4) << 4;
                iZzd2 = zzemVar.zzd(2) << 6;
                iZzd3 = iZzd8;
                iZzd4 = iZzd9;
            }
            if (iZzd3 == 0) {
                iZzd2 = 255;
            }
            if (iZzd3 == 0) {
                iZzd = 0;
            }
            if (iZzd3 == 0) {
                iZzd4 = 0;
            }
            double d9 = iZzd3;
            String str = zzex.zza;
            double d10 = iZzd4 - 128;
            double d11 = iZzd - 128;
            iArr[iZzd6] = zzb((byte) (255 - (iZzd2 & 255)), Math.max(0, Math.min((int) ((1.402d * d10) + d9), 255)), Math.max(0, Math.min((int) ((d9 - (0.34414d * d11)) - (d10 * 0.71414d)), 255)), Math.max(0, Math.min((int) ((d11 * 1.772d) + d9), 255)));
            iZzd5 = iZzd5;
            i9 = 8;
        }
        return new zzakx(iZzd5, iArrZzg, iArrZzh, iArrZzi);
    }

    private static zzakz zzd(zzem zzemVar) {
        byte[] bArr;
        int iZzd = zzemVar.zzd(16);
        zzemVar.zzn(4);
        int iZzd2 = zzemVar.zzd(2);
        boolean zZzp = zzemVar.zzp();
        zzemVar.zzn(1);
        byte[] bArr2 = zzex.zzb;
        if (iZzd2 != 1) {
            if (iZzd2 == 0) {
                int iZzd3 = zzemVar.zzd(16);
                int iZzd4 = zzemVar.zzd(16);
                if (iZzd3 > 0) {
                    bArr2 = new byte[iZzd3];
                    zzemVar.zzi(bArr2, 0, iZzd3);
                }
                if (iZzd4 > 0) {
                    bArr = new byte[iZzd4];
                    zzemVar.zzi(bArr, 0, iZzd4);
                }
            }
            return new zzakz(iZzd, zZzp, bArr2, bArr);
        }
        zzemVar.zzn(zzemVar.zzd(8) * 16);
        bArr = bArr2;
        return new zzakz(iZzd, zZzp, bArr2, bArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01ef A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0228 A[LOOP:3: B:88:0x0172->B:119:0x0228, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0181  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void zze(byte[] r24, int[] r25, int r26, int r27, int r28, @androidx.annotation.Nullable android.graphics.Paint r29, android.graphics.Canvas r30) {
        /*
            Method dump skipped, instruction units count: 584
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzalf.zze(byte[], int[], int, int, int, android.graphics.Paint, android.graphics.Canvas):void");
    }

    private static byte[] zzf(int i7, int i9, zzem zzemVar) {
        byte[] bArr = new byte[i7];
        for (int i10 = 0; i10 < i7; i10++) {
            bArr[i10] = (byte) zzemVar.zzd(i9);
        }
        return bArr;
    }

    private static int[] zzg() {
        return new int[]{0, -1, -16777216, -8421505};
    }

    private static int[] zzh() {
        int[] iArr = new int[16];
        iArr[0] = 0;
        for (int i7 = 1; i7 < 16; i7++) {
            int i9 = i7 & 4;
            int i10 = i7 & 2;
            int i11 = i7 & 1;
            if (i7 < 8) {
                iArr[i7] = zzb(255, 1 != i11 ? 0 : 255, i10 != 0 ? 255 : 0, i9 != 0 ? 255 : 0);
            } else {
                iArr[i7] = zzb(255, 1 != i11 ? 0 : 127, i10 != 0 ? 127 : 0, i9 == 0 ? 0 : 127);
            }
        }
        return iArr;
    }

    private static int[] zzi() {
        int[] iArr = new int[256];
        iArr[0] = 0;
        for (int i7 = 0; i7 < 256; i7++) {
            if (i7 < 8) {
                iArr[i7] = zzb(63, 1 != (i7 & 1) ? 0 : 255, (i7 & 2) != 0 ? 255 : 0, (i7 & 4) == 0 ? 0 : 255);
            } else {
                int i9 = i7 & 136;
                if (i9 == 0) {
                    iArr[i7] = zzb(255, (1 != (i7 & 1) ? 0 : 85) + ((i7 & 16) != 0 ? 170 : 0), ((i7 & 2) != 0 ? 85 : 0) + ((i7 & 32) != 0 ? 170 : 0), ((i7 & 4) == 0 ? 0 : 85) + ((i7 & 64) == 0 ? 0 : 170));
                } else if (i9 == 8) {
                    iArr[i7] = zzb(127, (1 != (i7 & 1) ? 0 : 85) + ((i7 & 16) != 0 ? 170 : 0), ((i7 & 2) != 0 ? 85 : 0) + ((i7 & 32) != 0 ? 170 : 0), ((i7 & 4) == 0 ? 0 : 85) + ((i7 & 64) == 0 ? 0 : 170));
                } else if (i9 == 128) {
                    iArr[i7] = zzb(255, (1 != (i7 & 1) ? 0 : 43) + 127 + ((i7 & 16) != 0 ? 85 : 0), ((i7 & 2) != 0 ? 43 : 0) + 127 + ((i7 & 32) != 0 ? 85 : 0), ((i7 & 4) == 0 ? 0 : 43) + 127 + ((i7 & 64) == 0 ? 0 : 85));
                } else if (i9 == 136) {
                    iArr[i7] = zzb(255, (1 != (i7 & 1) ? 0 : 43) + ((i7 & 16) != 0 ? 85 : 0), ((i7 & 2) != 0 ? 43 : 0) + ((i7 & 32) != 0 ? 85 : 0), ((i7 & 4) == 0 ? 0 : 43) + ((i7 & 64) == 0 ? 0 : 85));
                }
            }
        }
        return iArr;
    }

    @Override // com.google.android.gms.internal.ads.zzakt
    public final void zza(byte[] bArr, int i7, int i9, zzaks zzaksVar, zzdn zzdnVar) {
        zzakl zzaklVar;
        char c5;
        char c8;
        char c10;
        int i10;
        zzale zzaleVar;
        zzaky zzakyVar;
        int i11;
        int i12;
        ArrayList arrayList;
        int i13;
        zzalc zzalcVar;
        int i14;
        int i15;
        zzalc zzalcVar2;
        int i16;
        int iZzd;
        int iZzd2;
        int iZzd3;
        int iZzd4;
        int i17;
        int iZzd5;
        zzem zzemVar = new zzem(bArr, i7 + i9);
        zzemVar.zzl(i7);
        while (zzemVar.zza() >= 48 && zzemVar.zzd(8) == 15) {
            zzale zzaleVar2 = this.zzi;
            int iZzd6 = zzemVar.zzd(8);
            int iZzd7 = zzemVar.zzd(16);
            int iZzd8 = zzemVar.zzd(16);
            int iZzb = zzemVar.zzb() + iZzd8;
            if (iZzd8 * 8 > zzemVar.zza()) {
                zzea.zzf("DvbParser", "Data field length exceeds limit");
                zzemVar.zzn(zzemVar.zza());
            } else {
                switch (iZzd6) {
                    case 16:
                        if (iZzd7 == zzaleVar2.zza) {
                            zzala zzalaVar = zzaleVar2.zzi;
                            int iZzd9 = zzemVar.zzd(8);
                            int iZzd10 = zzemVar.zzd(4);
                            int iZzd11 = zzemVar.zzd(2);
                            zzemVar.zzn(2);
                            SparseArray sparseArray = new SparseArray();
                            for (int i18 = iZzd8 - 2; i18 > 0; i18 -= 6) {
                                int iZzd12 = zzemVar.zzd(8);
                                zzemVar.zzn(8);
                                sparseArray.put(iZzd12, new zzalb(zzemVar.zzd(16), zzemVar.zzd(16)));
                            }
                            zzala zzalaVar2 = new zzala(iZzd9, iZzd10, iZzd11, sparseArray);
                            if (zzalaVar2.zzb != 0) {
                                zzaleVar2.zzi = zzalaVar2;
                                zzaleVar2.zzc.clear();
                                zzaleVar2.zzd.clear();
                                zzaleVar2.zze.clear();
                            } else if (zzalaVar != null) {
                                if (zzalaVar.zza != zzalaVar2.zza) {
                                    zzaleVar2.zzi = zzalaVar2;
                                }
                            }
                        }
                        break;
                    case 17:
                        zzala zzalaVar3 = zzaleVar2.zzi;
                        if (iZzd7 == zzaleVar2.zza && zzalaVar3 != null) {
                            int iZzd13 = zzemVar.zzd(8);
                            zzemVar.zzn(4);
                            boolean zZzp = zzemVar.zzp();
                            zzemVar.zzn(3);
                            int iZzd14 = zzemVar.zzd(16);
                            int iZzd15 = zzemVar.zzd(16);
                            int iZzd16 = zzemVar.zzd(3);
                            int iZzd17 = zzemVar.zzd(3);
                            zzemVar.zzn(2);
                            int iZzd18 = zzemVar.zzd(8);
                            int iZzd19 = zzemVar.zzd(8);
                            int iZzd20 = zzemVar.zzd(4);
                            int iZzd21 = zzemVar.zzd(2);
                            zzemVar.zzn(2);
                            int i19 = iZzd8 - 10;
                            SparseArray sparseArray2 = new SparseArray();
                            while (i19 > 0) {
                                int iZzd22 = zzemVar.zzd(16);
                                int iZzd23 = zzemVar.zzd(2);
                                int iZzd24 = zzemVar.zzd(2);
                                int iZzd25 = zzemVar.zzd(12);
                                zzemVar.zzn(4);
                                int iZzd26 = zzemVar.zzd(12);
                                int i20 = i19 - 6;
                                if (iZzd23 == 1) {
                                    i19 -= 8;
                                    i16 = iZzd23;
                                    iZzd = zzemVar.zzd(8);
                                    iZzd2 = zzemVar.zzd(8);
                                } else if (iZzd23 == 2) {
                                    iZzd23 = 2;
                                    i19 -= 8;
                                    i16 = iZzd23;
                                    iZzd = zzemVar.zzd(8);
                                    iZzd2 = zzemVar.zzd(8);
                                } else {
                                    i16 = iZzd23;
                                    i19 = i20;
                                    iZzd = 0;
                                    iZzd2 = 0;
                                }
                                sparseArray2.put(iZzd22, new zzald(i16, iZzd24, iZzd25, iZzd26, iZzd, iZzd2));
                            }
                            zzalc zzalcVar3 = new zzalc(iZzd13, zZzp, iZzd14, iZzd15, iZzd16, iZzd17, iZzd18, iZzd19, iZzd20, iZzd21, sparseArray2);
                            if (zzalaVar3.zzb == 0 && (zzalcVar2 = (zzalc) zzaleVar2.zzc.get(zzalcVar3.zza)) != null) {
                                int i21 = 0;
                                while (true) {
                                    SparseArray sparseArray3 = zzalcVar2.zzj;
                                    if (i21 < sparseArray3.size()) {
                                        zzalcVar3.zzj.put(sparseArray3.keyAt(i21), (zzald) sparseArray3.valueAt(i21));
                                        i21++;
                                    }
                                }
                            }
                            zzaleVar2.zzc.put(zzalcVar3.zza, zzalcVar3);
                        }
                        break;
                    case 18:
                        if (iZzd7 == zzaleVar2.zza) {
                            zzakx zzakxVarZzc = zzc(zzemVar, iZzd8);
                            zzaleVar2.zzd.put(zzakxVarZzc.zza, zzakxVarZzc);
                        } else if (iZzd7 == zzaleVar2.zzb) {
                            zzakx zzakxVarZzc2 = zzc(zzemVar, iZzd8);
                            zzaleVar2.zzf.put(zzakxVarZzc2.zza, zzakxVarZzc2);
                        }
                        break;
                    case 19:
                        if (iZzd7 == zzaleVar2.zza) {
                            zzakz zzakzVarZzd = zzd(zzemVar);
                            zzaleVar2.zze.put(zzakzVarZzd.zza, zzakzVarZzd);
                        } else if (iZzd7 == zzaleVar2.zzb) {
                            zzakz zzakzVarZzd2 = zzd(zzemVar);
                            zzaleVar2.zzg.put(zzakzVarZzd2.zza, zzakzVarZzd2);
                        }
                        break;
                    case 20:
                        if (iZzd7 == zzaleVar2.zza) {
                            zzemVar.zzn(4);
                            boolean zZzp2 = zzemVar.zzp();
                            zzemVar.zzn(3);
                            int iZzd27 = zzemVar.zzd(16);
                            int iZzd28 = zzemVar.zzd(16);
                            if (zZzp2) {
                                int iZzd29 = zzemVar.zzd(16);
                                iZzd3 = zzemVar.zzd(16);
                                iZzd5 = zzemVar.zzd(16);
                                iZzd4 = zzemVar.zzd(16);
                                i17 = iZzd29;
                            } else {
                                iZzd3 = iZzd27;
                                iZzd4 = iZzd28;
                                i17 = 0;
                                iZzd5 = 0;
                            }
                            zzaleVar2.zzh = new zzaky(iZzd27, iZzd28, i17, iZzd3, iZzd5, iZzd4);
                        }
                        break;
                }
                zzemVar.zzo(iZzb - zzemVar.zzb());
            }
        }
        zzale zzaleVar3 = this.zzi;
        zzala zzalaVar4 = zzaleVar3.zzi;
        if (zzalaVar4 == null) {
            zzaklVar = new zzakl(zzfyq.zzn(), -9223372036854775807L, -9223372036854775807L);
        } else {
            zzaky zzakyVar2 = zzaleVar3.zzh;
            if (zzakyVar2 == null) {
                zzakyVar2 = this.zzg;
            }
            Bitmap bitmap = this.zzj;
            if (bitmap == null || zzakyVar2.zza + 1 != bitmap.getWidth() || zzakyVar2.zzb + 1 != this.zzj.getHeight()) {
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(zzakyVar2.zza + 1, zzakyVar2.zzb + 1, Bitmap.Config.ARGB_8888);
                this.zzj = bitmapCreateBitmap;
                this.zzf.setBitmap(bitmapCreateBitmap);
            }
            ArrayList arrayList2 = new ArrayList();
            SparseArray sparseArray4 = zzalaVar4.zzc;
            int i22 = 0;
            while (i22 < sparseArray4.size()) {
                Canvas canvas = this.zzf;
                canvas.save();
                zzalb zzalbVar = (zzalb) sparseArray4.valueAt(i22);
                zzalc zzalcVar4 = (zzalc) zzaleVar3.zzc.get(sparseArray4.keyAt(i22));
                int i23 = zzalbVar.zza + zzakyVar2.zzc;
                int i24 = zzalbVar.zzb + zzakyVar2.zze;
                int i25 = zzalcVar4.zzc;
                int i26 = i23 + i25;
                int iMin = Math.min(i26, zzakyVar2.zzd);
                int i27 = zzalcVar4.zzd;
                int i28 = i24 + i27;
                canvas.clipRect(i23, i24, iMin, Math.min(i28, zzakyVar2.zzf));
                int i29 = zzalcVar4.zzf;
                zzakx zzakxVar = (zzakx) zzaleVar3.zzd.get(i29);
                if (zzakxVar == null && (zzakxVar = (zzakx) zzaleVar3.zzf.get(i29)) == null) {
                    zzakxVar = this.zzh;
                }
                SparseArray sparseArray5 = zzalcVar4.zzj;
                SparseArray sparseArray6 = sparseArray4;
                int i30 = i26;
                int i31 = 0;
                while (i31 < sparseArray5.size()) {
                    int iKeyAt = sparseArray5.keyAt(i31);
                    SparseArray sparseArray7 = sparseArray5;
                    zzald zzaldVar = (zzald) sparseArray5.valueAt(i31);
                    int i32 = i25;
                    zzakz zzakzVar = (zzakz) zzaleVar3.zze.get(iKeyAt);
                    if (zzakzVar == null) {
                        zzakzVar = (zzakz) zzaleVar3.zzg.get(iKeyAt);
                    }
                    if (zzakzVar != null) {
                        Paint paint = zzakzVar.zzb ? null : this.zzd;
                        int i33 = zzalcVar4.zze;
                        zzaleVar = zzaleVar3;
                        int i34 = zzaldVar.zza + i23;
                        int i35 = zzaldVar.zzb + i24;
                        int i36 = i23;
                        int[] iArr = i33 == 3 ? zzakxVar.zzd : i33 == 2 ? zzakxVar.zzc : zzakxVar.zzb;
                        i12 = i22;
                        i14 = i30;
                        arrayList = arrayList2;
                        zzakyVar = zzakyVar2;
                        i15 = i32;
                        i13 = i36;
                        i11 = i27;
                        zzalcVar = zzalcVar4;
                        zze(zzakzVar.zzc, iArr, i33, i34, i35, paint, canvas);
                        zze(zzakzVar.zzd, iArr, i33, i34, i35 + 1, paint, canvas);
                    } else {
                        zzaleVar = zzaleVar3;
                        zzakyVar = zzakyVar2;
                        i11 = i27;
                        i12 = i22;
                        arrayList = arrayList2;
                        i13 = i23;
                        zzalcVar = zzalcVar4;
                        i14 = i30;
                        i15 = i32;
                    }
                    i31++;
                    i23 = i13;
                    zzalcVar4 = zzalcVar;
                    i30 = i14;
                    sparseArray5 = sparseArray7;
                    zzaleVar3 = zzaleVar;
                    i22 = i12;
                    arrayList2 = arrayList;
                    zzakyVar2 = zzakyVar;
                    i27 = i11;
                    i25 = i15;
                }
                zzale zzaleVar4 = zzaleVar3;
                zzaky zzakyVar3 = zzakyVar2;
                int i37 = i27;
                int i38 = i22;
                ArrayList arrayList3 = arrayList2;
                int i39 = i25;
                int i40 = i23;
                zzalc zzalcVar5 = zzalcVar4;
                int i41 = i30;
                float f5 = i24;
                float f10 = i40;
                if (zzalcVar5.zzb) {
                    int i42 = zzalcVar5.zze;
                    if (i42 == 3) {
                        i10 = zzakxVar.zzd[zzalcVar5.zzg];
                        c10 = 2;
                    } else {
                        c10 = 2;
                        i10 = i42 == 2 ? zzakxVar.zzc[zzalcVar5.zzh] : zzakxVar.zzb[zzalcVar5.zzi];
                    }
                    Paint paint2 = this.zze;
                    paint2.setColor(i10);
                    float f11 = i28;
                    float f12 = i41;
                    c5 = c10;
                    c8 = 3;
                    canvas.drawRect(f10, f5, f12, f11, paint2);
                } else {
                    c5 = 2;
                    c8 = 3;
                }
                zzcs zzcsVar = new zzcs();
                zzcsVar.zzc(Bitmap.createBitmap(this.zzj, i40, i24, i39, i37));
                zzakyVar2 = zzakyVar3;
                float f13 = zzakyVar2.zza;
                zzcsVar.zzh(f10 / f13);
                zzcsVar.zzi(0);
                float f14 = zzakyVar2.zzb;
                zzcsVar.zze(f5 / f14, 0);
                zzcsVar.zzf(0);
                zzcsVar.zzk(i39 / f13);
                zzcsVar.zzd(i37 / f14);
                arrayList3.add(zzcsVar.zzq());
                canvas.drawColor(0, PorterDuff.Mode.CLEAR);
                canvas.restore();
                sparseArray4 = sparseArray6;
                arrayList2 = arrayList3;
                i22 = i38 + 1;
                zzaleVar3 = zzaleVar4;
            }
            zzaklVar = new zzakl(arrayList2, -9223372036854775807L, -9223372036854775807L);
        }
        zzdnVar.zza(zzaklVar);
    }
}
