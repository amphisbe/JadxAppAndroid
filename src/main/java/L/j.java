package l;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.SubMenu;
import androidx.exifinterface.media.ExifInterface;
import com.ss.ttvideoengine.strategrycenter.IPortraitService;
import java.io.IOException;
import m.ActionProviderVisibilityListenerC3891p;
import m.MenuC3888m;
import n.AbstractC3985q0;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends MenuInflater {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Class[] f34090e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Class[] f34091f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f34092a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object[] f34093b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f34094c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f34095d;

    static {
        Class[] clsArr = {Context.class};
        f34090e = clsArr;
        f34091f = clsArr;
    }

    public j(Context context) {
        super(context);
        this.f34094c = context;
        Object[] objArr = {context};
        this.f34092a = objArr;
        this.f34093b = objArr;
    }

    public static Object a(Context context) {
        return (!(context instanceof Activity) && (context instanceof ContextWrapper)) ? a(((ContextWrapper) context).getBaseContext()) : context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [l.j] */
    /* JADX WARN: Type inference failed for: r3v15, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v60 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v26 */
    /* JADX WARN: Type inference failed for: r6v28 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v9 */
    public final void b(XmlResourceParser xmlResourceParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        ?? r42;
        int i7;
        ?? r62;
        ColorStateList colorStateList;
        int resourceId;
        i iVar = new i(this, menu);
        int eventType = xmlResourceParser.getEventType();
        while (true) {
            r42 = 1;
            i7 = 2;
            if (eventType == 2) {
                String name = xmlResourceParser.getName();
                if (!name.equals("menu")) {
                    throw new RuntimeException("Expecting menu, got ".concat(name));
                }
                eventType = xmlResourceParser.next();
            } else {
                eventType = xmlResourceParser.next();
                if (eventType == 1) {
                    break;
                }
            }
        }
        boolean z3 = false;
        boolean z7 = false;
        String str = null;
        while (!z3) {
            if (eventType == r42) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != i7) {
                if (eventType != 3) {
                    r62 = r42;
                    z3 = z3;
                } else {
                    String name2 = xmlResourceParser.getName();
                    if (z7 && name2.equals(str)) {
                        r62 = r42;
                        z7 = false;
                        str = null;
                    } else {
                        if (name2.equals(IPortraitService.TYPE_GROUP_PORTRAITS)) {
                            iVar.f34067b = 0;
                            iVar.f34068c = 0;
                            iVar.f34069d = 0;
                            iVar.f34070e = 0;
                            iVar.f34071f = r42;
                            iVar.f34072g = r42;
                        } else if (name2.equals("item")) {
                            if (!iVar.f34073h) {
                                ActionProviderVisibilityListenerC3891p actionProviderVisibilityListenerC3891p = iVar.f34089z;
                                if (actionProviderVisibilityListenerC3891p == null || !actionProviderVisibilityListenerC3891p.f34420b.hasSubMenu()) {
                                    iVar.f34073h = r42;
                                    iVar.b(iVar.f34066a.add(iVar.f34067b, iVar.f34074i, iVar.j, iVar.k));
                                } else {
                                    iVar.f34073h = r42;
                                    iVar.b(iVar.f34066a.addSubMenu(iVar.f34067b, iVar.f34074i, iVar.j, iVar.k).getItem());
                                }
                            }
                        } else if (name2.equals("menu")) {
                            ?? r63 = r42;
                            z3 = r63 == true ? 1 : 0;
                            r62 = r63;
                        }
                        r62 = r42;
                        z3 = z3;
                    }
                }
                eventType = xmlResourceParser.next();
                r42 = r62;
                i7 = 2;
                z3 = z3;
                z7 = z7;
            } else {
                if (!z7) {
                    String name3 = xmlResourceParser.getName();
                    boolean zEquals = name3.equals(IPortraitService.TYPE_GROUP_PORTRAITS);
                    j jVar = iVar.f34065E;
                    if (zEquals) {
                        ?? ObtainStyledAttributes = jVar.f34094c.obtainStyledAttributes(attributeSet, h.a.f32490p);
                        iVar.f34067b = ObtainStyledAttributes.getResourceId(r42, 0);
                        iVar.f34068c = ObtainStyledAttributes.getInt(3, 0);
                        iVar.f34069d = ObtainStyledAttributes.getInt(4, 0);
                        iVar.f34070e = ObtainStyledAttributes.getInt(5, 0);
                        iVar.f34071f = ObtainStyledAttributes.getBoolean(2, r42);
                        iVar.f34072g = ObtainStyledAttributes.getBoolean(0, r42);
                        ObtainStyledAttributes.recycle();
                    } else {
                        if (name3.equals("item")) {
                            Context context = jVar.f34094c;
                            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, h.a.f32491q);
                            iVar.f34074i = typedArrayObtainStyledAttributes.getResourceId(2, 0);
                            iVar.j = (typedArrayObtainStyledAttributes.getInt(5, iVar.f34068c) & (-65536)) | (typedArrayObtainStyledAttributes.getInt(6, iVar.f34069d) & ExifInterface.COLOR_SPACE_UNCALIBRATED);
                            iVar.k = typedArrayObtainStyledAttributes.getText(7);
                            iVar.f34075l = typedArrayObtainStyledAttributes.getText(8);
                            iVar.f34076m = typedArrayObtainStyledAttributes.getResourceId(0, 0);
                            String string = typedArrayObtainStyledAttributes.getString(9);
                            iVar.f34077n = string == null ? (char) 0 : string.charAt(0);
                            iVar.f34078o = typedArrayObtainStyledAttributes.getInt(16, 4096);
                            String string2 = typedArrayObtainStyledAttributes.getString(10);
                            iVar.f34079p = string2 == null ? (char) 0 : string2.charAt(0);
                            iVar.f34080q = typedArrayObtainStyledAttributes.getInt(20, 4096);
                            if (typedArrayObtainStyledAttributes.hasValue(11)) {
                                iVar.f34081r = typedArrayObtainStyledAttributes.getBoolean(11, false) ? 1 : 0;
                            } else {
                                iVar.f34081r = iVar.f34070e;
                            }
                            iVar.f34082s = typedArrayObtainStyledAttributes.getBoolean(3, false);
                            iVar.f34083t = typedArrayObtainStyledAttributes.getBoolean(4, iVar.f34071f);
                            iVar.f34084u = typedArrayObtainStyledAttributes.getBoolean(1, iVar.f34072g);
                            iVar.f34085v = typedArrayObtainStyledAttributes.getInt(21, -1);
                            iVar.f34088y = typedArrayObtainStyledAttributes.getString(12);
                            iVar.f34086w = typedArrayObtainStyledAttributes.getResourceId(13, 0);
                            iVar.f34087x = typedArrayObtainStyledAttributes.getString(15);
                            String string3 = typedArrayObtainStyledAttributes.getString(14);
                            boolean z10 = string3 != null;
                            if (z10 && iVar.f34086w == 0 && iVar.f34087x == null) {
                                iVar.f34089z = (ActionProviderVisibilityListenerC3891p) iVar.a(string3, f34091f, jVar.f34093b);
                            } else {
                                if (z10) {
                                    Log.w("SupportMenuInflater", "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                                }
                                iVar.f34089z = null;
                            }
                            iVar.f34061A = typedArrayObtainStyledAttributes.getText(17);
                            iVar.f34062B = typedArrayObtainStyledAttributes.getText(22);
                            if (typedArrayObtainStyledAttributes.hasValue(19)) {
                                iVar.f34064D = AbstractC3985q0.b(typedArrayObtainStyledAttributes.getInt(19, -1), iVar.f34064D);
                            } else {
                                iVar.f34064D = null;
                            }
                            if (typedArrayObtainStyledAttributes.hasValue(18)) {
                                if (!typedArrayObtainStyledAttributes.hasValue(18) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(18, 0)) == 0 || (colorStateList = C.h.getColorStateList(context, resourceId)) == null) {
                                    colorStateList = typedArrayObtainStyledAttributes.getColorStateList(18);
                                }
                                iVar.f34063C = colorStateList;
                            } else {
                                iVar.f34063C = null;
                            }
                            typedArrayObtainStyledAttributes.recycle();
                            iVar.f34073h = false;
                            r62 = 1;
                        } else if (name3.equals("menu")) {
                            r62 = 1;
                            iVar.f34073h = true;
                            SubMenu subMenuAddSubMenu = iVar.f34066a.addSubMenu(iVar.f34067b, iVar.f34074i, iVar.j, iVar.k);
                            iVar.b(subMenuAddSubMenu.getItem());
                            b(xmlResourceParser, attributeSet, subMenuAddSubMenu);
                        } else {
                            r62 = 1;
                            str = name3;
                            z7 = true;
                        }
                        eventType = xmlResourceParser.next();
                        r42 = r62;
                        i7 = 2;
                        z3 = z3;
                        z7 = z7;
                    }
                }
                r62 = r42;
                z3 = z3;
            }
            eventType = xmlResourceParser.next();
            r42 = r62;
            i7 = 2;
            z3 = z3;
            z7 = z7;
        }
    }

    @Override // android.view.MenuInflater
    public final void inflate(int i7, Menu menu) {
        if (!(menu instanceof MenuC3888m)) {
            super.inflate(i7, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.f34094c.getResources().getLayout(i7);
                    b(layout, Xml.asAttributeSet(layout), menu);
                    layout.close();
                } catch (XmlPullParserException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (IOException e10) {
                throw new InflateException("Error inflating menu XML", e10);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
