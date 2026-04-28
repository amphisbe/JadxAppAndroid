package com.kuaishou.weapon.p0;

import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes3.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f21072a = "AES/CBC/NoPadding";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f21073b = 16;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f21074c = "a3NyaXNrY3RsYnVzaW5zc3Z4cHprd3NwYWlvcXBrc3M=";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f21075d = "AES/CBC/PKCS5Padding";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f21076e = "AES";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f21077f = "AES/CBC/PKCS7Padding";

    public static byte[] a(String str, String str2, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str.getBytes(), f21076e);
        Cipher cipher = Cipher.getInstance(f21075d);
        cipher.init(1, secretKeySpec, new IvParameterSpec(str2.getBytes()));
        return cipher.doFinal(bArr);
    }

    public static byte[] b(String str, String str2, byte[] bArr) throws NoSuchPaddingException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        SecretKeySpec secretKeySpec = new SecretKeySpec(str2.getBytes(), f21076e);
        Cipher cipher = Cipher.getInstance(f21075d);
        cipher.init(2, secretKeySpec, new IvParameterSpec(str.getBytes()));
        return cipher.doFinal(bArr);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(26:65|3|(4:5|(2:8|6)|68|9)(24:11|(1:13)|15|61|16|57|17|53|18|(1:20)|69|21|22|51|23|(5:24|(1:26)(1:70)|49|40|41)|27|66|28|55|29|49|40|41)|10|15|61|16|57|17|53|18|(0)|69|21|22|51|23|(6:24|(0)(0)|49|40|41|26)|27|66|28|55|29|49|40|41) */
    /* JADX WARN: Can't wrap try/catch for region: R(29:0|2|65|3|(4:5|(2:8|6)|68|9)(24:11|(1:13)|15|61|16|57|17|53|18|(1:20)|69|21|22|51|23|(5:24|(1:26)(1:70)|49|40|41)|27|66|28|55|29|49|40|41)|10|15|61|16|57|17|53|18|(0)|69|21|22|51|23|(6:24|(0)(0)|49|40|41|26)|27|66|28|55|29|49|40|41|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0082, code lost:
    
        r9 = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0084, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0086, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0088, code lost:
    
        r8 = null;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x008a, code lost:
    
        if (r9 != null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008c, code lost:
    
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        if (r4 != null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0091, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        if (r8 != null) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057 A[Catch: all -> 0x0084, LOOP:1: B:19:0x0055->B:20:0x0057, LOOP_END, TryCatch #2 {all -> 0x0084, blocks: (B:18:0x0041, B:20:0x0057, B:21:0x005c), top: B:53:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0074 A[Catch: all -> 0x0082, LOOP:2: B:24:0x006e->B:26:0x0074, LOOP_END, TryCatch #1 {all -> 0x0082, blocks: (B:23:0x006c, B:24:0x006e, B:26:0x0074, B:27:0x0078), top: B:51:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0078 A[EDGE_INSN: B:70:0x0078->B:27:0x0078 BREAK  A[LOOP:2: B:24:0x006e->B:26:0x0074], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int c(java.lang.String r7, java.lang.String r8, byte[] r9) {
        /*
            r0 = -1
            java.lang.String r1 = new java.lang.String     // Catch: java.lang.Throwable -> L9a
            r1.<init>(r9)     // Catch: java.lang.Throwable -> L9a
            int r9 = r1.length()     // Catch: java.lang.Throwable -> L9a
            r2 = 0
            r3 = 16
            if (r9 >= r3) goto L2b
            int r9 = r1.length()     // Catch: java.lang.Throwable -> L9a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9a
            r4.<init>(r1)     // Catch: java.lang.Throwable -> L9a
            r1 = r2
        L19:
            int r5 = 16 - r9
            if (r1 >= r5) goto L25
            java.lang.String r5 = "0"
            r4.append(r5)     // Catch: java.lang.Throwable -> L9a
            int r1 = r1 + 1
            goto L19
        L25:
            java.lang.String r9 = r4.toString()     // Catch: java.lang.Throwable -> L9a
        L29:
            r1 = r9
            goto L36
        L2b:
            int r9 = r1.length()     // Catch: java.lang.Throwable -> L9a
            if (r9 <= r3) goto L36
            java.lang.String r9 = r1.substring(r2, r3)     // Catch: java.lang.Throwable -> L9a
            goto L29
        L36:
            r9 = 0
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L88
            r4.<init>(r7)     // Catch: java.lang.Throwable -> L88
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L86
            r7.<init>(r8)     // Catch: java.lang.Throwable -> L86
            javax.crypto.spec.SecretKeySpec r8 = new javax.crypto.spec.SecretKeySpec     // Catch: java.lang.Throwable -> L84
            byte[] r1 = r1.getBytes()     // Catch: java.lang.Throwable -> L84
            java.lang.String r5 = "AES"
            r8.<init>(r1, r5)     // Catch: java.lang.Throwable -> L84
            java.lang.String r1 = "AES/CBC/PKCS5Padding"
            javax.crypto.Cipher r1 = javax.crypto.Cipher.getInstance(r1)     // Catch: java.lang.Throwable -> L84
            byte[] r5 = new byte[r3]     // Catch: java.lang.Throwable -> L84
            r6 = r2
        L55:
            if (r6 >= r3) goto L5c
            r5[r6] = r2     // Catch: java.lang.Throwable -> L84
            int r6 = r6 + 1
            goto L55
        L5c:
            javax.crypto.spec.IvParameterSpec r3 = new javax.crypto.spec.IvParameterSpec     // Catch: java.lang.Throwable -> L84
            r3.<init>(r5)     // Catch: java.lang.Throwable -> L84
            r5 = 2
            r1.init(r5, r8, r3)     // Catch: java.lang.Throwable -> L84
            javax.crypto.CipherInputStream r8 = new javax.crypto.CipherInputStream     // Catch: java.lang.Throwable -> L84
            r8.<init>(r4, r1)     // Catch: java.lang.Throwable -> L84
            r9 = 1024(0x400, float:1.435E-42)
            byte[] r9 = new byte[r9]     // Catch: java.lang.Throwable -> L82
        L6e:
            int r1 = r8.read(r9)     // Catch: java.lang.Throwable -> L82
            if (r1 == r0) goto L78
            r7.write(r9, r2, r1)     // Catch: java.lang.Throwable -> L82
            goto L6e
        L78:
            r8.close()     // Catch: java.lang.Throwable -> L82
            r7.close()     // Catch: java.io.IOException -> L7e java.lang.Throwable -> L9a
        L7e:
            r4.close()     // Catch: java.io.IOException -> L96 java.lang.Throwable -> L9a
            goto L96
        L82:
            r9 = r7
            goto L8a
        L84:
            r8 = r9
            goto L82
        L86:
            r8 = r9
            goto L8a
        L88:
            r8 = r9
            r4 = r8
        L8a:
            if (r9 == 0) goto L8f
            r9.close()     // Catch: java.io.IOException -> L8f java.lang.Throwable -> L9a
        L8f:
            if (r4 == 0) goto L94
            r4.close()     // Catch: java.io.IOException -> L94 java.lang.Throwable -> L9a
        L94:
            if (r8 == 0) goto L99
        L96:
            r8.close()     // Catch: java.io.IOException -> L99 java.lang.Throwable -> L9a
        L99:
            return r2
        L9a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.kuaishou.weapon.p0.b.c(java.lang.String, java.lang.String, byte[]):int");
    }

    public static byte[] a(byte[] bArr, byte[] bArr2, boolean z3) {
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, f21076e);
            Cipher cipher = Cipher.getInstance(f21075d);
            byte[] bArr3 = new byte[16];
            for (int i7 = 0; i7 < 16; i7++) {
                bArr3[i7] = 0;
            }
            cipher.init(2, secretKeySpec, new IvParameterSpec(bArr3));
            if (z3) {
                byte[] bArr4 = new byte[bArr2.length - 16];
                System.arraycopy(bArr2, 0, bArr4, 0, bArr2.length - 16);
                bArr2 = bArr4;
            }
            return cipher.doFinal(bArr2);
        } catch (Throwable th) {
            System.out.println(th.getMessage());
            return null;
        }
    }
}
