package com.kwai.network.a;

import java.io.Serializable;
import java.io.Writer;

/* JADX INFO: loaded from: classes3.dex */
public class p7 extends Writer implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StringBuilder f22981a;

    public p7() {
        this.f22981a = new StringBuilder();
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(char c5) {
        this.f22981a.append(c5);
        return this;
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // java.io.Writer, java.io.Flushable
    public void flush() {
    }

    public String toString() {
        return this.f22981a.toString();
    }

    @Override // java.io.Writer
    public void write(String str) {
        if (str != null) {
            this.f22981a.append(str);
        }
    }

    public p7(int i7) {
        this.f22981a = new StringBuilder(i7);
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence) {
        this.f22981a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer
    public void write(char[] cArr, int i7, int i9) {
        if (cArr != null) {
            this.f22981a.append(cArr, i7, i9);
        }
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Writer append(CharSequence charSequence, int i7, int i9) {
        this.f22981a.append(charSequence, i7, i9);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(char c5) {
        this.f22981a.append(c5);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(CharSequence charSequence) {
        this.f22981a.append(charSequence);
        return this;
    }

    @Override // java.io.Writer, java.lang.Appendable
    public Appendable append(CharSequence charSequence, int i7, int i9) {
        this.f22981a.append(charSequence, i7, i9);
        return this;
    }
}
