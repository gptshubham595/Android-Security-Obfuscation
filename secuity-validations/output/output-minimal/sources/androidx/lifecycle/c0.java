package androidx.lifecycle;

import androidx.lifecycle.k;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class c0 implements m, AutoCloseable {

    /* renamed from: m, reason: collision with root package name */
    private final String f1092m;

    /* renamed from: n, reason: collision with root package name */
    private final a0 f1093n;

    /* renamed from: o, reason: collision with root package name */
    private boolean f1094o;

    public c0(String str, a0 a0Var) {
        v3.n.e(str, "key");
        v3.n.e(a0Var, "handle");
        this.f1092m = str;
        this.f1093n = a0Var;
    }

    public final void a(a3.f fVar, k kVar) {
        v3.n.e(fVar, "registry");
        v3.n.e(kVar, "lifecycle");
        if (this.f1094o) {
            throw new IllegalStateException("Already attached to lifecycleOwner");
        }
        this.f1094o = true;
        kVar.a(this);
        fVar.c(this.f1092m, this.f1093n.a());
    }

    public final a0 b() {
        return this.f1093n;
    }

    public final boolean c() {
        return this.f1094o;
    }

    @Override // androidx.lifecycle.m
    public void n(o oVar, k.a aVar) {
        v3.n.e(oVar, "source");
        v3.n.e(aVar, "event");
        if (aVar == k.a.ON_DESTROY) {
            this.f1094o = false;
            oVar.f().c(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
    }
}
