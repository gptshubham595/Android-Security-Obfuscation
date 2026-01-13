package f4;

import c4.t0;
import i3.p;
import java.util.Arrays;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class w extends g4.b implements r, f4.c, g4.m {

    /* renamed from: q, reason: collision with root package name */
    private final int f2243q;

    /* renamed from: r, reason: collision with root package name */
    private final int f2244r;

    /* renamed from: s, reason: collision with root package name */
    private final e4.a f2245s;

    /* renamed from: t, reason: collision with root package name */
    private Object[] f2246t;

    /* renamed from: u, reason: collision with root package name */
    private long f2247u;

    /* renamed from: v, reason: collision with root package name */
    private long f2248v;

    /* renamed from: w, reason: collision with root package name */
    private int f2249w;

    /* renamed from: x, reason: collision with root package name */
    private int f2250x;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    private static final class a implements t0 {

        /* renamed from: m, reason: collision with root package name */
        public final w f2251m;

        /* renamed from: n, reason: collision with root package name */
        public long f2252n;

        /* renamed from: o, reason: collision with root package name */
        public final Object f2253o;

        /* renamed from: p, reason: collision with root package name */
        public final m3.d f2254p;

        public a(w wVar, long j5, Object obj, m3.d dVar) {
            this.f2251m = wVar;
            this.f2252n = j5;
            this.f2253o = obj;
            this.f2254p = dVar;
        }

        @Override // c4.t0
        public void a() {
            this.f2251m.A(this);
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f2255a;

        static {
            int[] iArr = new int[e4.a.values().length];
            try {
                iArr[e4.a.f1940m.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e4.a.f1942o.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[e4.a.f1941n.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f2255a = iArr;
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class c extends o3.d {

        /* renamed from: p, reason: collision with root package name */
        Object f2256p;

        /* renamed from: q, reason: collision with root package name */
        Object f2257q;

        /* renamed from: r, reason: collision with root package name */
        Object f2258r;

        /* renamed from: s, reason: collision with root package name */
        Object f2259s;

        /* renamed from: t, reason: collision with root package name */
        /* synthetic */ Object f2260t;

        /* renamed from: v, reason: collision with root package name */
        int f2262v;

        c(m3.d dVar) {
            super(dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            this.f2260t = obj;
            this.f2262v |= Integer.MIN_VALUE;
            return w.C(w.this, null, this);
        }
    }

    public w(int i5, int i6, e4.a aVar) {
        this.f2243q = i5;
        this.f2244r = i6;
        this.f2245s = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(a aVar) {
        synchronized (this) {
            if (aVar.f2252n < M()) {
                return;
            }
            Object[] objArr = this.f2246t;
            v3.n.b(objArr);
            if (x.d(objArr, aVar.f2252n) != aVar) {
                return;
            }
            x.e(objArr, aVar.f2252n, x.f2263a);
            B();
            i3.x xVar = i3.x.f2830a;
        }
    }

    private final void B() {
        if (this.f2244r != 0 || this.f2250x > 1) {
            Object[] objArr = this.f2246t;
            v3.n.b(objArr);
            while (this.f2250x > 0 && x.d(objArr, (M() + R()) - 1) == x.f2263a) {
                this.f2250x--;
                x.e(objArr, M() + R(), null);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00ab, code lost:
    
        if (r8 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ad, code lost:
    
        c4.n1.f(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b0, code lost:
    
        r0.f2256p = r5;
        r0.f2257q = r2;
        r0.f2258r = r9;
        r0.f2259s = r8;
        r0.f2262v = 3;
        r5 = r5;
        r9 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00be, code lost:
    
        if (r2.l(r10, r0) != r1) goto L16;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a A[Catch: all -> 0x0042, TryCatch #1 {all -> 0x0042, blocks: (B:15:0x003b, B:32:0x0092, B:34:0x009a, B:38:0x00ad, B:39:0x00b0, B:22:0x005d), top: B:48:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab A[EDGE_INSN: B:52:0x00ab->B:37:0x00ab BREAK  A[LOOP:0: B:32:0x0092->B:55:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v1, types: [g4.b] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [f4.w, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [f4.d] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v2, types: [g4.d] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [f4.y, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v9, types: [f4.y] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x00be -> B:16:0x003e). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    static /* synthetic */ java.lang.Object C(f4.w r8, f4.d r9, m3.d r10) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 200
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.w.C(f4.w, f4.d, m3.d):java.lang.Object");
    }

    private final void D(long j5) {
        g4.d[] dVarArr;
        if (((g4.b) this).f2309n != 0 && (dVarArr = ((g4.b) this).f2308m) != null) {
            for (g4.d dVar : dVarArr) {
                if (dVar != null) {
                    y yVar = (y) dVar;
                    long j6 = yVar.f2264a;
                    if (j6 >= 0 && j6 < j5) {
                        yVar.f2264a = j5;
                    }
                }
            }
        }
        this.f2248v = j5;
    }

    private final void G() {
        Object[] objArr = this.f2246t;
        v3.n.b(objArr);
        x.e(objArr, M(), null);
        this.f2249w--;
        long jM = M() + 1;
        if (this.f2247u < jM) {
            this.f2247u = jM;
        }
        if (this.f2248v < jM) {
            D(jM);
        }
    }

    static /* synthetic */ Object H(w wVar, Object obj, m3.d dVar) throws Throwable {
        if (wVar.k(obj)) {
            return i3.x.f2830a;
        }
        Object objI = wVar.I(obj, dVar);
        return objI == n3.b.e() ? objI : i3.x.f2830a;
    }

    private final Object I(Object obj, m3.d dVar) throws Throwable {
        Throwable th;
        m3.d[] dVarArrK;
        a aVar;
        c4.l lVar = new c4.l(n3.b.c(dVar), 1);
        lVar.B();
        m3.d[] dVarArrK2 = g4.c.f2312a;
        synchronized (this) {
            try {
                if (T(obj)) {
                    try {
                        p.a aVar2 = i3.p.f2818m;
                        lVar.v(i3.p.a(i3.x.f2830a));
                        dVarArrK = K(dVarArrK2);
                        aVar = null;
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    try {
                        aVar = new a(this, M() + R(), obj, lVar);
                        J(aVar);
                        this.f2250x++;
                        if (this.f2244r == 0) {
                            dVarArrK2 = K(dVarArrK2);
                        }
                        dVarArrK = dVarArrK2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th;
                        throw th;
                    }
                }
                if (aVar != null) {
                    c4.n.a(lVar, aVar);
                }
                for (m3.d dVar2 : dVarArrK) {
                    if (dVar2 != null) {
                        p.a aVar3 = i3.p.f2818m;
                        dVar2.v(i3.p.a(i3.x.f2830a));
                    }
                }
                Object objT = lVar.t();
                if (objT == n3.b.e()) {
                    o3.h.c(dVar);
                }
                return objT == n3.b.e() ? objT : i3.x.f2830a;
            } catch (Throwable th4) {
                th = th4;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J(Object obj) {
        int iR = R();
        Object[] objArrS = this.f2246t;
        if (objArrS == null) {
            objArrS = S(null, 0, 2);
        } else if (iR >= objArrS.length) {
            objArrS = S(objArrS, iR, objArrS.length * 2);
        }
        x.e(objArrS, M() + iR, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.lang.Object, java.lang.Object[]] */
    public final m3.d[] K(m3.d[] dVarArr) {
        g4.d[] dVarArr2;
        y yVar;
        m3.d dVar;
        int length = dVarArr.length;
        if (((g4.b) this).f2309n != 0 && (dVarArr2 = ((g4.b) this).f2308m) != null) {
            int length2 = dVarArr2.length;
            int i5 = 0;
            dVarArr = dVarArr;
            while (i5 < length2) {
                g4.d dVar2 = dVarArr2[i5];
                if (dVar2 != null && (dVar = (yVar = (y) dVar2).f2265b) != null && V(yVar) >= 0) {
                    int length3 = dVarArr.length;
                    dVarArr = dVarArr;
                    if (length >= length3) {
                        ?? CopyOf = Arrays.copyOf(dVarArr, Math.max(2, dVarArr.length * 2));
                        v3.n.d(CopyOf, "copyOf(...)");
                        dVarArr = CopyOf;
                    }
                    dVarArr[length] = dVar;
                    yVar.f2265b = null;
                    length++;
                }
                i5++;
                dVarArr = dVarArr;
            }
        }
        return dVarArr;
    }

    private final long L() {
        return M() + this.f2249w;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long M() {
        return Math.min(this.f2248v, this.f2247u);
    }

    private final Object O(long j5) {
        Object[] objArr = this.f2246t;
        v3.n.b(objArr);
        Object objD = x.d(objArr, j5);
        return objD instanceof a ? ((a) objD).f2253o : objD;
    }

    private final long P() {
        return M() + this.f2249w + this.f2250x;
    }

    private final int Q() {
        return (int) ((M() + this.f2249w) - this.f2247u);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int R() {
        return this.f2249w + this.f2250x;
    }

    private final Object[] S(Object[] objArr, int i5, int i6) {
        if (i6 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i6];
        this.f2246t = objArr2;
        if (objArr != null) {
            long jM = M();
            for (int i7 = 0; i7 < i5; i7++) {
                long j5 = i7 + jM;
                x.e(objArr2, j5, x.d(objArr, j5));
            }
        }
        return objArr2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean T(Object obj) {
        if (m() == 0) {
            return U(obj);
        }
        if (this.f2249w >= this.f2244r && this.f2248v <= this.f2247u) {
            int i5 = b.f2255a[this.f2245s.ordinal()];
            if (i5 == 1) {
                return false;
            }
            if (i5 == 2) {
                return true;
            }
            if (i5 != 3) {
                throw new i3.l();
            }
        }
        J(obj);
        int i6 = this.f2249w + 1;
        this.f2249w = i6;
        if (i6 > this.f2244r) {
            G();
        }
        if (Q() > this.f2243q) {
            X(this.f2247u + 1, this.f2248v, L(), P());
        }
        return true;
    }

    private final boolean U(Object obj) {
        if (this.f2243q == 0) {
            return true;
        }
        J(obj);
        int i5 = this.f2249w + 1;
        this.f2249w = i5;
        if (i5 > this.f2243q) {
            G();
        }
        this.f2248v = M() + this.f2249w;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long V(y yVar) {
        long j5 = yVar.f2264a;
        if (j5 >= L() && (this.f2244r > 0 || j5 > M() || this.f2250x == 0)) {
            return -1L;
        }
        return j5;
    }

    private final Object W(y yVar) {
        Object obj;
        m3.d[] dVarArrY = g4.c.f2312a;
        synchronized (this) {
            try {
                long jV = V(yVar);
                if (jV < 0) {
                    obj = x.f2263a;
                } else {
                    long j5 = yVar.f2264a;
                    Object objO = O(jV);
                    yVar.f2264a = jV + 1;
                    dVarArrY = Y(j5);
                    obj = objO;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (m3.d dVar : dVarArrY) {
            if (dVar != null) {
                p.a aVar = i3.p.f2818m;
                dVar.v(i3.p.a(i3.x.f2830a));
            }
        }
        return obj;
    }

    private final void X(long j5, long j6, long j7, long j8) {
        long jMin = Math.min(j6, j5);
        for (long jM = M(); jM < jMin; jM++) {
            Object[] objArr = this.f2246t;
            v3.n.b(objArr);
            x.e(objArr, jM, null);
        }
        this.f2247u = j5;
        this.f2248v = j6;
        this.f2249w = (int) (j7 - jMin);
        this.f2250x = (int) (j8 - j7);
    }

    private final Object z(y yVar, m3.d dVar) {
        c4.l lVar = new c4.l(n3.b.c(dVar), 1);
        lVar.B();
        synchronized (this) {
            try {
                if (V(yVar) < 0) {
                    yVar.f2265b = lVar;
                } else {
                    p.a aVar = i3.p.f2818m;
                    lVar.v(i3.p.a(i3.x.f2830a));
                }
                i3.x xVar = i3.x.f2830a;
            } catch (Throwable th) {
                throw th;
            }
        }
        Object objT = lVar.t();
        if (objT == n3.b.e()) {
            o3.h.c(dVar);
        }
        return objT == n3.b.e() ? objT : i3.x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // g4.b
    /* renamed from: E, reason: merged with bridge method [inline-methods] */
    public y g() {
        return new y();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // g4.b
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public y[] h(int i5) {
        return new y[i5];
    }

    protected final Object N() {
        Object[] objArr = this.f2246t;
        v3.n.b(objArr);
        return x.d(objArr, (this.f2247u + Q()) - 1);
    }

    public final m3.d[] Y(long j5) {
        long j6;
        long j7;
        long j8;
        g4.d[] dVarArr;
        if (j5 > this.f2248v) {
            return g4.c.f2312a;
        }
        long jM = M();
        long j9 = this.f2249w + jM;
        if (this.f2244r == 0 && this.f2250x > 0) {
            j9++;
        }
        if (((g4.b) this).f2309n != 0 && (dVarArr = ((g4.b) this).f2308m) != null) {
            for (g4.d dVar : dVarArr) {
                if (dVar != null) {
                    long j10 = ((y) dVar).f2264a;
                    if (j10 >= 0 && j10 < j9) {
                        j9 = j10;
                    }
                }
            }
        }
        if (j9 <= this.f2248v) {
            return g4.c.f2312a;
        }
        long jL = L();
        int iMin = m() > 0 ? Math.min(this.f2250x, this.f2244r - ((int) (jL - j9))) : this.f2250x;
        m3.d[] dVarArr2 = g4.c.f2312a;
        long j11 = this.f2250x + jL;
        if (iMin > 0) {
            dVarArr2 = new m3.d[iMin];
            Object[] objArr = this.f2246t;
            v3.n.b(objArr);
            j8 = 1;
            long j12 = jL;
            int i5 = 0;
            while (true) {
                if (jL >= j11) {
                    j6 = jM;
                    j7 = j9;
                    jL = j12;
                    break;
                }
                Object objD = x.d(objArr, jL);
                j6 = jM;
                h4.d0 d0Var = x.f2263a;
                if (objD != d0Var) {
                    v3.n.c(objD, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    a aVar = (a) objD;
                    int i6 = i5 + 1;
                    j7 = j9;
                    dVarArr2[i5] = aVar.f2254p;
                    x.e(objArr, jL, d0Var);
                    x.e(objArr, j12, aVar.f2253o);
                    long j13 = j12 + 1;
                    if (i6 >= iMin) {
                        jL = j13;
                        break;
                    }
                    i5 = i6;
                    j12 = j13;
                } else {
                    j7 = j9;
                }
                jL++;
                jM = j6;
                j9 = j7;
            }
        } else {
            j6 = jM;
            j7 = j9;
            j8 = 1;
        }
        m3.d[] dVarArr3 = dVarArr2;
        int i7 = (int) (jL - j6);
        long j14 = m() == 0 ? jL : j7;
        long jMax = Math.max(this.f2247u, jL - Math.min(this.f2243q, i7));
        if (this.f2244r == 0 && jMax < j11) {
            Object[] objArr2 = this.f2246t;
            v3.n.b(objArr2);
            if (v3.n.a(x.d(objArr2, jMax), x.f2263a)) {
                jL += j8;
                jMax += j8;
            }
        }
        X(jMax, j14, jL, j11);
        B();
        return !(dVarArr3.length == 0) ? K(dVarArr3) : dVarArr3;
    }

    public final long Z() {
        long j5 = this.f2247u;
        if (j5 < this.f2248v) {
            this.f2248v = j5;
        }
        return j5;
    }

    @Override // f4.v, f4.c
    public Object a(d dVar, m3.d dVar2) {
        return C(this, dVar, dVar2);
    }

    @Override // g4.m
    public f4.c b(m3.g gVar, int i5, e4.a aVar) {
        return x.c(this, gVar, i5, aVar);
    }

    @Override // f4.r
    public void j() throws Throwable {
        synchronized (this) {
            try {
                try {
                    X(L(), this.f2248v, L(), P());
                    i3.x xVar = i3.x.f2830a;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        }
    }

    @Override // f4.r
    public boolean k(Object obj) {
        int i5;
        boolean z4;
        m3.d[] dVarArrK = g4.c.f2312a;
        synchronized (this) {
            if (T(obj)) {
                dVarArrK = K(dVarArrK);
                z4 = true;
            } else {
                z4 = false;
            }
        }
        for (m3.d dVar : dVarArrK) {
            if (dVar != null) {
                p.a aVar = i3.p.f2818m;
                dVar.v(i3.p.a(i3.x.f2830a));
            }
        }
        return z4;
    }

    @Override // f4.d
    public Object l(Object obj, m3.d dVar) {
        return H(this, obj, dVar);
    }
}
