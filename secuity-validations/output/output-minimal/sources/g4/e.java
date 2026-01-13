package g4;

import c4.g0;
import c4.h0;
import c4.i0;
import c4.k0;
import java.util.ArrayList;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class e implements m {

    /* renamed from: m, reason: collision with root package name */
    public final m3.g f2313m;

    /* renamed from: n, reason: collision with root package name */
    public final int f2314n;

    /* renamed from: o, reason: collision with root package name */
    public final e4.a f2315o;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        int f2316q;

        /* renamed from: r, reason: collision with root package name */
        private /* synthetic */ Object f2317r;

        /* renamed from: s, reason: collision with root package name */
        final /* synthetic */ f4.d f2318s;

        /* renamed from: t, reason: collision with root package name */
        final /* synthetic */ e f2319t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(f4.d dVar, e eVar, m3.d dVar2) {
            super(2, dVar2);
            this.f2318s = dVar;
            this.f2319t = eVar;
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            a aVar = new a(this.f2318s, this.f2319t, dVar);
            aVar.f2317r = obj;
            return aVar;
        }

        @Override // o3.a
        public final Object r(Object obj) {
            Object objE = n3.b.e();
            int i5 = this.f2316q;
            if (i5 == 0) {
                i3.q.b(obj);
                g0 g0Var = (g0) this.f2317r;
                f4.d dVar = this.f2318s;
                e4.v vVarM = this.f2319t.m(g0Var);
                this.f2316q = 1;
                if (f4.e.h(dVar, vVarM, this) == objE) {
                    return objE;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3.q.b(obj);
            }
            return i3.x.f2830a;
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(g0 g0Var, m3.d dVar) {
            return ((a) o(g0Var, dVar)).r(i3.x.f2830a);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends o3.l implements u3.p {

        /* renamed from: q, reason: collision with root package name */
        int f2320q;

        /* renamed from: r, reason: collision with root package name */
        /* synthetic */ Object f2321r;

        b(m3.d dVar) {
            super(2, dVar);
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            b bVar = e.this.new b(dVar);
            bVar.f2321r = obj;
            return bVar;
        }

        @Override // o3.a
        public final Object r(Object obj) {
            Object objE = n3.b.e();
            int i5 = this.f2320q;
            if (i5 == 0) {
                i3.q.b(obj);
                e4.u uVar = (e4.u) this.f2321r;
                e eVar = e.this;
                this.f2320q = 1;
                if (eVar.f(uVar, this) == objE) {
                    return objE;
                }
            } else {
                if (i5 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i3.q.b(obj);
            }
            return i3.x.f2830a;
        }

        @Override // u3.p
        /* renamed from: u, reason: merged with bridge method [inline-methods] */
        public final Object f(e4.u uVar, m3.d dVar) {
            return ((b) o(uVar, dVar)).r(i3.x.f2830a);
        }
    }

    public e(m3.g gVar, int i5, e4.a aVar) {
        this.f2313m = gVar;
        this.f2314n = i5;
        this.f2315o = aVar;
    }

    static /* synthetic */ Object e(e eVar, f4.d dVar, m3.d dVar2) {
        Object objD = h0.d(new a(dVar, eVar, null), dVar2);
        return objD == n3.b.e() ? objD : i3.x.f2830a;
    }

    @Override // f4.c
    public Object a(f4.d dVar, m3.d dVar2) {
        return e(this, dVar, dVar2);
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0013  */
    @Override // g4.m
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public f4.c b(m3.g r2, int r3, e4.a r4) {
        /*
            r1 = this;
            m3.g r0 = r1.f2313m
            m3.g r2 = r2.t(r0)
            e4.a r0 = e4.a.f1940m
            if (r4 == r0) goto Lb
            goto L25
        Lb:
            int r4 = r1.f2314n
            r0 = -3
            if (r4 != r0) goto L11
            goto L23
        L11:
            if (r3 != r0) goto L15
        L13:
            r3 = r4
            goto L23
        L15:
            r0 = -2
            if (r4 != r0) goto L19
            goto L23
        L19:
            if (r3 != r0) goto L1c
            goto L13
        L1c:
            int r3 = r3 + r4
            if (r3 < 0) goto L20
            goto L23
        L20:
            r3 = 2147483647(0x7fffffff, float:NaN)
        L23:
            e4.a r4 = r1.f2315o
        L25:
            m3.g r0 = r1.f2313m
            boolean r0 = v3.n.a(r2, r0)
            if (r0 == 0) goto L36
            int r0 = r1.f2314n
            if (r3 != r0) goto L36
            e4.a r0 = r1.f2315o
            if (r4 != r0) goto L36
            return r1
        L36:
            g4.e r2 = r1.g(r2, r3, r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: g4.e.b(m3.g, int, e4.a):f4.c");
    }

    protected String d() {
        return null;
    }

    protected abstract Object f(e4.u uVar, m3.d dVar);

    protected abstract e g(m3.g gVar, int i5, e4.a aVar);

    public f4.c h() {
        return null;
    }

    public final u3.p i() {
        return new b(null);
    }

    public final int l() {
        int i5 = this.f2314n;
        if (i5 == -3) {
            return -2;
        }
        return i5;
    }

    public e4.v m(g0 g0Var) {
        return e4.s.b(g0Var, this.f2313m, l(), this.f2315o, i0.f1435o, null, i(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strD = d();
        if (strD != null) {
            arrayList.add(strD);
        }
        if (this.f2313m != m3.h.f3540m) {
            arrayList.add("context=" + this.f2313m);
        }
        if (this.f2314n != -3) {
            arrayList.add("capacity=" + this.f2314n);
        }
        if (this.f2315o != e4.a.f1940m) {
            arrayList.add("onBufferOverflow=" + this.f2315o);
        }
        return k0.a(this) + '[' + j3.q.N(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
