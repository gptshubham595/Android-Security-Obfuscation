package d3;

import java.io.Serializable;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class o implements e, Serializable {

    /* renamed from: d, reason: collision with root package name */
    public o3.a f1060d;

    /* renamed from: e, reason: collision with root package name */
    public Object f1061e;

    @Override // d3.e
    public final Object getValue() {
        if (this.f1061e == m.f1058a) {
            o3.a aVar = this.f1060d;
            p3.g.b(aVar);
            this.f1061e = aVar.a();
            this.f1060d = null;
        }
        return this.f1061e;
    }

    public final String toString() {
        return this.f1061e != m.f1058a ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
