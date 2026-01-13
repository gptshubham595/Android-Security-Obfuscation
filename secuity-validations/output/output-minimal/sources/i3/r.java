package i3;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class r implements g, Serializable {

    /* renamed from: p, reason: collision with root package name */
    public static final a f2820p = new a(null);

    /* renamed from: q, reason: collision with root package name */
    private static final AtomicReferenceFieldUpdater f2821q = AtomicReferenceFieldUpdater.newUpdater(r.class, Object.class, "n");

    /* renamed from: m, reason: collision with root package name */
    private volatile u3.a f2822m;

    /* renamed from: n, reason: collision with root package name */
    private volatile Object f2823n;

    /* renamed from: o, reason: collision with root package name */
    private final Object f2824o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        private a() {
        }
    }

    public r(u3.a aVar) {
        v3.n.e(aVar, "initializer");
        this.f2822m = aVar;
        v vVar = v.f2829a;
        this.f2823n = vVar;
        this.f2824o = vVar;
    }

    public boolean a() {
        return this.f2823n != v.f2829a;
    }

    @Override // i3.g
    public Object getValue() {
        Object obj = this.f2823n;
        v vVar = v.f2829a;
        if (obj != vVar) {
            return obj;
        }
        u3.a aVar = this.f2822m;
        if (aVar != null) {
            Object objA = aVar.a();
            if (androidx.concurrent.futures.b.a(f2821q, this, vVar, objA)) {
                this.f2822m = null;
                return objA;
            }
        }
        return this.f2823n;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
