package o3;

import m3.g;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class d extends a {

    /* renamed from: n, reason: collision with root package name */
    private final m3.g f3934n;

    /* renamed from: o, reason: collision with root package name */
    private transient m3.d f3935o;

    public d(m3.d dVar, m3.g gVar) {
        super(dVar);
        this.f3934n = gVar;
    }

    @Override // m3.d
    public m3.g d() {
        m3.g gVar = this.f3934n;
        n.b(gVar);
        return gVar;
    }

    @Override // o3.a
    protected void s() {
        m3.d dVar = this.f3935o;
        if (dVar != null && dVar != this) {
            g.b bVarA = d().a(m3.e.f3537i);
            n.b(bVarA);
            ((m3.e) bVarA).m(dVar);
        }
        this.f3935o = c.f3933m;
    }

    public final m3.d t() {
        m3.d dVarB = this.f3935o;
        if (dVarB == null) {
            m3.e eVar = (m3.e) d().a(m3.e.f3537i);
            if (eVar == null || (dVarB = eVar.B(this)) == null) {
                dVarB = this;
            }
            this.f3935o = dVarB;
        }
        return dVarB;
    }

    public d(m3.d dVar) {
        this(dVar, dVar != null ? dVar.d() : null);
    }
}
