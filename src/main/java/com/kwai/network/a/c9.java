package com.kwai.network.a;

import com.kuaishou.commercial.utility.ioc.ServiceManager;
import com.kwai.network.library.customLogger.intenal.CustomEventRation;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b9 f21861a = new i9();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b9 f21862b = new j9();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final b9 f21863c = new g9();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final b9 f21864d = new e9();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final b9 f21865e = new f9();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final b9 f21866f = new h9();

    public static void a() {
        try {
            e0 e0Var = (e0) ServiceManager.get(e0.class);
            k9.f22493a = e0Var != null ? (CustomEventRation) e0Var.a(l9.CUSTOM_EVENT_RATION_SWITCH_KEY, CustomEventRation.class, new CustomEventRation()) : null;
        } catch (Exception e2) {
            gc.c("CustomLoggerConfig", "initCustomEventRation Error " + e2.getMessage());
        }
        k3.a().a(new n9(), new JSONObject(), false, true);
    }
}
