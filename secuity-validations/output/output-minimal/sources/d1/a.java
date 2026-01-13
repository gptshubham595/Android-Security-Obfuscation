package d1;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    private final b f1561a;

    /* renamed from: b, reason: collision with root package name */
    private boolean f1562b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f1563c;

    /* renamed from: d, reason: collision with root package name */
    private boolean f1564d;

    /* renamed from: e, reason: collision with root package name */
    private boolean f1565e;

    /* renamed from: f, reason: collision with root package name */
    private boolean f1566f;

    /* renamed from: g, reason: collision with root package name */
    private boolean f1567g;

    /* renamed from: h, reason: collision with root package name */
    private b f1568h;

    /* renamed from: i, reason: collision with root package name */
    private final Map f1569i;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: d1.a$a, reason: collision with other inner class name */
    static final class C0025a extends v3.o implements u3.l {
        C0025a() {
            super(1);
        }

        public final void c(b bVar) {
            if (bVar.v()) {
                if (bVar.z().g()) {
                    bVar.X();
                }
                Map map = bVar.z().f1569i;
                a aVar = a.this;
                for (Map.Entry entry : map.entrySet()) {
                    aVar.c((b1.a) entry.getKey(), ((Number) entry.getValue()).intValue(), bVar.Q());
                }
                a1 a1VarI2 = bVar.Q().i2();
                v3.n.b(a1VarI2);
                while (!v3.n.a(a1VarI2, a.this.f().Q())) {
                    Set<b1.a> setKeySet = a.this.e(a1VarI2).keySet();
                    a aVar2 = a.this;
                    for (b1.a aVar3 : setKeySet) {
                        aVar2.c(aVar3, aVar2.i(a1VarI2, aVar3), a1VarI2);
                    }
                    a1VarI2 = a1VarI2.i2();
                    v3.n.b(a1VarI2);
                }
            }
        }

        @Override // u3.l
        public /* bridge */ /* synthetic */ Object i(Object obj) {
            c((b) obj);
            return i3.x.f2830a;
        }
    }

    public /* synthetic */ a(b bVar, v3.h hVar) {
        this(bVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c(b1.a aVar, int i5, a1 a1Var) {
        float f5 = i5;
        long jE = o0.f.e((Float.floatToRawIntBits(f5) << 32) | (Float.floatToRawIntBits(f5) & 4294967295L));
        while (true) {
            jE = d(a1Var, jE);
            a1Var = a1Var.i2();
            v3.n.b(a1Var);
            if (v3.n.a(a1Var, this.f1561a.Q())) {
                break;
            } else if (e(a1Var).containsKey(aVar)) {
                float fI = i(a1Var, aVar);
                jE = o0.f.e((Float.floatToRawIntBits(fI) << 32) | (Float.floatToRawIntBits(fI) & 4294967295L));
            }
        }
        int iRound = Math.round(aVar instanceof b1.f ? Float.intBitsToFloat((int) (jE & 4294967295L)) : Float.intBitsToFloat((int) (jE >> 32)));
        Map map = this.f1569i;
        if (map.containsKey(aVar)) {
            iRound = b1.b.c(aVar, ((Number) j3.g0.h(this.f1569i, aVar)).intValue(), iRound);
        }
        map.put(aVar, Integer.valueOf(iRound));
    }

    protected abstract long d(a1 a1Var, long j5);

    protected abstract Map e(a1 a1Var);

    public final b f() {
        return this.f1561a;
    }

    public final boolean g() {
        return this.f1562b;
    }

    public final Map h() {
        return this.f1569i;
    }

    protected abstract int i(a1 a1Var, b1.a aVar);

    public final boolean j() {
        return this.f1563c || this.f1565e || this.f1566f || this.f1567g;
    }

    public final boolean k() {
        o();
        return this.f1568h != null;
    }

    public final boolean l() {
        return this.f1564d;
    }

    public final void m() {
        this.f1562b = true;
        b bVarW = this.f1561a.W();
        if (bVarW == null) {
            return;
        }
        if (this.f1563c) {
            bVarW.i0();
        } else if (this.f1565e || this.f1564d) {
            bVarW.requestLayout();
        }
        if (this.f1566f) {
            this.f1561a.i0();
        }
        if (this.f1567g) {
            this.f1561a.requestLayout();
        }
        bVarW.z().m();
    }

    public final void n() {
        this.f1569i.clear();
        this.f1561a.b0(new C0025a());
        this.f1569i.putAll(e(this.f1561a.Q()));
        this.f1562b = false;
    }

    public final void o() {
        b bVar;
        a aVarZ;
        a aVarZ2;
        if (j()) {
            bVar = this.f1561a;
        } else {
            b bVarW = this.f1561a.W();
            if (bVarW == null) {
                return;
            }
            bVar = bVarW.z().f1568h;
            if (bVar == null || !bVar.z().j()) {
                b bVar2 = this.f1568h;
                if (bVar2 == null || bVar2.z().j()) {
                    return;
                }
                b bVarW2 = bVar2.W();
                if (bVarW2 != null && (aVarZ2 = bVarW2.z()) != null) {
                    aVarZ2.o();
                }
                b bVarW3 = bVar2.W();
                bVar = (bVarW3 == null || (aVarZ = bVarW3.z()) == null) ? null : aVarZ.f1568h;
            }
        }
        this.f1568h = bVar;
    }

    public final void p() {
        this.f1562b = true;
        this.f1563c = false;
        this.f1565e = false;
        this.f1564d = false;
        this.f1566f = false;
        this.f1567g = false;
        this.f1568h = null;
    }

    public final void q(boolean z4) {
        this.f1565e = z4;
    }

    public final void r(boolean z4) {
        this.f1567g = z4;
    }

    public final void s(boolean z4) {
        this.f1566f = z4;
    }

    public final void t(boolean z4) {
        this.f1564d = z4;
    }

    public final void u(boolean z4) {
        this.f1563c = z4;
    }

    private a(b bVar) {
        this.f1561a = bVar;
        this.f1562b = true;
        this.f1569i = new HashMap();
    }
}
