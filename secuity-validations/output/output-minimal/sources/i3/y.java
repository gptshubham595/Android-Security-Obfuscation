package i3;

import java.io.Serializable;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class y implements g, Serializable {

    /* renamed from: m, reason: collision with root package name */
    private u3.a f2831m;

    /* renamed from: n, reason: collision with root package name */
    private Object f2832n;

    public y(u3.a aVar) {
        v3.n.e(aVar, "initializer");
        this.f2831m = aVar;
        this.f2832n = v.f2829a;
    }

    public boolean a() {
        return this.f2832n != v.f2829a;
    }

    @Override // i3.g
    public Object getValue() {
        if (this.f2832n == v.f2829a) {
            u3.a aVar = this.f2831m;
            v3.n.b(aVar);
            this.f2832n = aVar.a();
            this.f2831m = null;
        }
        return this.f2832n;
    }

    public String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
