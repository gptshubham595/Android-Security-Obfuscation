package androidx.compose.ui.platform;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class n1 {

    /* renamed from: a, reason: collision with root package name */
    public static final n1 f741a = new n1();

    /* renamed from: b, reason: collision with root package name */
    private static u3.p f742b = d0.f.b(-1759434350, false, a.f743n);

    /* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
    static final class a extends v3.o implements u3.p {

        /* renamed from: n, reason: collision with root package name */
        public static final a f743n = new a();

        a() {
            super(2);
        }

        public final void c(v.l lVar, int i5) {
            if (!lVar.i((i5 & 3) != 2, i5 & 1)) {
                lVar.f();
                return;
            }
            if (v.v.L()) {
                v.v.U(-1759434350, i5, -1, "androidx.compose.ui.platform.ComposableSingletons$Wrapper_androidKt.lambda$-1759434350.<anonymous> (Wrapper.android.kt:110)");
            }
            if (v.v.L()) {
                v.v.T();
            }
        }

        @Override // u3.p
        public /* bridge */ /* synthetic */ Object f(Object obj, Object obj2) {
            c((v.l) obj, ((Number) obj2).intValue());
            return i3.x.f2830a;
        }
    }

    public final u3.p a() {
        return f742b;
    }
}
