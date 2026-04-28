package com.facebook.ads.redexgen.core;

import com.ss.ttvideoengine.model.VideoRef;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;

/* JADX INFO: loaded from: assets/audience_network.dex */
public final class U1 implements Closeable {
    public static byte[] A03;
    public static String[] A04 = {"eAEkEYRVeXrfS58a4k5WuKPwy8inSFa", "kCWvHOIytqFj1LqyoQQyp7", "68j8lTajfoiD43mqP1eMjl4G9M", "TuTeUuVTuzlBunCet0oFaCexHHLwVmnb", "nTNwkbliDK7ulO", "oDpWF45gCEuTtB4s", "WYN7gIj7AgnNZEOK", "71vjkKoJ6BpaE0wznNMgre6CgC3xNcNz"};
    public final C1883Tr A01;
    public final Deque<U0> A02 = new LinkedList();
    public boolean A00 = false;

    public static String A02(int i7, int i9, int i10) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i7, i7 + i9);
        for (int i11 = 0; i11 < bArrCopyOfRange.length; i11++) {
            bArrCopyOfRange[i11] = (byte) ((bArrCopyOfRange[i11] - i10) - 100);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A03() {
        A03 = new byte[]{-37, 7, 13, 4, -4, -72, 6, 7, 12, -72, -7, -4, -4, -72, 10, -3, -5, 7, 10, -4, -72, 12, 7, -72, 6, -3, 15, 4, 17, -72, -7, -4, -4, -3, -4, -72, -2, 1, 4, -3, 30, 57, 65, 68, 61, 60, -8, 76, 71, -8, 60, 61, 68, 61, 76, 61, -8, 62, 65, 68, 61, -8, -1, -3, 75, -1, -73, -46, -38, -35, -42, -43, -111, -27, -32, -111, -35, -38, -28, -27, -111, -41, -38, -35, -42, -43, -111, -38, -33, -111, -43, -38, -29, -42, -44, -27, -32, -29, -22, -111, -104, -106, -28, -104, -31, -4, 4, 7, 0, -1, -69, 15, 10, -69, 7, 10, -4, -1, -69, 1, 4, 7, 0, -69, -62, -64, 14, -62, -57, -69, 14, 6, 4, 11, 11, 4, 9, 2, -69, -4, 7, 7, -69, 11, 13, 0, 17, 4, 10, 16, 14, -69, 1, 4, 7, 0, 14, -69, 16, 9, 15, 4, 7, -69, -64, -1, -37, -4, -5, -70, -16, -4, -5, 1, -10, -12, 2, -4, 2, 0, -83, -5, -18, -6, -14, -15, -83, -13, -10, -7, -14, -83, -10, -5, -83, -7, -4, -12, -12, -10, -5, -12, -83, -15, -10, -1, -14, -16, 1, -4, -1, 6, -57, -83, -78, -15, -71, -83, -6, -10, -5, -83, -10, 0, -83, -78, -15, -43, -24, -26, -14, -11, -25, -55, -20, -17, -24, -42, -24, -12, -8, -24, -15, -26, -24, -93, -28, -17, -11, -24, -28, -25, -4, -93, -26, -17, -14, -10, -24, -25, 47, 72, 69, 72, 73, 81, 72, -6, 64, 67, 70, 63, -6, 67, 72, -6, 70, 73, 65, 65, 67, 72, 65, -6, 62, 67, 76, 63, 61, 78, 73, 76, 83, 20, -6, 1, -1, 77, 1};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public final synchronized int A09() throws IOException {
        int iA01;
        if (this.A00) {
            throw new IOException(A02(VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, 33, 31));
        }
        iA01 = 0;
        Iterator<U0> it = this.A02.iterator();
        while (it.hasNext()) {
            iA01 += it.next().A01();
        }
        return iA01;
    }

    static {
        A03();
    }

    public U1(C1883Tr c1883Tr, InterfaceC1891Tz interfaceC1891Tz) throws IOException {
        this.A01 = c1883Tr;
        A05(c1883Tr, interfaceC1891Tz);
        if (this.A02.isEmpty()) {
            A00();
        }
    }

    private U0 A00() throws IOException {
        int iA00 = -1;
        if (!this.A02.isEmpty()) {
            iA00 = this.A02.getLast().A00();
        }
        int i7 = iA00 + 1;
        this.A02.add(new U0(i7, new C1889Tx(new File(this.A01.A05(), A01(i7)))));
        return this.A02.getLast();
    }

    public static String A01(int i7) {
        return Integer.toString(i7);
    }

    private void A04(int i7, File file) throws IOException {
        C1889Tx c1889Tx = new C1889Tx(file);
        c1889Tx.A05();
        this.A02.addFirst(new U0(i7, c1889Tx));
    }

    private void A05(C1883Tr c1883Tr, InterfaceC1891Tz interfaceC1891Tz) throws IOException {
        File[] fileArrListFiles = c1883Tr.A05().listFiles();
        if (fileArrListFiles != null) {
            HashMap map = new HashMap();
            HashSet hashSet = new HashSet();
            int i7 = -1;
            for (File file : fileArrListFiles) {
                try {
                    int i9 = Integer.parseInt(file.getName());
                    map.put(Integer.valueOf(i9), file);
                    if (i9 > i7) {
                        i7 = i9;
                    }
                } catch (NumberFormatException unused) {
                    hashSet.add(file);
                    interfaceC1891Tz.AHs(String.format(Locale.US, A02(260, 39, 118), file.getCanonicalPath()));
                }
            }
            boolean zIsEmpty = map.isEmpty();
            if (A04[0].length() != 31) {
                throw new RuntimeException();
            }
            A04[7] = "dQtFqGLzpKOzaVLFdcsStellVtbbzgLH";
            if (!zIsEmpty) {
                int i10 = i7;
                while (map.containsKey(Integer.valueOf(i10 - 1))) {
                    i10--;
                }
                Iterator it = new HashSet(map.keySet()).iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    if (iIntValue < i10) {
                        interfaceC1891Tz.AHs(String.format(Locale.US, A02(166, 61, 41), Integer.valueOf(iIntValue), Integer.valueOf(i10)));
                        hashSet.add((File) map.remove(Integer.valueOf(iIntValue)));
                    }
                }
                while (i7 >= i10) {
                    File file2 = (File) map.get(Integer.valueOf(i7));
                    try {
                        A04(i7, file2);
                        map.remove(Integer.valueOf(i7));
                        i7--;
                    } catch (IOException e2) {
                        interfaceC1891Tz.AHt(String.format(Locale.US, A02(104, 62, 55), file2.getCanonicalPath(), Integer.valueOf(i7)), e2);
                        hashSet.addAll(map.values());
                    }
                }
            }
            for (Object obj : hashSet) {
                String[] strArr = A04;
                if (strArr[2].length() == strArr[1].length()) {
                    throw new RuntimeException();
                }
                A04[4] = "c1qN9eBQiEQB2i";
                File file3 = (File) obj;
                if (!file3.delete()) {
                    Locale locale = Locale.US;
                    String canonicalPath = file3.getCanonicalPath();
                    Object[] objArr = new Object[1];
                    if (A04[7].charAt(19) != 'm') {
                        A04[7] = "thOmxL8vB3eH9n9jjORGQQ6LKF6RMw2U";
                        objArr[0] = canonicalPath;
                        interfaceC1891Tz.AHs(String.format(locale, A02(40, 26, 116), objArr));
                    } else {
                        A04[7] = "xgRJlHLuW2qx7z7dN03x9GIdgxBOKXSD";
                        objArr[0] = canonicalPath;
                        interfaceC1891Tz.AHs(String.format(locale, A02(38, 20, 82), objArr));
                    }
                }
            }
            return;
        }
        IOException e10 = new IOException(String.format(Locale.US, A02(66, 38, 13), c1883Tr.A05().getCanonicalPath()));
        throw e10;
    }

    public final synchronized int A06() throws IOException {
        if (!this.A00) {
            if (this.A02.isEmpty()) {
                return -1;
            }
            return this.A02.getFirst().A00();
        }
        throw new IOException(A02(VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, 33, 31));
    }

    public final synchronized int A07() throws IOException {
        if (!this.A00) {
            if (this.A02.isEmpty()) {
                return 0;
            }
            return this.A02.getFirst().A01();
        }
        throw new IOException(A02(VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, 33, 31));
    }

    public final synchronized int A08() throws IOException {
        if (!this.A00) {
        } else {
            throw new IOException(A02(VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, 33, 31));
        }
        return this.A02.size();
    }

    public final synchronized C1881Tp A0A(int i7, int i9, byte[] bArr, int i10, int[] iArr, int i11) throws IOException {
        if (!this.A00) {
            for (U0 file : this.A02) {
                if (file.A00() == i7) {
                    return new C1881Tp(i7, file.A02(i9, bArr, i10, iArr, i11));
                }
            }
            return new C1881Tp(-1, new C1880To(EnumC1879Tn.A05, -1, -1, 0));
        }
        throw new IOException(A02(VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, 33, 31));
    }

    public final synchronized void A0B() throws IOException {
        if (!this.A00) {
            Iterator<U0> it = this.A02.iterator();
            while (it.hasNext()) {
                it.next().A04();
            }
            this.A02.clear();
            A00();
        } else {
            throw new IOException(A02(VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, 33, 31));
        }
    }

    public final synchronized void A0C(byte[] bArr) throws IOException {
        if (!this.A00) {
            if ((this.A02.isEmpty() || !this.A02.getLast().A05(bArr)) && !A00().A05(bArr)) {
                throw new IOException(A02(0, 40, 52));
            }
        } else {
            throw new IOException(A02(VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, 33, 31));
        }
    }

    public final synchronized boolean A0D() throws IOException {
        if (!this.A00) {
            if (this.A02.size() <= 1) {
                return false;
            }
            U0 first = this.A02.getFirst();
            this.A02.removeFirst();
            first.A04();
            return true;
        }
        throw new IOException(A02(VideoRef.VALUE_VIDEO_REF_POPULARITY_LEVEL, 33, 31));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() throws IOException {
        if (this.A00) {
            return;
        }
        this.A00 = true;
        Iterator<U0> it = this.A02.iterator();
        while (it.hasNext()) {
            it.next().A03();
        }
    }
}
