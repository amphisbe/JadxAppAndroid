package com.kwai.network.a;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: loaded from: classes3.dex */
public class qa implements oa {
    @Override // com.kwai.network.a.oa
    public String a(String str) {
        byte[] bArrDigest;
        byte[] bytes = str.getBytes();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(SameMD5.TAG);
            messageDigest.update(bytes);
            bArrDigest = messageDigest.digest();
        } catch (NoSuchAlgorithmException e2) {
            cc.a(e2);
            bArrDigest = null;
        }
        return new BigInteger(bArrDigest).abs().toString(36);
    }
}
