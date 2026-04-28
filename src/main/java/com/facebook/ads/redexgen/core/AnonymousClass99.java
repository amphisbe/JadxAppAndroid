package com.facebook.ads.redexgen.core;

import android.net.Uri;
import com.facebook.ads.androidx.media3.extractor.ExtractorsFactory;
import com.facebook.video.heroplayer.exocustom.MetaExoPlayerCustomization;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.99, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class AnonymousClass99 {
    public static byte[] A08;
    public static String[] A09 = {"634gowWrnODsCbHJW3RM2adSB8UjvpNK", "SJrAWOr70TCHX", "EwIuJu9eGNp0k", "E6EVZDT", "sHeITXs", "FXQ6HdUX", "YL7g5rxYaYN1DF5ZV43is2fGGs0zV37S", "j2oNEgxbTlE4krYsb5twTfwtoUHd8Sk9"};
    public InterfaceC1430Ca A02;
    public String A05;
    public final InterfaceC12604w A06;
    public final Object A07;
    public C9U A01 = C9R.A01();
    public InterfaceC1485Ed A03 = new C2731le();
    public int A00 = 1048576;

    @MetaExoPlayerCustomization(type = {"MERGED"}, value = "https://github.com/androidx/media/pull/1754")
    public InterfaceC2602jM<InterfaceExecutorC1507Ez> A04 = new InterfaceC2602jM() { // from class: com.facebook.ads.redexgen.X.mH
        @Override // com.facebook.ads.redexgen.core.InterfaceC2602jM
        public final Object get() {
            return AnonymousClass99.A01();
        }
    };

    public static String A02(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A08, i7, i7 + i9);
        int i11 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A09[7].charAt(23) != 't') {
                throw new RuntimeException();
            }
            A09[4] = "2gbF6ls";
            if (i11 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] ^ i10) ^ 26);
            i11++;
        }
    }

    public static void A03() {
        A08 = new byte[]{20, 35, 35, 62, 35, 113, 56, 63, 34, 37, 48, 63, 37, 56, 48, 37, 56, 63, 54, 113, 21, 52, 55, 48, 36, 61, 37, 20, 41, 37, 35, 48, 50, 37, 62, 35, 34, 23, 48, 50, 37, 62, 35, 40, 106, 102, 100, 39, 111, 104, 106, 108, 107, 102, 102, 98, 39, 104, 109, 122, 39, 104, 103, 109, 123, 102, 96, 109, 113, 39, 100, 108, 109, 96, 104, 58, 39, 108, 113, 125, 123, 104, 106, 125, 102, 123, 39, 77, 108, 111, 104, 124, 101, 125, 76, 113, 125, 123, 104, 106, 125, 102, 123, 122, 79, 104, 106, 125, 102, 123, 112};
    }

    static {
        A03();
    }

    public AnonymousClass99(InterfaceC12604w interfaceC12604w) {
        this.A06 = interfaceC12604w;
    }

    public static /* synthetic */ C2779mR A00(InterfaceC1535Gb interfaceC1535Gb, C13287m c13287m) {
        return new C2779mR(interfaceC1535Gb);
    }

    public static /* synthetic */ InterfaceExecutorC1507Ez A01() {
        return null;
    }

    @MetaExoPlayerCustomization("Custom reflection logic to avoid loading DefaultExtractorsFactory")
    public final AnonymousClass98 A04(Uri uri) {
        String strA02 = A02(0, 44, 75);
        if (this.A02 == null) {
            try {
                Constructor<? extends ExtractorsFactory> constructor = Class.forName(A02(44, 67, 19)).asSubclass(InterfaceC1535Gb.class).getConstructor(new Class[0]);
                final InterfaceC1535Gb interfaceC1535Gb = (InterfaceC1535Gb) constructor.newInstance(new Object[0]);
                this.A02 = new InterfaceC1430Ca() { // from class: com.facebook.ads.redexgen.X.mI
                    @Override // com.facebook.ads.redexgen.core.InterfaceC1430Ca
                    public final InterfaceC1431Cb A5P(C13287m c13287m) {
                        return AnonymousClass99.A00(interfaceC1535Gb, c13287m);
                    }
                };
            } catch (ClassNotFoundException e2) {
                throw new RuntimeException(strA02, e2);
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(strA02, e10);
            } catch (InstantiationException e11) {
                throw new RuntimeException(strA02, e11);
            } catch (NoSuchMethodException e12) {
                throw new RuntimeException(strA02, e12);
            } catch (InvocationTargetException e13) {
                throw new RuntimeException(strA02, e13);
            }
        }
        return new AnonymousClass98(new C2I().A00(uri).A02(this.A05).A01(this.A07).A05(), this.A06, this.A02, this.A01, this.A03, this.A00, null);
    }
}
