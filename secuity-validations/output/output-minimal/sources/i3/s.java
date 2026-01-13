package i3;

import java.io.Serializable;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class s implements g, Serializable {

    /* renamed from: m, reason: collision with root package name */
    private u3.a f2825m;

    /* renamed from: n, reason: collision with root package name */
    private volatile Object f2826n;

    /* renamed from: o, reason: collision with root package name */
    private final Object f2827o;

    public s(u3.a aVar, Object obj) {
        v3.n.e(aVar, "initializer");
        this.f2825m = aVar;
        this.f2826n = v.f2829a;
        this.f2827o = obj == null ? this : obj;
    }

    public boolean a() {
        return this.f2826n != v.f2829a;
    }

    @Override // i3.g
    public Object getValue() {
        Object objA;
        Object obj = this.f2826n;
        v vVar = v.f2829a;
        if (obj != vVar) {
            return obj;
        }
        synchronized (this.f2827o) {
            objA = this.f2826n;
            if (objA == vVar) {
                u3.a aVar = this.f2825m;
                v3.n.b(aVar);
                objA = aVar.a();
                this.f2826n = objA;
                this.f2825m = null;
            }
        }
        return objA;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }

    public /* synthetic */ s(u3.a aVar, Object obj, int i5, v3.h hVar) {
        this(aVar, (i5 & 2) != 0 ? null : obj);
    }
}
