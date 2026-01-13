package androidx.lifecycle;

import a3.f;
import android.os.Bundle;
import androidx.lifecycle.k;
import java.util.Iterator;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    public static final j f1115a = new j();

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a implements f.a {
        @Override // a3.f.a
        public void a(a3.i iVar) throws NoSuchMethodException, SecurityException {
            v3.n.e(iVar, "owner");
            if (!(iVar instanceof n0)) {
                throw new IllegalStateException(("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: " + iVar).toString());
            }
            m0 m0VarE = ((n0) iVar).e();
            a3.f fVarA = iVar.a();
            Iterator it = m0VarE.c().iterator();
            while (it.hasNext()) {
                k0 k0VarB = m0VarE.b((String) it.next());
                if (k0VarB != null) {
                    j.a(k0VarB, fVarA, iVar.f());
                }
            }
            if (m0VarE.c().isEmpty()) {
                return;
            }
            fVarA.d(a.class);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class b implements m {

        /* renamed from: m, reason: collision with root package name */
        final /* synthetic */ k f1116m;

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ a3.f f1117n;

        b(k kVar, a3.f fVar) {
            this.f1116m = kVar;
            this.f1117n = fVar;
        }

        @Override // androidx.lifecycle.m
        public void n(o oVar, k.a aVar) throws NoSuchMethodException, SecurityException {
            v3.n.e(oVar, "source");
            v3.n.e(aVar, "event");
            if (aVar == k.a.ON_START) {
                this.f1116m.c(this);
                this.f1117n.d(a.class);
            }
        }
    }

    private j() {
    }

    public static final void a(k0 k0Var, a3.f fVar, k kVar) throws NoSuchMethodException, SecurityException {
        v3.n.e(k0Var, "viewModel");
        v3.n.e(fVar, "registry");
        v3.n.e(kVar, "lifecycle");
        c0 c0Var = (c0) k0Var.c("androidx.lifecycle.savedstate.vm.tag");
        if (c0Var == null || c0Var.c()) {
            return;
        }
        c0Var.a(fVar, kVar);
        f1115a.c(fVar, kVar);
    }

    public static final c0 b(a3.f fVar, k kVar, String str, Bundle bundle) throws NoSuchMethodException, SecurityException {
        v3.n.e(fVar, "registry");
        v3.n.e(kVar, "lifecycle");
        v3.n.b(str);
        c0 c0Var = new c0(str, a0.f1080c.a(fVar.a(str), bundle));
        c0Var.a(fVar, kVar);
        f1115a.c(fVar, kVar);
        return c0Var;
    }

    private final void c(a3.f fVar, k kVar) throws NoSuchMethodException, SecurityException {
        k.b bVarB = kVar.b();
        if (bVarB == k.b.f1122n || bVarB.b(k.b.f1124p)) {
            fVar.d(a.class);
        } else {
            kVar.a(new b(kVar, fVar));
        }
    }
}
