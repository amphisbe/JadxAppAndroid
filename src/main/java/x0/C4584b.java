package x0;

import J0.d;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.util.Log;
import com.ss.texturerender.TextureRenderKeys;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: x0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4584b {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Object f38675f = new Object();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C4584b f38676g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f38677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f38678b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f38679c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f38680d = new ArrayList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final d f38681e;

    public C4584b(Context context) {
        this.f38677a = context;
        this.f38681e = new d(this, context.getMainLooper(), 4);
    }

    public static C4584b a(Context context) {
        C4584b c4584b;
        synchronized (f38675f) {
            try {
                if (f38676g == null) {
                    f38676g = new C4584b(context.getApplicationContext());
                }
                c4584b = f38676g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4584b;
    }

    public final void b(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f38678b) {
            try {
                C4583a c4583a = new C4583a(broadcastReceiver, intentFilter);
                ArrayList arrayList = (ArrayList) this.f38678b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.f38678b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(c4583a);
                for (int i7 = 0; i7 < intentFilter.countActions(); i7++) {
                    String action = intentFilter.getAction(i7);
                    ArrayList arrayList2 = (ArrayList) this.f38679c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.f38679c.put(action, arrayList2);
                    }
                    arrayList2.add(c4583a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c(Intent intent) {
        ArrayList arrayList;
        int i7;
        String str;
        boolean z3;
        synchronized (this.f38678b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f38677a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z7 = true;
                boolean z10 = false;
                byte b8 = (intent.getFlags() & 8) != 0;
                if (b8 != false) {
                    Log.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList arrayList2 = (ArrayList) this.f38679c.get(intent.getAction());
                if (arrayList2 != null) {
                    if (b8 != false) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList2);
                    }
                    ArrayList arrayList3 = null;
                    int i9 = 0;
                    while (i9 < arrayList2.size()) {
                        C4583a c4583a = (C4583a) arrayList2.get(i9);
                        if (b8 != false) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + c4583a.f38671a);
                        }
                        if (c4583a.f38673c) {
                            if (b8 != false) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            arrayList = arrayList2;
                            i7 = i9;
                            str = action;
                            z3 = z7;
                        } else {
                            String str2 = action;
                            arrayList = arrayList2;
                            i7 = i9;
                            str = action;
                            z3 = z7;
                            int iMatch = c4583a.f38671a.match(str2, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (iMatch >= 0) {
                                if (b8 != false) {
                                    Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                if (arrayList3 == null) {
                                    arrayList3 = new ArrayList();
                                }
                                arrayList3.add(c4583a);
                                c4583a.f38673c = z3;
                            } else if (b8 != false) {
                                Log.v("LocalBroadcastManager", "  Filter did not match: " + (iMatch != -4 ? iMatch != -3 ? iMatch != -2 ? iMatch != -1 ? "unknown reason" : "type" : "data" : TextureRenderKeys.KEY_IS_ACTION : "category"));
                            }
                        }
                        i9 = i7 + 1;
                        z7 = z3;
                        arrayList2 = arrayList;
                        action = str;
                        z10 = false;
                    }
                    boolean z11 = z7;
                    if (arrayList3 != null) {
                        for (int i10 = 0; i10 < arrayList3.size(); i10++) {
                            ((C4583a) arrayList3.get(i10)).f38673c = false;
                        }
                        this.f38680d.add(new androidx.viewpager.widget.b(25, intent, arrayList3));
                        if (!this.f38681e.hasMessages(z11 ? 1 : 0)) {
                            this.f38681e.sendEmptyMessage(z11 ? 1 : 0);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void d(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f38678b) {
            try {
                ArrayList arrayList = (ArrayList) this.f38678b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    C4583a c4583a = (C4583a) arrayList.get(size);
                    c4583a.f38674d = true;
                    for (int i7 = 0; i7 < c4583a.f38671a.countActions(); i7++) {
                        String action = c4583a.f38671a.getAction(i7);
                        ArrayList arrayList2 = (ArrayList) this.f38679c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                C4583a c4583a2 = (C4583a) arrayList2.get(size2);
                                if (c4583a2.f38672b == broadcastReceiver) {
                                    c4583a2.f38674d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f38679c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
