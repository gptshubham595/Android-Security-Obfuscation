package androidx.lifecycle;

import a3.f;
import android.os.Bundle;
import androidx.lifecycle.k;
import androidx.lifecycle.l0;
import w2.a;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a.c f1096a;

    /* renamed from: b, reason: collision with root package name */
    public static final a.c f1097b;

    /* renamed from: c, reason: collision with root package name */
    public static final a.c f1098c;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements l0.c {
        a() {
        }

        @Override // androidx.lifecycle.l0.c
        public k0 b(z3.b bVar, w2.a aVar) {
            v3.n.e(bVar, "modelClass");
            v3.n.e(aVar, "extras");
            return new g0();
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements a.c {
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class c implements a.c {
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class d implements a.c {
    }

    static {
        a.C0093a c0093a = w2.a.f5850b;
        f1096a = new b();
        f1097b = new c();
        f1098c = new d();
    }

    private static final a0 a(a3.i iVar, n0 n0Var, String str, Bundle bundle) {
        f0 f0VarD = d(iVar);
        g0 g0VarE = e(n0Var);
        a0 a0Var = (a0) g0VarE.e().get(str);
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0VarA = a0.f1080c.a(f0VarD.c(str), bundle);
        g0VarE.e().put(str, a0VarA);
        return a0VarA;
    }

    public static final a0 b(w2.a aVar) {
        v3.n.e(aVar, "<this>");
        a3.i iVar = (a3.i) aVar.a(f1096a);
        if (iVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        n0 n0Var = (n0) aVar.a(f1097b);
        if (n0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) aVar.a(f1098c);
        String str = (String) aVar.a(l0.f1132c);
        if (str != null) {
            return a(iVar, n0Var, str, bundle);
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
    }

    public static final void c(a3.i iVar) {
        v3.n.e(iVar, "<this>");
        k.b bVarB = iVar.f().b();
        if (bVarB != k.b.f1122n && bVarB != k.b.f1123o) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        if (iVar.a().b("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            f0 f0Var = new f0(iVar.a(), (n0) iVar);
            iVar.a().c("androidx.lifecycle.internal.SavedStateHandlesProvider", f0Var);
            iVar.f().a(new b0(f0Var));
        }
    }

    public static final f0 d(a3.i iVar) {
        v3.n.e(iVar, "<this>");
        f.b bVarB = iVar.a().b("androidx.lifecycle.internal.SavedStateHandlesProvider");
        f0 f0Var = bVarB instanceof f0 ? (f0) bVarB : null;
        if (f0Var != null) {
            return f0Var;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final g0 e(n0 n0Var) {
        v3.n.e(n0Var, "<this>");
        return (g0) l0.b.b(l0.f1131b, n0Var, new a(), null, 4, null).a("androidx.lifecycle.internal.SavedStateHandlesVM", v3.a0.b(g0.class));
    }
}
