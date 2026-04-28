package com.bytedance.sdk.component.ed.ZAy.ZAy.ZAy;

import com.bytedance.sdk.component.ed.ZAy.GEA;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes.dex */
public class JEb extends GEA {
    HttpURLConnection ZAy;
    InputStream ed;

    public JEb(HttpURLConnection httpURLConnection) throws IOException {
        this.ZAy = httpURLConnection;
        this.ed = new qQ(httpURLConnection.getInputStream(), httpURLConnection);
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.GEA
    public InputStream JXf() {
        return this.ed;
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.GEA
    public long ZAy() {
        try {
            return this.ZAy.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.GEA, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.ed.close();
            this.ZAy.disconnect();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.GEA
    public String ed() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.ed));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = stringBuffer.toString();
                    close();
                    return string;
                }
                stringBuffer.append(line + "\n");
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.GEA
    public byte[] pc() {
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i7 = this.ed.read(bArr);
                if (i7 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i7);
            }
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    @Override // com.bytedance.sdk.component.ed.ZAy.GEA
    public com.bytedance.sdk.component.ed.ZAy.JEb ys() {
        if (this.ZAy.getContentType() != null) {
            return com.bytedance.sdk.component.ed.ZAy.JEb.ZAy(this.ZAy.getContentType());
        }
        return null;
    }

    public JEb(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.ZAy = httpURLConnection;
        this.ed = new qQ(inputStream, httpURLConnection);
    }
}
