package x2;

import androidx.lifecycle.k0;
import androidx.lifecycle.l0;
import androidx.lifecycle.m0;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    private final m0 f6105a;

    /* renamed from: b, reason: collision with root package name */
    private final l0.c f6106b;

    /* renamed from: c, reason: collision with root package name */
    private final w2.a f6107c;

    /* renamed from: d, reason: collision with root package name */
    private final c f6108d;

    public h(m0 m0Var, l0.c cVar, w2.a aVar) {
        n.e(m0Var, "store");
        n.e(cVar, "factory");
        n.e(aVar, "defaultExtras");
        this.f6105a = m0Var;
        this.f6106b = cVar;
        this.f6107c = aVar;
        this.f6108d = new c();
    }

    public final k0 d(z3.b bVar, String str) {
        k0 k0VarB;
        n.e(bVar, "modelClass");
        n.e(str, "key");
        synchronized (this.f6108d) {
            try {
                k0VarB = this.f6105a.b(str);
                if (bVar.a(k0VarB)) {
                    if (this.f6106b instanceof l0.e) {
                        l0.e eVar = (l0.e) this.f6106b;
                        n.b(k0VarB);
                        eVar.d(k0VarB);
                    }
                    n.c(k0VarB, "null cannot be cast to non-null type T of androidx.lifecycle.viewmodel.internal.ViewModelProviderImpl.getViewModel");
                } else {
                    w2.b bVar2 = new w2.b(this.f6107c);
                    bVar2.c(l0.f1132c, str);
                    k0VarB = i.a(this.f6106b, bVar, bVar2);
                    this.f6105a.d(str, k0VarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return k0VarB;
    }
}
