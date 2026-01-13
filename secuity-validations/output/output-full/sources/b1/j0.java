package b1;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class j0 extends p3.h implements o3.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f400e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f401f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f402g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(int i4, Object obj, Object obj2) {
        super(0);
        this.f400e = i4;
        this.f401f = obj;
        this.f402g = obj2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [h0.l] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v3, types: [x.e] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [x.e] */
    @Override // o3.a
    public final Object a() {
        switch (this.f400e) {
            case 0:
                g1 g1Var = ((k0) this.f401f).F;
                p3.n nVar = (p3.n) this.f402g;
                if ((g1Var.f381f.f1357g & 8) != 0) {
                    for (h0.l lVar = g1Var.f380e; lVar != null; lVar = lVar.f1358h) {
                        if ((lVar.f1356f & 8) != 0) {
                            ?? E = lVar;
                            ?? eVar = 0;
                            while (E != 0) {
                                if (E instanceof z1) {
                                    z1 z1Var = (z1) E;
                                    if (z1Var.q()) {
                                        i1.i iVar = new i1.i();
                                        nVar.f2530d = iVar;
                                        iVar.f1668g = true;
                                    }
                                    if (z1Var.y()) {
                                        ((i1.i) nVar.f2530d).f1667f = true;
                                    }
                                    z1Var.x((i1.i) nVar.f2530d);
                                } else if ((E.f1356f & 8) != 0 && (E instanceof k)) {
                                    int i4 = 0;
                                    h0.l lVar2 = null;
                                    E = E;
                                    eVar = eVar;
                                    while (lVar2 != null) {
                                        if ((lVar2.f1356f & 8) != 0) {
                                            i4++;
                                            eVar = eVar;
                                            if (i4 == 1) {
                                                E = lVar2;
                                            } else {
                                                if (eVar == 0) {
                                                    eVar = new x.e(new h0.l[16]);
                                                }
                                                if (E != 0) {
                                                    eVar.b(E);
                                                    E = 0;
                                                }
                                                eVar.b(lVar2);
                                            }
                                        }
                                        lVar2 = lVar2.f1359i;
                                        E = E;
                                        eVar = eVar;
                                    }
                                    if (i4 == 1) {
                                    }
                                }
                                E = l.e(eVar);
                            }
                        }
                    }
                }
                break;
            case 1:
                w0 w0Var = (w0) this.f401f;
                n0 n0Var = w0Var.f543i;
                n0Var.f461h = 0;
                x.e eVarV = n0Var.f454a.v();
                Object[] objArr = eVarV.f3741d;
                int i5 = eVarV.f3743f;
                for (int i6 = 0; i6 < i5; i6++) {
                    w0 w0Var2 = ((k0) objArr[i6]).G.f470q;
                    p3.g.b(w0Var2);
                    w0Var2.f545k = w0Var2.f546l;
                    w0Var2.f546l = Integer.MAX_VALUE;
                    if (w0Var2.f547m == g0.f373e) {
                        w0Var2.f547m = g0.f374f;
                    }
                }
                k0 k0Var = n0Var.f454a;
                k0 k0Var2 = n0Var.f454a;
                x.e eVarV2 = k0Var.v();
                Object[] objArr2 = eVarV2.f3741d;
                int i7 = eVarV2.f3743f;
                for (int i8 = 0; i8 < i7; i8++) {
                    w0 w0Var3 = ((k0) objArr2[i8]).G.f470q;
                    p3.g.b(w0Var3);
                    w0Var3.f554t.getClass();
                }
                r rVar = w0Var.E().Q;
                if (rVar != null) {
                    boolean z4 = rVar.f503m;
                    x.b bVar = (x.b) k0Var2.l();
                    int i9 = bVar.f3735d.f3743f;
                    for (int i10 = 0; i10 < i9; i10++) {
                        s0 s0VarQ0 = ((k0) bVar.get(i10)).F.f379d.q0();
                        if (s0VarQ0 != null) {
                            s0VarQ0.f503m = z4;
                        }
                    }
                }
                ((s0) this.f402g).a0().b();
                if (w0Var.E().Q != null) {
                    x.b bVar2 = (x.b) k0Var2.l();
                    int i11 = bVar2.f3735d.f3743f;
                    for (int i12 = 0; i12 < i11; i12++) {
                        s0 s0VarQ02 = ((k0) bVar2.get(i12)).F.f379d.q0();
                        if (s0VarQ02 != null) {
                            s0VarQ02.f503m = false;
                        }
                    }
                }
                x.e eVarV3 = k0Var2.v();
                Object[] objArr3 = eVarV3.f3741d;
                int i13 = eVarV3.f3743f;
                for (int i14 = 0; i14 < i13; i14++) {
                    w0 w0Var4 = ((k0) objArr3[i14]).G.f470q;
                    p3.g.b(w0Var4);
                    int i15 = w0Var4.f545k;
                    int i16 = w0Var4.f546l;
                    if (i15 != i16 && i16 == Integer.MAX_VALUE) {
                        w0Var4.R(true);
                    }
                }
                x.e eVarV4 = k0Var2.v();
                Object[] objArr4 = eVarV4.f3741d;
                int i17 = eVarV4.f3743f;
                for (int i18 = 0; i18 < i17; i18++) {
                    w0 w0Var5 = ((k0) objArr4[i18]).G.f470q;
                    p3.g.b(w0Var5);
                    l0 l0Var = w0Var5.f554t;
                    l0Var.getClass();
                    l0Var.f442c = false;
                }
                break;
            case 2:
                break;
            case 3:
                ((p3.n) this.f402g).f2530d = ((l0.m) this.f401f).Z();
                break;
            default:
                ((v0.b) this.f401f).d((h0.l) this.f402g);
                break;
        }
        return d3.n.f1059a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(p3.n nVar, l0.m mVar) {
        super(0);
        this.f400e = 3;
        this.f402g = nVar;
        this.f401f = mVar;
    }
}
