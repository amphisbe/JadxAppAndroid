package com.google.firebase.concurrent;

import android.annotation.SuppressLint;
import com.facebook.appevents.l;
import com.google.firebase.components.ComponentRegistrar;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import k6.AbstractC3777b;
import o6.InterfaceC4124a;
import o6.InterfaceC4125b;
import o6.c;
import o6.d;
import p6.C4212a;
import p6.C4213b;
import p6.C4216e;
import p6.m;
import p6.q;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ThreadPoolCreation"})
public class ExecutorsRegistrar implements ComponentRegistrar {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f20498a = new m(new C4216e(2));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m f20499b = new m(new C4216e(3));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f20500c = new m(new C4216e(4));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final m f20501d = new m(new C4216e(5));

    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        q qVar = new q(InterfaceC4124a.class, ScheduledExecutorService.class);
        q[] qVarArr = {new q(InterfaceC4124a.class, ExecutorService.class), new q(InterfaceC4124a.class, Executor.class)};
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        HashSet hashSet3 = new HashSet();
        hashSet.add(qVar);
        for (q qVar2 : qVarArr) {
            AbstractC3777b.f(qVar2, "Null interface");
        }
        Collections.addAll(hashSet, qVarArr);
        C4213b c4213b = new C4213b(null, new HashSet(hashSet), new HashSet(hashSet2), 0, 0, new l(20), hashSet3);
        q qVar3 = new q(InterfaceC4125b.class, ScheduledExecutorService.class);
        q[] qVarArr2 = {new q(InterfaceC4125b.class, ExecutorService.class), new q(InterfaceC4125b.class, Executor.class)};
        HashSet hashSet4 = new HashSet();
        HashSet hashSet5 = new HashSet();
        HashSet hashSet6 = new HashSet();
        hashSet4.add(qVar3);
        for (q qVar4 : qVarArr2) {
            AbstractC3777b.f(qVar4, "Null interface");
        }
        Collections.addAll(hashSet4, qVarArr2);
        C4213b c4213b2 = new C4213b(null, new HashSet(hashSet4), new HashSet(hashSet5), 0, 0, new l(21), hashSet6);
        q qVar5 = new q(c.class, ScheduledExecutorService.class);
        q[] qVarArr3 = {new q(c.class, ExecutorService.class), new q(c.class, Executor.class)};
        HashSet hashSet7 = new HashSet();
        HashSet hashSet8 = new HashSet();
        HashSet hashSet9 = new HashSet();
        hashSet7.add(qVar5);
        for (q qVar6 : qVarArr3) {
            AbstractC3777b.f(qVar6, "Null interface");
        }
        Collections.addAll(hashSet7, qVarArr3);
        C4213b c4213b3 = new C4213b(null, new HashSet(hashSet7), new HashSet(hashSet8), 0, 0, new l(22), hashSet9);
        C4212a c4212aB = C4213b.b(new q(d.class, Executor.class));
        c4212aB.f36042f = new l(23);
        return Arrays.asList(c4213b, c4213b2, c4213b3, c4212aB.b());
    }
}
