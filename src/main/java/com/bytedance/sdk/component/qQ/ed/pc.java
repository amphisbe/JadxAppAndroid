package com.bytedance.sdk.component.qQ.ed;

import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.bytedance.sdk.component.ed.ZAy.GEA;
import com.bytedance.sdk.component.ed.ZAy.HFI;
import com.bytedance.sdk.component.ed.ZAy.JEb;
import com.bytedance.sdk.component.ed.ZAy.QgL;
import com.bytedance.sdk.component.ed.ZAy.TH;
import com.bytedance.sdk.component.ed.ZAy.bzE;
import com.bytedance.sdk.component.ed.ZAy.par;
import com.kuaishou.weapon.p0.l;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class pc extends JXf {
    TH ZAy;

    public pc(par parVar) {
        super(parVar);
        this.ZAy = null;
    }

    private byte[] ys(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] byteArray = new byte[0];
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream2.write(str.getBytes("utf-8"));
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                    gZIPOutputStream = gZIPOutputStream2;
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                        } catch (IOException unused3) {
                        }
                    }
                    if (byteArrayOutputStream != null) {
                    }
                    return byteArray;
                } catch (Throwable th) {
                    th = th;
                    gZIPOutputStream = gZIPOutputStream2;
                    if (gZIPOutputStream != null) {
                        try {
                            gZIPOutputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    if (byteArrayOutputStream == null) {
                        throw th;
                    }
                    byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                        throw th;
                    } catch (IOException unused5) {
                        throw th;
                    }
                }
            } catch (IOException unused6) {
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused7) {
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException unused8) {
        }
        return byteArray;
    }

    public void pc(String str) {
        if (TextUtils.isEmpty(str)) {
            str = JsonUtils.EMPTY_JSON;
        }
        this.ZAy = TH.ZAy(JEb.ZAy("application/json; charset=utf-8"), str);
    }

    public void ZAy(JSONObject jSONObject) {
        String string;
        if (jSONObject != null) {
            string = jSONObject.toString();
        } else {
            string = JsonUtils.EMPTY_JSON;
        }
        this.ZAy = TH.ZAy(JEb.ZAy("application/json; charset=utf-8"), string);
    }

    public void ZAy(String str, byte[] bArr) {
        this.ZAy = TH.ZAy(JEb.ZAy(str), bArr);
    }

    public void ZAy(final com.bytedance.sdk.component.qQ.ZAy.ZAy zAy) {
        try {
            QgL.ZAy zAy2 = new QgL.ZAy();
            if (TextUtils.isEmpty(this.CjQ)) {
                zAy.ZAy(this, new IOException("Url is Empty"));
                return;
            }
            if (!TextUtils.isEmpty(this.ys)) {
                zAy2.ZAy(this.ys);
            }
            int i7 = this.HFI;
            if (i7 > 0) {
                zAy2.ZAy(i7);
            }
            zAy2.ed(this.CjQ);
            if (this.ZAy == null) {
                if (zAy != null) {
                    zAy.ZAy(this, new IOException("RequestBody is null, content type is not support!!"));
                }
            } else {
                ZAy(zAy2);
                zAy2.ZAy((Object) JXf());
                this.JXf.ZAy(zAy2.ZAy(this.ZAy).ed()).ZAy(new com.bytedance.sdk.component.ed.ZAy.JXf() { // from class: com.bytedance.sdk.component.qQ.ed.pc.1
                    @Override // com.bytedance.sdk.component.ed.ZAy.JXf
                    public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed edVar, IOException iOException) {
                        com.bytedance.sdk.component.qQ.ZAy.ZAy zAy3 = zAy;
                        if (zAy3 != null) {
                            zAy3.ZAy(pc.this, iOException);
                        }
                    }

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
                    @Override // com.bytedance.sdk.component.ed.ZAy.JXf
                    public void ZAy(com.bytedance.sdk.component.ed.ZAy.ed edVar, bzE bze) throws IOException {
                        com.bytedance.sdk.component.qQ.ed edVar2;
                        com.bytedance.sdk.component.qQ.ZAy.ZAy zAy3 = zAy;
                        if (zAy3 != null) {
                            if (bze == null) {
                                zAy3.ZAy(pc.this, new IOException("No response"));
                                return;
                            }
                            com.bytedance.sdk.component.qQ.ed edVar3 = null;
                            IOException iOException = null;
                            try {
                                HashMap map = new HashMap();
                                HFI hfiQQ = bze.qQ();
                                if (hfiQQ != null) {
                                    for (int i9 = 0; i9 < hfiQQ.ZAy(); i9++) {
                                        String strZAy = hfiQQ.ZAy(i9);
                                        String strEd = hfiQQ.ed(i9);
                                        map.put(strZAy, strEd);
                                        if (strZAy != null && strZAy.equalsIgnoreCase("content-type")) {
                                            map.put("content-type", strEd == null ? "" : strEd.toLowerCase());
                                        }
                                    }
                                }
                                GEA geaHFI = bze.HFI();
                                if (com.bytedance.sdk.component.qQ.JXf.ZAy.ZAy(map)) {
                                    byte[] bArrPc = geaHFI.pc();
                                    edVar2 = new com.bytedance.sdk.component.qQ.ed(bze.pc(), bze.JXf(), bze.ys(), map, null, bze.ed(), bze.ZAy());
                                    try {
                                        edVar2.ZAy(bArrPc);
                                    } catch (Throwable th) {
                                        th = th;
                                        edVar3 = edVar2;
                                        edVar2 = edVar3;
                                        iOException = new IOException(th);
                                    }
                                } else if (pc.this.JEb) {
                                    byte[] bArrPc2 = geaHFI.pc();
                                    pc pcVar = pc.this;
                                    com.bytedance.sdk.component.qQ.ed edVar4 = new com.bytedance.sdk.component.qQ.ed(bze.pc(), bze.JXf(), bze.ys(), map, new String(bArrPc2, pcVar.ZAy(pcVar.ZAy(geaHFI))), bze.ed(), bze.ZAy());
                                    try {
                                        edVar4.ZAy(bArrPc2);
                                        edVar2 = edVar4;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        edVar3 = edVar4;
                                        edVar2 = edVar3;
                                        iOException = new IOException(th);
                                    }
                                } else if (geaHFI != null) {
                                    edVar2 = new com.bytedance.sdk.component.qQ.ed(bze.pc(), bze.JXf(), bze.ys(), map, geaHFI.ed(), bze.ed(), bze.ZAy());
                                } else {
                                    throw new IOException(bze.ys());
                                }
                                pc.this.ZAy(edVar2, bze);
                            } catch (Throwable th3) {
                                th = th3;
                            }
                            if (edVar2 != null) {
                                zAy.ZAy(pc.this, edVar2);
                                return;
                            }
                            com.bytedance.sdk.component.qQ.ZAy.ZAy zAy4 = zAy;
                            if (zAy4 instanceof com.bytedance.sdk.component.qQ.ZAy.ed) {
                                com.bytedance.sdk.component.qQ.ZAy.ed edVar5 = (com.bytedance.sdk.component.qQ.ZAy.ed) zAy4;
                                pc pcVar2 = pc.this;
                                if (iOException == null) {
                                    iOException = new IOException("Unexpected exception");
                                }
                                edVar5.ZAy(pcVar2, iOException, new com.bytedance.sdk.component.qQ.ed(bze.pc(), bze.JXf(), bze.ys(), null, null, bze.ed(), bze.ZAy()));
                                return;
                            }
                            pc pcVar3 = pc.this;
                            if (iOException == null) {
                                iOException = new IOException("Unexpected exception");
                            }
                            zAy4.ZAy(pcVar3, iOException);
                        }
                    }
                });
            }
        } catch (Throwable th) {
            zAy.ZAy(this, new IOException(th.getMessage()));
        }
    }

    public com.bytedance.sdk.component.qQ.ed ZAy() {
        com.bytedance.sdk.component.qQ.ed edVar;
        try {
            QgL.ZAy zAy = new QgL.ZAy();
            if (TextUtils.isEmpty(this.CjQ)) {
                return new com.bytedance.sdk.component.qQ.ed(false, 5000, "URL_NULL_MSG", null, "URL_NULL_BODY", 1L, 1L);
            }
            zAy.ed(this.CjQ);
            if (this.ZAy == null) {
                return new com.bytedance.sdk.component.qQ.ed(false, 5000, "BODY_NULL_MSG", null, "BODY_NULL_BODY", 1L, 1L);
            }
            ZAy(zAy);
            zAy.ZAy((Object) JXf());
            bzE bzeEd = this.JXf.ZAy(zAy.ZAy(this.ZAy).ed()).ed();
            if (bzeEd == null) {
                return null;
            }
            HashMap map = new HashMap();
            HFI hfiQQ = bzeEd.qQ();
            if (hfiQQ != null) {
                for (int i7 = 0; i7 < hfiQQ.ZAy(); i7++) {
                    String strZAy = hfiQQ.ZAy(i7);
                    String strEd = hfiQQ.ed(i7);
                    map.put(strZAy, strEd);
                    if (strZAy != null && strZAy.equalsIgnoreCase("content-type")) {
                        map.put("content-type", strEd == null ? "" : strEd.toLowerCase());
                    }
                }
            }
            GEA geaHFI = bzeEd.HFI();
            if (com.bytedance.sdk.component.qQ.JXf.ZAy.ZAy(map)) {
                byte[] bArrPc = geaHFI.pc();
                edVar = new com.bytedance.sdk.component.qQ.ed(bzeEd.pc(), bzeEd.JXf(), bzeEd.ys(), map, null, bzeEd.ed(), bzeEd.ZAy());
                edVar.ZAy(bArrPc);
            } else if (this.JEb) {
                byte[] bArrPc2 = geaHFI.pc();
                com.bytedance.sdk.component.qQ.ed edVar2 = new com.bytedance.sdk.component.qQ.ed(bzeEd.pc(), bzeEd.JXf(), bzeEd.ys(), map, new String(bArrPc2, ZAy(ZAy(geaHFI))), bzeEd.ed(), bzeEd.ZAy());
                edVar2.ZAy(bArrPc2);
                edVar = edVar2;
            } else if (geaHFI != null) {
                edVar = new com.bytedance.sdk.component.qQ.ed(bzeEd.pc(), bzeEd.JXf(), bzeEd.ys(), map, geaHFI.ed(), bzeEd.ed(), bzeEd.ZAy());
            } else {
                throw new IOException(bzeEd.ys());
            }
            ZAy(edVar, bzeEd);
            return edVar;
        } catch (Throwable th) {
            return new com.bytedance.sdk.component.qQ.ed(false, 5001, th.getMessage(), null, "BODY_NULL_BODY", 1L, 1L);
        }
    }

    public void ZAy(String str, boolean z3) {
        if (z3) {
            ZAy("application/json; charset=utf-8", ys(str));
            ed("Content-Encoding", l.f21411a);
        } else {
            pc(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Charset ZAy(JEb jEb) {
        try {
            return jEb != null ? jEb.ZAy(com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy) : com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy;
        } catch (Exception unused) {
            return com.bytedance.sdk.component.ed.ZAy.ed.JEb.ZAy;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public JEb ZAy(GEA gea) {
        try {
            return gea.ys();
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ZAy(com.bytedance.sdk.component.qQ.ed edVar, bzE bze) {
        if (edVar == null || bze == null) {
            return;
        }
        edVar.ZAy(bze.CjQ());
    }
}
