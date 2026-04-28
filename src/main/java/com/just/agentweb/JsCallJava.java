package com.just.agentweb;

import Z1.a;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import com.applovin.impl.N;
import com.kuaishou.weapon.p0.t;
import com.mbridge.msdk.video.bt.component.e;
import java.lang.reflect.Method;
import java.util.HashMap;
import m.AbstractC3879d;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class JsCallJava {
    private static final String[] IGNORE_UNSAFE_METHODS = {"getClass", "hashCode", "notify", "notifyAll", "equals", "toString", "wait"};
    private static final String KEY_ARGS = "args";
    private static final String KEY_METHOD = "method";
    private static final String KEY_OBJ = "obj";
    private static final String KEY_TYPES = "types";
    private static final String MSG_PROMPT_HEADER = "AgentWeb:";
    private static final String RETURN_RESULT_FORMAT = "{\"CODE\": %d, \"result\": %s}";
    private static final String TAG = "JsCallJava";
    private Object mInterfaceObj;
    private String mInterfacedName;
    private HashMap<String, Method> mMethodsMap;
    private String mPreloadInterfaceJs;

    public JsCallJava(Object obj, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                throw new Exception("injected name can not be null");
            }
            this.mInterfaceObj = obj;
            this.mInterfacedName = str;
            this.mMethodsMap = new HashMap<>();
            Method[] methods = this.mInterfaceObj.getClass().getMethods();
            StringBuilder sb2 = new StringBuilder("javascript:(function(b){console.log(\"");
            sb2.append(this.mInterfacedName);
            sb2.append(" init begin\");var a={queue:[],callback:function(){var d=Array.prototype.slice.call(arguments,0);var c=d.shift();var e=d.shift();this.queue[c].apply(this,d);if(!e){delete this.queue[c]}}};");
            for (Method method : methods) {
                Log.i("Info", "method:" + method);
                String strGenJavaMethodSign = genJavaMethodSign(method);
                if (strGenJavaMethodSign != null) {
                    this.mMethodsMap.put(strGenJavaMethodSign, method);
                    sb2.append("a." + method.getName() + "=");
                }
            }
            sb2.append("function(){var f=Array.prototype.slice.call(arguments,0);if(f.length<1){throw\"");
            sb2.append(this.mInterfacedName);
            sb2.append(" call result, message:miss method name\"}var e=[];for(var h=1;h<f.length;h++){var c=f[h];var j=typeof c;e[e.length]=j;if(j==\"function\"){var d=a.queue.length;a.queue[d]=c;f[h]=d}}var k = new Date().getTime();var l = f.shift();var m=prompt('");
            sb2.append(MSG_PROMPT_HEADER);
            sb2.append("'+JSON.stringify(");
            sb2.append(promptMsgFormat("'" + this.mInterfacedName + "'", t.f21487d, "e", "f"));
            sb2.append("));console.log(\"invoke \"+l+\", time: \"+(new Date().getTime()-k));var g=JSON.parse(m);if(g.CODE!=200){throw\"");
            sb2.append(this.mInterfacedName);
            sb2.append(" call result, CODE:\"+g.CODE+\", message:\"+g.result}return g.result};Object.getOwnPropertyNames(a).forEach(function(d){var c=a[d];if(typeof c===\"function\"&&d!==\"callback\"){a[d]=function(){return c.apply(a,[d].concat(Array.prototype.slice.call(arguments,0)))}}});b.");
            sb2.append(this.mInterfacedName);
            sb2.append("=a;console.log(\"");
            sb2.append(this.mInterfacedName);
            sb2.append(" init end\")})(window)");
            this.mPreloadInterfaceJs = sb2.toString();
            sb2.setLength(0);
        } catch (Exception e2) {
            if (LogUtils.isDebug()) {
                Log.e(TAG, "init js result:" + e2.getMessage());
            }
        }
    }

    private String genJavaMethodSign(Method method) {
        String name = method.getName();
        Class<?>[] parameterTypes = method.getParameterTypes();
        for (String str : IGNORE_UNSAFE_METHODS) {
            if (str.equals(name)) {
                if (!LogUtils.isDebug()) {
                    return null;
                }
                Log.w(TAG, "method(" + name + ") is unsafe, will be pass");
                return null;
            }
        }
        int length = parameterTypes.length;
        for (int i7 = 0; i7 < length; i7++) {
            Class<?> cls = parameterTypes[i7];
            name = AbstractC3879d.m(name, cls == String.class ? "_S" : (cls == Integer.TYPE || cls == Long.TYPE || cls == Float.TYPE || cls == Double.TYPE) ? "_N" : cls == Boolean.TYPE ? "_B" : cls == JSONObject.class ? "_O" : cls == JsCallback.class ? "_F" : "_P");
        }
        return name;
    }

    public static String getInterfacedName(JSONObject jSONObject) {
        return jSONObject.optString(KEY_OBJ);
    }

    public static JSONObject getMsgJSONObject(String str) {
        try {
            return new JSONObject(str.substring(9));
        } catch (JSONException e2) {
            e2.printStackTrace();
            return new JSONObject();
        }
    }

    private String getReturn(JSONObject jSONObject, int i7, Object obj, long j) {
        String str = String.format(RETURN_RESULT_FORMAT, Integer.valueOf(i7), obj == null ? "null" : obj instanceof String ? "\"".concat(String.valueOf(((String) obj).replace("\"", "\\\""))).concat("\"") : String.valueOf(obj));
        if (LogUtils.isDebug()) {
            Log.d(TAG, "call time: " + (SystemClock.uptimeMillis() - j) + ", request: " + jSONObject + ", result:" + str);
        }
        return str;
    }

    public static boolean isSafeWebViewCallMsg(String str) {
        return str.startsWith(MSG_PROMPT_HEADER);
    }

    private static String promptMsgFormat(String str, String str2, String str3, String str4) {
        return e.j(a.q("{obj:", str, ",method:", str2, ",types:"), str3, ",args:", str4, "}");
    }

    public String call(WebView webView, JSONObject jSONObject) {
        long jUptimeMillis = LogUtils.isDebug() ? SystemClock.uptimeMillis() : 0L;
        if (jSONObject == null) {
            return getReturn(jSONObject, 500, "call data empty", jUptimeMillis);
        }
        try {
            String string = jSONObject.getString(KEY_METHOD);
            JSONArray jSONArray = jSONObject.getJSONArray(KEY_TYPES);
            JSONArray jSONArray2 = jSONObject.getJSONArray(KEY_ARGS);
            int length = jSONArray.length();
            Object[] objArr = new Object[length];
            int i7 = 0;
            for (int i9 = 0; i9 < length; i9++) {
                String strOptString = jSONArray.optString(i9);
                Object jSONObject2 = null;
                if ("string".equals(strOptString)) {
                    string = string + "_S";
                    if (!jSONArray2.isNull(i9)) {
                        jSONObject2 = jSONArray2.getString(i9);
                    }
                    objArr[i9] = jSONObject2;
                } else if ("number".equals(strOptString)) {
                    string = string + "_N";
                    i7 = (i7 * 10) + i9 + 1;
                } else if ("boolean".equals(strOptString)) {
                    string = string + "_B";
                    objArr[i9] = Boolean.valueOf(jSONArray2.getBoolean(i9));
                } else if ("object".equals(strOptString)) {
                    string = string + "_O";
                    if (!jSONArray2.isNull(i9)) {
                        jSONObject2 = jSONArray2.getJSONObject(i9);
                    }
                    objArr[i9] = jSONObject2;
                } else if ("function".equals(strOptString)) {
                    string = string + "_F";
                    objArr[i9] = new JsCallback(webView, this.mInterfacedName, jSONArray2.getInt(i9));
                } else {
                    string = string + "_P";
                }
            }
            Method method = this.mMethodsMap.get(string);
            if (method == null) {
                return getReturn(jSONObject, 500, "not found method(" + string + ") with valid parameters", jUptimeMillis);
            }
            if (i7 > 0) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                while (i7 > 0) {
                    int i10 = (i7 - ((i7 / 10) * 10)) - 1;
                    Class<?> cls = parameterTypes[i10];
                    if (cls == Integer.TYPE) {
                        objArr[i10] = Integer.valueOf(jSONArray2.getInt(i10));
                    } else if (cls == Long.TYPE) {
                        objArr[i10] = Long.valueOf(Long.parseLong(jSONArray2.getString(i10)));
                    } else {
                        objArr[i10] = Double.valueOf(jSONArray2.getDouble(i10));
                    }
                    i7 /= 10;
                }
            }
            return getReturn(jSONObject, 200, method.invoke(this.mInterfaceObj, objArr), jUptimeMillis);
        } catch (Exception e2) {
            LogUtils.safeCheckCrash(TAG, NotificationCompat.CATEGORY_CALL, e2);
            if (e2.getCause() == null) {
                return getReturn(jSONObject, 500, N.l(e2, new StringBuilder("method execute result:")), jUptimeMillis);
            }
            return getReturn(jSONObject, 500, "method execute result:" + e2.getCause().getMessage(), jUptimeMillis);
        }
    }

    public String getPreloadInterfaceJs() {
        return this.mPreloadInterfaceJs;
    }
}
