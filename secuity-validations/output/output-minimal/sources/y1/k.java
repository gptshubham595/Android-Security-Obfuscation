package y1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public interface k {
    float J();

    default long R(float f5) {
        z1.b bVar = z1.b.f6250a;
        if (!bVar.f(J())) {
            return v.d(f5 / J());
        }
        z1.a aVarB = bVar.b(J());
        return v.d(aVarB != null ? aVarB.a(f5) : f5 / J());
    }

    default float g0(long j5) {
        if (!w.g(u.g(j5), w.f6153b.b())) {
            l.b("Only Sp can convert to Px");
        }
        z1.b bVar = z1.b.f6250a;
        if (!bVar.f(J())) {
            return h.e(u.h(j5) * J());
        }
        z1.a aVarB = bVar.b(J());
        float fH = u.h(j5);
        return aVarB == null ? h.e(fH * J()) : h.e(aVarB.b(fH));
    }
}
