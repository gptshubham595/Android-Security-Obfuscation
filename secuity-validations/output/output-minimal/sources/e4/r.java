package e4;

import e4.k;
import h4.p0;
import v3.a0;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public class r extends e {

    /* renamed from: y, reason: collision with root package name */
    private final int f1994y;

    /* renamed from: z, reason: collision with root package name */
    private final a f1995z;

    public r(int i5, a aVar, u3.l lVar) {
        super(i5, lVar);
        this.f1994y = i5;
        this.f1995z = aVar;
        if (aVar == a.f1940m) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + a0.b(e.class).b() + " instead").toString());
        }
        if (i5 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i5 + " was specified").toString());
    }

    static /* synthetic */ Object V0(r rVar, Object obj, m3.d dVar) throws Throwable {
        p0 p0VarC;
        Object objX0 = rVar.X0(obj, true);
        if (!(objX0 instanceof k.a)) {
            return i3.x.f2830a;
        }
        k.c(objX0);
        u3.l lVar = rVar.f1960n;
        if (lVar == null || (p0VarC = h4.w.c(lVar, obj, null, 2, null)) == null) {
            throw rVar.W();
        }
        i3.c.a(p0VarC, rVar.W());
        throw p0VarC;
    }

    private final Object W0(Object obj, boolean z4) {
        u3.l lVar;
        p0 p0VarC;
        Object objU = super.u(obj);
        if (k.e(objU) || k.d(objU)) {
            return objU;
        }
        if (!z4 || (lVar = this.f1960n) == null || (p0VarC = h4.w.c(lVar, obj, null, 2, null)) == null) {
            return k.f1989a.c(i3.x.f2830a);
        }
        throw p0VarC;
    }

    private final Object X0(Object obj, boolean z4) {
        return this.f1995z == a.f1942o ? W0(obj, z4) : L0(obj);
    }

    @Override // e4.e, e4.w
    public Object l(Object obj, m3.d dVar) {
        return V0(this, obj, dVar);
    }

    @Override // e4.e
    protected boolean l0() {
        return this.f1995z == a.f1941n;
    }

    @Override // e4.e, e4.w
    public Object u(Object obj) {
        return X0(obj, false);
    }
}
