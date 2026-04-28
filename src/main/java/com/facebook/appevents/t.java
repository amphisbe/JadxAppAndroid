package com.facebook.appevents;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import android.util.Patterns;
import com.facebook.internal.L;
import com.facebook.v;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
public final class t {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SharedPreferences f19551b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final t f19550a = new t();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicBoolean f19552c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ConcurrentHashMap f19553d = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ConcurrentHashMap f19554e = new ConcurrentHashMap();

    public final HashMap a() {
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            CopyOnWriteArraySet copyOnWriteArraySet = H4.d.f3833d;
            HashSet hashSet = new HashSet();
            Iterator it = H4.d.a().iterator();
            while (it.hasNext()) {
                hashSet.add(((H4.d) it.next()).c());
            }
            ConcurrentHashMap concurrentHashMap = f19554e;
            for (String str : concurrentHashMap.keySet()) {
                if (hashSet.contains(str)) {
                    map.put(str, concurrentHashMap.get(str));
                }
            }
            return map;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }

    public final synchronized void b() {
        if (Y4.a.b(this)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = f19552c;
            if (atomicBoolean.get()) {
                return;
            }
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(v.a());
            Intrinsics.checkNotNullExpressionValue(defaultSharedPreferences, "getDefaultSharedPreferences(FacebookSdk.getApplicationContext())");
            f19551b = defaultSharedPreferences;
            if (defaultSharedPreferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
                throw null;
            }
            String string = defaultSharedPreferences.getString("com.facebook.appevents.UserDataStore.userData", "");
            if (string == null) {
                string = "";
            }
            SharedPreferences sharedPreferences = f19551b;
            if (sharedPreferences == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sharedPreferences");
                throw null;
            }
            String string2 = sharedPreferences.getString("com.facebook.appevents.UserDataStore.internalUserData", "");
            if (string2 == null) {
                string2 = "";
            }
            f19553d.putAll(L.G(string));
            f19554e.putAll(L.G(string2));
            atomicBoolean.set(true);
        } catch (Throwable th) {
            Y4.a.a(this, th);
        }
    }

    public final String c(String str, String str2) {
        String strSubstring;
        if (Y4.a.b(this)) {
            return null;
        }
        try {
            int length = str2.length() - 1;
            int i7 = 0;
            boolean z3 = false;
            while (i7 <= length) {
                boolean z7 = Intrinsics.compare((int) str2.charAt(!z3 ? i7 : length), 32) <= 0;
                if (z3) {
                    if (!z7) {
                        break;
                    }
                    length--;
                } else if (z7) {
                    i7++;
                } else {
                    z3 = true;
                }
            }
            String string = str2.subSequence(i7, length + 1).toString();
            if (string == null) {
                throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
            }
            String input = string.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(input, "(this as java.lang.String).toLowerCase()");
            if (Intrinsics.areEqual("em", str)) {
                if (Patterns.EMAIL_ADDRESS.matcher(input).matches()) {
                    return input;
                }
                Log.e(IVideoEventLogger.LOG_CALLBACK_TIME, "Setting email failure: this is not a valid email address");
                return "";
            }
            if (Intrinsics.areEqual("ph", str)) {
                Intrinsics.checkNotNullParameter("[^0-9]", "pattern");
                Pattern nativePattern = Pattern.compile("[^0-9]");
                Intrinsics.checkNotNullExpressionValue(nativePattern, "compile(...)");
                Intrinsics.checkNotNullParameter(nativePattern, "nativePattern");
                Intrinsics.checkNotNullParameter(input, "input");
                Intrinsics.checkNotNullParameter("", "replacement");
                String strReplaceAll = nativePattern.matcher(input).replaceAll("");
                Intrinsics.checkNotNullExpressionValue(strReplaceAll, "replaceAll(...)");
                return strReplaceAll;
            }
            if (!Intrinsics.areEqual("ge", str)) {
                return input;
            }
            if (input.length() <= 0) {
                strSubstring = "";
            } else {
                if (input == null) {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
                strSubstring = input.substring(0, 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            }
            if (!Intrinsics.areEqual("f", strSubstring) && !Intrinsics.areEqual(com.kuaishou.weapon.p0.t.f21494m, strSubstring)) {
                Log.e(IVideoEventLogger.LOG_CALLBACK_TIME, "Setting gender failure: the supported value for gender is f or m");
                return "";
            }
            return strSubstring;
        } catch (Throwable th) {
            Y4.a.a(this, th);
            return null;
        }
    }
}
