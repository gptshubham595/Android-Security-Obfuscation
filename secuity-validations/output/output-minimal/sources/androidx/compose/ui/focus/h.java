package androidx.compose.ui.focus;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: b, reason: collision with root package name */
    public static final a f201b = new a(null);

    /* renamed from: c, reason: collision with root package name */
    private static final h f202c = new h();

    /* renamed from: d, reason: collision with root package name */
    private static final h f203d = new h();

    /* renamed from: e, reason: collision with root package name */
    private static final h f204e = new h();

    /* renamed from: a, reason: collision with root package name */
    private final x.c f205a = new x.c(new n0.m[16], 0);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    public static final class a {
        public /* synthetic */ a(v3.h hVar) {
            this();
        }

        public final h a() {
            return h.f203d;
        }

        public final h b() {
            return h.f202c;
        }

        public final h c() {
            return h.f204e;
        }

        private a() {
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class b extends v3.o implements u3.l {

        /* renamed from: n, reason: collision with root package name */
        final /* synthetic */ int f206n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(int i5) {
            super(1);
            this.f206n = i5;
        }

        @Override // u3.l
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final Boolean i(j jVar) {
            return Boolean.valueOf(jVar.G1(this.f206n));
        }
    }

    public static /* synthetic */ boolean f(h hVar, int i5, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            i5 = androidx.compose.ui.focus.b.f174b.b();
        }
        return hVar.e(i5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0068, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean d(u3.l r18) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.focus.h.d(u3.l):boolean");
    }

    public final boolean e(int i5) {
        return d(new b(i5));
    }
}
