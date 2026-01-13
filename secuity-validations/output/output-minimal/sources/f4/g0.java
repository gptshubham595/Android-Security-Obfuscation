package f4;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class g0 extends g4.b implements s, c, g4.m {

    /* renamed from: r, reason: collision with root package name */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f2185r = AtomicReferenceFieldUpdater.newUpdater(g0.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* renamed from: q, reason: collision with root package name */
    private int f2186q;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.d {

        /* renamed from: p, reason: collision with root package name */
        Object f2187p;

        /* renamed from: q, reason: collision with root package name */
        Object f2188q;

        /* renamed from: r, reason: collision with root package name */
        Object f2189r;

        /* renamed from: s, reason: collision with root package name */
        Object f2190s;

        /* renamed from: t, reason: collision with root package name */
        Object f2191t;

        /* renamed from: u, reason: collision with root package name */
        /* synthetic */ Object f2192u;

        /* renamed from: w, reason: collision with root package name */
        int f2194w;

        a(m3.d dVar) {
            super(dVar);
        }

        @Override // o3.a
        public final Object r(Object obj) {
            this.f2192u = obj;
            this.f2194w |= Integer.MIN_VALUE;
            return g0.this.a(null, this);
        }
    }

    public g0(Object obj) {
        this._state$volatile = obj;
    }

    private final boolean s(Object obj, Object obj2) {
        int i5;
        g4.d[] dVarArrO;
        synchronized (this) {
            Object obj3 = f2185r.get(this);
            if (obj != null && !v3.n.a(obj3, obj)) {
                return false;
            }
            if (v3.n.a(obj3, obj2)) {
                return true;
            }
            f2185r.set(this, obj2);
            int i6 = this.f2186q;
            if ((i6 & 1) != 0) {
                this.f2186q = i6 + 2;
                return true;
            }
            int i7 = i6 + 1;
            this.f2186q = i7;
            g4.d[] dVarArrO2 = o();
            i3.x xVar = i3.x.f2830a;
            while (true) {
                i0[] i0VarArr = (i0[]) dVarArrO2;
                if (i0VarArr != null) {
                    for (i0 i0Var : i0VarArr) {
                        if (i0Var != null) {
                            i0Var.g();
                        }
                    }
                }
                synchronized (this) {
                    i5 = this.f2186q;
                    if (i5 == i7) {
                        this.f2186q = i7 + 1;
                        return true;
                    }
                    dVarArrO = o();
                    i3.x xVar2 = i3.x.f2830a;
                }
                dVarArrO2 = dVarArrO;
                i7 = i5;
            }
        }
    }

    /* JADX WARN: Path cross not found for [B:29:0x008f, B:45:0x00c5], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:33:0x009e, B:35:0x00a4], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:35:0x00a4, B:33:0x009e], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:35:0x00a4, B:43:0x00bf], limit reached: 48 */
    /* JADX WARN: Path cross not found for [B:45:0x00c5, B:29:0x008f], limit reached: 48 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0099 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x009e A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c5 A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:29:0x008f, B:31:0x0099, B:33:0x009e, B:43:0x00bf, B:45:0x00c5, B:35:0x00a4, B:39:0x00ab, B:22:0x005f, B:25:0x0071, B:28:0x0080), top: B:50:0x0023 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c3 -> B:29:0x008f). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:46:0x00d5 -> B:29:0x008f). Please report as a decompilation issue!!! */
    @Override // f4.v, f4.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object a(f4.d r11, m3.d r12) {
        /*
            Method dump skipped, instructions count: 220
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: f4.g0.a(f4.d, m3.d):java.lang.Object");
    }

    @Override // g4.m
    public c b(m3.g gVar, int i5, e4.a aVar) {
        return h0.d(this, gVar, i5, aVar);
    }

    @Override // f4.s
    public boolean c(Object obj, Object obj2) {
        if (obj == null) {
            obj = g4.p.f2351a;
        }
        if (obj2 == null) {
            obj2 = g4.p.f2351a;
        }
        return s(obj, obj2);
    }

    @Override // f4.s, f4.f0
    public Object getValue() {
        h4.d0 d0Var = g4.p.f2351a;
        Object obj = f2185r.get(this);
        if (obj == d0Var) {
            return null;
        }
        return obj;
    }

    @Override // f4.r
    public void j() {
        throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
    }

    @Override // f4.r
    public boolean k(Object obj) {
        setValue(obj);
        return true;
    }

    @Override // f4.d
    public Object l(Object obj, m3.d dVar) {
        setValue(obj);
        return i3.x.f2830a;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // g4.b
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public i0 g() {
        return new i0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // g4.b
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public i0[] h(int i5) {
        return new i0[i5];
    }

    @Override // f4.s
    public void setValue(Object obj) {
        if (obj == null) {
            obj = g4.p.f2351a;
        }
        s(null, obj);
    }
}
