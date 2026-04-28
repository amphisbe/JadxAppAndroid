package com.bytedance.bdtracker;

import android.content.Context;
import com.bytedance.bdtracker.l0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class n1 extends l1 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f17813e;

    public n1(d dVar) {
        super(true, false);
        this.f17813e = dVar;
    }

    @Override // com.bytedance.bdtracker.l1
    public String a() {
        return "business_conversion_id";
    }

    @Override // com.bytedance.bdtracker.l1
    public boolean a(JSONObject jSONObject) {
        try {
            a("com.bytedance.applog.convert.ClickIdProvider", jSONObject);
        } catch (Throwable th) {
            this.f17813e.f17455D.debug("ClickId find error", th);
        }
        try {
            a("com.bytedance.applog.convert.IPIDProvider", jSONObject);
            return true;
        } catch (Throwable th2) {
            this.f17813e.f17455D.debug("IPID find error", th2);
            return true;
        }
    }

    public final void a(String str, JSONObject jSONObject) {
        Class<?> clsB = l0.b.b(str);
        if (clsB == null) {
            this.f17813e.f17455D.debug(AbstractC4549a.g("No ", str, " class, get id error"), new Object[0]);
            return;
        }
        try {
            Method declaredMethod = clsB.getDeclaredMethod("getIdAndSetIntoJson", JSONObject.class, Context.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(clsB.newInstance(), jSONObject, this.f17813e.f17471n);
        } catch (IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e2) {
            e2.printStackTrace();
        }
    }
}
