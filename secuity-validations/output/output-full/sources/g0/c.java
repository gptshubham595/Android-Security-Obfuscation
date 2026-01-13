package g0;

import java.util.List;
import v.q;
import w.j0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class c implements j0, h3.g {

    /* renamed from: e, reason: collision with root package name */
    public static final a2.b f1306e = new a2.b(10);

    /* renamed from: d, reason: collision with root package name */
    public final q f1307d;

    public c(q qVar) {
        this.f1307d = qVar;
    }

    @Override // h3.i
    public final h3.g c(h3.h hVar) {
        return r3.a.w(this, hVar);
    }

    @Override // h3.g
    public final h3.h getKey() {
        return f1306e;
    }

    @Override // w.j0
    public final List i(Integer num) {
        return this.f1307d.C();
    }

    @Override // h3.i
    public final h3.i q(h3.h hVar) {
        return r3.a.F(this, hVar);
    }

    @Override // h3.i
    public final Object s(Object obj, o3.e eVar) {
        return eVar.g(obj, this);
    }

    @Override // h3.i
    public final h3.i t(h3.i iVar) {
        return r3.a.G(this, iVar);
    }
}
