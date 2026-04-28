package com.bykv.vk.openvk.ZAy.ZAy.ed.ZAy.ed;

import android.content.Context;
import com.bykv.vk.openvk.ZAy.ZAy.ZAy.ys.ZAy;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class JXf {
    public static final ConcurrentHashMap<String, ed> ZAy = new ConcurrentHashMap<>();

    public static synchronized void ZAy(Context context, com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf, ZAy.InterfaceC0046ZAy interfaceC0046ZAy) {
        if (jXf == null) {
            return;
        }
        try {
            ConcurrentHashMap<String, ed> concurrentHashMap = ZAy;
            ed edVar = concurrentHashMap.get(jXf.uLe());
            if (edVar == null) {
                edVar = new ed(context, jXf);
                concurrentHashMap.put(jXf.uLe(), edVar);
                jXf.HFI();
                jXf.uLe();
            }
            edVar.ZAy(interfaceC0046ZAy);
            jXf.HFI();
            jXf.uLe();
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void ZAy(com.bykv.vk.openvk.ZAy.ZAy.ZAy.JXf.JXf jXf) {
        try {
            ed edVarRemove = ZAy.remove(jXf.uLe());
            if (edVarRemove != null) {
                edVarRemove.ZAy(true);
            }
            jXf.HFI();
            jXf.uLe();
        } catch (Throwable th) {
            throw th;
        }
    }
}
