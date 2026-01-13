package o3;

import i3.p;
import i3.q;
import java.io.Serializable;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a implements m3.d, e, Serializable {

    /* renamed from: m, reason: collision with root package name */
    private final m3.d f3932m;

    public a(m3.d dVar) {
        this.f3932m = dVar;
    }

    public e g() {
        m3.d dVar = this.f3932m;
        if (dVar instanceof e) {
            return (e) dVar;
        }
        return null;
    }

    public m3.d o(Object obj, m3.d dVar) {
        n.e(dVar, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    public final m3.d p() {
        return this.f3932m;
    }

    public StackTraceElement q() {
        return g.d(this);
    }

    protected abstract Object r(Object obj);

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Continuation at ");
        Object objQ = q();
        if (objQ == null) {
            objQ = getClass().getName();
        }
        sb.append(objQ);
        return sb.toString();
    }

    @Override // m3.d
    public final void v(Object obj) {
        Object objR;
        m3.d dVar = this;
        while (true) {
            h.b(dVar);
            a aVar = (a) dVar;
            m3.d dVar2 = aVar.f3932m;
            n.b(dVar2);
            try {
                objR = aVar.r(obj);
            } catch (Throwable th) {
                p.a aVar2 = p.f2818m;
                obj = p.a(q.a(th));
            }
            if (objR == n3.b.e()) {
                return;
            }
            obj = p.a(objR);
            aVar.s();
            if (!(dVar2 instanceof a)) {
                dVar2.v(obj);
                return;
            }
            dVar = dVar2;
        }
    }

    protected void s() {
    }
}
