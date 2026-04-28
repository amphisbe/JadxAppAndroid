package com.bytedance.bdtracker;

import com.bytedance.applog.network.INetworkClient;

/* JADX INFO: loaded from: classes.dex */
public class d3 implements INetworkClient {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o3 f17494a;

    public d3(o3 o3Var) {
        this.f17494a = o3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x032d A[Catch: all -> 0x0358, TRY_LEAVE, TryCatch #16 {all -> 0x0358, blocks: (B:147:0x031d, B:149:0x0324, B:151:0x032d, B:155:0x0350, B:156:0x0357, B:159:0x035a, B:160:0x035c), top: B:194:0x031d }] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x035a A[Catch: all -> 0x0358, TryCatch #16 {all -> 0x0358, blocks: (B:147:0x031d, B:149:0x0324, B:151:0x032d, B:155:0x0350, B:156:0x0357, B:159:0x035a, B:160:0x035c), top: B:194:0x031d }] */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.bytedance.bdtracker.o3] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.bytedance.applog.network.INetworkClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] execute(byte r26, java.lang.String r27, org.json.JSONObject r28, java.util.Map<java.lang.String, java.lang.String> r29, byte r30, boolean r31, int r32) {
        /*
            Method dump skipped, instruction units count: 874
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdtracker.d3.execute(byte, java.lang.String, org.json.JSONObject, java.util.Map, byte, boolean, int):byte[]");
    }
}
