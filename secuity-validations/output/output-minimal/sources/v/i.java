package v;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class i extends Exception {

    /* renamed from: m, reason: collision with root package name */
    private final i.r0 f5303m;

    /* renamed from: n, reason: collision with root package name */
    private final i.r0 f5304n;

    /* renamed from: o, reason: collision with root package name */
    private final i.k f5305o;

    /* renamed from: p, reason: collision with root package name */
    private final int f5306p;

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends o3.k implements u3.p {

        /* renamed from: o, reason: collision with root package name */
        int f5307o;

        /* renamed from: p, reason: collision with root package name */
        int f5308p;

        /* renamed from: q, reason: collision with root package name */
        int f5309q;

        /* renamed from: r, reason: collision with root package name */
        int f5310r;

        /* renamed from: s, reason: collision with root package name */
        private /* synthetic */ Object f5311s;

        a(m3.d dVar) {
            super(2, dVar);
        }

        @Override // o3.a
        public final m3.d o(Object obj, m3.d dVar) {
            a aVar = i.this.new a(dVar);
            aVar.f5311s = obj;
            return aVar;
        }

        @Override // o3.a
        public final Object r(Object obj) {
            int i5;
            a4.f fVar;
            int i6;
            int i7;
            String str;
            int i8;
            int i9;
            Object objE = n3.b.e();
            int i10 = this.f5310r;
            if (i10 == 0) {
                i3.q.b(obj);
                i5 = 0;
                fVar = (a4.f) this.f5311s;
                i6 = 0;
                i7 = 0;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i11 = this.f5309q;
                int i12 = this.f5308p;
                int i13 = this.f5307o;
                fVar = (a4.f) this.f5311s;
                i3.q.b(obj);
                i6 = i12;
                i7 = i11;
                i5 = i13;
            }
            while (i5 < Math.min(i.this.f5306p, i.this.f5305o.f2579b)) {
                int i14 = i5 + 1;
                int iB = i.this.f5305o.b(i5);
                switch (iB) {
                    case 0:
                        str = "up";
                        break;
                    case 1:
                        int i15 = i6 + 1;
                        str = "down " + i.this.f5303m.c(i6);
                        i6 = i15;
                        break;
                    case 2:
                        str = "remove " + i.this.f5305o.b(i14) + ' ' + i.this.f5305o.b(i5 + 2);
                        i14 = i5 + 3;
                        break;
                    case 3:
                        str = "move " + i.this.f5305o.b(i14) + ' ' + i.this.f5305o.b(i5 + 2) + ' ' + i.this.f5305o.b(i5 + 3);
                        i14 = i5 + 4;
                        break;
                    case 4:
                        str = "clear";
                        break;
                    case 5:
                        i8 = i5 + 2;
                        i9 = i6 + 1;
                        str = "insertBottomUp " + i.this.f5305o.b(i14) + ' ' + i.this.f5303m.c(i6);
                        i14 = i8;
                        i6 = i9;
                        break;
                    case 6:
                        i8 = i5 + 2;
                        i9 = i6 + 1;
                        str = "insertTopDown " + i.this.f5305o.b(i14) + ' ' + i.this.f5303m.c(i6);
                        i14 = i8;
                        i6 = i9;
                        break;
                    case 7:
                        int i16 = i6 + 1;
                        Object objC = i.this.f5303m.c(i6);
                        v3.n.c(objC, "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.Function2<kotlin.Any?, kotlin.Any?, kotlin.Unit>");
                        i6 += 2;
                        str = "apply " + ((u3.p) v3.d0.c(objC, 2)) + ' ' + i.this.f5303m.c(i16);
                        break;
                    case 8:
                        str = "reuse " + i.this.f5304n.c(i7);
                        i7++;
                        break;
                    default:
                        str = "unknown op: " + iB;
                        break;
                }
                String str2 = i5 + ": " + str;
                this.f5311s = fVar;
                this.f5307o = i14;
                this.f5308p = i6;
                this.f5309q = i7;
                this.f5310r = 1;
                if (fVar.b(str2, this) == objE) {
                    return objE;
                }
                i5 = i14;
            }
            return i3.x.f2830a;
        }

        @Override // u3.p
        /* renamed from: t, reason: merged with bridge method [inline-methods] */
        public final Object f(a4.f fVar, m3.d dVar) {
            return ((a) o(fVar, dVar)).r(i3.x.f2830a);
        }
    }

    public i(i.r0 r0Var, i.r0 r0Var2, i.k kVar, int i5, Throwable th) {
        super(th);
        this.f5303m = r0Var;
        this.f5304n = r0Var2;
        this.f5305o = kVar;
        this.f5306p = i5;
    }

    private final a4.d e() {
        return a4.g.b(new a(null));
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return b4.e.h("\n            |Exception while applying pausable composition. Last 10 operations:\n            |" + j3.q.N(j3.q.Y(a4.g.g(e()), 10), "\n", null, null, 0, null, null, 62, null) + "\n            ", null, 1, null);
    }
}
