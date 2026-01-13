package d3;

import java.io.Serializable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class l implements e, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public o3.a f1055d;

    /* renamed from: e, reason: collision with root package name */
    public volatile Object f1056e;

    /* renamed from: f, reason: collision with root package name */
    public final Object f1057f;

    public l(o3.a aVar) {
        p3.g.e(aVar, "initializer");
        this.f1055d = aVar;
        this.f1056e = m.f1058a;
        this.f1057f = this;
    }

    @Override // d3.e
    public final Object getValue() {
        Object objA;
        Object obj = this.f1056e;
        m mVar = m.f1058a;
        if (obj != mVar) {
            return obj;
        }
        synchronized (this.f1057f) {
            objA = this.f1056e;
            if (objA == mVar) {
                o3.a aVar = this.f1055d;
                p3.g.b(aVar);
                objA = aVar.a();
                this.f1056e = objA;
                this.f1055d = null;
            }
        }
        return objA;
    }

    public final String toString() {
        return this.f1056e != m.f1058a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
