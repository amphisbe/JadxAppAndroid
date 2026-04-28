package com.bytedance.bdtracker;

import com.bytedance.applog.log.IAppLogLogger;
import com.bytedance.bdtracker.l0;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import org.json.JSONObject;
import w1.AbstractC4549a;

/* JADX INFO: loaded from: classes.dex */
public class b5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List<String> f17419a = Collections.singletonList("Validator");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Pattern f17420b = Pattern.compile("^[a-zA-Z0-9][a-z0-9A-Z_ .-]{1,255}$");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List<String> f17421c = Arrays.asList("$inactive", "$inline", "$target_uuid_list", "$source_uuid", "$is_spider", "$source_id", "$is_first_time");

    public static void a(IAppLogLogger iAppLogLogger, Map<String, Object> map) {
        if (map == null) {
            return;
        }
        for (String str : map.keySet()) {
            if (l0.b.c(str)) {
                iAppLogLogger.warn(f17419a, "Header name must not be empty!", new Object[0]);
            }
            if (!f17421c.contains(str)) {
                if (!f17420b.matcher(str).matches()) {
                    iAppLogLogger.warn(f17419a, AbstractC4549a.g("Header [", str, "] name is invalid!"), new Object[0]);
                }
                if (str.startsWith("__")) {
                    iAppLogLogger.warn(f17419a, AbstractC4549a.g("Header [", str, "] name should not start with __!"), new Object[0]);
                }
            }
            Object obj = map.get(str);
            if ((obj instanceof String) && ((String) obj).length() > 1024) {
                iAppLogLogger.warn(f17419a, AbstractC4549a.g("Header [", str, "] value is limited to a maximum of 1024 characters!"), new Object[0]);
            }
        }
    }

    public static void a(IAppLogLogger iAppLogLogger, JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (l0.b.c(next)) {
                iAppLogLogger.warn(f17419a, "Profile key must not be empty!", new Object[0]);
            }
            if (!f17420b.matcher(next).matches()) {
                iAppLogLogger.warn(f17419a, AbstractC4549a.g("Profile param [", next, "] name is invalid!"), new Object[0]);
            }
            Object objOpt = jSONObject.opt(next);
            if ((objOpt instanceof String) && ((String) objOpt).length() > 1024) {
                iAppLogLogger.warn(f17419a, AbstractC4549a.g("Profile param [", next, "] value is limited to a maximum of 1024 characters!"), new Object[0]);
            }
        }
    }

    public static void a(IAppLogLogger iAppLogLogger, String str, JSONObject jSONObject) {
        if (l0.b.c(str)) {
            iAppLogLogger.warn(f17419a, "Event name must not be empty!", new Object[0]);
        } else {
            if (!f17420b.matcher(str).matches()) {
                iAppLogLogger.warn(f17419a, AbstractC4549a.g("Event [", str, "] name is invalid!"), new Object[0]);
            }
            if (str.startsWith("__")) {
                iAppLogLogger.warn(f17419a, AbstractC4549a.g("Event [", str, "] name should not start with __!"), new Object[0]);
            }
        }
        if (jSONObject == null || jSONObject.length() == 0) {
            return;
        }
        Iterator<String> itKeys = jSONObject.keys();
        String strA = l0.b.a((Object) str);
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (l0.b.c(next)) {
                iAppLogLogger.warn(f17419a, AbstractC4549a.g("Event [", strA, "] param key must not be empty!"), new Object[0]);
            }
            if (!f17421c.contains(next)) {
                if (!f17420b.matcher(next).matches()) {
                    iAppLogLogger.warn(f17419a, AbstractC4549a.i("Event [", strA, "] param key [", next, "] is invalid!"), new Object[0]);
                }
                if (next.startsWith("__")) {
                    iAppLogLogger.warn(f17419a, AbstractC4549a.i("Event [", strA, "] param key [", next, "] should not start with __!"), new Object[0]);
                }
            }
            Object objOpt = jSONObject.opt(next);
            if ((objOpt instanceof String) && ((String) objOpt).length() > 1024) {
                iAppLogLogger.warn(f17419a, AbstractC4549a.i("Event [", strA, "] param key [", next, "] value is limited to a maximum of 1024 characters!"), new Object[0]);
            }
        }
    }
}
