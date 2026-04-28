package com.kwai.network.a;

import androidx.annotation.CheckResult;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class me {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<String> f22716a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public ne f22717b;

    public me(me meVar) {
        this.f22716a = new ArrayList(meVar.f22716a);
        this.f22717b = meVar.f22717b;
    }

    public me a(ne neVar) {
        me meVar = new me(this);
        meVar.f22717b = neVar;
        return meVar;
    }

    public int b(String str, int i7) {
        if (str.equals("__container")) {
            return 0;
        }
        if (this.f22716a.get(i7).equals("**")) {
            return (i7 != this.f22716a.size() - 1 && this.f22716a.get(i7 + 1).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public boolean c(String str, int i7) {
        if (str.equals("__container")) {
            return true;
        }
        if (i7 >= this.f22716a.size()) {
            return false;
        }
        return this.f22716a.get(i7).equals(str) || this.f22716a.get(i7).equals("**") || this.f22716a.get(i7).equals("*");
    }

    public boolean d(String str, int i7) {
        return str.equals("__container") || i7 < this.f22716a.size() - 1 || this.f22716a.get(i7).equals("**");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("KeyPath{keys=");
        sb2.append(this.f22716a);
        sb2.append(",resolved=");
        return Z1.a.o(sb2, this.f22717b != null, '}');
    }

    public me(String... strArr) {
        this.f22716a = Arrays.asList(strArr);
    }

    @CheckResult
    public me a(String str) {
        me meVar = new me(this);
        meVar.f22716a.add(str);
        return meVar;
    }

    public boolean a(String str, int i7) {
        if (i7 >= this.f22716a.size()) {
            return false;
        }
        boolean z3 = i7 == this.f22716a.size() - 1;
        String str2 = this.f22716a.get(i7);
        if (!str2.equals("**")) {
            return (z3 || (i7 == this.f22716a.size() + (-2) && ((String) Z1.a.d(1, this.f22716a)).equals("**"))) && (str2.equals(str) || str2.equals("*"));
        }
        if (!z3 && this.f22716a.get(i7 + 1).equals(str)) {
            return i7 == this.f22716a.size() + (-2) || (i7 == this.f22716a.size() + (-3) && ((String) Z1.a.d(1, this.f22716a)).equals("**"));
        }
        if (z3) {
            return true;
        }
        int i9 = i7 + 1;
        if (i9 < this.f22716a.size() - 1) {
            return false;
        }
        return this.f22716a.get(i9).equals(str);
    }
}
