package b1;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    private static final f f1323a = new f(a.f1325v);

    /* renamed from: b, reason: collision with root package name */
    private static final f f1324b = new f(C0024b.f1326v);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* synthetic */ class a extends v3.l implements u3.p {

        /* renamed from: v, reason: collision with root package name */
        public static final a f1325v = new a();

        a() {
            super(2, x3.a.class, "min", "min(II)I", 1);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            return o(((Number) obj).intValue(), ((Number) obj2).intValue());
        }

        public final Integer o(int i5, int i6) {
            return Integer.valueOf(Math.min(i5, i6));
        }
    }

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    /* renamed from: b1.b$b, reason: collision with other inner class name */
    /* synthetic */ class C0024b extends v3.l implements u3.p {

        /* renamed from: v, reason: collision with root package name */
        public static final C0024b f1326v = new C0024b();

        C0024b() {
            super(2, x3.a.class, "max", "max(II)I", 1);
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            return o(((Number) obj).intValue(), ((Number) obj2).intValue());
        }

        public final Integer o(int i5, int i6) {
            return Integer.valueOf(Math.max(i5, i6));
        }
    }

    public static final f a() {
        return f1323a;
    }

    public static final f b() {
        return f1324b;
    }

    public static final int c(b1.a aVar, int i5, int i6) {
        return ((Number) aVar.a().f(Integer.valueOf(i5), Integer.valueOf(i6))).intValue();
    }
}
