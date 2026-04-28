package com.bytedance.bdtracker;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes.dex */
public class k1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedList<t3> f17710a = new LinkedList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedList<String> f17711b = new LinkedList<>();

    public int a(ArrayList<t3> arrayList) {
        int size;
        synchronized (this.f17710a) {
            size = this.f17710a.size();
            arrayList.addAll(this.f17710a);
            this.f17710a.clear();
        }
        return size;
    }

    public void a(t3 t3Var) {
        synchronized (this.f17710a) {
            try {
                if (this.f17710a.size() > 300) {
                    this.f17710a.poll();
                }
                this.f17710a.add(t3Var);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(String[] strArr) {
        synchronized (this.f17711b) {
            try {
                if (this.f17711b.size() > 300) {
                    this.f17711b.poll();
                }
                this.f17711b.addAll(Arrays.asList(strArr));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
