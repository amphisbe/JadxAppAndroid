package com.mbridge.msdk.foundation.buffer.sharedperference;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.directory.e;
import com.mbridge.msdk.foundation.tools.FastKV;
import com.mbridge.msdk.foundation.tools.p0;

/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f25097b = "a";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static a f25098c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    FastKV f25099a;

    private a() {
    }

    public static synchronized a b() {
        try {
            if (f25098c == null) {
                f25098c = new a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f25098c;
    }

    public String a(String str) {
        try {
            if (c.m().d() == null) {
                return null;
            }
            a();
            FastKV fastKV = this.f25099a;
            if (fastKV != null) {
                try {
                    return fastKV.getString(str, "");
                } catch (Exception unused) {
                    return "";
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.a(f25097b, "get error: " + e2.getMessage());
            }
        }
        return null;
    }

    public void c(String str) {
        if (c.m().d() == null) {
            return;
        }
        a();
        FastKV fastKV = this.f25099a;
        if (fastKV != null) {
            try {
                fastKV.remove(str);
            } catch (Exception unused) {
            }
        }
    }

    public Long b(String str) {
        try {
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.a(f25097b, "getLong error: " + e2.getMessage());
            }
        }
        if (c.m().d() == null) {
            p0.b(f25097b, "context is null in get");
            return 0L;
        }
        a();
        FastKV fastKV = this.f25099a;
        if (fastKV != null) {
            try {
                return Long.valueOf(fastKV.getLong(str, 0L));
            } catch (Exception unused) {
                return 0L;
            }
        }
        return 0L;
    }

    public int a(String str, int i7) {
        try {
            if (c.m().d() == null) {
                return i7;
            }
            a();
            FastKV fastKV = this.f25099a;
            if (fastKV != null) {
                try {
                    return fastKV.getInt(str, i7);
                } catch (Exception unused) {
                    return i7;
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.a(f25097b, "getInt error: " + e2.getMessage());
            }
        }
        return i7;
    }

    public void a(String str, String str2) {
        try {
            if (c.m().d() == null) {
                return;
            }
            a();
            FastKV fastKV = this.f25099a;
            if (fastKV != null) {
                try {
                    fastKV.putString(str, str2);
                } catch (Exception unused) {
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.a(f25097b, "put error: " + e2.getMessage());
            }
        }
    }

    public void b(String str, int i7) {
        try {
            if (c.m().d() == null) {
                return;
            }
            a();
            FastKV fastKV = this.f25099a;
            if (fastKV != null) {
                try {
                    fastKV.putInt(str, i7);
                } catch (Exception unused) {
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void a(String str, long j) {
        try {
            if (c.m().d() == null) {
                p0.b(f25097b, "context is null in put");
                return;
            }
            a();
            FastKV fastKV = this.f25099a;
            if (fastKV != null) {
                try {
                    fastKV.putLong(str, j);
                } catch (Exception unused) {
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                p0.a(f25097b, "putLong error: " + e2.getMessage());
            }
        }
    }

    private void a() {
        if (this.f25099a == null) {
            try {
                this.f25099a = new FastKV.Builder(e.b(com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG), "mbridge").build();
            } catch (Exception unused) {
                this.f25099a = null;
            }
        }
    }
}
