package com.apm.insight.l;

import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes.dex */
public final class e extends PrintWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private MessageDigest f13152a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Charset f13153b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private a f13154c;

    public static class a {
        public boolean a(String str) {
            return true;
        }
    }

    public e(OutputStream outputStream, MessageDigest messageDigest, a aVar) {
        super(outputStream);
        this.f13153b = null;
        this.f13152a = messageDigest;
        this.f13154c = aVar;
        if (messageDigest != null) {
            this.f13153b = Charset.defaultCharset();
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public final void write(char[] cArr, int i7, int i9) {
        super.write(cArr, i7, i9);
        MessageDigest messageDigest = this.f13152a;
        if (messageDigest != null) {
            messageDigest.update(this.f13153b.encode(CharBuffer.wrap(cArr)).array());
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public final void write(int i7) {
        super.write(i7);
        MessageDigest messageDigest = this.f13152a;
        if (messageDigest != null) {
            messageDigest.update((byte) i7);
        }
    }

    @Override // java.io.PrintWriter, java.io.Writer
    public final void write(String str, int i7, int i9) {
        super.write(str, i7, i9);
        if (this.f13152a != null) {
            a aVar = this.f13154c;
            if (aVar == null || aVar.a(str)) {
                this.f13152a.update(this.f13153b.encode(CharBuffer.wrap(str, i7, i9 + i7)).array());
            }
        }
    }
}
