package h4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2457a = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_next$volatile");

    /* renamed from: b, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2458b = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_prev$volatile");
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    public b(b bVar) {
        this._prev$volatile = bVar;
    }

    private final b d() {
        b bVarH = h();
        while (bVarH != null && bVarH.k()) {
            bVarH = (b) f2458b.get(bVarH);
        }
        return bVarH;
    }

    private final b e() {
        b bVarF;
        b bVarF2 = f();
        v3.n.b(bVarF2);
        while (bVarF2.k() && (bVarF = bVarF2.f()) != null) {
            bVarF2 = bVarF;
        }
        return bVarF2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object g() {
        return f2457a.get(this);
    }

    public final void c() {
        f2458b.set(this, null);
    }

    public final b f() {
        Object objG = g();
        if (objG == a.f2454a) {
            return null;
        }
        return (b) objG;
    }

    public final b h() {
        return (b) f2458b.get(this);
    }

    public abstract boolean k();

    public final boolean l() {
        return f() == null;
    }

    public final boolean m() {
        return androidx.concurrent.futures.b.a(f2457a, this, null, a.f2454a);
    }

    public final void n() {
        Object obj;
        if (l()) {
            return;
        }
        while (true) {
            b bVarD = d();
            b bVarE = e();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2458b;
            do {
                obj = atomicReferenceFieldUpdater.get(bVarE);
            } while (!androidx.concurrent.futures.b.a(atomicReferenceFieldUpdater, bVarE, obj, ((b) obj) == null ? null : bVarD));
            if (bVarD != null) {
                f2457a.set(bVarD, bVarE);
            }
            if (!bVarE.k() || bVarE.l()) {
                if (bVarD == null || !bVarD.k()) {
                    return;
                }
            }
        }
    }

    public final boolean o(b bVar) {
        return androidx.concurrent.futures.b.a(f2457a, this, null, bVar);
    }
}
