package n3;

import C1.z;
import android.database.Cursor;
import com.bumptech.glide.d;
import com.chuckerteam.chucker.internal.data.entity.HttpTransaction;
import com.chuckerteam.chucker.internal.data.room.ChuckerDatabase_Impl;
import com.mbridge.msdk.MBridgeConstans;
import com.ss.texturerender.TextureRenderKeys;
import d3.C3302c;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: n3.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class CallableC4013a implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f34891a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ z f34892b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ C4015c f34893c;

    public /* synthetic */ CallableC4013a(C4015c c4015c, z zVar, int i7) {
        this.f34891a = i7;
        this.f34893c = c4015c;
        this.f34892b = zVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        Cursor cursorS0;
        String string;
        int i7;
        String string2;
        int i9;
        Long lValueOf;
        int i10;
        String string3;
        int i11;
        Integer numValueOf;
        int i12;
        String string4;
        int i13;
        String string5;
        int i14;
        Long lValueOf2;
        int i15;
        String string6;
        int i16;
        String string7;
        int i17;
        Long lValueOf3;
        int i18;
        String string8;
        int i19;
        byte[] blob;
        int i20;
        z zVar;
        int iM;
        int iM2;
        int iM3;
        int iM4;
        int iM5;
        int iM6;
        int iM7;
        int iM8;
        int iM9;
        int iM10;
        int iM11;
        int iM12;
        int iM13;
        int iM14;
        Long lValueOf4;
        int i21;
        int i22;
        int i23;
        boolean z3;
        switch (this.f34891a) {
            case 0:
                cursorS0 = d.s0((ChuckerDatabase_Impl) this.f34893c.f34895b, this.f34892b);
                try {
                    ArrayList arrayList = new ArrayList(cursorS0.getCount());
                    while (cursorS0.moveToNext()) {
                        arrayList.add(new C3302c(cursorS0.getLong(0), cursorS0.isNull(1) ? null : Long.valueOf(cursorS0.getLong(1)), cursorS0.isNull(2) ? null : Long.valueOf(cursorS0.getLong(2)), cursorS0.isNull(3) ? null : cursorS0.getString(3), cursorS0.isNull(4) ? null : cursorS0.getString(4), cursorS0.isNull(5) ? null : cursorS0.getString(5), cursorS0.isNull(6) ? null : cursorS0.getString(6), cursorS0.isNull(7) ? null : cursorS0.getString(7), cursorS0.isNull(8) ? null : Integer.valueOf(cursorS0.getInt(8)), cursorS0.isNull(9) ? null : Long.valueOf(cursorS0.getLong(9)), cursorS0.isNull(10) ? null : Long.valueOf(cursorS0.getLong(10)), cursorS0.isNull(11) ? null : cursorS0.getString(11), cursorS0.getInt(12) != 0, cursorS0.isNull(13) ? null : cursorS0.getString(13)));
                        break;
                    }
                    return arrayList;
                } finally {
                }
            case 1:
                cursorS0 = d.s0((ChuckerDatabase_Impl) this.f34893c.f34895b, this.f34892b);
                try {
                    int iM15 = com.bumptech.glide.c.m(cursorS0, "id");
                    int iM16 = com.bumptech.glide.c.m(cursorS0, "requestDate");
                    int iM17 = com.bumptech.glide.c.m(cursorS0, "responseDate");
                    int iM18 = com.bumptech.glide.c.m(cursorS0, "tookMs");
                    int iM19 = com.bumptech.glide.c.m(cursorS0, "protocol");
                    int iM20 = com.bumptech.glide.c.m(cursorS0, "method");
                    int iM21 = com.bumptech.glide.c.m(cursorS0, "url");
                    int iM22 = com.bumptech.glide.c.m(cursorS0, TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST);
                    int iM23 = com.bumptech.glide.c.m(cursorS0, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                    int iM24 = com.bumptech.glide.c.m(cursorS0, "scheme");
                    int iM25 = com.bumptech.glide.c.m(cursorS0, "responseTlsVersion");
                    int iM26 = com.bumptech.glide.c.m(cursorS0, "responseCipherSuite");
                    int iM27 = com.bumptech.glide.c.m(cursorS0, "requestPayloadSize");
                    int iM28 = com.bumptech.glide.c.m(cursorS0, "requestContentType");
                    int iM29 = com.bumptech.glide.c.m(cursorS0, "requestHeaders");
                    int iM30 = com.bumptech.glide.c.m(cursorS0, "requestHeadersSize");
                    int iM31 = com.bumptech.glide.c.m(cursorS0, "requestBody");
                    int iM32 = com.bumptech.glide.c.m(cursorS0, "isRequestBodyEncoded");
                    int iM33 = com.bumptech.glide.c.m(cursorS0, "responseCode");
                    int iM34 = com.bumptech.glide.c.m(cursorS0, "responseMessage");
                    int iM35 = com.bumptech.glide.c.m(cursorS0, "error");
                    int iM36 = com.bumptech.glide.c.m(cursorS0, "responsePayloadSize");
                    int iM37 = com.bumptech.glide.c.m(cursorS0, "responseContentType");
                    int iM38 = com.bumptech.glide.c.m(cursorS0, "responseHeaders");
                    int iM39 = com.bumptech.glide.c.m(cursorS0, "responseHeadersSize");
                    int iM40 = com.bumptech.glide.c.m(cursorS0, "responseBody");
                    int iM41 = com.bumptech.glide.c.m(cursorS0, "isResponseBodyEncoded");
                    int iM42 = com.bumptech.glide.c.m(cursorS0, "responseImageData");
                    int iM43 = com.bumptech.glide.c.m(cursorS0, "graphQlDetected");
                    int iM44 = com.bumptech.glide.c.m(cursorS0, "graphQlOperationName");
                    if (cursorS0.moveToFirst()) {
                        long j = cursorS0.getLong(iM15);
                        Long lValueOf5 = cursorS0.isNull(iM16) ? null : Long.valueOf(cursorS0.getLong(iM16));
                        Long lValueOf6 = cursorS0.isNull(iM17) ? null : Long.valueOf(cursorS0.getLong(iM17));
                        Long lValueOf7 = cursorS0.isNull(iM18) ? null : Long.valueOf(cursorS0.getLong(iM18));
                        String string9 = cursorS0.isNull(iM19) ? null : cursorS0.getString(iM19);
                        String string10 = cursorS0.isNull(iM20) ? null : cursorS0.getString(iM20);
                        String string11 = cursorS0.isNull(iM21) ? null : cursorS0.getString(iM21);
                        String string12 = cursorS0.isNull(iM22) ? null : cursorS0.getString(iM22);
                        String string13 = cursorS0.isNull(iM23) ? null : cursorS0.getString(iM23);
                        String string14 = cursorS0.isNull(iM24) ? null : cursorS0.getString(iM24);
                        String string15 = cursorS0.isNull(iM25) ? null : cursorS0.getString(iM25);
                        String string16 = cursorS0.isNull(iM26) ? null : cursorS0.getString(iM26);
                        Long lValueOf8 = cursorS0.isNull(iM27) ? null : Long.valueOf(cursorS0.getLong(iM27));
                        if (cursorS0.isNull(iM28)) {
                            i7 = iM29;
                            string = null;
                        } else {
                            string = cursorS0.getString(iM28);
                            i7 = iM29;
                        }
                        if (cursorS0.isNull(i7)) {
                            i9 = iM30;
                            string2 = null;
                        } else {
                            string2 = cursorS0.getString(i7);
                            i9 = iM30;
                        }
                        if (cursorS0.isNull(i9)) {
                            i10 = iM31;
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorS0.getLong(i9));
                            i10 = iM31;
                        }
                        if (cursorS0.isNull(i10)) {
                            i11 = iM32;
                            string3 = null;
                        } else {
                            string3 = cursorS0.getString(i10);
                            i11 = iM32;
                        }
                        boolean z7 = cursorS0.getInt(i11) != 0;
                        if (cursorS0.isNull(iM33)) {
                            i12 = iM34;
                            numValueOf = null;
                        } else {
                            numValueOf = Integer.valueOf(cursorS0.getInt(iM33));
                            i12 = iM34;
                        }
                        if (cursorS0.isNull(i12)) {
                            i13 = iM35;
                            string4 = null;
                        } else {
                            string4 = cursorS0.getString(i12);
                            i13 = iM35;
                        }
                        if (cursorS0.isNull(i13)) {
                            i14 = iM36;
                            string5 = null;
                        } else {
                            string5 = cursorS0.getString(i13);
                            i14 = iM36;
                        }
                        if (cursorS0.isNull(i14)) {
                            i15 = iM37;
                            lValueOf2 = null;
                        } else {
                            lValueOf2 = Long.valueOf(cursorS0.getLong(i14));
                            i15 = iM37;
                        }
                        if (cursorS0.isNull(i15)) {
                            i16 = iM38;
                            string6 = null;
                        } else {
                            string6 = cursorS0.getString(i15);
                            i16 = iM38;
                        }
                        if (cursorS0.isNull(i16)) {
                            i17 = iM39;
                            string7 = null;
                        } else {
                            string7 = cursorS0.getString(i16);
                            i17 = iM39;
                        }
                        if (cursorS0.isNull(i17)) {
                            i18 = iM40;
                            lValueOf3 = null;
                        } else {
                            lValueOf3 = Long.valueOf(cursorS0.getLong(i17));
                            i18 = iM40;
                        }
                        if (cursorS0.isNull(i18)) {
                            i19 = iM41;
                            string8 = null;
                        } else {
                            string8 = cursorS0.getString(i18);
                            i19 = iM41;
                        }
                        boolean z10 = cursorS0.getInt(i19) != 0;
                        if (cursorS0.isNull(iM42)) {
                            i20 = iM43;
                            blob = null;
                        } else {
                            blob = cursorS0.getBlob(iM42);
                            i20 = iM43;
                        }
                        httpTransaction = new HttpTransaction(j, lValueOf5, lValueOf6, lValueOf7, string9, string10, string11, string12, string13, string14, string15, string16, lValueOf8, string, string2, lValueOf, string3, z7, numValueOf, string4, string5, lValueOf2, string6, string7, lValueOf3, string8, z10, blob, cursorS0.getInt(i20) != 0, cursorS0.isNull(iM44) ? null : cursorS0.getString(iM44));
                        break;
                    }
                    return httpTransaction;
                } finally {
                }
            case 2:
                ChuckerDatabase_Impl chuckerDatabase_Impl = (ChuckerDatabase_Impl) this.f34893c.f34895b;
                z zVar2 = this.f34892b;
                Cursor cursorS02 = d.s0(chuckerDatabase_Impl, zVar2);
                try {
                    iM = com.bumptech.glide.c.m(cursorS02, "id");
                    iM2 = com.bumptech.glide.c.m(cursorS02, "requestDate");
                    iM3 = com.bumptech.glide.c.m(cursorS02, "responseDate");
                    iM4 = com.bumptech.glide.c.m(cursorS02, "tookMs");
                    iM5 = com.bumptech.glide.c.m(cursorS02, "protocol");
                    iM6 = com.bumptech.glide.c.m(cursorS02, "method");
                    iM7 = com.bumptech.glide.c.m(cursorS02, "url");
                    iM8 = com.bumptech.glide.c.m(cursorS02, TextureRenderKeys.KEY_IS_BMF_VQSCORE_HOST);
                    iM9 = com.bumptech.glide.c.m(cursorS02, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                    iM10 = com.bumptech.glide.c.m(cursorS02, "scheme");
                    iM11 = com.bumptech.glide.c.m(cursorS02, "responseTlsVersion");
                    iM12 = com.bumptech.glide.c.m(cursorS02, "responseCipherSuite");
                    iM13 = com.bumptech.glide.c.m(cursorS02, "requestPayloadSize");
                    iM14 = com.bumptech.glide.c.m(cursorS02, "requestContentType");
                    zVar = zVar2;
                } catch (Throwable th) {
                    th = th;
                    zVar = zVar2;
                }
                try {
                    int iM45 = com.bumptech.glide.c.m(cursorS02, "requestHeaders");
                    int iM46 = com.bumptech.glide.c.m(cursorS02, "requestHeadersSize");
                    int iM47 = com.bumptech.glide.c.m(cursorS02, "requestBody");
                    int iM48 = com.bumptech.glide.c.m(cursorS02, "isRequestBodyEncoded");
                    int iM49 = com.bumptech.glide.c.m(cursorS02, "responseCode");
                    int iM50 = com.bumptech.glide.c.m(cursorS02, "responseMessage");
                    int iM51 = com.bumptech.glide.c.m(cursorS02, "error");
                    int iM52 = com.bumptech.glide.c.m(cursorS02, "responsePayloadSize");
                    int iM53 = com.bumptech.glide.c.m(cursorS02, "responseContentType");
                    int iM54 = com.bumptech.glide.c.m(cursorS02, "responseHeaders");
                    int iM55 = com.bumptech.glide.c.m(cursorS02, "responseHeadersSize");
                    int iM56 = com.bumptech.glide.c.m(cursorS02, "responseBody");
                    int iM57 = com.bumptech.glide.c.m(cursorS02, "isResponseBodyEncoded");
                    int iM58 = com.bumptech.glide.c.m(cursorS02, "responseImageData");
                    int iM59 = com.bumptech.glide.c.m(cursorS02, "graphQlDetected");
                    int iM60 = com.bumptech.glide.c.m(cursorS02, "graphQlOperationName");
                    int i24 = iM14;
                    ArrayList arrayList2 = new ArrayList(cursorS02.getCount());
                    while (cursorS02.moveToNext()) {
                        long j9 = cursorS02.getLong(iM);
                        Long lValueOf9 = cursorS02.isNull(iM2) ? null : Long.valueOf(cursorS02.getLong(iM2));
                        Long lValueOf10 = cursorS02.isNull(iM3) ? null : Long.valueOf(cursorS02.getLong(iM3));
                        Long lValueOf11 = cursorS02.isNull(iM4) ? null : Long.valueOf(cursorS02.getLong(iM4));
                        String string17 = cursorS02.isNull(iM5) ? null : cursorS02.getString(iM5);
                        String string18 = cursorS02.isNull(iM6) ? null : cursorS02.getString(iM6);
                        String string19 = cursorS02.isNull(iM7) ? null : cursorS02.getString(iM7);
                        String string20 = cursorS02.isNull(iM8) ? null : cursorS02.getString(iM8);
                        String string21 = cursorS02.isNull(iM9) ? null : cursorS02.getString(iM9);
                        String string22 = cursorS02.isNull(iM10) ? null : cursorS02.getString(iM10);
                        String string23 = cursorS02.isNull(iM11) ? null : cursorS02.getString(iM11);
                        String string24 = cursorS02.isNull(iM12) ? null : cursorS02.getString(iM12);
                        if (cursorS02.isNull(iM13)) {
                            i21 = i24;
                            lValueOf4 = null;
                        } else {
                            lValueOf4 = Long.valueOf(cursorS02.getLong(iM13));
                            i21 = i24;
                        }
                        String string25 = cursorS02.isNull(i21) ? null : cursorS02.getString(i21);
                        int i25 = iM45;
                        int i26 = iM;
                        String string26 = cursorS02.isNull(i25) ? null : cursorS02.getString(i25);
                        int i27 = iM46;
                        Long lValueOf12 = cursorS02.isNull(i27) ? null : Long.valueOf(cursorS02.getLong(i27));
                        int i28 = iM47;
                        String string27 = cursorS02.isNull(i28) ? null : cursorS02.getString(i28);
                        int i29 = iM48;
                        if (cursorS02.getInt(i29) != 0) {
                            i22 = i29;
                            i23 = iM49;
                            z3 = true;
                        } else {
                            i22 = i29;
                            i23 = iM49;
                            z3 = false;
                        }
                        Integer numValueOf2 = cursorS02.isNull(i23) ? null : Integer.valueOf(cursorS02.getInt(i23));
                        int i30 = iM50;
                        int i31 = i23;
                        String string28 = cursorS02.isNull(i30) ? null : cursorS02.getString(i30);
                        int i32 = iM51;
                        String string29 = cursorS02.isNull(i32) ? null : cursorS02.getString(i32);
                        int i33 = iM52;
                        Long lValueOf13 = cursorS02.isNull(i33) ? null : Long.valueOf(cursorS02.getLong(i33));
                        int i34 = iM53;
                        String string30 = cursorS02.isNull(i34) ? null : cursorS02.getString(i34);
                        int i35 = iM54;
                        String string31 = cursorS02.isNull(i35) ? null : cursorS02.getString(i35);
                        int i36 = iM55;
                        Long lValueOf14 = cursorS02.isNull(i36) ? null : Long.valueOf(cursorS02.getLong(i36));
                        int i37 = iM56;
                        String string32 = cursorS02.isNull(i37) ? null : cursorS02.getString(i37);
                        int i38 = iM57;
                        int i39 = iM58;
                        boolean z11 = cursorS02.getInt(i38) != 0;
                        byte[] blob2 = cursorS02.isNull(i39) ? null : cursorS02.getBlob(i39);
                        int i40 = iM59;
                        boolean z12 = cursorS02.getInt(i40) != 0;
                        int i41 = iM60;
                        arrayList2.add(new HttpTransaction(j9, lValueOf9, lValueOf10, lValueOf11, string17, string18, string19, string20, string21, string22, string23, string24, lValueOf4, string25, string26, lValueOf12, string27, z3, numValueOf2, string28, string29, lValueOf13, string30, string31, lValueOf14, string32, z11, blob2, z12, cursorS02.isNull(i41) ? null : cursorS02.getString(i41)));
                        iM = i26;
                        iM45 = i25;
                        iM46 = i27;
                        iM47 = i28;
                        iM49 = i31;
                        iM50 = i30;
                        iM51 = i32;
                        iM52 = i33;
                        iM53 = i34;
                        iM54 = i35;
                        iM55 = i36;
                        iM56 = i37;
                        iM58 = i39;
                        iM59 = i40;
                        iM48 = i22;
                        iM57 = i38;
                        iM60 = i41;
                        i24 = i21;
                        break;
                    }
                    cursorS02.close();
                    zVar.release();
                    return arrayList2;
                } catch (Throwable th2) {
                    th = th2;
                    cursorS02.close();
                    zVar.release();
                    throw th;
                }
            default:
                cursorS0 = d.s0((ChuckerDatabase_Impl) this.f34893c.f34895b, this.f34892b);
                try {
                    ArrayList arrayList3 = new ArrayList(cursorS0.getCount());
                    while (cursorS0.moveToNext()) {
                        arrayList3.add(new C3302c(cursorS0.getLong(0), cursorS0.isNull(1) ? null : Long.valueOf(cursorS0.getLong(1)), cursorS0.isNull(2) ? null : Long.valueOf(cursorS0.getLong(2)), cursorS0.isNull(3) ? null : cursorS0.getString(3), cursorS0.isNull(4) ? null : cursorS0.getString(4), cursorS0.isNull(5) ? null : cursorS0.getString(5), cursorS0.isNull(6) ? null : cursorS0.getString(6), cursorS0.isNull(7) ? null : cursorS0.getString(7), cursorS0.isNull(8) ? null : Integer.valueOf(cursorS0.getInt(8)), cursorS0.isNull(9) ? null : Long.valueOf(cursorS0.getLong(9)), cursorS0.isNull(10) ? null : Long.valueOf(cursorS0.getLong(10)), cursorS0.isNull(11) ? null : cursorS0.getString(11), cursorS0.getInt(12) != 0, cursorS0.isNull(13) ? null : cursorS0.getString(13)));
                        break;
                    }
                    return arrayList3;
                } finally {
                }
        }
    }

    public void finalize() throws Throwable {
        switch (this.f34891a) {
            case 0:
                this.f34892b.release();
                break;
            case 1:
                this.f34892b.release();
                break;
            case 2:
            default:
                super.finalize();
                break;
            case 3:
                this.f34892b.release();
                break;
        }
    }
}
