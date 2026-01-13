package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i1 extends p3.h implements o3.e {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f397e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f398f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f399g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(int i4, Object obj, Object obj2) {
        super(2);
        this.f397e = i4;
        this.f398f = obj;
        this.f399g = obj2;
    }

    @Override // o3.e
    public final Object g(Object obj, Object obj2) {
        int i4 = this.f397e;
        d3.n nVar = d3.n.f1059a;
        Object obj3 = this.f399g;
        Object obj4 = this.f398f;
        switch (i4) {
            case 0:
                n0.j jVar = (n0.j) obj;
                q0.b bVar = (q0.b) obj2;
                k1 k1Var = (k1) obj4;
                k0 k0Var = k1Var.f428q;
                if (!k0Var.G()) {
                    k1Var.J = true;
                    break;
                } else {
                    k1Var.G = jVar;
                    k1Var.F = bVar;
                    t1 snapshotObserver = ((c1.w) l.r(k0Var)).getSnapshotObserver();
                    n0.w wVar = k1.L;
                    snapshotObserver.a(k1Var, f.f356h, (j1) obj3);
                    k1Var.J = false;
                    break;
                }
            case 1:
                ((Number) obj2).intValue();
                c1.s0.a((c1.w) obj4, (o3.e) obj3, (v.q) obj, v.y.p(1));
                break;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                i1.m mVar = (i1.m) obj2;
                j0.c cVar = (j0.c) obj3;
                if (!((c1.c2) obj4).f677b.b(mVar.f1677g)) {
                    cVar.l(iIntValue, mVar);
                    cVar.f1778k.l(nVar);
                    break;
                }
                break;
            case 3:
                v.q qVar = (v.q) obj;
                int iIntValue2 = ((Number) obj2).intValue();
                if (!qVar.M(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    qVar.P();
                    break;
                } else {
                    Boolean bool = (Boolean) ((z0.o) obj4).f3903f.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    o3.e eVar = (o3.e) obj3;
                    if (!qVar.S && qVar.G.g() == 207 && !p3.g.a(qVar.G.f(), bool) && qVar.f3322z < 0) {
                        qVar.f3322z = qVar.G.f3146g;
                        qVar.f3321y = true;
                    }
                    qVar.Q(207, null, 0, bool);
                    boolean zE = qVar.e(zBooleanValue);
                    if (zBooleanValue) {
                        eVar.g(qVar, 0);
                    } else {
                        if (qVar.f3308l != 0) {
                            v.s.c("No nodes can be emitted before calling dactivateToEndGroup");
                        }
                        if (!qVar.S) {
                            if (zE) {
                                v.b2 b2Var = qVar.G;
                                int i5 = b2Var.f3146g;
                                int i6 = b2Var.f3147h;
                                w.b bVar2 = qVar.M;
                                bVar2.getClass();
                                bVar2.d(false);
                                bVar2.f3569b.f3566a.F(w.i.f3594c);
                                v.s.a(qVar.f3315s, i5, i6);
                                qVar.G.t();
                            } else {
                                qVar.O();
                            }
                        }
                    }
                    if (qVar.f3321y && qVar.G.f3148i == qVar.f3322z) {
                        qVar.f3322z = -1;
                        qVar.f3321y = false;
                    }
                    qVar.n(false);
                    break;
                }
                break;
            default:
                ((Number) obj2).intValue();
                z0.i0.a((h0.m) obj4, (o3.e) obj3, (v.q) obj, v.y.p(1));
                break;
        }
        return nVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ i1(Object obj, o3.e eVar, int i4, int i5) {
        super(2);
        this.f397e = i5;
        this.f398f = obj;
        this.f399g = eVar;
    }
}
